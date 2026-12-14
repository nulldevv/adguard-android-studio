package t1;

/** AutomationSettingsStorageImpl.kt */
public final class b implements t1.a {
    public final r3.b a;
    public Boolean b;
    public String c;

    public b(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public void a(String text) {
        r3.b item = this.a;
        o1.p item2 = o1.p.AutomationPinCode;
        item.r((h3.c) item2, text);
    }

    public String b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AutomationPinCode;
        String text = this.c;
        return item.c((h3.c) item2, text);
    }

    public Boolean c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AutomationEnabled;
        Boolean item3 = this.b;
        return item.a((h3.c) item2, item3);
    }
}
