package b2;
import y4.p;
import y4.d$b;
import i5.d;
import g.h;
import e.l;
import b2.x$f$e$b$a$a;
import b2.E;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$e$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.activity.ComponentActivity e;
    public final String i;
    public final android.net.Uri j;

    public x$f$e$b$a(androidx.activity.ComponentActivity componentActivity, String text, android.net.Uri uri) {
        super(1);
        this.e = componentActivity;
        this.i = text;
        this.j = uri;
    }

    public static void a(androidx.activity.ComponentActivity componentActivity, String text, android.net.Uri uri, p item, j item2) {
        b2.x$f$e$b$a.c(componentActivity, text, uri, item, item2);
    }

    public static final void c(androidx.activity.ComponentActivity componentActivity, String text, android.net.Uri uri, p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) componentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) uri, "$uri");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
        x$f$e$b$a$a item2 = new x$f$e$b$a$a(componentActivity);
        h.a((android.app.Activity) componentActivity, text, uri, "", (t7.a) item2);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.ik;
        item2.h(value);
        androidx.activity.ComponentActivity componentActivity = this.e;
        String text = this.i;
        android.net.Uri uri = this.j;
        E item3 = new E(componentActivity, text, uri);
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
