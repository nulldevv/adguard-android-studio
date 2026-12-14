package G;

/** FilteringLogEvents.kt */
public final class h$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$w(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h item = this.e;
        G.h$n item2 = (G.h$n) item;
        String text = item2.j();
        view.e("packageName", text);
        G.h item3 = this.e;
        G.h$n item4 = (G.h$n) item3;
        com.adguard.corelibs.proxy.CookieModifiedEvent.CookieModifySource cookieModifySource = item4.m();
        if (cookieModifySource == null) {
            G.h item5 = this.e;
            G.h$n item6 = (G.h$n) item5;
            String text2 = item6.i();
            view.e("originalCookieValue", text2);
            G.h item7 = this.e;
            G.h$n item8 = (G.h$n) item7;
            String text3 = item8.h();
            view.e("originalCookieName", text3);
            G.h item9 = this.e;
            G.h$n item10 = (G.h$n) item9;
            String text4 = item10.g();
            view.e("modifiedCookieValue", text4);
            G.h item11 = this.e;
            G.h$n item12 = (G.h$n) item11;
            String text5 = item12.f();
            view.e("modifiedCookieName", text5);
            G.h$i item13 = G.h.e;
            G.h item14 = this.e;
            G.h$n item15 = (G.h$n) item14;
            com.adguard.filter.NativeFilterRule[] array = item15.c();
            G.h$i.j(item13, view, "appliedRules", array);
            G.h item16 = this.e;
            G.h$n item17 = (G.h$n) item16;
            String text6 = item17.l();
            if (text6 == null) {
                G.h item18 = this.e;
                G.h$n item19 = (G.h$n) item18;
                String text7 = item19.k();
                if (text7 == null) {
                    G.h item20 = this.e;
                    G.h$n item21 = (G.h$n) item20;
                    String text8 = item21.e();
                    if (text8 == null) {
                        G.h item22 = this.e;
                        G.h$n item23 = (G.h$n) item22;
                        long value = item23.d();
                        Long item24 = Long.valueOf(value);
                        view.f("creationTime", item24);
                        return;
                    }
                    view.e("domain", text8);
                    G.h item25 = this.e;
                    G.h$n item26 = (G.h$n) item25;
                    long value2 = item26.d();
                    Long item27 = Long.valueOf(value2);
                    view.f("creationTime", item27);
                    return;
                }
                view.e("referrerUrl", text7);
                G.h item28 = this.e;
                G.h$n item29 = (G.h$n) item28;
                String text9 = item29.e();
                if (text9 == null) {
                    G.h item30 = this.e;
                    G.h$n item31 = (G.h$n) item30;
                    long value3 = item31.d();
                    Long item32 = Long.valueOf(value3);
                    view.f("creationTime", item32);
                    return;
                }
                view.e("domain", text9);
                G.h item33 = this.e;
                G.h$n item34 = (G.h$n) item33;
                long value4 = item34.d();
                Long item35 = Long.valueOf(value4);
                view.f("creationTime", item35);
                return;
            }
            view.e("requestUrl", text6);
            G.h item36 = this.e;
            G.h$n item37 = (G.h$n) item36;
            String text10 = item37.k();
            if (text10 == null) {
                G.h item38 = this.e;
                G.h$n item39 = (G.h$n) item38;
                String text11 = item39.e();
                if (text11 == null) {
                    G.h item40 = this.e;
                    G.h$n item41 = (G.h$n) item40;
                    long value5 = item41.d();
                    Long item42 = Long.valueOf(value5);
                    view.f("creationTime", item42);
                    return;
                }
                view.e("domain", text11);
                G.h item43 = this.e;
                G.h$n item44 = (G.h$n) item43;
                long value6 = item44.d();
                Long item45 = Long.valueOf(value6);
                view.f("creationTime", item45);
                return;
            }
            view.e("referrerUrl", text10);
            G.h item46 = this.e;
            G.h$n item47 = (G.h$n) item46;
            String text12 = item47.e();
            if (text12 == null) {
                G.h item48 = this.e;
                G.h$n item49 = (G.h$n) item48;
                long value7 = item49.d();
                Long item50 = Long.valueOf(value7);
                view.f("creationTime", item50);
                return;
            }
            view.e("domain", text12);
            G.h item51 = this.e;
            G.h$n item52 = (G.h$n) item51;
            long value8 = item52.d();
            Long item53 = Long.valueOf(value8);
            view.f("creationTime", item53);
            return;
        }
        String text13 = ((Enum) cookieModifySource).name();
        view.e("source", text13);
        G.h item54 = this.e;
        G.h$n item55 = (G.h$n) item54;
        String text14 = item55.i();
        view.e("originalCookieValue", text14);
        G.h item56 = this.e;
        G.h$n item57 = (G.h$n) item56;
        String text15 = item57.h();
        view.e("originalCookieName", text15);
        G.h item58 = this.e;
        G.h$n item59 = (G.h$n) item58;
        String text16 = item59.g();
        view.e("modifiedCookieValue", text16);
        G.h item60 = this.e;
        G.h$n item61 = (G.h$n) item60;
        String text17 = item61.f();
        view.e("modifiedCookieName", text17);
        G.h$i item62 = G.h.e;
        G.h item63 = this.e;
        G.h$n item64 = (G.h$n) item63;
        com.adguard.filter.NativeFilterRule[] array2 = item64.c();
        G.h$i.j(item62, view, "appliedRules", array2);
        G.h item65 = this.e;
        G.h$n item66 = (G.h$n) item65;
        String text18 = item66.l();
        if (text18 == null) {
            G.h item67 = this.e;
            G.h$n item68 = (G.h$n) item67;
            String text19 = item68.k();
            if (text19 == null) {
                G.h item69 = this.e;
                G.h$n item70 = (G.h$n) item69;
                String text20 = item70.e();
                if (text20 == null) {
                    G.h item71 = this.e;
                    G.h$n item72 = (G.h$n) item71;
                    long value9 = item72.d();
                    Long item73 = Long.valueOf(value9);
                    view.f("creationTime", item73);
                    return;
                }
                view.e("domain", text20);
                G.h item74 = this.e;
                G.h$n item75 = (G.h$n) item74;
                long value10 = item75.d();
                Long item76 = Long.valueOf(value10);
                view.f("creationTime", item76);
                return;
            }
            view.e("referrerUrl", text19);
            G.h item77 = this.e;
            G.h$n item78 = (G.h$n) item77;
            String text21 = item78.e();
            if (text21 == null) {
                G.h item79 = this.e;
                G.h$n item80 = (G.h$n) item79;
                long value11 = item80.d();
                Long item81 = Long.valueOf(value11);
                view.f("creationTime", item81);
                return;
            }
            view.e("domain", text21);
            G.h item82 = this.e;
            G.h$n item83 = (G.h$n) item82;
            long value12 = item83.d();
            Long item84 = Long.valueOf(value12);
            view.f("creationTime", item84);
            return;
        }
        view.e("requestUrl", text18);
        G.h item85 = this.e;
        G.h$n item86 = (G.h$n) item85;
        String text22 = item86.k();
        if (text22 == null) {
            G.h item87 = this.e;
            G.h$n item88 = (G.h$n) item87;
            String text23 = item88.e();
            if (text23 == null) {
                G.h item89 = this.e;
                G.h$n item90 = (G.h$n) item89;
                long value13 = item90.d();
                Long item91 = Long.valueOf(value13);
                view.f("creationTime", item91);
                return;
            }
            view.e("domain", text23);
            G.h item92 = this.e;
            G.h$n item93 = (G.h$n) item92;
            long value14 = item93.d();
            Long item94 = Long.valueOf(value14);
            view.f("creationTime", item94);
            return;
        }
        view.e("referrerUrl", text22);
        G.h item95 = this.e;
        G.h$n item96 = (G.h$n) item95;
        String text24 = item96.e();
        if (text24 == null) {
            G.h item97 = this.e;
            G.h$n item98 = (G.h$n) item97;
            long value15 = item98.d();
            Long item99 = Long.valueOf(value15);
            view.f("creationTime", item99);
            return;
        }
        view.e("domain", text24);
        G.h item100 = this.e;
        G.h$n item101 = (G.h$n) item100;
        long value16 = item101.d();
        Long item102 = Long.valueOf(value16);
        view.f("creationTime", item102);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
