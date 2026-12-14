package h8;

/** -JvmPlatform.kt */
public final class v {
    private v() {}

    public static final byte[] a(String text) {
        kotlin.jvm.internal.p.f((Object) text, "<this>");
        java.nio.charset.Charset charset = V7.d.b;
        byte[] array = text.getBytes(charset);
        kotlin.jvm.internal.p.e((Object) array, "getBytes(...)");
        return array;
    }

    public static final String b(byte[] array) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        java.nio.charset.Charset charset = V7.d.b;
        return new String(array, charset);
    }
}
