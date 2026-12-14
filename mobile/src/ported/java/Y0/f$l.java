package Y0;

/** ProtectionSettingsManagerImpl.kt */
public final class f$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;

    public f$l(java.util.List list) {
        super(1);
        this.e = list;
    }

    public final void a(U3.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$tablePrinter");
        ((U3.d) item).h("Developer flags configuration");
        java.util.List list = this.e;
        Y0.f$l$a item2 = new Y0.f$l$a(list);
        item.i((t7.a) item2);
        java.util.List list2 = this.e;
        Y0.f$l$b item3 = new Y0.f$l$b(list2);
        item.i((t7.a) item3);
        java.util.List list3 = this.e;
        Y0.f$l$c item4 = new Y0.f$l$c(list3);
        item.i((t7.a) item4);
    }

    public Object invoke(Object object) {
        U3.e item = (U3.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
