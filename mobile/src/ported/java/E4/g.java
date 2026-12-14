package E4;

/** ActButtons.kt */
public final class g {
    public final i5.d a;
    public final i5.d b;
    public final y4.d$b c;
    public final int d;
    public final int e;
    public final D4.o f;
    public final int g;
    public final D4.n h;

    public g(i5.d text, i5.d progressText, y4.d$b onClickListener, int value, int value2, D4.o progressBarSide, int value3, D4.n disableStrategy) {
        kotlin.jvm.internal.p.g((Object) text, "text");
        kotlin.jvm.internal.p.g((Object) progressText, "progressText");
        kotlin.jvm.internal.p.g((Object) onClickListener, "onClickListener");
        kotlin.jvm.internal.p.g((Object) progressBarSide, "progressBarSide");
        kotlin.jvm.internal.p.g((Object) disableStrategy, "disableStrategy");
        this.a = text;
        this.b = progressText;
        this.c = onClickListener;
        this.d = value;
        this.e = value2;
        this.f = progressBarSide;
        this.g = value3;
        this.h = disableStrategy;
    }

    public final D4.n a() {
        return this.h;
    }

    public final y4.d$b b() {
        return this.c;
    }

    public final int c() {
        return this.g;
    }

    public final D4.o d() {
        return this.f;
    }

    public final int e() {
        return this.e;
    }

    public final i5.d f() {
        return this.b;
    }

    public final int g() {
        return this.d;
    }

    public final i5.d h() {
        return this.a;
    }
}
