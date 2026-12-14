package L3;

/** AbstractRecyclerPackager.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L3.a e;

    public a$b(L3.a item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(java.util.List cachedList) {
        kotlin.jvm.internal.p.f((Object) cachedList, "cachedList");
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) cachedList);
        L3.a item = this.e;
        L3.a.f(item, (java.util.List) arrayList);
        return arrayList;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        java.util.List list2 = this.a(list);
        return list2;
    }
}
