package o9;

import q9.l;
import r9.c;

/** MarkerFactory.java */
public class g {
    private g() {}

    public static b a;

    static {
        try {
            a = a();
        } catch (NoClassDefFoundError noClassDefFoundError) {
            a = new q9.b();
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
