package H3;

/** DnsServersManager.kt */
public final class d$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final H3.d i;

    public d$j(java.util.List list, H3.d item) {
        super(1);
        this.e = list;
        this.i = item;
    }

    public final H3.d$c a(H3.d$c data) {
        kotlin.jvm.internal.p.g((Object) data, "data");
        java.util.List list = data.b();
        list.clear();
        java.util.List list2 = data.b();
        java.util.List list3 = this.e;
        list2.addAll((java.util.Collection) list3);
        H3.d item = this.i;
        java.util.List list4 = this.e;
        H3.d$j$a item2 = new H3.d$j$a(list4);
        H3.d.d(item, (kotlin.jvm.functions.Function1) item2);
        return data;
    }

    public Object invoke(Object object) {
        H3.d$c item = (H3.d$c) object;
        H3.d$c item2 = this.a(item);
        return item2;
    }
}
