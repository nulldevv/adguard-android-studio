package C4;

/** MessageViewPackager.kt */
public final class e {
    public D4.i a;
    public final i5.d b;
    public boolean c;
    public boolean d;
    public int e;

    public e(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        i5.d item = new i5.d(context);
        this.b = item;
        this.c = true;
        this.e = 4;
    }

    public final int a() {
        return this.e;
    }

    public final D4.i b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final i5.d d() {
        return this.b;
    }

    public final boolean e() {
        return this.d;
    }

    public final void f(D4.i listener) {
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        this.a = listener;
    }

    public final void g(int value) {
        this.e = value;
    }

    public final void h(boolean flag) {
        this.c = flag;
    }

    public final void i(boolean flag) {
        this.d = flag;
    }
}
