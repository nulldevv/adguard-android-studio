package Z7;

/** Channel.kt */
public final class d$a {
    public static final Z7.d$a a;
    public static final int b;

    static {
        Z7.d$a item = new Z7.d$a();
        a = item;
        int value = c8.G.b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 0x7ffffffe);
        b = value;
    }

    public d$a() {}

    public final int a() {
        return Z7.d$a.b;
    }
}
