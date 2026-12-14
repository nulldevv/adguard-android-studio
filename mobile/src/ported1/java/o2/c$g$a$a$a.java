package o2;

/** AdvancedSettingsCatalog.kt */
public final class c$g$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z0 e;
    public final o2.c i;

    public c$g$a$a$a(o2.z0 item, o2.c item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(com.adguard.android.storage.LogLevel logLevel) {
        kotlin.jvm.internal.p.g((Object) logLevel, "logLevel");
        o2.c item = this.i;
        o2.c$g$a$a$a$a item2 = new o2.c$g$a$a$a$a(item, logLevel);
        o2.N0 item3 = o2.c0.d((t7.a) item2);
        o2.K0 item4 = o2.K0.AdvancedLoggingLevel;
        o2.A0$d item5 = new o2.A0$d(item4);
        o2.z0 item6 = this.e;
        o2.c0.a(item3, (o2.A0) item5, item6);
    }

    public Object invoke(Object object) {
        com.adguard.android.storage.LogLevel logLevel = (com.adguard.android.storage.LogLevel) object;
        this.a(logLevel);
        e7.E item = e7.E.a;
        return item;
    }
}
