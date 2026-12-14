package T0;

/** ProtectionManager.kt */
public final class g$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;
    public final long i;
    public final short j;

    public g$l(T0.g item, long value, short value2) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = value2;
    }

    public final void a(byte[] reply) {
        kotlin.jvm.internal.p.g((Object) reply, "reply");
        T0.g item = this.e;
        W0.c item2 = T0.g.z(item);
        if (item2 == null) {
            return;
        }
        long value = this.i;
        short value2 = this.j;
        item2.K(value, value2, reply);
    }

    public Object invoke(Object object) {
        byte[] array = (byte[]) object;
        this.a(array);
        e7.E item = e7.E.a;
        return item;
    }
}
