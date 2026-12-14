package t1;

/** ConflictCaseSettingsStorageImpl.kt */
public final class d implements t1.c {
    public final r3.b a;
    public java.util.Set b;

    public d(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public java.util.Set a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ShownAppConflictNotifications;
        java.util.Set set = this.b;
        return item.d((h3.c) item2, set);
    }

    public void b(java.util.Set set) {
        r3.b item = this.a;
        o1.p item2 = o1.p.ShownAppConflictNotifications;
        item.f((h3.c) item2, set);
    }
}
