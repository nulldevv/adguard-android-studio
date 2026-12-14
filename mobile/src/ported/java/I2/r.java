package I2;

/** DefaultSearchEngineViewModel.kt */
public final class r extends androidx.lifecycle.ViewModel {
    public final O0.a a;
    public final g5.l b;
    public final m3.L c;
    public final C5.b d;
    public final m7.a e;

    public r(O0.a privateBrowserManager, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) privateBrowserManager, "privateBrowserManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = privateBrowserManager;
        g5.l item = new g5.l();
        this.b = item;
        m3.L item2 = threading.b("default-search-engine-view-model");
        this.c = item2;
        C5.b item3 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.d = item3;
        m7.a item4 = com.adguard.android.model.private_browser.SearchEngine.getEntries();
        this.e = item4;
    }

    public static final O0.a a(I2.r item) {
        return item.a;
    }

    public static final void b(I2.r item) {
        item.e();
    }

    public final g5.l c() {
        return this.b;
    }

    public final void d() {
        m3.L item = this.c;
        I2.r$b item2 = new I2.r$b(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void e() {
        m7.a item = this.e;
        C5.b item2 = this.d;
        O0.a item3 = this.a;
        com.adguard.android.model.private_browser.SearchEngine searchEngine = item3.x1();
        I2.r$a item4 = new I2.r$a((java.util.List) item, searchEngine);
        item2.e((Object) item4);
        g5.l item5 = this.b;
        C5.b item6 = this.d;
        ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item6);
    }

    public final void f(com.adguard.android.model.private_browser.SearchEngine searchEngine) {
        kotlin.jvm.internal.p.g((Object) searchEngine, "searchEngine");
        m3.L item = this.c;
        I2.r$c item2 = new I2.r$c(this, searchEngine);
        ((m3.P) item).d((t7.a) item2);
    }
}
