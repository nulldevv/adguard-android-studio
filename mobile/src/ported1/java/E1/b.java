package E1;

/** AutomationSettingsStorageImpl.kt */
public final class b implements E1.a {
    public final o4.b a;
    public Boolean b;
    public String c;

    public b(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public String J() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AutomationPinCode;
        String text = this.c;
        return item.n((e4.c) item2, text);
    }

    public Boolean N2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AutomationEnabled;
        Boolean item3 = this.b;
        return item.s((e4.c) item2, item3);
    }

    public void O2(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.AutomationEnabled;
        item2.m((e4.c) item3, item);
    }

    public void w(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.AutomationPinCode;
        item.j((e4.c) item2, text);
    }
}
