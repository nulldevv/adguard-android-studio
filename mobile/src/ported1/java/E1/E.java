package E1;

/** IntegrationSettingsStorageImpl.kt */
public final class E implements E1.D {
    public final o4.b a;
    public Boolean b;
    public Long c;

    public E(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public void a(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.IntegrationEnabled;
        item2.m((e4.c) item3, item);
    }

    public Boolean b() {
        o4.b item = this.a;
        z1.p item2 = z1.p.IntegrationEnabled;
        Boolean item3 = this.b;
        return item.s((e4.c) item2, item3);
    }

    public Long c() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SynchronizationLastTime;
        Long item3 = this.c;
        return item.g((e4.c) item2, item3);
    }

    public void d(Long item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.SynchronizationLastTime;
        item2.b((e4.c) item3, item);
    }
}
