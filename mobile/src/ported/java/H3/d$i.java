package H3;

/** DnsServersManager.kt */
public final class d$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H3.d e;
    public final int i;

    public d$i(H3.d item, int value) {
        super(1);
        this.e = item;
        this.i = value;
    }

    public final H3.d$c a(H3.d$c data) {
        kotlin.jvm.internal.p.g((Object) data, "data");
        java.util.List list = data.b();
        int value = this.i;
        H3.d$i$a item = new H3.d$i$a(value);
        f7.q.I(list, (kotlin.jvm.functions.Function1) item);
        H3.d item2 = this.e;
        int value2 = this.i;
        H3.d$i$b item3 = new H3.d$i$b(item2, value2);
        H3.d.d(item2, (kotlin.jvm.functions.Function1) item3);
        H3.d item4 = this.e;
        H3.f item5 = H3.d.b(item4);
        Integer integer = item5.y3();
        int value3 = this.i;
        if (integer != null) {
            int value4 = integer.intValue();
            if (value4 != value3) {
                return data;
            }
            H3.d item6 = this.e;
            H3.f item7 = H3.d.b(item6);
            item7.v3((Integer) null);
            data.g((I3.b) null);
            return data;
        }
        return data;
    }

    public Object invoke(Object object) {
        H3.d$c item = (H3.d$c) object;
        H3.d$c item2 = this.a(item);
        return item2;
    }
}
