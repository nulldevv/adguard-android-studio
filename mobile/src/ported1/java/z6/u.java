package z6;

/** TextForm.kt */
public final class u {
    public final CharSequence a;
    public final float b;
    public final int c;
    public final boolean d;
    public final android.text.method.MovementMethod e;
    public final int f;
    public final android.graphics.Typeface g;
    public final int h;

    public u(z6.u$a builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        CharSequence charSequence = builder.a;
        this.a = charSequence;
        float value = builder.b;
        this.b = value;
        int value2 = builder.c;
        this.c = value2;
        boolean flag = builder.d;
        this.d = flag;
        android.text.method.MovementMethod movementMethod = builder.e;
        this.e = movementMethod;
        int value3 = builder.f;
        this.f = value3;
        android.graphics.Typeface typeface = builder.g;
        this.g = typeface;
        int value4 = builder.h;
        this.h = value4;
    }

    public final android.text.method.MovementMethod a() {
        return this.e;
    }

    public final CharSequence b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.h;
    }

    public final boolean e() {
        return this.d;
    }

    public final float f() {
        return this.b;
    }

    public final int g() {
        return this.f;
    }

    public final android.graphics.Typeface h() {
        return this.g;
    }
}
