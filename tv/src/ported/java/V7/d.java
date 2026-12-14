package V7;

/** Charsets.kt */
public final class d {
    public static final V7.d a;
    public static final java.nio.charset.Charset b;
    public static final java.nio.charset.Charset c;
    public static final java.nio.charset.Charset d;
    public static final java.nio.charset.Charset e;
    public static final java.nio.charset.Charset f;
    public static final java.nio.charset.Charset g;

    static {
        V7.d item = new V7.d();
        a = item;
        java.nio.charset.Charset charset = java.nio.charset.Charset.forName("UTF-8");
        kotlin.jvm.internal.p.e((Object) charset, "forName(...)");
        b = charset;
        java.nio.charset.Charset charset2 = java.nio.charset.Charset.forName("UTF-16");
        kotlin.jvm.internal.p.e((Object) charset2, "forName(...)");
        c = charset2;
        java.nio.charset.Charset charset3 = java.nio.charset.Charset.forName("UTF-16BE");
        kotlin.jvm.internal.p.e((Object) charset3, "forName(...)");
        d = charset3;
        java.nio.charset.Charset charset4 = java.nio.charset.Charset.forName("UTF-16LE");
        kotlin.jvm.internal.p.e((Object) charset4, "forName(...)");
        e = charset4;
        java.nio.charset.Charset charset5 = java.nio.charset.Charset.forName("US-ASCII");
        kotlin.jvm.internal.p.e((Object) charset5, "forName(...)");
        f = charset5;
        java.nio.charset.Charset charset6 = java.nio.charset.Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.p.e((Object) charset6, "forName(...)");
        g = charset6;
    }

    public d() {}
}
