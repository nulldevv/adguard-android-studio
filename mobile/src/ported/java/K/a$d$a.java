package K;

/** IconsProvider.kt */
public final class a$d$a extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final android.graphics.drawable.Drawable i;

    public a$d$a(kotlin.jvm.functions.Function1 function1, android.graphics.drawable.Drawable drawable) {
        super(0);
        this.e = function1;
        this.i = drawable;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.graphics.drawable.Drawable drawable = this.i;
        function1.invoke((Object) drawable);
    }
}
