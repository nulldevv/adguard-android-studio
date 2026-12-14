package ch.qos.logback.core.rolling.helper;

class FileSorter {
    private final java.util.List parsers;

    public FileSorter(ch.qos.logback.core.rolling.helper.FilenameParser[] array) {
        java.util.List list = java.util.Arrays.asList((Object[]) array);
        this.parsers = list;
    }

    public static java.util.List access$000(ch.qos.logback.core.rolling.helper.FileSorter fileSorter) {
        return fileSorter.parsers;
    }

    public void sort(String[] array) {
        ch.qos.logback.core.rolling.helper.FileSorter$1 item = new ch.qos.logback.core.rolling.helper.FileSorter$1(this);
        java.util.Arrays.sort((Object[]) array, (java.util.Comparator) item);
    }
}
