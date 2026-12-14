package g;

/** ExportShareExtensions.kt */
public final class h$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public h$a(Object object) {
        super(1, object, androidx.fragment.app.Fragment.class, "startActivity", "startActivity(Landroid/content/Intent;)V", 0);
    }

    public final void b(android.content.Intent p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        androidx.fragment.app.Fragment fragment = (androidx.fragment.app.Fragment) object;
        fragment.startActivity(p0);
    }

    public Object invoke(Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        this.b(intent);
        e7.E item = e7.E.a;
        return item;
    }
}
