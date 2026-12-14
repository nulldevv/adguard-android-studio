package Z7;

/** BufferedChannel.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public static final Z7.c$a e;

    static {
        Z7.c$a item = new Z7.c$a();
        e = item;
    }

    public c$a() {
        super(2, Z7.c.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        long value = number.longValue();
        Z7.j item = (Z7.j) object2;
        Z7.j item2 = this.t(value, item);
        return item2;
    }

    public final Z7.j t(long value, Z7.j item) {
        return Z7.c.c(value, item);
    }
}
