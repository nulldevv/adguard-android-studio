package H3;

/** DnsServersManager.kt */
public final class d$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.b e;
    public final H3.d i;
    public final boolean j;

    public d$d(I3.b item, H3.d item2, boolean flag) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = flag;
    }

    public final H3.d$c a(H3.d$c data) {
        kotlin.jvm.internal.p.g((Object) data, "data");
        java.util.List list = data.b();
        I3.b item = this.e;
        list.add((Object) item);
        H3.d item2 = this.i;
        I3.b item3 = this.e;
        H3.d$d$a item4 = new H3.d$d$a(item3);
        H3.d.d(item2, (kotlin.jvm.functions.Function1) item4);
        boolean flag = this.j;
        if (!flag) {
            return data;
        }
        I3.b item5 = this.e;
        data.g(item5);
        H3.d item6 = this.i;
        H3.f item7 = H3.d.b(item6);
        I3.b item8 = this.e;
        int value = item8.a();
        Integer integer = Integer.valueOf(value);
        item7.v3(integer);
        return data;
    }

    public Object invoke(Object object) {
        H3.d$c item = (H3.d$c) object;
        H3.d$c item2 = this.a(item);
        return item2;
    }
}
