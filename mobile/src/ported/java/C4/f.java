package C4;

/** MessageViewPackager.kt */
public final class f extends C5.b {
    public final android.content.Context i;

    public f(android.content.Context context) {
        super((Object) null, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.i = context;
    }

    public final void g(int value) {
        android.content.Context context = this.i;
        C4.e item = new C4.e(context);
        i5.d item2 = item.d();
        item2.h(value);
        this.f((Object) item);
    }

    public final void h(CharSequence textValue) {
        kotlin.jvm.internal.p.g((Object) textValue, "textValue");
        android.content.Context context = this.i;
        C4.e item = new C4.e(context);
        i5.d item2 = item.d();
        item2.i(textValue);
        this.f((Object) item);
    }

    public final void i(kotlin.jvm.functions.Function1 textProvider) {
        kotlin.jvm.internal.p.g((Object) textProvider, "textProvider");
        android.content.Context context = this.i;
        C4.e item = new C4.e(context);
        i5.d item2 = item.d();
        item2.j(textProvider);
        this.f((Object) item);
    }

    public final void j(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        android.content.Context context = this.i;
        C4.e item = new C4.e(context);
        block.invoke((Object) item);
        this.f((Object) item);
    }
}
