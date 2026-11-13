using System.Reflection;

namespace Sheet02.IoC;

public class MinimalContainer
{
    private readonly Dictionary<Type, Type> types = new();
    private readonly HashSet<Type> typesInCreation = new();

    public void Register<TInterface, TImplementation>()
        where TImplementation : TInterface
    {
        types[typeof(TInterface)] = typeof(TImplementation);
    }

    public TInterface Create<TInterface>()
    {
        return (TInterface)Create(typeof(TInterface));
    }

    private object Create(Type type)
    {
        Type implementation = ResolveImplementation(type);

        if (!typesInCreation.Add(implementation))
        {
            throw new InvalidOperationException(
                $"Circular dependency detected while creating {implementation.Name}.");
        }

        try
        {
            ConstructorInfo constructor = SelectConstructor(implementation);
            object[] arguments = constructor.GetParameters()
                .Select(parameter => Create(parameter.ParameterType))
                .ToArray();
            return constructor.Invoke(arguments);
        }
        finally
        {
            typesInCreation.Remove(implementation);
        }
    }

    private Type ResolveImplementation(Type type)
    {
        if (types.TryGetValue(type, out Type? implementation))
        {
            return implementation;
        }

        if (type.IsAbstract)
        {
            throw new InvalidOperationException($"No implementation registered for {type.Name}.");
        }

        return type;
    }

    private static ConstructorInfo SelectConstructor(Type type)
    {
        ConstructorInfo? constructor = type.GetConstructors()
            .OrderByDescending(candidate => candidate.GetParameters().Length)
            .FirstOrDefault();

        return constructor
            ?? throw new InvalidOperationException($"{type.Name} has no public constructor.");
    }
}
