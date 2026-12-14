package G7;

/** DeserializedMemberScope.kt */
public final class h$e extends kotlin.jvm.internal.r implements B6.a {
    public final G7.h e;

    public h$e(G7.h item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        G7.h item = this.e;
        java.util.Set set = item.s();
        if (set != null) {
            G7.h item2 = this.e;
            java.util.Set set2 = item2.q();
            G7.h item3 = this.e;
            G7.h$a item4 = G7.h.h(item3);
            java.util.Set set3 = item4.f();
            java.util.Set set4 = n6.V.l(set2, (Iterable) set3);
            return n6.V.l(set4, (Iterable) set);
        }
        return null;
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
