package K2;

/** DnsServersManager.kt */
public final class d$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K2.d e;
    public final L2.b i;

    public d$h(K2.d item, L2.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final K2.d$c a(K2.d$c data) {
        kotlin.jvm.internal.p.f((Object) data, "data");
        K2.d item = this.e;
        K2.f item2 = K2.d.b(item);
        L2.b item3 = this.i;
        if (item3 == null) {
            item2.q0((Integer) null);
            L2.b item4 = this.i;
            data.g(item4);
            return data;
        }
        int value = item3.a();
        Integer integer = Integer.valueOf(value);
        item2.q0(integer);
        L2.b item5 = this.i;
        data.g(item5);
        return data;
    }

    public Object invoke(Object object) {
        K2.d$c item = (K2.d$c) object;
        K2.d$c item2 = this.a(item);
        return item2;
    }
}
