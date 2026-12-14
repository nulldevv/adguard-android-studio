package m0;

/** MigrationOutcomeKeeperImpl.kt */
public final class j implements m0.i {
    public final r3.b a;

    public j(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.MigrationOutcomeSucceeded;
        return item.a((h3.c) item2, (Boolean) null);
    }

    public void b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.MigrationOutcomeSucceeded;
        item.q((h3.c) item2, (Boolean) null);
    }

    public void c(boolean flag) {
        r3.b item = this.a;
        o1.p item2 = o1.p.MigrationOutcomeSucceeded;
        Boolean item3 = Boolean.valueOf(flag);
        item.q((h3.c) item2, item3);
    }
}
