package x5;

/** DexChecksumBuildAuthenticity.kt */
public final class k implements x5.c {
    public final android.content.Context a;
    public final String b;

    public k(android.content.Context context, String assetsName) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) assetsName, "assetsName");
        this.a = context;
        this.b = assetsName;
    }

    public Boolean a() {
        java.util.List list = this.c();
        java.util.List list2 = this.d();
        return x5.d.a((java.util.Collection) list, (java.util.Collection) list2);
    }

    public java.util.Map b() {
        java.util.List list = this.c();
        String text = list.toString();
        e7.n item = e7.t.a((Object) "The current serial codes", (Object) text);
        java.util.List list2 = this.d();
        String text2 = list2.toString();
        e7.n item2 = e7.t.a((Object) "The initial serial codes", (Object) text2);
        e7.n[] array = new e7.n[] {item, item2};
        return f7.L.k(array);
    }

    public final java.util.List c() {
        x5.a item = x5.a.a;
        android.content.Context context = this.a;
        android.content.pm.ApplicationInfo applicationInfo = context.getApplicationInfo();
        kotlin.jvm.internal.p.f((Object) applicationInfo, "getApplicationInfo(...)");
        return item.a(applicationInfo);
    }

    public final java.util.List d() {
        x5.b item = x5.b.a;
        String text = this.b;
        java.util.List list = x5.b.f(item, text, false, 2, (Object) null);
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }
}
