package I4;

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

    public abstract y4.d$a d();

    public abstract y4.d$d e();

    public abstract y4.d$e f();

    public abstract y4.d$f g();

    public abstract boolean h();

    public abstract boolean i();

    public final void j(String text) {
        this.b = text;
    }

    public final void k(boolean flag) {
        this.a = flag;
    }
}
