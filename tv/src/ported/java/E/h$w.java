package E;

/** FilteringLogEvents.kt */
public final class h$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$w(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h item = this.e;
        E.h$n item2 = (E.h$n) item;
        String text = item2.h();
        view.b("packageName", text);
        E.h item3 = this.e;
        E.h$n item4 = (E.h$n) item3;
        com.adguard.corelibs.proxy.CookieModifiedEvent.CookieModifySource cookieModifySource = item4.k();
        if (cookieModifySource == null) {
            E.h item5 = this.e;
            E.h$n item6 = (E.h$n) item5;
            String text2 = item6.g();
            view.b("originalCookieValue", text2);
            E.h item7 = this.e;
            E.h$n item8 = (E.h$n) item7;
            String text3 = item8.f();
            view.b("originalCookieName", text3);
            E.h item9 = this.e;
            E.h$n item10 = (E.h$n) item9;
            String text4 = item10.e();
            view.b("modifiedCookieValue", text4);
            E.h item11 = this.e;
            E.h$n item12 = (E.h$n) item11;
            String text5 = item12.d();
            view.b("modifiedCookieName", text5);
            E.h$i item13 = E.h.e;
            E.h item14 = this.e;
            E.h$n item15 = (E.h$n) item14;
            com.adguard.filter.NativeFilterRule[] array = item15.a();
            E.h$i.j(item13, view, "appliedRules", array);
            E.h item16 = this.e;
            E.h$n item17 = (E.h$n) item16;
            String text6 = item17.j();
            if (text6 == null) {
                E.h item18 = this.e;
                E.h$n item19 = (E.h$n) item18;
                String text7 = item19.i();
                if (text7 == null) {
                    E.h item20 = this.e;
                    E.h$n item21 = (E.h$n) item20;
                    String text8 = item21.c();
                    if (text8 == null) {
                        E.h item22 = this.e;
                        E.h$n item23 = (E.h$n) item22;
                        long value = item23.b();
                        Long item24 = Long.valueOf(value);
                        view.c("creationTime", item24);
                        return;
                    }
                    view.b("domain", text8);
                    E.h item25 = this.e;
                    E.h$n item26 = (E.h$n) item25;
                    long value2 = item26.b();
                    Long item27 = Long.valueOf(value2);
                    view.c("creationTime", item27);
                    return;
                }
                view.b("referrerUrl", text7);
                E.h item28 = this.e;
                E.h$n item29 = (E.h$n) item28;
                String text9 = item29.c();
                if (text9 == null) {
                    E.h item30 = this.e;
                    E.h$n item31 = (E.h$n) item30;
                    long value3 = item31.b();
                    Long item32 = Long.valueOf(value3);
                    view.c("creationTime", item32);
                    return;
                }
                view.b("domain", text9);
                E.h item33 = this.e;
                E.h$n item34 = (E.h$n) item33;
                long value4 = item34.b();
                Long item35 = Long.valueOf(value4);
                view.c("creationTime", item35);
                return;
            }
            view.b("requestUrl", text6);
            E.h item36 = this.e;
            E.h$n item37 = (E.h$n) item36;
            String text10 = item37.i();
            if (text10 == null) {
                E.h item38 = this.e;
                E.h$n item39 = (E.h$n) item38;
                String text11 = item39.c();
                if (text11 == null) {
                    E.h item40 = this.e;
                    E.h$n item41 = (E.h$n) item40;
                    long value5 = item41.b();
                    Long item42 = Long.valueOf(value5);
                    view.c("creationTime", item42);
                    return;
                }
                view.b("domain", text11);
                E.h item43 = this.e;
                E.h$n item44 = (E.h$n) item43;
                long value6 = item44.b();
                Long item45 = Long.valueOf(value6);
                view.c("creationTime", item45);
                return;
            }
            view.b("referrerUrl", text10);
            E.h item46 = this.e;
            E.h$n item47 = (E.h$n) item46;
            String text12 = item47.c();
            if (text12 == null) {
                E.h item48 = this.e;
                E.h$n item49 = (E.h$n) item48;
                long value7 = item49.b();
                Long item50 = Long.valueOf(value7);
                view.c("creationTime", item50);
                return;
            }
            view.b("domain", text12);
            E.h item51 = this.e;
            E.h$n item52 = (E.h$n) item51;
            long value8 = item52.b();
            Long item53 = Long.valueOf(value8);
            view.c("creationTime", item53);
            return;
        }
        String text13 = ((Enum) cookieModifySource).name();
        view.b("source", text13);
        E.h item54 = this.e;
        E.h$n item55 = (E.h$n) item54;
        String text14 = item55.g();
        view.b("originalCookieValue", text14);
        E.h item56 = this.e;
        E.h$n item57 = (E.h$n) item56;
        String text15 = item57.f();
        view.b("originalCookieName", text15);
        E.h item58 = this.e;
        E.h$n item59 = (E.h$n) item58;
        String text16 = item59.e();
        view.b("modifiedCookieValue", text16);
        E.h item60 = this.e;
        E.h$n item61 = (E.h$n) item60;
        String text17 = item61.d();
        view.b("modifiedCookieName", text17);
        E.h$i item62 = E.h.e;
        E.h item63 = this.e;
        E.h$n item64 = (E.h$n) item63;
        com.adguard.filter.NativeFilterRule[] array2 = item64.a();
        E.h$i.j(item62, view, "appliedRules", array2);
        E.h item65 = this.e;
        E.h$n item66 = (E.h$n) item65;
        String text18 = item66.j();
        if (text18 == null) {
            E.h item67 = this.e;
            E.h$n item68 = (E.h$n) item67;
            String text19 = item68.i();
            if (text19 == null) {
                E.h item69 = this.e;
                E.h$n item70 = (E.h$n) item69;
                String text20 = item70.c();
                if (text20 == null) {
                    E.h item71 = this.e;
                    E.h$n item72 = (E.h$n) item71;
                    long value9 = item72.b();
                    Long item73 = Long.valueOf(value9);
                    view.c("creationTime", item73);
                    return;
                }
                view.b("domain", text20);
                E.h item74 = this.e;
                E.h$n item75 = (E.h$n) item74;
                long value10 = item75.b();
                Long item76 = Long.valueOf(value10);
                view.c("creationTime", item76);
                return;
            }
            view.b("referrerUrl", text19);
            E.h item77 = this.e;
            E.h$n item78 = (E.h$n) item77;
            String text21 = item78.c();
            if (text21 == null) {
                E.h item79 = this.e;
                E.h$n item80 = (E.h$n) item79;
                long value11 = item80.b();
                Long item81 = Long.valueOf(value11);
                view.c("creationTime", item81);
                return;
            }
            view.b("domain", text21);
            E.h item82 = this.e;
            E.h$n item83 = (E.h$n) item82;
            long value12 = item83.b();
            Long item84 = Long.valueOf(value12);
            view.c("creationTime", item84);
            return;
        }
        view.b("requestUrl", text18);
        E.h item85 = this.e;
        E.h$n item86 = (E.h$n) item85;
        String text22 = item86.i();
        if (text22 == null) {
            E.h item87 = this.e;
            E.h$n item88 = (E.h$n) item87;
            String text23 = item88.c();
            if (text23 == null) {
                E.h item89 = this.e;
                E.h$n item90 = (E.h$n) item89;
                long value13 = item90.b();
                Long item91 = Long.valueOf(value13);
                view.c("creationTime", item91);
                return;
            }
            view.b("domain", text23);
            E.h item92 = this.e;
            E.h$n item93 = (E.h$n) item92;
            long value14 = item93.b();
            Long item94 = Long.valueOf(value14);
            view.c("creationTime", item94);
            return;
        }
        view.b("referrerUrl", text22);
        E.h item95 = this.e;
        E.h$n item96 = (E.h$n) item95;
        String text24 = item96.c();
        if (text24 == null) {
            E.h item97 = this.e;
            E.h$n item98 = (E.h$n) item97;
            long value15 = item98.b();
            Long item99 = Long.valueOf(value15);
            view.c("creationTime", item99);
            return;
        }
        view.b("domain", text24);
        E.h item100 = this.e;
        E.h$n item101 = (E.h$n) item100;
        long value16 = item101.b();
        Long item102 = Long.valueOf(value16);
        view.c("creationTime", item102);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
