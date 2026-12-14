package L3;

/** AbstractRecyclerPackager.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L3.a e;
    public final B6.a i;
    public final m2.a j;
    public final y4.b k;

    public a$c(L3.a item, B6.a item2, m2.a item3, y4.b item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final java.util.List a(java.util.List cachedList) {
        kotlin.jvm.internal.p.f((Object) cachedList, "cachedList");
        L3.a item = this.e;
        L3.a.e(item);
        return cachedList;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        java.util.List list2 = this.a(list);
        return list2;
    }
}
