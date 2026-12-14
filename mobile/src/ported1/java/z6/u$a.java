package z6;

/** TextForm.kt */
public final class u$a {
    public CharSequence a;
    public float b;
    public int c;
    public boolean d;
    public android.text.method.MovementMethod e;
    public int f;
    public android.graphics.Typeface g;
    public int h;
    public final android.content.Context i;

    public u$a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.i = context;
        this.a = "";
        this.b = 12.0f;
        this.c = -1;
        this.h = 17;
    }

    public final z6.u a() {
        return new z6.u(this);
    }

    public final z6.u$a b(CharSequence value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        this.a = value;
        return this;
    }

    public final z6.u$a c(int value) {
        this.c = value;
        return this;
    }

    public final z6.u$a d(int value) {
        this.h = value;
        return this;
    }

    public final z6.u$a e(boolean flag) {
        this.d = flag;
        return this;
    }

    public final z6.u$a f(float value) {
        this.b = value;
        return this;
    }

    public final z6.u$a g(int value) {
        this.f = value;
        return this;
    }

    public final z6.u$a h(android.graphics.Typeface typeface) {
        this.g = typeface;
        return this;
    }
}
