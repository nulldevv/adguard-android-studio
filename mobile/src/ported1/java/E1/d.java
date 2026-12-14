package E1;

/** ConflictCaseSettingsStorageImpl.kt */
public final class d implements E1.c {
    public final o4.b a;
    public java.util.Set b;

    public d(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public java.util.Set a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ShownAppConflictNotifications;
        java.util.Set set = this.b;
        return item.a((e4.c) item2, set);
    }

    public void b(java.util.Set set) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ShownAppConflictNotifications;
        item.o((e4.c) item2, set);
    }
}
