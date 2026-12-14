package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J7.a0 e;
    public final W7.g i;

    public g$i(J7.a0 item, W7.g item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final java.util.Collection a(i8.f accessorName) {
        kotlin.jvm.internal.p.g((Object) accessorName, "accessorName");
        J7.a0 item = this.e;
        i8.f item2 = ((J7.J) item).getName();
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) accessorName);
        if (!flag) {
            W7.g item3 = this.i;
            java.util.Collection collection = W7.g.T(item3, accessorName);
            W7.g item4 = this.i;
            java.util.Collection collection2 = W7.g.U(item4, accessorName);
            java.util.List list = f7.q.H0(collection, (Iterable) collection2);
            return list;
        }
        J7.a0 item5 = this.e;
        java.util.List list2 = f7.q.e((Object) item5);
        return list2;
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
