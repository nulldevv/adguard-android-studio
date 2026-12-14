package f2;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import g5.k;
import f2.h;
import f2.f$j$b$a$a;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** BrowserHomeFragment.kt */
public final class f$j$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;

    public f$j$b$a(androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = fragmentActivity;
    }

    public static void a(androidx.fragment.app.FragmentActivity fragmentActivity, b item, j item2) {
        f2.f$j$b$a.c(fragmentActivity, item, item2);
    }

    public static final void c(androidx.fragment.app.FragmentActivity fragmentActivity, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        k item2 = k.a;
        f$j$b$a$a item3 = f$j$b$a$a.e;
        item2.l((android.app.Activity) fragmentActivity, (a) item3);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.iA;
        item2.h(value);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        h item3 = new h(fragmentActivity);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
