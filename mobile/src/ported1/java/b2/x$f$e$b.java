package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$e$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.activity.ComponentActivity e;
    public final String i;
    public final android.net.Uri j;

    public x$f$e$b(androidx.activity.ComponentActivity componentActivity, String text, android.net.Uri uri) {
        super(1);
        this.e = componentActivity;
        this.i = text;
        this.j = uri;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        androidx.activity.ComponentActivity componentActivity = this.e;
        String text = this.i;
        android.net.Uri uri = this.j;
        b2.x$f$e$b$a item2 = new b2.x$f$e$b$a(componentActivity, text, uri);
        item.q((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
