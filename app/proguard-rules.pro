-keep class com.isaix.core.model.** { *; }
-keep class com.isaix.core.network.models.** { *; }
-keep class com.isaix.db.** { *; }

# Ktor
-keep class io.ktor.** { *; }
-dontwarn io.ktor.**

# Kotlin Serialization
-keepattributes *Annotation*, EnclosingMethod, Signature
-keepnames class kotlinx.serialization.json.** { *; }

# Media3
-keep class androidx.media3.** { *; }
-dontwarn androidx.media3.**

# SQLDelight
-keep class app.cash.sqldelight.** { *; }
