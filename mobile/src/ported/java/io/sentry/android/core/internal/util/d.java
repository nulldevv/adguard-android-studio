package io.sentry.android.core.internal.util;

/** ClassUtil.java */
public class d {
    public d() {}

    public static String a(Object object) {
        if (object != null) {
            Class type = object.getClass();
            String text = type.getCanonicalName();
            if (text == null) {
                Class type2 = object.getClass();
                return type2.getSimpleName();
            }
            return text;
        }
        return null;
    }
}
