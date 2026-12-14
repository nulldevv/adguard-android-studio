package o2;
import y4.d$b;
import o2.z0;
import o2.g0;
import o2.f0;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import I0.d;
import D4.j;
import D4.e;

/** ProxySettingActions.kt */
public final class f0$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final z0 e;
    public final android.view.View i;

    public f0$c$a$a(z0 item, android.view.View view) {
        super(1);
        this.e = item;
        this.i = view;
    }

    public static void a(z0 item, android.view.View view, y4.b item2, j item3) {
        o2.f0$c$a$a.c(item, view, item2, item3);
    }

    public static final void c(z0 item, android.view.View view, y4.b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$host");
        kotlin.jvm.internal.p.g((Object) view, "$view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        f0 item3 = f0.a;
        d item4 = f0.b(item3);
        boolean flag = item4.f4();
        if (!flag) {
            h item5 = new h(view);
            int value = l.Uq;
            b item6 = ((b) item5).r(value);
            h item7 = (h) item6;
            ((b) item7).y();
            ((y4.d) dialog).dismiss();
            return;
        }
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) item);
        f0.e(weakReference);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        i5.d item2 = item.d();
        int value = l.Oq;
        item2.h(value);
        z0 item3 = this.e;
        android.view.View view = this.i;
        g0 item4 = new g0(item3, view);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
