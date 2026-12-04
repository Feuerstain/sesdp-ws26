"""Fitness function for availability: recordings must not depend on a single AI provider."""

from django.conf import settings


def ai_providers():
    """The different AI providers the backend can send a recording to: the main one and the backup."""
    urls = [settings.OPENROUTER_BASE_URL, getattr(settings, "BACKUP_BASE_URL", "")]
    return {url for url in urls if url}


def test_at_least_two_ai_providers_are_configured():
    providers = ai_providers()
    assert len(providers) >= 2, f"Only {len(providers)} AI provider is configured: add a backup provider."
