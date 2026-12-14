package I2;

/** PrivateBrowserSettingsViewModel.kt */
public final class S extends M5.a {
    public final O0.a b;
    public final g5.l c;
    public final m3.L d;

    public S(O0.a privateBrowserManager, J3.t eventsManager, m3.N threading) {
        super(eventsManager);
        kotlin.jvm.internal.p.g((Object) privateBrowserManager, "privateBrowserManager");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.b = privateBrowserManager;
        g5.l item = new g5.l();
        this.c = item;
        m3.L item2 = threading.b("private-browser-settings-view-model");
        this.d = item2;
    }

    public static final O0.a c(I2.S item) {
        return item.b;
    }

    public static final void d(I2.S item) {
        item.g();
    }

    private final void g() {
        g5.l item = this.c;
        O0.a item2 = this.b;
        boolean flag = item2.f3();
        O0.a item3 = this.b;
        com.adguard.android.model.private_browser.SearchEngine searchEngine = item3.x1();
        I2.S$a item4 = new I2.S$a(flag, searchEngine);
        ((androidx.lifecycle.MutableLiveData) item).postValue((Object) item4);
    }

    public final g5.l e() {
        return this.c;
    }

    public final void f() {
        m3.L item = this.d;
        I2.S$b item2 = new I2.S$b(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void h(boolean flag) {
        m3.L item = this.d;
        I2.S$c item2 = new I2.S$c(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }
}
