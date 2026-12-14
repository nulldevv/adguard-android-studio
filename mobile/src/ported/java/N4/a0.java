package N4;

/** SwipeHandlers.kt */
public abstract class a0 {
    public final N4.Z a;
    public final android.content.Context b;
    public kotlin.jvm.functions.Function1 c;
    public kotlin.jvm.functions.Function1 d;
    public kotlin.jvm.functions.Function1 e;
    public i5.d f;
    public int g;

    public a0(N4.Z direction, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) direction, "direction");
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = direction;
        this.b = context;
        i5.d item = new i5.d(context);
        this.f = item;
        int value = i3.h.e;
        this.g = value;
    }

    public final void a(kotlin.jvm.functions.Function1 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.c = lambda;
    }

    public final kotlin.jvm.functions.Function1 b() {
        return this.c;
    }

    public final N4.Z c() {
        return this.a;
    }

    public int d() {
        return this.g;
    }

    public final R4.e e() {
        return null;
    }

    public i5.d f() {
        return this.f;
    }

    public final kotlin.jvm.functions.Function1 g() {
        return this.e;
    }

    public final kotlin.jvm.functions.Function1 h() {
        return this.d;
    }

    public final void i(kotlin.jvm.functions.Function1 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.e = lambda;
    }

    public final void j(kotlin.jvm.functions.Function1 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.d = lambda;
    }
}
