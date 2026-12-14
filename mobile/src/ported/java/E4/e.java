package E4;

/** ActViewConfiguration.kt */
public final class e {
    public final int a;
    public E4.f b;
    public boolean c;

    public e(int value) {
        this.a = value;
    }

    public final void a(E4.f listener) {
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        this.b = listener;
    }

    public final E4.d b() {
        int value = this.a;
        E4.f item = this.b;
        boolean flag = this.c;
        return new E4.d(value, item, flag);
    }

    public final void c(boolean flag) {
        this.c = flag;
    }
}
