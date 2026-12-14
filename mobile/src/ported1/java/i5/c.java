package i5;

/** TextHolder.kt */
public final class c extends C5.b {
    public final android.content.Context i;

    public c(android.content.Context context) {
        super((Object) null, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.i = context;
    }

    public final void g(int value) {
        android.content.Context context = this.i;
        String text = context.getString(value);
        this.f((Object) text);
    }

    public final void h(CharSequence text) {
        kotlin.jvm.internal.p.g((Object) text, "text");
        this.f((Object) text);
    }
}
