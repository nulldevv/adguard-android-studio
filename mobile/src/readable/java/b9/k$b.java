package b9;

import g9.b;
import g9.d;
import g9.f;
import g9.g;
import g9.h;
import java.util.regex.Pattern;

/** HtmlBlockParser.java */
public class k$b extends b {
    public f a(h value, g value2) {
        int number = value.d();
        CharSequence charSequence = value.c();
        if (value.b() < 4 && charSequence.charAt(number) == '<') {
            for (int index = 1; index <= 7; index++) {
                if (index != 7 || !(value2.a().g() instanceof e9.t)) {
                    Pattern pattern = k.i()[index][0];
                    Pattern pattern2 = k.i()[index][1];
                    if (pattern.matcher(charSequence.subSequence(number, charSequence.length())).find()) {
                        return f.d(new d[]{new k(pattern2, null)}).b(value.f());
                    }
                }
            }
        }

        return f.c();
    }
}
