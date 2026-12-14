package ch.qos.logback.core.rolling.helper;

final class FileFilterUtil$1 implements java.io.FilenameFilter {
    final String val$stemRegex;

    public FileFilterUtil$1(String text) {
        this.val$stemRegex = text;
    }

    public boolean accept(java.io.File file, String text) {
        String text2 = this.val$stemRegex;
        return text.matches(text2);
    }
}
