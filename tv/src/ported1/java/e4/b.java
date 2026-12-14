package e4;

/** TextHolder.kt */
public final class b extends y4.b {
    public final android.content.Context i;

    public b(android.content.Context context) {
        super((Object) null, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.i = context;
    }

    public final void f(int value) {
        android.content.Context context = this.i;
        String text = context.getString(value);
        this.e((Object) text);
    }

    public final void g(CharSequence text) {
        kotlin.jvm.internal.p.f((Object) text, "text");
        this.e((Object) text);
    }
}
