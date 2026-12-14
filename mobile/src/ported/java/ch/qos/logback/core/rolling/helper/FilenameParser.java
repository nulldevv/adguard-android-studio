package ch.qos.logback.core.rolling.helper;

interface FilenameParser {
    Comparable parseFilename(String text);
}
