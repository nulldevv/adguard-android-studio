package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$f$e$b;
import b2.x$f$e$a;
import F4.c;
import C4.f;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final androidx.activity.ComponentActivity i;
    public final android.net.Uri j;

    public x$f$e(String text, androidx.activity.ComponentActivity componentActivity, android.net.Uri uri) {
        super(1);
        this.e = text;
        this.i = componentActivity;
        this.j = uri;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.t;
        item.k(value);
        d item2 = item.j();
        int value2 = l.hk;
        item2.h(value2);
        f item3 = item.h();
        String text = this.e;
        x$f$e$a item4 = new x$f$e$a(text);
        item3.i((kotlin.jvm.functions.Function1) item4);
        androidx.activity.ComponentActivity componentActivity = this.i;
        String text2 = this.e;
        android.net.Uri uri = this.j;
        x$f$e$b item5 = new x$f$e$b(componentActivity, text2, uri);
        item.d((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
