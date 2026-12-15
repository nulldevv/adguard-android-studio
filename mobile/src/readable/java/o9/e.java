package o9;

import q9.h;
import q9.l;
import r9.b;
import s9.a;

/** MDC.java */
public class e {
    private e() {}

    public static a a;

    static {
        try {
            a = a();
        } catch (NoClassDefFoundError noClassDefFoundError) {
            a = new h();
            String message = noClassDefFoundError.getMessage();
            if (message == null || !message.contains("StaticMDCBinder")) {
                throw noClassDefFoundError;
            }

            l.c("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
            l.c("Defaulting to no-operation MDCAdapter implementation.");
            l.c("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
        } catch (Exception error) {
            l.d("MDC binding unsuccessful.", error);
        }
    }

    public static a a() {
        try {
            return b.b().a();
        } catch (NoSuchMethodError noSuchMethodError) {
            return b.a.a();
        }
    }

    public static String b(String text) {
        if (text != null) {
            a value = a;
            if (value != null) {
                return value.get(text);
            } else {
                throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
            }
        } else {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
    }

    public static a c() {
        return a;
    }
}
