package E6;

import kotlin.jvm.internal.p;

/** -Platform.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005*\n\u0010\u0007\"\u00020\u00062\u00020\u0006*\n\u0010\b\"\u00020\u00062\u00020\u0006*\n\u0010\n\"\u00020\t2\u00020\t*\n\u0010\u000b\"\u00020\u00062\u00020\u0006*\n\u0010\r\"\u00020\f2\u00020\f*\n\u0010\u000f\"\u00020\u000e2\u00020\u000e*\n\u0010\u0011\"\u00020\u00102\u00020\u0010*\n\u0010\u0012\"\u00020\u00062\u00020\u0006\u00a8\u0006\u0013"},
    d2 = {"", "string", "", "upperCamel", "a", "(Ljava/lang/String;Z)Ljava/lang/String;", "", "JvmDefaultWithCompatibility", "JvmField", "Ls7/b;", "JvmStatic", "JvmSynthetic", "Ljava/io/ObjectStreamException;", "ObjectStreamException", "Ljava/net/ProtocolException;", "ProtocolException", "Ljava/io/Serializable;", "Serializable", "Throws", "wire-runtime"},
    k = 2,
    mv = {1, 9, 0}
)
public final class m {
    private m() {}

    public static final String a(String string, boolean upperCamel) {
        p.g(string, "string");
        StringBuilder builder = new StringBuilder(string.length());
        int number = 0;

        while (number < string.length()) {
            int number2 = string.codePointAt(number);
            int number3 = number + Character.charCount(number2);
            if (number2 == 95) {
                upperCamel = true;
                number = number3;
            } else {
                number = number2;
                if (upperCamel) {
                    number = number2;
                    if (97 <= number2) {
                        number = number2;
                        if (number2 < 123) {
                            number = number2 - 32;
                        }
                    }
                }

                builder.appendCodePoint(number);
                upperCamel = false;
                number = number3;
            }
        }

        string = builder.toString();
        p.f(string, "toString(...)");
        return string;
    }

    public static String b(String text, boolean flag, int number, Object value) {
        if ((number & 2) != 0) {
            flag = false;
        }

        return a(text, flag);
    }
}
