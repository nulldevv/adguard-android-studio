package i5;

/** TextLambdaHolder.kt */
public final class d extends C5.b {
    public final android.content.Context i;

    public d(android.content.Context context) {
        super((Object) null, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.i = context;
    }

    public static final android.content.Context g(i5.d item) {
        return item.i;
    }

    public final void h(int value) {
        i5.d$a item = new i5.d$a(this, value);
        this.f((Object) item);
    }

    public final void i(CharSequence text) {
        kotlin.jvm.internal.p.g((Object) text, "text");
        i5.d$b item = new i5.d$b(text);
        this.f((Object) item);
    }

    public final void j(kotlin.jvm.functions.Function1 textProvider) {
        kotlin.jvm.internal.p.g((Object) textProvider, "textProvider");
        this.f((Object) textProvider);
    }

    public final CharSequence k() {
        Object object = this.b();
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        if (function1 == null) {
            return null;
        }
        android.content.Context context = this.i;
        android.content.Context context2 = context.getApplicationContext();
        kotlin.jvm.internal.p.f((Object) context2, "getApplicationContext(...)");
        Object object2 = function1.invoke((Object) context2);
        CharSequence charSequence = (CharSequence) object2;
        return charSequence;
    }
}
