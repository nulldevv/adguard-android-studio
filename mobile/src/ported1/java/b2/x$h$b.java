package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final android.view.View i;

    public x$h$b(android.app.Activity activity, android.view.View view) {
        super(1);
        this.e = activity;
        this.i = view;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        android.app.Activity activity = this.e;
        android.view.View view = this.i;
        b2.x$h$b$a item2 = new b2.x$h$b$a(activity, view);
        item.q((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
