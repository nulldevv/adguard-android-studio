package g;

/** ExportShareExtensions.kt */
public final class h$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public h$c(Object object) {
        super(1, object, android.app.Activity.class, "startActivity", "startActivity(Landroid/content/Intent;)V", 0);
    }

    public final void b(android.content.Intent intent) {
        Object object = this.receiver;
        android.app.Activity activity = (android.app.Activity) object;
        activity.startActivity(intent);
    }

    public Object invoke(Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        this.b(intent);
        e7.E item = e7.E.a;
        return item;
    }
}
