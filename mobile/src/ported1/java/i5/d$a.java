package i5;

/** TextLambdaHolder.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i5.d e;
    public final int i;

    public d$a(i5.d item, int value) {
        super(1);
        this.e = item;
        this.i = value;
    }

    public final String a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        i5.d item = this.e;
        android.content.Context context2 = i5.d.g(item);
        android.content.Context context3 = context2.getApplicationContext();
        int value = this.i;
        String text = context3.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        String text = this.a(context);
        return text;
    }
}
