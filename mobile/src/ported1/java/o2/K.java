package o2;
import z1.p;
import t7.a;
import o2.y0;
import o2.v0;
import o2.u0;
import o2.t0$g;
import o2.t0$d;
import o2.t0;
import o2.p0;
import o2.M0;
import o2.K0;
import o2.K$k;
import o2.K$j;
import o2.K$i;
import o2.K$h;
import o2.K$g;
import o2.K$f;
import o2.K$e;
import o2.K$d;
import o2.K$c;
import o2.K$b;
import o2.G0$a;
import o2.G0;
import o2.F0$g;
import o2.F0;
import o2.B0;
import o2.A0$d;
import o2.A0;
import f7.q;
import f7.V;
import e.l;
import e.f;
import J.i;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K implements G0 {
    public final i e;

    public K(i httpsFilteringManager) {
        kotlin.jvm.internal.p.g((Object) httpsFilteringManager, "httpsFilteringManager");
        this.e = httpsFilteringManager;
    }

    public static final i c(o2.K item) {
        return item.e;
    }

    public java.util.List a() {
        K$k item = new K$k(this);
        K$j item2 = new K$j(this);
        K0 item3 = K0.HttpsFilteringEnabled;
        A0$d item4 = new A0$d(item3);
        K0 item5 = K0.NetworkHttpsFiltering;
        A0$d item6 = new A0$d(item5);
        A0$d[] array = new A0$d[] {item4, item6};
        java.util.Set set = V.i((Object[]) array);
        K0 item7 = K0.HttpsFilteredWebsitesExclusions;
        A0$d item8 = new A0$d(item7);
        java.util.Set set2 = V.c((Object) item8);
        K0 item9 = K0.HttpsFilteredWebsitesFilterWithEvCertificate;
        A0$d item10 = new A0$d(item9);
        u0 item11 = u0.a;
        v0 item12 = item11.h();
        int value = l.Pe;
        F0$g item13 = new F0$g(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        int value2 = l.Oe;
        F0$g item14 = new F0$g(value2, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        p item15 = p.HttpsFilteringEnabled;
        p item16 = p.FilterWithEvCertificate;
        p[] array2 = new p[] {item15, item16};
        java.util.Set set3 = V.i((Object[]) array2);
        p0 item17 = new p0((a) null, (a) null, (kotlin.jvm.functions.Function1) item, (a) null, (a) null, set, set3, (java.util.Set) null, 155, (kotlin.jvm.internal.h) null);
        K$b item18 = new K$b(this);
        K$c item19 = new K$c(this);
        t0$g item20 = M0.b((a) item18, (kotlin.jvm.functions.Function1) item19);
        y0 item21 = new y0((A0) item10, item12, (F0) item13, (F0) item14, (F0) null, (Integer) null, (Integer) null, (t0) item20, item17, false, 624, (kotlin.jvm.internal.h) null);
        A0$d item22 = new A0$d(item7);
        v0 item23 = item11.h();
        int value3 = l.Ne;
        F0$g item24 = new F0$g(value3, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        int value4 = l.Me;
        F0$g item25 = new F0$g(value4, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        p item26 = p.HttpsFilteringMode;
        p[] array3 = new p[] {item15, item26};
        java.util.Set set4 = V.i((Object[]) array3);
        p0 item27 = new p0((a) null, (a) null, (kotlin.jvm.functions.Function1) item, (a) null, (a) null, set, set4, (java.util.Set) null, 155, (kotlin.jvm.internal.h) null);
        K$d item28 = new K$d((a) item2);
        K$e item29 = new K$e(this);
        t0$g item30 = M0.b((a) item28, (kotlin.jvm.functions.Function1) item29);
        y0 item31 = new y0((A0) item22, item23, (F0) item24, (F0) item25, (F0) null, (Integer) null, (Integer) null, (t0) item30, item27, false, 624, (kotlin.jvm.internal.h) null);
        K0 item32 = K0.HttpsFilteredWebsitesAllowlist;
        A0$d item33 = new A0$d(item32);
        v0 item34 = item11.h();
        int value5 = l.Je;
        F0$g item35 = new F0$g(value5, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        int value6 = l.Ie;
        F0$g item36 = new F0$g(value6, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        K$f item37 = new K$f((a) item2);
        java.util.Set set5 = V.c((Object) item26);
        p0 item38 = new p0((a) null, (a) null, (kotlin.jvm.functions.Function1) null, (a) null, (a) item37, set2, set5, (java.util.Set) null, 143, (kotlin.jvm.internal.h) null);
        int value7 = f.S4;
        K$g item39 = K$g.e;
        B0 item40 = new B0(value7, (kotlin.jvm.functions.Function1) item39);
        t0$d item41 = new t0$d(item40);
        y0 item42 = new y0((A0) item33, item34, (F0) item35, (F0) item36, (F0) null, (Integer) null, (Integer) null, (t0) item41, item38, false, 624, (kotlin.jvm.internal.h) null);
        K0 item43 = K0.HttpsFilteredWebsitesBlocklist;
        A0$d item44 = new A0$d(item43);
        v0 item45 = item11.h();
        int value8 = l.Le;
        F0$g item46 = new F0$g(value8, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        int value9 = l.Ke;
        F0$g item47 = new F0$g(value9, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        K$h item48 = new K$h((a) item2);
        java.util.Set set6 = V.c((Object) item26);
        p0 item49 = new p0((a) null, (a) null, (kotlin.jvm.functions.Function1) null, (a) null, (a) item48, set2, set6, (java.util.Set) null, 143, (kotlin.jvm.internal.h) null);
        int value10 = f.S4;
        K$i item50 = K$i.e;
        B0 item51 = new B0(value10, (kotlin.jvm.functions.Function1) item50);
        t0$d item52 = new t0$d(item51);
        y0 item53 = new y0((A0) item44, item45, (F0) item46, (F0) item47, (F0) null, (Integer) null, (Integer) null, (t0) item52, item49, false, 624, (kotlin.jvm.internal.h) null);
        y0[] array4 = new y0[] {item21, item31, item42, item53};
        return q.p((Object[]) array4);
    }

    public java.util.List b(o2.l item) {
        return G0$a.a((G0) this, item);
    }
}
