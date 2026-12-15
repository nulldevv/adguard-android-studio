package kotlinx.datetime.internal;

import kotlin.jvm.internal.p;

/** toKotlinCode.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\f\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000\u00a8\u0006\u0003"},
    d2 = {"toKotlinCode", "", "", "kotlinx-datetime"},
    k = 2,
    mv = {1, 9, 0},
    xi = 48
)
public final class ToKotlinCodeKt {
    private ToKotlinCodeKt() {}

    public static final String toKotlinCode(char character) {
        String text;
        if (character == '\'') {
            text = "'\\''";
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append('\'');
            builder.append(character);
            builder.append('\'');
            text = builder.toString();
        }

        return text;
    }

    public static final String toKotlinCode(String text) {
        p.f(text, "<this>");
        StringBuilder builder = new StringBuilder();
        builder.append('"');
        int number = text.length();

        for (int index = 0; index < number; index++) {
            char character = text.charAt(index);
            if (character == '"') {
                builder.append("\\\"");
            } else if (character == '\\') {
                builder.append("\\\\");
            } else if (character == '\b') {
                builder.append("\\b");
            } else if (character == '\t') {
                builder.append("\\t");
            } else if (character == '\n') {
                builder.append("\\n");
            } else if (character == '\r') {
                builder.append("\\r");
            } else {
                builder.append(character);
            }
        }

        builder.append('"');
        text = builder.toString();
        p.e(text, "toString(...)");
        return text;
    }
}
