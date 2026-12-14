package E1;

/** DevSettingsStorageImpl.kt */
public final class f implements E1.e {
    public final o4.b a;
    public String b;
    public Boolean c;
    public String d;
    public Long e;

    public f(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public String a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DeveloperName;
        String text = this.b;
        return item.n((e4.c) item2, text);
    }

    public void b(Long item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.CRLiteRecommendedUpdateTime;
        item2.b((e4.c) item3, item);
    }

    public String c() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomTelemetryUrl;
        String text = this.d;
        return item.n((e4.c) item2, text);
    }

    public Long d() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CRLiteRecommendedUpdateTime;
        Long item3 = this.e;
        return item.g((e4.c) item2, item3);
    }

    public Boolean e() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ShowToastAfterProtectionRestart;
        Boolean item3 = this.c;
        return item.s((e4.c) item2, item3);
    }

    public void f(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DeveloperName;
        item.j((e4.c) item2, text);
    }

    public void g(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ShowToastAfterProtectionRestart;
        item2.m((e4.c) item3, item);
    }

    public void h(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomTelemetryUrl;
        item.j((e4.c) item2, text);
    }
}
