package J;

/** ImpExMigrationStorageImpl.kt */
public final class l implements J.i {
    public final o3.a a;
    public final p2.M b;
    public final o3.c c;
    public final h3.f d;
    public final java.util.HashMap e;

    public l(o3.a fsAdapter, p2.M threading) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = fsAdapter;
        this.b = threading;
        o3.c item = fsAdapter.q();
        long value = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("impex_space_");
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        o3.c item2 = item.b(text);
        this.c = item2;
        h3.f item3 = new h3.f();
        this.d = item3;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.e = hashMap;
    }
}
