package N4;

/** AbstractRecyclerPackager.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.a e;

    public a$c(N4.a item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(java.util.List cachedList) {
        kotlin.jvm.internal.p.g((Object) cachedList, "cachedList");
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) cachedList);
        N4.a item = this.e;
        N4.a.i(item, (java.util.List) arrayList);
        return arrayList;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        java.util.List list2 = this.a(list);
        return list2;
    }
}
