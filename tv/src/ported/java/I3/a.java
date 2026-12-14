package I3;

/** AbstractDialogViewModel.kt */
public abstract class a extends androidx.lifecycle.ViewModel {
    public boolean a;
    public String b;

    public a() {
        super();
    }

    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public abstract boolean c();

    public abstract z3.c$a d();

    public abstract z3.c$c e();

    public abstract z3.c$d f();

    public abstract z3.c$e g();

    public abstract boolean h();

    public abstract boolean i();

    public final void j(String text) {
        this.b = text;
    }

    public final void k(boolean flag) {
        this.a = flag;
    }
}
