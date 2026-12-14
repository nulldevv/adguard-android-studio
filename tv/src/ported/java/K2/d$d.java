package K2;

/** DnsServersManager.kt */
public final class d$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L2.b e;
    public final K2.d i;
    public final boolean j;

    public d$d(L2.b item, K2.d item2, boolean flag) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = flag;
    }

    public final K2.d$c a(K2.d$c data) {
        kotlin.jvm.internal.p.f((Object) data, "data");
        java.util.List list = data.b();
        L2.b item = this.e;
        list.add((Object) item);
        K2.d item2 = this.i;
        L2.b item3 = this.e;
        K2.d$d$a item4 = new K2.d$d$a(item3);
        K2.d.d(item2, (kotlin.jvm.functions.Function1) item4);
        boolean flag = this.j;
        if (!flag) {
            return data;
        }
        L2.b item5 = this.e;
        data.g(item5);
        K2.d item6 = this.i;
        K2.f item7 = K2.d.b(item6);
        L2.b item8 = this.e;
        int value = item8.a();
        Integer integer = Integer.valueOf(value);
        item7.q0(integer);
        return data;
    }

    public Object invoke(Object object) {
        K2.d$c item = (K2.d$c) object;
        K2.d$c item2 = this.a(item);
        return item2;
    }
}
