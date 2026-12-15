package d9;

import d9.a$c;
import java.nio.charset.Charset;

/** Escaping.java */
public final class a$b implements a$c {
    public void a(String text, StringBuilder builder) {
        if (text.startsWith("%")) {
            if (text.length() == 3) {
                builder.append(text);
            } else {
                builder.append("%25");
                builder.append(text, 1, text.length());
            }
        } else {
            for (byte octet : text.getBytes(Charset.forName("UTF-8"))) {
                builder.append('%');
                builder.append(a.a()[octet >> 4 & 15]);
                builder.append(a.a()[octet & 15]);
            }
        }
    }
}
