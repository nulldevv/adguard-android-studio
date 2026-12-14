package r0;

/** MigrationOutcomeKeeperImpl.kt */
public final class j implements r0.i {
    public final o4.b a;

    public j(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.MigrationOutcomeSucceeded;
        return item.s((e4.c) item2, (Boolean) null);
    }

    public void b() {
        o4.b item = this.a;
        z1.p item2 = z1.p.MigrationOutcomeSucceeded;
        item.m((e4.c) item2, (Boolean) null);
    }

    public void c(boolean flag) {
        o4.b item = this.a;
        z1.p item2 = z1.p.MigrationOutcomeSucceeded;
        Boolean item3 = Boolean.valueOf(flag);
        item.m((e4.c) item2, item3);
    }
}
