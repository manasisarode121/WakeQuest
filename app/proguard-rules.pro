# Strip debug/verbose logging from release builds. Warnings and errors are kept on purpose.
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
    public static int i(...);
}

# Crash reports stay readable: keep line numbers, but hide the real source file name.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
