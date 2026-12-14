package s;

/** CrashReportingManagerStorageImpl.kt */
public final class b implements w2.c {
    public final t1.e a;
    public final U0.a b;
    public final s1.a c;
    public final s3.a d;

    public b(t1.e devSettingsStorage, U0.a settingsManager, s1.a configurations, s3.a loggerConfiguratorStorage) {
        kotlin.jvm.internal.p.f((Object) devSettingsStorage, "devSettingsStorage");
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        kotlin.jvm.internal.p.f((Object) loggerConfiguratorStorage, "loggerConfiguratorStorage");
        this.a = devSettingsStorage;
        this.b = settingsManager;
        this.c = configurations;
        this.d = loggerConfiguratorStorage;
    }

    public String a() {
        t1.e item = this.a;
        return item.a();
    }

    public String b() {
        s3.a item = this.d;
        return item.b();
    }

    public String c() {
        s1.a item = this.c;
        return item.c();
    }

    public String d() {
        return "https://4ad379578f284b35843cc02b06e369b0:5a1199281ca343cbb08b41fce8ee6120@s10.adtidy.net/40";
    }

    public String e() {
        s1.a item = this.c;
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
        s1.a item = this.c;
        return item.o();
    }

    public boolean i() {
        U0.a item = this.b;
        return item.f();
    }
}
