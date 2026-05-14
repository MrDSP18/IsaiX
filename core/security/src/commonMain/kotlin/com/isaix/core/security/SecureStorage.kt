package com.isaix.core.security

interface SecureStorage {
    fun saveToken(key: String, value: String)
    fun getToken(key: String): String?
    fun clear()
}

// Android implementation would use EncryptedSharedPreferences
// Desktop implementation would use Keyring/Secret Service
