# Preserve serialization annotations and their relation to nested model classes.
-keepattributes RuntimeVisibleAnnotations,AnnotationDefault,InnerClasses

# Keep the generated serializers and the serializer entry points on Prism Kit models.
-keep,allowoptimization,allowobfuscation class org.skyphusion.prism.**$$serializer { *; }
-keepclassmembers,allowoptimization class org.skyphusion.prism.** {
    *** Companion;
}
-keepclassmembers,allowoptimization class org.skyphusion.prism.**$Companion {
    kotlinx.serialization.KSerializer serializer(...);
}
