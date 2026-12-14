package f2;
import y4.d$c;
import i5.d;
import f2.g;
import f2.f$j$b;
import f2.f$j$a;
import e7.E;
import e.l;
import W4.k;
import C4.f;
import C4.b;
import C4.a;

/** BrowserHomeFragment.kt */
public final class f$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final f2.f i;

    public f$j(androidx.fragment.app.FragmentActivity fragmentActivity, f2.f item) {
        super(1);
        this.e = fragmentActivity;
        this.i = item;
    }

    public static void a(f2.f item, y4.b item2) {
        f2.f$j.c(item, item2);
    }

    public static final void c(f2.f item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item).I();
        browserViewModel.d1((String) null);
        com.adguard.android.ui.view.ConstructIEII constructIEII = ((f2.l) item).F();
        if (constructIEII == null) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = constructIEII.getEditTextView();
        if (constructEditText == null) {
            return;
        }
        k.f((android.view.View) constructEditText, 0L, 1, (Object) null);
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.jA;
        item2.h(value);
        f item3 = ((a) item).o();
        f$j$a item4 = f$j$a.e;
        item3.i((kotlin.jvm.functions.Function1) item4);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        f$j$b item5 = new f$j$b(fragmentActivity);
        item.A((kotlin.jvm.functions.Function1) item5);
        f2.f item6 = this.i;
        g item7 = new g(item6);
        ((a) item).w((d$c) item7);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
