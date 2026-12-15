package r8;

import t8.l;
import u8.c;

/** MarkerFactory.java */
public class g {
    private g() {}

    public static b a;

    static {
        try {
            a = a();
        } catch (NoClassDefFoundError noClassDefFoundError) {
            a = new t8.b();
        } catch (Exception error) {
            l.d("Unexpected failure while binding MarkerFactory", error);
        }
    }

    public static b a() {
        try {
            return c.b().a();
        } catch (NoSuchMethodError noSuchMethodError) {
            return c.b.a();
        }
    }

    public static f b(String text) {
        return a.a(text);
    }
}
