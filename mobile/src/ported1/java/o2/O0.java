package o2;
import z1.p;
import o2.z0;
import o2.y0;
import o2.v0;
import o2.u0;
import o2.t0$g;
import o2.t0$f;
import o2.t0$d;
import o2.t0$c;
import o2.t0$b;
import o2.t0;
import o2.p0;
import o2.o;
import o2.O0$j;
import o2.O0$i;
import o2.O0$h;
import o2.O0$g;
import o2.O0$f;
import o2.O0$e;
import o2.O0$d;
import o2.O0$c;
import o2.O0$b;
import o2.O0$a;
import o2.M0;
import o2.K0;
import o2.G0$a;
import o2.G0;
import o2.F0$g;
import o2.F0;
import o2.B0;
import o2.A0$d;
import o2.A0;
import m3.P;
import m3.N;
import m3.L;
import f7.q;
import f7.V;
import e.l;
import e.f;
import a1.a;

/** UpdatesSettingsCatalog.kt */
public final class O0 implements G0 {
    public final a e;
    public final N i;

    public O0(a settingsManager, N threading) {
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.e = settingsManager;
        this.i = threading;
    }

    public static final a c(o2.O0 item) {
        return item.e;
    }

    public static final N d(o2.O0 item) {
        return item.i;
    }

    public static final void e(o2.O0 item, z0 item2, a item3, android.view.View view) {
        item.f(item2, item3, view);
    }

    public java.util.List a() {
        return this.g();
    }

    public java.util.List b(o2.l item) {
        return G0$a.a((G0) this, item);
    }

    public final void f(z0 item, a item2, android.view.View view) {
        android.app.Activity activity = item.k();
        if (activity != null) {
            o item3 = o.a;
            L item4 = item3.b();
            O0$a item5 = new O0$a(item2, this, activity, view);
            ((P) item4).d((t7.a) item5);
            return;
        }
    }

    public final java.util.List g() {
        K0 item = K0.UpdatesAutoUpdateFilters;
        A0$d item2 = new A0$d(item);
        u0 item3 = u0.a;
        v0 item4 = item3.u();
        int value = l.E4;
        F0$g item5 = new F0$g(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        O0$b item6 = new O0$b(this);
        O0$c item7 = new O0$c(this);
        t0$f item8 = new t0$f((t7.a) item6, (kotlin.jvm.functions.Function2) item7);
        O0$d item9 = new O0$d(this);
        t0$c item10 = new t0$c((kotlin.jvm.functions.Function2) item9);
        t0$b item11 = new t0$b(item8, item10);
        O0$e item12 = new O0$e(this);
        O0$f item13 = O0$f.e;
        p item14 = p.AutoUpdateEnabled;
        p item15 = p.AutoUpdatePeriod;
        p[] array = new p[] {item14, item15};
        java.util.Set set = V.i((Object[]) array);
        p0 item16 = new p0((t7.a) item12, (t7.a) null, (kotlin.jvm.functions.Function1) item13, (t7.a) null, (t7.a) null, (java.util.Set) null, set, (java.util.Set) null, 186, (kotlin.jvm.internal.h) null);
        y0 item17 = new y0((A0) item2, item4, (F0) item5, (F0) null, (F0) null, (Integer) null, (Integer) null, (t0) item11, item16, false, 632, (kotlin.jvm.internal.h) null);
        K0 item18 = K0.UpdatesOnlyViaWiFi;
        A0$d item19 = new A0$d(item18);
        v0 item20 = item3.u();
        int value2 = l.Y4;
        F0$g item21 = new F0$g(value2, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        O0$g item22 = new O0$g(this);
        O0$h item23 = new O0$h(this);
        t0$g item24 = M0.b((t7.a) item22, (kotlin.jvm.functions.Function1) item23);
        O0$i item25 = new O0$i(this);
        A0$d item26 = new A0$d(item);
        java.util.Set set2 = V.c((Object) item26);
        p item27 = p.UpdateViaWiFiOnly;
        p[] array2 = new p[] {item27, item14};
        java.util.Set set3 = V.i((Object[]) array2);
        p0 item28 = new p0((t7.a) null, (t7.a) null, (kotlin.jvm.functions.Function1) item25, (t7.a) null, (t7.a) null, set2, set3, (java.util.Set) null, 155, (kotlin.jvm.internal.h) null);
        y0 item29 = new y0((A0) item19, item20, (F0) item21, (F0) null, (F0) null, (Integer) null, (Integer) null, (t0) item24, item28, false, 632, (kotlin.jvm.internal.h) null);
        K0 item30 = K0.UpdatesChannel;
        A0$d item31 = new A0$d(item30);
        v0 item32 = item3.u();
        int value3 = l.U4;
        F0$g item33 = new F0$g(value3, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        int value4 = f.z5;
        B0 item34 = new B0(value4, (kotlin.jvm.functions.Function1) null, 2, (kotlin.jvm.internal.h) null);
        t0$d item35 = new t0$d(item34);
        O0$j item36 = new O0$j(this);
        p item37 = p.UpdateChannel;
        java.util.Set set4 = V.c((Object) item37);
        p0 item38 = new p0((t7.a) item36, (t7.a) null, (kotlin.jvm.functions.Function1) null, (t7.a) null, (t7.a) null, (java.util.Set) null, set4, (java.util.Set) null, 190, (kotlin.jvm.internal.h) null);
        y0 item39 = new y0((A0) item31, item32, (F0) item33, (F0) null, (F0) null, (Integer) null, (Integer) null, (t0) item35, item38, false, 632, (kotlin.jvm.internal.h) null);
        y0[] array3 = new y0[] {item17, item29, item39};
        return q.p((Object[]) array3);
    }
}
