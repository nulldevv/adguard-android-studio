package j8;

import java.util.regex.Pattern;
import o8.b;
import o8.d;
import o8.f;
import o8.g;
import o8.h;

/** HtmlBlockParser.java */
public class k$b extends b {
    public f a(h value, g value2) {
        int number = value.d();
        CharSequence charSequence = value.c();
        if (value.b() < 4 && charSequence.charAt(number) == '<') {
            for (int index = 1; index <= 7; index++) {
                if (index != 7 || !(value2.a().g() instanceof m8.t)) {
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
