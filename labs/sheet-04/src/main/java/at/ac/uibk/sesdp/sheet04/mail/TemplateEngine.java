package at.ac.uibk.sesdp.sheet04.mail;

// Stand-in for the shop's template engine from the sheet.
public class TemplateEngine {

    public static String render(String template, Object data) {
        return template + ": " + data;
    }
}
