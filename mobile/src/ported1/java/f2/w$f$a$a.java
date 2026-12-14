package f2;
import y4.d$b;
import y4.b;
import i5.d;
import f2.y;
import f2.w;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** OpenedTabsFragment.kt */
public final class w$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w e;

    public w$f$a$a(w item) {
        super(1);
        this.e = item;
    }

    public static void a(w item, b item2, j item3) {
        f2.w$f$a$a.c(item, item2, item3);
    }

    public static final void c(w item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = w.E(item);
        browserViewModel.Y();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.Xs;
        item2.h(value);
        w item3 = this.e;
        y item4 = new y(item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
