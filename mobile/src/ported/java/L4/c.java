package L4;

/** PopupItem.kt */
public final class c {
    public final int a;
    public Integer b;
    public CharSequence c;
    public android.graphics.drawable.Drawable d;
    public boolean e;
    public t7.a f;

    public c(int value) {
        this.a = value;
        this.e = true;
    }

    public final Integer a() {
        return this.b;
    }

    public final android.graphics.drawable.Drawable b() {
        return this.d;
    }

    public final t7.a c() {
        return this.f;
    }

    public final boolean d() {
        return this.e;
    }

    public final CharSequence e() {
        return this.c;
    }

    public final void f(t7.a block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        this.f = block;
    }

    public final void g(Integer integer) {
        this.b = integer;
    }

    public final void h(boolean flag) {
        this.e = flag;
    }
}
