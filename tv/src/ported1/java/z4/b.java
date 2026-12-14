package z4;

/** HprofDumpDirectoryPathProviderImpl.kt */
public final class b implements z4.a {
    public static final z4.b$a b;
    public final s3.d a;

    static {
        z4.b$a item = new z4.b$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public b(s3.d fsAdapter) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        this.a = fsAdapter;
    }

    public o3.c a() {
        s3.d item = this.a;
        o3.c item2 = ((o3.a) item).e();
        if (item2 != null) {
            o3.c item3 = item2.b("dump");
            s3.d item4 = this.a;
            boolean flag = ((o3.a) item4).r(item3);
            if (flag) {
                return item3;
            }
            s3.d item5 = this.a;
            ((o3.a) item5).n(item3);
            return item3;
        }
        return null;
    }
}
