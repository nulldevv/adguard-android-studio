package io.sentry.android.core;

/** ContextUtils.java */
public class W$a {
    public final boolean a;
    public final String b;

    public W$a(boolean flag, String text) {
        this.a = flag;
        this.b = text;
    }

    public java.util.Map a() {
        java.util.HashMap hashMap = new java.util.HashMap();
        boolean flag = this.a;
        String text = String.valueOf(flag);
        ((java.util.Map) hashMap).put((Object) "isSideLoaded", (Object) text);
        String text2 = this.b;
        if (text2 == null) {
            return hashMap;
        }
        ((java.util.Map) hashMap).put((Object) "installerStore", (Object) text2);
        return hashMap;
    }
}
