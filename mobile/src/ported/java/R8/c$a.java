package R8;

/** BufferedChannel.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final R8.c$a e;

    static {
        R8.c$a item = new R8.c$a();
        e = item;
    }

    public c$a() {
        super(2, R8.c.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    public final R8.j b(long value, R8.j item) {
        return R8.c.c(value, item);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        long value = number.longValue();
        R8.j item = (R8.j) object2;
        R8.j item2 = this.b(value, item);
        return item2;
    }
}
