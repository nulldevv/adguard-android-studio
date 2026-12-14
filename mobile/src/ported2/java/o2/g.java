package o2;
import z1.p;
import t7.a;
import o2.y0;
import o2.v0;
import o2.u0;
import o2.t0$g;
import o2.t0$c;
import o2.t0$a;
import o2.t0;
import o2.p0;
import o2.g$e;
import o2.g$d;
import o2.g$c;
import o2.g$b;
import o2.g$a;
import o2.M0;
import o2.K0;
import o2.G0$a;
import o2.G0;
import o2.F0$g;
import o2.F0;
import o2.A0$d;
import o2.A0;
import m3.N;
import m.b;
import f7.q;
import f7.V;
import e.l;
import D1.h;

/** AutomationSettingsCatalog.kt */
public final class g implements G0 {
    public final b e;
    public final h i;
    public final N j;

    public g(b automationManager, h links, N threading) {
        kotlin.jvm.internal.p.g((Object) automationManager, "automationManager");
        kotlin.jvm.internal.p.g((Object) links, "links");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.e = automationManager;
        this.i = links;
        this.j = threading;
    }

    public static final b c(o2.g item) {
        return item.e;
    }

    public static final N d(o2.g item) {
        return item.j;
    }

    public java.util.List a() {
        h item = this.i;
        String text = item.D();
        return this.e(text);
    }

    public java.util.List b(o2.l item) {
        return G0$a.a((G0) this, item);
    }

    public final java.util.List e(String text) {
        K0 item = K0.AutomationEnabled;
        A0$d item2 = new A0$d(item);
        u0 item3 = u0.a;
        v0 item4 = item3.c();
        int value = l.uj;
        F0$g item5 = new F0$g(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        K0 item6 = K0.AdvancedAutomation;
        A0$d item7 = new A0$d(item6);
        java.util.Set set = V.c((Object) item7);
        p item8 = p.AutomationEnabled;
        java.util.Set set2 = V.c((Object) item8);
        p0 item9 = new p0((a) null, (a) null, (kotlin.jvm.functions.Function1) null, (a) null, (a) null, set, set2, (java.util.Set) null, 159, (kotlin.jvm.internal.h) null);
        g$a item10 = new g$a(this);
        g$b item11 = new g$b(this);
        t0$g item12 = M0.b((a) item10, (kotlin.jvm.functions.Function1) item11);
        y0 item13 = new y0((A0) item2, item4, (F0) item5, (F0) null, (F0) null, (Integer) null, (Integer) null, (t0) item12, item9, false, 120, (kotlin.jvm.internal.h) null);
        K0 item14 = K0.AutomationPinCode;
        A0$d item15 = new A0$d(item14);
        v0 item16 = item3.c();
        int value2 = l.tj;
        F0$g item17 = new F0$g(value2, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        g$c item18 = new g$c(this);
        p item19 = p.AutomationPinCode;
        java.util.Set set3 = V.c((Object) item19);
        p0 item20 = new p0((a) item18, (a) null, (kotlin.jvm.functions.Function1) null, (a) null, (a) null, (java.util.Set) null, set3, (java.util.Set) null, 190, (kotlin.jvm.internal.h) null);
        g$d item21 = new g$d(this);
        t0$c item22 = new t0$c((kotlin.jvm.functions.Function2) item21);
        t0$a item23 = new t0$a(item22);
        y0 item24 = new y0((A0) item15, item16, (F0) item17, (F0) null, (F0) null, (Integer) null, (Integer) null, (t0) item23, item20, false, 632, (kotlin.jvm.internal.h) null);
        K0 item25 = K0.AutomationAvailableOptions;
        A0$d item26 = new A0$d(item25);
        v0 item27 = item3.c();
        int value3 = l.nj;
        F0$g item28 = new F0$g(value3, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        int value4 = l.mj;
        F0$g item29 = new F0$g(value4, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        g$e item30 = new g$e(text);
        t0$c item31 = new t0$c((kotlin.jvm.functions.Function2) item30);
        t0$a item32 = new t0$a(item31);
        y0 item33 = new y0((A0) item26, item27, (F0) item28, (F0) item29, (F0) null, (Integer) null, (Integer) null, (t0) item32, (p0) null, false, 880, (kotlin.jvm.internal.h) null);
        y0[] array = new y0[] {item13, item24, item33};
        return q.p((Object[]) array);
    }
}
