package N0;

/** ProtectionManager.kt */
public final class g$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final long i;
    public final short j;

    public g$l(N0.g item, long value, short value2) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = value2;
    }

    public final void a(byte[] reply) {
        kotlin.jvm.internal.p.f((Object) reply, "reply");
        N0.g item = this.e;
        Q0.c item2 = N0.g.z(item);
        if (item2 == null) {
            return;
        }
        long value = this.i;
        short value2 = this.j;
        item2.J(value, value2, reply);
    }

    public Object invoke(Object object) {
        byte[] array = (byte[]) object;
        this.a(array);
        m6.E item = m6.E.a;
        return item;
    }
}
