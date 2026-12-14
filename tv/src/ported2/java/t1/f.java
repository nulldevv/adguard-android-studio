package t1;

/** DevSettingsStorageImpl.kt */
public final class f implements t1.e {
    public final r3.b a;
    public String b;
    public Boolean c;
    public String d;
    public Long e;

    public f(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public String a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DeveloperName;
        String text = this.b;
        return item.c((h3.c) item2, text);
    }

    public void b(Long item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.CRLiteRecommendedUpdateTime;
        item2.g((h3.c) item3, item);
    }

    public String c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CustomTelemetryUrl;
        String text = this.d;
        return item.c((h3.c) item2, text);
    }

    public Long d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CRLiteRecommendedUpdateTime;
        Long item3 = this.e;
        return item.e((h3.c) item2, item3);
    }

    public Boolean e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ShowToastAfterProtectionRestart;
        Boolean item3 = this.c;
        return item.a((h3.c) item2, item3);
    }

    public void f(String text) {
        r3.b item = this.a;
        o1.p item2 = o1.p.DeveloperName;
        item.r((h3.c) item2, text);
    }

    public void g(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.ShowToastAfterProtectionRestart;
        item2.q((h3.c) item3, item);
    }

    public void h(String text) {
        r3.b item = this.a;
        o1.p item2 = o1.p.CustomTelemetryUrl;
        item.r((h3.c) item2, text);
    }
}
