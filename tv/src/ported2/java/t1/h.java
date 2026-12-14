package t1;

/** DistributionSettingsStorageImpl.kt */
public final class h implements t1.g {
    public final r3.b a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public Boolean f;

    public h(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SimplifiedUiMode;
        Boolean item3 = this.f;
        return item.a((h3.c) item2, item3);
    }

    public Boolean b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisablePauseProtection;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public Boolean c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisableSecurityRelatedFeatures;
        Boolean item3 = this.d;
        return item.a((h3.c) item2, item3);
    }

    public Boolean d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisableIntegration;
        Boolean item3 = this.c;
        return item.a((h3.c) item2, item3);
    }

    public Boolean e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisableYoutubePlayer;
        Boolean item3 = this.b;
        return item.a((h3.c) item2, item3);
    }
}
