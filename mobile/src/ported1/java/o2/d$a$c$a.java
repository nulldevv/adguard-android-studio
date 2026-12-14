package o2;
import y4.d$b;
import t7.a;
import o2.z0;
import o2.f;
import o2.d$a$c$a$b;
import o2.d$a$c$a$a;
import o2.c0;
import o2.N0;
import o2.K0;
import o2.A0$d;
import o2.A0;
import m.b;
import i5.d;
import e7.E;
import e.l;
import N8.o;
import D4.j;
import D4.e;

/** AutomationSettingActions.kt */
public final class d$a$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final z0 i;
    public final android.app.Activity j;
    public final b k;

    public d$a$c$a(kotlin.jvm.internal.G item, z0 item2, android.app.Activity activity, b item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = activity;
        this.k = item3;
    }

    public static void a(kotlin.jvm.internal.G item, z0 item2, android.app.Activity activity, b item3, y4.b item4, j item5) {
        o2.d$a$c$a.c(item, item2, activity, item3, item4, item5);
    }

    public static final void c(kotlin.jvm.internal.G item, z0 item2, android.app.Activity activity, b item3, y4.b dialog, j item4) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) item2, "$host");
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) item3, "$automationManager");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item4, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            return;
        }
        String text = constructLEIT.getTrimmedText();
        if (text == null) {
            return;
        }
        boolean flag = o.y((CharSequence) text);
        if (!flag) {
            if (text == null) {
                return;
            }
            o2.d item5 = o2.d.a;
            d$a$c$a$b item6 = new d$a$c$a$b(item, activity);
            String text2 = o2.d.a(item5, text, 4, (kotlin.jvm.functions.Function1) item6);
            if (text2 == null) {
                return;
            }
            d$a$c$a$a item7 = new d$a$c$a$a(item3, text2);
            N0 item8 = c0.d((a) item7);
            K0 item9 = K0.AutomationPinCode;
            A0$d item10 = new A0$d(item9);
            c0.a(item8, (A0) item10, item2);
            ((y4.d) dialog).dismiss();
            return;
        }
        Object object2 = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object2;
        if (constructLEIT2 == null) {
            if (0 == 0) {
                return;
            }
            o2.d item11 = o2.d.a;
            d$a$c$a$b item12 = new d$a$c$a$b(item, activity);
            String text3 = o2.d.a(item11, (String) null, 4, (kotlin.jvm.functions.Function1) item12);
            if (text3 == null) {
                return;
            }
            d$a$c$a$a item13 = new d$a$c$a$a(item3, text3);
            N0 item14 = c0.d((a) item13);
            K0 item15 = K0.AutomationPinCode;
            A0$d item16 = new A0$d(item15);
            c0.a(item14, (A0) item16, item2);
            ((y4.d) dialog).dismiss();
            return;
        }
        int value = l.pj;
        constructLEIT2.y(value, 1);
        if (0 == 0) {
            return;
        }
        o2.d item17 = o2.d.a;
        d$a$c$a$b item18 = new d$a$c$a$b(item, activity);
        String text4 = o2.d.a(item17, (String) null, 4, (kotlin.jvm.functions.Function1) item18);
        if (text4 == null) {
            return;
        }
        d$a$c$a$a item19 = new d$a$c$a$a(item3, text4);
        N0 item20 = c0.d((a) item19);
        K0 item21 = K0.AutomationPinCode;
        A0$d item22 = new A0$d(item21);
        c0.a(item20, (A0) item22, item2);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.oj;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        z0 item4 = this.i;
        android.app.Activity activity = this.j;
        b item5 = this.k;
        f item6 = new f(item3, item4, activity, item5);
        item.e((d$b) item6);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
