package ch.qos.logback.core.pattern.util;

public class RestrictedEscapeUtil implements IEscapeUtil {
    public void escape(String text, StringBuffer buffer, char character, int number) {
        if (text.indexOf(character) < 0) {
            buffer.append("\\");
        }

        buffer.append(character);
    }
}
