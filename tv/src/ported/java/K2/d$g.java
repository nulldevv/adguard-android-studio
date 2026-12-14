package K2;

/** DnsServersManager.kt */
public final class d$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K2.d e;
    public final int i;

    public d$g(K2.d item, int value) {
        super(1);
        this.e = item;
        this.i = value;
    }

    public final K2.d$c a(K2.d$c data) {
        kotlin.jvm.internal.p.f((Object) data, "data");
        java.util.List list = data.b();
        int value = this.i;
        K2.d$g$a item = new K2.d$g$a(value);
        n6.q.I(list, (kotlin.jvm.functions.Function1) item);
        K2.d item2 = this.e;
        int value2 = this.i;
        K2.d$g$b item3 = new K2.d$g$b(item2, value2);
        K2.d.d(item2, (kotlin.jvm.functions.Function1) item3);
        K2.d item4 = this.e;
        K2.f item5 = K2.d.b(item4);
        Integer integer = item5.t0();
        int value3 = this.i;
        if (integer != null) {
            int value4 = integer.intValue();
            if (value4 != value3) {
                return data;
            }
            K2.d item6 = this.e;
            K2.f item7 = K2.d.b(item6);
            item7.q0((Integer) null);
            data.g((L2.b) null);
            return data;
        }
        return data;
    }

    public Object invoke(Object object) {
        K2.d$c item = (K2.d$c) object;
        K2.d$c item2 = this.a(item);
        return item2;
    }
}
