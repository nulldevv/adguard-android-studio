package D5;

/** HprofDumpDirectoryPathProviderImpl.kt */
public final class b implements D5.a {
    public static final D5.b$a b;
    public final p4.d a;

    static {
        D5.b$a item = new D5.b$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public b(p4.d fsAdapter) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        this.a = fsAdapter;
    }

    public l4.e a() {
        p4.d item = this.a;
        l4.e item2 = ((l4.c) item).d();
        if (item2 != null) {
            l4.e item3 = item2.b("dump");
            p4.d item4 = this.a;
            boolean flag = ((l4.c) item4).o(item3);
            if (flag) {
                return item3;
            }
            p4.d item5 = this.a;
            ((l4.c) item5).f(item3);
            return item3;
        }
        return null;
    }
}
