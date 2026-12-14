package N4;

/** CustomSettingsHandler.kt */
public final class F$a extends N4.Y {
    public O4.b a;
    public boolean b;
    public boolean c;

    public F$a() {
        super();
        O4.b item = O4.b.GetActual;
        this.a = item;
        this.b = true;
    }

    public O4.b a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }

    public void c(O4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.a = item;
    }

    public void d(boolean flag) {
        this.c = flag;
    }
}
