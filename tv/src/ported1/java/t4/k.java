package t4;

/** DexChecksumBuildAuthenticity.kt */
public final class k implements t4.c {
    public final android.content.Context a;
    public final String b;

    public k(android.content.Context context, String assetsName) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) assetsName, "assetsName");
        this.a = context;
        this.b = assetsName;
    }

    public Boolean a() {
        java.util.List list = this.c();
        java.util.List list2 = this.d();
        return t4.d.a((java.util.Collection) list, (java.util.Collection) list2);
    }

    public java.util.Map b() {
        java.util.List list = this.c();
        String text = list.toString();
        m6.n item = m6.t.a((Object) "The current serial codes", (Object) text);
        java.util.List list2 = this.d();
        String text2 = list2.toString();
        m6.n item2 = m6.t.a((Object) "The initial serial codes", (Object) text2);
        m6.n[] array = new m6.n[] {item, item2};
        return n6.L.k(array);
    }

    public final java.util.List c() {
        t4.a item = t4.a.a;
        android.content.Context context = this.a;
        android.content.pm.ApplicationInfo applicationInfo = context.getApplicationInfo();
        kotlin.jvm.internal.p.e((Object) applicationInfo, "getApplicationInfo(...)");
        return item.a(applicationInfo);
    }

    public final java.util.List d() {
        t4.b item = t4.b.a;
        String text = this.b;
        java.util.List list = t4.b.f(item, text, false, 2, (Object) null);
        if (list != null) {
            return list;
        }
        return n6.q.m();
    }
}
