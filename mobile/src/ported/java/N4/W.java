package N4;

/** Shadows.kt */
public final class W {
    public boolean a;
    public boolean b;

    public W() {
        this.a = true;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final void c(boolean flag) {
        this.b = flag;
    }

    public final void d(boolean flag) {
        this.a = flag;
    }
}
