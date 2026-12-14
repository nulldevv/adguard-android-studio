package u;

/** CrashReportingManagerStorageImpl.kt */
public final class b implements t3.c {
    public final E1.e a;
    public final a1.a b;
    public final D1.a c;
    public final p4.a d;

    public b(E1.e devSettingsStorage, a1.a settingsManager, D1.a configurations, p4.a loggerConfiguratorStorage) {
        kotlin.jvm.internal.p.g((Object) devSettingsStorage, "devSettingsStorage");
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        kotlin.jvm.internal.p.g((Object) loggerConfiguratorStorage, "loggerConfiguratorStorage");
        this.a = devSettingsStorage;
        this.b = settingsManager;
        this.c = configurations;
        this.d = loggerConfiguratorStorage;
    }

    public String a() {
        E1.e item = this.a;
        return item.a();
    }

    public String b() {
        p4.a item = this.d;
        return item.b();
    }

    public String c() {
        D1.a item = this.c;
        return item.c();
    }

    public String d() {
        return "https://4ad379578f284b35843cc02b06e369b0:5a1199281ca343cbb08b41fce8ee6120@s10.adtidy.net/40";
    }

    public String e() {
        D1.a item = this.c;
        int value = item.e();
        return String.valueOf(value);
    }

    public String f() {
        return "production";
    }

    public String g() {
        return "4.0.24";
    }

    public String h() {
        D1.a item = this.c;
        return item.t();
    }

    public boolean i() {
        a1.a item = this.b;
        return item.f();
    }
}
