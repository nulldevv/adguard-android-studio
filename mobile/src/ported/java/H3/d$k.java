package H3;

/** DnsServersManager.kt */
public final class d$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H3.d e;
    public final I3.b i;

    public d$k(H3.d item, I3.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final H3.d$c a(H3.d$c data) {
        kotlin.jvm.internal.p.g((Object) data, "data");
        H3.d item = this.e;
        H3.f item2 = H3.d.b(item);
        I3.b item3 = this.i;
        if (item3 == null) {
            item2.v3((Integer) null);
            I3.b item4 = this.i;
            data.g(item4);
            return data;
        }
        int value = item3.a();
        Integer integer = Integer.valueOf(value);
        item2.v3(integer);
        I3.b item5 = this.i;
        data.g(item5);
        return data;
    }

    public Object invoke(Object object) {
        H3.d$c item = (H3.d$c) object;
        H3.d$c item2 = this.a(item);
        return item2;
    }
}
