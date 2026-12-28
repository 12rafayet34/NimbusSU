package com.acme.nimbus.token

/**
 * Public half of the admin key pair. Safe to ship inside the manager APK: it can only
 * *verify* tokens, never create them.
 *
 * The matching private key lives ONLY in the admin panel (and never in this repository).
 * Regenerate with `tools/admin-panel.html` -> "Key" tab, then paste the public key here.
 */
object LicensePublicKey {
    const val SPKI_BASE64: String =
        "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEJfnw3/vfXf7tHbPd0GKDpDfbgNwu1Qbh/IepduvcRca6bmfHR69WWioLswwXifZwlPOepOy7PNDwFvT85Yh56w=="

    /**
     * Killed tokens, checked after the signature. Because validation is offline a token can
     * only be revoked by shipping a new manager build, so keep validity windows short
     * (7-30 days) and renew. The online variant in docs/LICENSE_SYSTEM.md removes this limit.
     */
    val REVOKED_TOKEN_IDS: Set<String> = emptySet()
}
