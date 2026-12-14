package I2;

/** LicenseOrTrialExpiredViewModel.kt */
public final class M extends M5.a {
    public final D1.h b;
    public final c1.n c;
    public final j1.c d;
    public final K0.a e;
    public final a1.a f;
    public final R0.c g;
    public final m3.N h;
    public final g5.l i;
    public final g5.l j;
    public final m3.L k;
    public boolean l;
    public final C5.b m;

    public M(D1.h links, c1.n statisticsManager, j1.c uiSettingsManager, K0.a plusManager, a1.a settingsManager, R0.c promotionManager, J3.t eventsManager, m3.N threading) {
        super(eventsManager);
        kotlin.jvm.internal.p.g((Object) links, "links");
        kotlin.jvm.internal.p.g((Object) statisticsManager, "statisticsManager");
        kotlin.jvm.internal.p.g((Object) uiSettingsManager, "uiSettingsManager");
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) promotionManager, "promotionManager");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.b = links;
        this.c = statisticsManager;
        this.d = uiSettingsManager;
        this.e = plusManager;
        this.f = settingsManager;
        this.g = promotionManager;
        this.h = threading;
        g5.l item = new g5.l();
        this.i = item;
        g5.l item2 = new g5.l();
        this.j = item2;
        m3.L item3 = threading.b("license_or_trial_expired-view-model");
        this.k = item3;
        C5.b item4 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.m = item4;
    }

    public static final D1.h c(I2.M item) {
        return item.b;
    }

    public static final K0.a d(I2.M item) {
        return item.e;
    }

    public static final C5.b e(I2.M item) {
        return item.m;
    }

    public static final R0.c f(I2.M item) {
        return item.g;
    }

    public static final a1.a g(I2.M item) {
        return item.f;
    }

    public static final m3.L h(I2.M item) {
        return item.k;
    }

    public static final c1.n i(I2.M item) {
        return item.c;
    }

    public static final void j(I2.M item) {
        item.q();
    }

    public final N0.f k(String key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        m3.L item = this.k;
        I2.M$c item2 = new I2.M$c(this, key);
        Object object = item.b((t7.a) item2);
        return (N0.f) object;
    }

    public final N0.c l(w2.b strategy) {
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        m3.L item = this.k;
        I2.M$d item2 = new I2.M$d(this, strategy);
        Object object = item.b((t7.a) item2);
        return (N0.c) object;
    }

    public final void m() {
        m3.L item = this.k;
        I2.M$e item2 = new I2.M$e(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final g5.l n() {
        return this.i;
    }

    public final g5.l o() {
        return this.j;
    }

    public final void p() {
        j1.c item = this.d;
        item.I9(true);
    }

    public final void q() {
        g5.l item = this.j;
        C5.b item2 = this.m;
        ((androidx.lifecycle.MutableLiveData) item).postValue((Object) item2);
    }

    public final void r() {
        boolean flag = this.l;
        if (!flag) {
            m3.L item = this.k;
            I2.M$f item2 = new I2.M$f(this);
            ((m3.P) item).d((t7.a) item2);
            return;
        }
        this.l = false;
        g5.l item3 = this.i;
        I2.M$a$b item4 = I2.M$a$b.a;
        ((androidx.lifecycle.MutableLiveData) item3).setValue((Object) item4);
    }

    public final void s() {
        m3.N item = this.h;
        m3.P item2 = item.getBackground();
        I2.M$g item3 = new I2.M$g(this);
        item2.d((t7.a) item3);
    }

    public final void t() {
        this.l = true;
    }
}
