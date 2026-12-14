package E1;

/** DistributionSettingsStorageImpl.kt */
public final class h implements E1.g {
    public final o4.b a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public Boolean f;

    public h(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisableSecurityRelatedFeatures;
        Boolean item3 = this.d;
        return item.s((e4.c) item2, item3);
    }

    public Boolean b() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SimplifiedUiMode;
        Boolean item3 = this.f;
        return item.s((e4.c) item2, item3);
    }

    public Boolean c() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisableIntegration;
        Boolean item3 = this.c;
        return item.s((e4.c) item2, item3);
    }

    public Boolean d() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisablePauseProtection;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public Boolean e() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisableYoutubePlayer;
        Boolean item3 = this.b;
        return item.s((e4.c) item2, item3);
    }

    public void f(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.DisableYoutubePlayer;
        item2.m((e4.c) item3, item);
    }

    public void g(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.DisablePauseProtection;
        item2.m((e4.c) item3, item);
    }

    public void h(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.SimplifiedUiMode;
        item2.m((e4.c) item3, item);
    }

    public void i(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.DisableIntegration;
        item2.m((e4.c) item3, item);
    }

    public void j(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.DisableSecurityRelatedFeatures;
        item2.m((e4.c) item3, item);
    }
}
