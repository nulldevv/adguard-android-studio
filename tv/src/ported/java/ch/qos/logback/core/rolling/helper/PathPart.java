package ch.qos.logback.core.rolling.helper;

abstract class PathPart {
    String part;

    public PathPart(String text) {
        this.part = text;
    }

    public abstract java.util.List listFiles(ch.qos.logback.core.rolling.helper.FileProvider fileProvider);

    public java.util.List listFiles(ch.qos.logback.core.rolling.helper.FileProvider fileProvider, String text) {
        java.io.File file = new java.io.File(text);
        java.io.File file2 = file.getAbsoluteFile();
        java.io.File[] array = fileProvider.listFiles(file2, (java.io.FilenameFilter) null);
        if (array != null) {
            return java.util.Arrays.asList((Object[]) array);
        }
        java.io.File[] array2 = new java.io.File[0];
        return java.util.Arrays.asList((Object[]) array2);
    }

    public abstract boolean matches(java.io.File file);
}
