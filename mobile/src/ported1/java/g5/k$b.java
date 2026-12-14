package g5;

/** Navigation.kt */
public final class k$b extends kotlin.jvm.internal.r implements t7.a {
    public final android.app.Activity e;
    public final android.content.Intent i;

    public k$b(android.app.Activity activity, android.content.Intent intent) {
        super(0);
        this.e = activity;
        this.i = intent;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.app.Activity activity = this.e;
        android.content.Intent intent = this.i;
        activity.startActivity(intent);
    }
}
