package D4;

/** ViewConfiguration.kt */
public final class s {
    public final int a;
    public D4.i b;
    public boolean c;

    public s(int value) {
        this.a = value;
    }

    public final void a(D4.i listener) {
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        this.b = listener;
    }

    public final D4.r b() {
        int value = this.a;
        D4.i item = this.b;
        boolean flag = this.c;
        return new D4.r(value, item, flag);
    }

    public final void c(boolean flag) {
        this.c = flag;
    }
}
