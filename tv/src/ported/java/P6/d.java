package P6;

/** FunctionClassScope.kt */
public final class d extends B7.e {
    public d(H7.n storageManager, P6.b containingClass) {
        super(storageManager, (R6.e) containingClass);
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) containingClass, "containingClass");
    }

    public java.util.List i() {
        R6.e item = this.l();
        kotlin.jvm.internal.p.d((Object) item, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        P6.b item2 = (P6.b) item;
        P6.f item3 = item2.R0();
        P6.f$a item4 = P6.f$a.e;
        boolean flag = kotlin.jvm.internal.p.a((Object) item3, (Object) item4);
        if (!flag) {
            P6.f$d item5 = P6.f$d.e;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item3, (Object) item5);
            if (!flag2) {
                return n6.q.m();
            }
            P6.e$a item6 = P6.e.L;
            R6.e item7 = this.l();
            P6.b item8 = (P6.b) item7;
            P6.e item9 = item6.a(item8, true);
            java.util.List list = n6.q.e((Object) item9);
            return list;
        }
        P6.e$a item10 = P6.e.L;
        R6.e item11 = this.l();
        P6.b item12 = (P6.b) item11;
        P6.e item13 = item10.a(item12, false);
        java.util.List list2 = n6.q.e((Object) item13);
        return list2;
    }
}
