package S2;

/** HttpsFilteredAppsViewModel.kt */
public final class b$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public b$j$a(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        Boolean item = this.a(list);
        return item;
    }
}
