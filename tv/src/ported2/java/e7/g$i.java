package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final R6.a0 e;
    public final e7.g i;

    public g$i(R6.a0 item, e7.g item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final java.util.Collection a(q7.f accessorName) {
        kotlin.jvm.internal.p.f((Object) accessorName, "accessorName");
        R6.a0 item = this.e;
        q7.f item2 = ((R6.J) item).getName();
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) accessorName);
        if (!flag) {
            e7.g item3 = this.i;
            java.util.Collection collection = e7.g.T(item3, accessorName);
            e7.g item4 = this.i;
            java.util.Collection collection2 = e7.g.U(item4, accessorName);
            java.util.List list = n6.q.H0(collection, (Iterable) collection2);
            return list;
        }
        R6.a0 item5 = this.e;
        java.util.List list2 = n6.q.e((Object) item5);
        return list2;
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
