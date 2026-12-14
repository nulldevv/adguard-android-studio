package t1;

/** IntegrationSettingsStorageImpl.kt */
public final class E implements t1.D {
    public final r3.b a;
    public Boolean b;
    public Long c;

    public E(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public void a(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.IntegrationEnabled;
        item2.q((h3.c) item3, item);
    }

    public Boolean b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.IntegrationEnabled;
        Boolean item3 = this.b;
        return item.a((h3.c) item2, item3);
    }

    public Long c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SynchronizationLastTime;
        Long item3 = this.c;
        return item.e((h3.c) item2, item3);
    }

    public void d(Long item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.SynchronizationLastTime;
        item2.g((h3.c) item3, item);
    }
}
