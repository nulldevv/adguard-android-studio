package ch.qos.logback.core.pattern.util;

public class AsIsEscapeUtil implements ch.qos.logback.core.pattern.util.IEscapeUtil {
    public AsIsEscapeUtil() {}

    public void escape(String text, StringBuffer stringBuffer, char value, int value2) {
        stringBuffer.append("\\");
        stringBuffer.append(value);
    }
}
