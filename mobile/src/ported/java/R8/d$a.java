package R8;

/** Channel.kt */
public final class d$a {
    public static final R8.d$a a;
    public static final int b;

    static {
        R8.d$a item = new R8.d$a();
        a = item;
        int value = U8.G.b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 0x7ffffffe);
        b = value;
    }

    public d$a() {}

    public final int a() {
        return R8.d$a.b;
    }
}
