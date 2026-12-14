package s;

/** CrashReportingManager.kt */
public final class a extends w2.b {
    public static final s.a$b l;
    public final android.content.Context g;
    public final p2.e h;
    public final s1.a i;
    public final t4.c j;
    public s2.a k;

    static {
        s.a$b item = new s.a$b((kotlin.jvm.internal.h) null);
        l = item;
    }

    public a(w2.c storage, w2.e sentryApi, android.content.Context context, p2.e bus, s1.a configurations, t4.c buildAuthenticity, p2.M threading) {
        super(sentryApi, storage, threading);
        kotlin.jvm.internal.p.f((Object) storage, "storage");
        kotlin.jvm.internal.p.f((Object) sentryApi, "sentryApi");
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        kotlin.jvm.internal.p.f((Object) buildAuthenticity, "buildAuthenticity");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.g = context;
        this.h = bus;
        this.i = configurations;
        this.j = buildAuthenticity;
        s.a$a item = new s.a$a((Object) this);
        Class type = h3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        bus.c((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item);
    }

    public static final void q(s.a item, H4.c item2) {
        item.t(item2);
    }

    public static final void r(s.a item, h3.b item2) {
        item.u(item2);
    }

    public void a() {
        p2.e item = this.h;
        s.a$c item2 = new s.a$c((Object) this);
        Class type = H4.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        s2.a item3 = item.c((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item2);
        this.k = item3;
    }

    public void b() {
        p2.e item = this.h;
        s2.a item2 = this.k;
        p2.e$a.a(item, item2, false, 2, (Object) null);
        this.k = null;
    }

    public java.util.Map j() {
        java.util.Map map = n6.L.c();
        boolean flag = this.s();
        String text = String.valueOf(flag);
        map.put((Object) "serial_codes.matched", (Object) text);
        s1.a item = this.i;
        String text2 = item.b();
        map.put((Object) "version.app", (Object) text2);
        map.put((Object) "version.dnslibs", (Object) "2.10.2");
        com.adguard.corelibs.CoreLibs.Versions versions = com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        String text3 = versions.core;
        kotlin.jvm.internal.p.e((Object) text3, "core");
        map.put((Object) "version.cl", (Object) text3);
        String text4 = versions.contentScript;
        kotlin.jvm.internal.p.e((Object) text4, "contentScript");
        map.put((Object) "version.cl.contentScript", (Object) text4);
        String text5 = versions.scriptletsLibrary;
        kotlin.jvm.internal.p.e((Object) text5, "scriptletsLibrary");
        map.put((Object) "version.cl.scriptletsLibrary", (Object) text5);
        String text6 = versions.stealthScript;
        kotlin.jvm.internal.p.e((Object) text6, "stealthScript");
        map.put((Object) "version.cl.stealthScript", (Object) text6);
        String text7 = versions.userScriptWrapper;
        kotlin.jvm.internal.p.e((Object) text7, "userScriptWrapper");
        map.put((Object) "version.cl.userScriptWrapper", (Object) text7);
        return n6.L.b(map);
    }

    public java.util.Map m() {
        java.util.Map map = n6.L.c();
        java.util.Map map2 = super.m();
        map.putAll(map2);
        t4.c item = this.j;
        java.util.Map map3 = item.b();
        map.putAll(map3);
        android.content.Context context = this.g;
        String text = t4.a.b(context);
        if (text != null) {
            map.put((Object) "APK size in Mb", (Object) text);
            return n6.L.b(map);
        }
        map.put((Object) "APK size in Mb", (Object) "unknown");
        return n6.L.b(map);
    }

    public boolean p() {
        return this.s();
    }

    public final boolean s() {
        t4.c item = this.j;
        Boolean item2 = item.a();
        Boolean item3 = Boolean.TRUE;
        return kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
    }

    public final void t(H4.c item) {
        w2.e item2 = this.n();
        Throwable throwable = item.a();
        s.g.a(item2, throwable);
    }

    public final void u(h3.b item) {
        h3.c item2 = item.a();
        o1.p item3 = o1.p.AutomaticCrashReporting;
        if (item2 == item3) {
            this.c();
            return;
        }
    }
}
