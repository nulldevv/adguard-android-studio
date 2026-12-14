package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$h$c;
import b2.x$h$b;
import b2.x$h$a;
import b2.p0;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p0 e;
    public final android.app.Activity i;
    public final android.view.View j;

    public x$h(p0 item, android.app.Activity activity, android.view.View view) {
        super(1);
        this.e = item;
        this.i = activity;
        this.j = view;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.w;
        p0 item2 = this.e;
        x$h$a item3 = new x$h$a(item2);
        item.D(value, (kotlin.jvm.functions.Function1) item3);
        d item4 = ((a) item).v();
        int value2 = l.Qj;
        item4.h(value2);
        f item5 = ((a) item).o();
        p0 item6 = this.e;
        int[] array = x$h$c.a;
        int value3 = ((Enum) item6).ordinal();
        int value4 = array[value3];
        if (value4 == 1) {
            int value5 = l.Pj;
            item5.g(value5);
            android.app.Activity activity = this.i;
            android.view.View view = this.j;
            x$h$b item7 = new x$h$b(activity, view);
            item.A((kotlin.jvm.functions.Function1) item7);
            return;
        }
        if (value4 != 2) {
            e7.l item8 = new e7.l();
            throw item8;
        }
        int value6 = l.Oj;
        item5.g(value6);
        android.app.Activity activity2 = this.i;
        android.view.View view2 = this.j;
        x$h$b item9 = new x$h$b(activity2, view2);
        item.A((kotlin.jvm.functions.Function1) item9);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
