package L3;

/** Shadows.kt */
public final class s {
    public boolean a;
    public boolean b;

    public s() {
        this.a = true;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final void c(boolean flag) {
        this.a = flag;
    }
}
