package N4;

/** CustomSettingsHandler.kt */
public class F extends N4.Y {
    public final N4.F$a a;
    public O4.b b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    public F() {
        super();
        N4.F$a item = new N4.F$a();
        this.a = item;
        O4.b item2 = O4.b.GetActual;
        this.b = item2;
        this.c = true;
        this.e = true;
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return this.f;
    }

    public O4.b c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    public final N4.F$a e() {
        return this.a;
    }

    public boolean f() {
        return this.c;
    }

    public final void g(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        N4.F$a item = this.a;
        block.invoke((Object) item);
    }

    public final void h(boolean flag) {
        this.e = flag;
    }

    public void i(O4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.b = item;
    }

    public void j(boolean flag) {
        this.d = flag;
    }
}
