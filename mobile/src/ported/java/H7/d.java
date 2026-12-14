package H7;

/** FunctionClassScope.kt */
public final class d extends t8.e {
    public d(z8.n storageManager, H7.b containingClass) {
        super(storageManager, (J7.e) containingClass);
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) containingClass, "containingClass");
    }

    public java.util.List i() {
        J7.e item = this.l();
        kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        H7.b item2 = (H7.b) item;
        H7.f item3 = item2.R0();
        H7.f$a item4 = H7.f$a.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
        if (!flag) {
            H7.f$d item5 = H7.f$d.e;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item3, (Object) item5);
            if (!flag2) {
                return f7.q.m();
            }
            H7.e$a item6 = H7.e.L;
            J7.e item7 = this.l();
            H7.b item8 = (H7.b) item7;
            H7.e item9 = item6.a(item8, true);
            java.util.List list = f7.q.e((Object) item9);
            return list;
        }
        H7.e$a item10 = H7.e.L;
        J7.e item11 = this.l();
        H7.b item12 = (H7.b) item11;
        H7.e item13 = item10.a(item12, false);
        java.util.List list2 = f7.q.e((Object) item13);
        return list2;
    }
}
