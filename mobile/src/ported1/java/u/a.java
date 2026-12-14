package u;

/** CrashReportingManager.kt */
public final class a extends t3.b {
    public static final u.a$b l;
    public final android.content.Context g;
    public final m3.e h;
    public final D1.a i;
    public final x5.c j;
    public p3.a k;

    static {
        u.a$b item = new u.a$b((kotlin.jvm.internal.h) null);
        l = item;
    }

    public a(t3.c storage, t3.e sentryApi, android.content.Context context, m3.e bus, D1.a configurations, x5.c buildAuthenticity, m3.N threading) {
        super(sentryApi, storage, threading);
        kotlin.jvm.internal.p.g((Object) storage, "storage");
        kotlin.jvm.internal.p.g((Object) sentryApi, "sentryApi");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        kotlin.jvm.internal.p.g((Object) buildAuthenticity, "buildAuthenticity");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.g = context;
        this.h = bus;
        this.i = configurations;
        this.j = buildAuthenticity;
        u.a$a item = new u.a$a((Object) this);
        Class type = e4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        bus.b((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item);
    }

    public static final void q(u.a item, L5.c item2) {
        item.t(item2);
    }

    public static final void r(u.a item, e4.b item2) {
        item.u(item2);
    }

    public void a() {
        m3.e item = this.h;
        u.a$c item2 = new u.a$c((Object) this);
        Class type = L5.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        p3.a item3 = item.b((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item2);
        this.k = item3;
    }

    public void b() {
        m3.e item = this.h;
        p3.a item2 = this.k;
        m3.e$a.b(item, item2, false, 2, (Object) null);
        this.k = null;
    }

    public java.util.Map j() {
        java.util.Map map = f7.L.c();
        boolean flag = this.s();
        String text = String.valueOf(flag);
        map.put((Object) "serial_codes.matched", (Object) text);
        D1.a item = this.i;
        String text2 = item.b();
        map.put((Object) "version.app", (Object) text2);
        map.put((Object) "version.dnslibs", (Object) "2.10.2");
        com.adguard.corelibs.CoreLibs.Versions versions = com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        String text3 = versions.core;
        kotlin.jvm.internal.p.f((Object) text3, "core");
        map.put((Object) "version.cl", (Object) text3);
        String text4 = versions.contentScript;
        kotlin.jvm.internal.p.f((Object) text4, "contentScript");
        map.put((Object) "version.cl.contentScript", (Object) text4);
        String text5 = versions.scriptletsLibrary;
        kotlin.jvm.internal.p.f((Object) text5, "scriptletsLibrary");
        map.put((Object) "version.cl.scriptletsLibrary", (Object) text5);
        String text6 = versions.stealthScript;
        kotlin.jvm.internal.p.f((Object) text6, "stealthScript");
        map.put((Object) "version.cl.stealthScript", (Object) text6);
        String text7 = versions.userScriptWrapper;
        kotlin.jvm.internal.p.f((Object) text7, "userScriptWrapper");
        map.put((Object) "version.cl.userScriptWrapper", (Object) text7);
        return f7.L.b(map);
    }

    public java.util.Map m() {
        java.util.Map map = f7.L.c();
        java.util.Map map2 = super.m();
        map.putAll(map2);
        x5.c item = this.j;
        java.util.Map map3 = item.b();
        map.putAll(map3);
        android.content.Context context = this.g;
        String text = x5.a.b(context);
        if (text != null) {
            map.put((Object) "APK size in Mb", (Object) text);
            return f7.L.b(map);
        }
        map.put((Object) "APK size in Mb", (Object) "unknown");
        return f7.L.b(map);
    }

    public boolean p() {
        return this.s();
    }

    public final boolean s() {
        x5.c item = this.j;
        Boolean item2 = item.a();
        Boolean item3 = Boolean.TRUE;
        return kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
    }

    public final void t(L5.c item) {
        t3.e item2 = this.n();
        Throwable throwable = item.a();
        u.g.a(item2, throwable);
    }

    public final void u(e4.b item) {
        e4.c item2 = item.a();
        z1.p item3 = z1.p.AutomaticCrashReporting;
        if (item2 == item3) {
            this.c();
            return;
        }
    }
}
