package x4;

/** TextHandler.kt */
public class g {
    public final android.content.Context a;
    public i5.b b;
    public i5.b c;
    public android.graphics.Typeface d;
    public Integer e;
    public kotlin.jvm.functions.Function1 f;

    public g(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = context;
        i5.b item = new i5.b(context);
        this.b = item;
        i5.b item2 = new i5.b(context);
        this.c = item2;
    }

    public final Integer a() {
        return this.e;
    }

    public final android.content.Context b() {
        return this.a;
    }

    public final i5.b c() {
        return this.c;
    }

    public final i5.b d() {
        return this.b;
    }

    public final kotlin.jvm.functions.Function1 e() {
        return this.f;
    }

    public final android.graphics.Typeface f() {
        return this.d;
    }

    public final void g(kotlin.jvm.functions.Function1 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.f = lambda;
    }
}
