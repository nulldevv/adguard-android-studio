package y;

/** EventInfo.kt */
public final class b$a implements a3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.b item2 = this.b(item);
        return item2;
    }

    public y.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("synthetic_id");
        if (text != null) {
            String text2 = view.o("app_type");
            if (text2 != null) {
                String text3 = view.o("version");
                if (text3 != null) {
                    y.e$a item = y.e.j;
                    Object object = view.p("user_agent", (a3.a) item);
                    kotlin.jvm.internal.p.c(object);
                    y.e item2 = (y.e) object;
                    y.d$a item3 = y.d.j;
                    Object object2 = view.p("pageview", (a3.a) item3);
                    y.d item4 = (y.d) object2;
                    y.a$a item5 = y.a.j;
                    Object object3 = view.p("event", (a3.a) item5);
                    y.a item6 = (y.a) object3;
                    y.c$a item7 = y.c.q;
                    Object object4 = view.p("props", (a3.a) item7);
                    y.c item8 = (y.c) object4;
                    y.b item9 = new y.b(text, text2, text3, item2, item4, item6, item8);
                    return item9;
                }
                y.e$a item10 = y.e.j;
                Object object5 = view.p("user_agent", (a3.a) item10);
                kotlin.jvm.internal.p.c(object5);
                y.e item11 = (y.e) object5;
                y.d$a item12 = y.d.j;
                Object object6 = view.p("pageview", (a3.a) item12);
                y.d item13 = (y.d) object6;
                y.a$a item14 = y.a.j;
                Object object7 = view.p("event", (a3.a) item14);
                y.a item15 = (y.a) object7;
                y.c$a item16 = y.c.q;
                Object object8 = view.p("props", (a3.a) item16);
                y.c item17 = (y.c) object8;
                y.b item18 = new y.b(text, text2, "", item11, item13, item15, item17);
                return item18;
            }
            String text4 = view.o("version");
            if (text4 != null) {
                y.e$a item19 = y.e.j;
                Object object9 = view.p("user_agent", (a3.a) item19);
                kotlin.jvm.internal.p.c(object9);
                y.e item20 = (y.e) object9;
                y.d$a item21 = y.d.j;
                Object object10 = view.p("pageview", (a3.a) item21);
                y.d item22 = (y.d) object10;
                y.a$a item23 = y.a.j;
                Object object11 = view.p("event", (a3.a) item23);
                y.a item24 = (y.a) object11;
                y.c$a item25 = y.c.q;
                Object object12 = view.p("props", (a3.a) item25);
                y.c item26 = (y.c) object12;
                y.b item27 = new y.b(text, "", text4, item20, item22, item24, item26);
                return item27;
            }
            y.e$a item28 = y.e.j;
            Object object13 = view.p("user_agent", (a3.a) item28);
            kotlin.jvm.internal.p.c(object13);
            y.e item29 = (y.e) object13;
            y.d$a item30 = y.d.j;
            Object object14 = view.p("pageview", (a3.a) item30);
            y.d item31 = (y.d) object14;
            y.a$a item32 = y.a.j;
            Object object15 = view.p("event", (a3.a) item32);
            y.a item33 = (y.a) object15;
            y.c$a item34 = y.c.q;
            Object object16 = view.p("props", (a3.a) item34);
            y.c item35 = (y.c) object16;
            y.b item36 = new y.b(text, "", "", item29, item31, item33, item35);
            return item36;
        }
        String text5 = view.o("app_type");
        if (text5 != null) {
            String text6 = view.o("version");
            if (text6 != null) {
                y.e$a item37 = y.e.j;
                Object object17 = view.p("user_agent", (a3.a) item37);
                kotlin.jvm.internal.p.c(object17);
                y.e item38 = (y.e) object17;
                y.d$a item39 = y.d.j;
                Object object18 = view.p("pageview", (a3.a) item39);
                y.d item40 = (y.d) object18;
                y.a$a item41 = y.a.j;
                Object object19 = view.p("event", (a3.a) item41);
                y.a item42 = (y.a) object19;
                y.c$a item43 = y.c.q;
                Object object20 = view.p("props", (a3.a) item43);
                y.c item44 = (y.c) object20;
                y.b item45 = new y.b("", text5, text6, item38, item40, item42, item44);
                return item45;
            }
            y.e$a item46 = y.e.j;
            Object object21 = view.p("user_agent", (a3.a) item46);
            kotlin.jvm.internal.p.c(object21);
            y.e item47 = (y.e) object21;
            y.d$a item48 = y.d.j;
            Object object22 = view.p("pageview", (a3.a) item48);
            y.d item49 = (y.d) object22;
            y.a$a item50 = y.a.j;
            Object object23 = view.p("event", (a3.a) item50);
            y.a item51 = (y.a) object23;
            y.c$a item52 = y.c.q;
            Object object24 = view.p("props", (a3.a) item52);
            y.c item53 = (y.c) object24;
            y.b item54 = new y.b("", text5, "", item47, item49, item51, item53);
            return item54;
        }
        String text7 = view.o("version");
        if (text7 != null) {
            y.e$a item55 = y.e.j;
            Object object25 = view.p("user_agent", (a3.a) item55);
            kotlin.jvm.internal.p.c(object25);
            y.e item56 = (y.e) object25;
            y.d$a item57 = y.d.j;
            Object object26 = view.p("pageview", (a3.a) item57);
            y.d item58 = (y.d) object26;
            y.a$a item59 = y.a.j;
            Object object27 = view.p("event", (a3.a) item59);
            y.a item60 = (y.a) object27;
            y.c$a item61 = y.c.q;
            Object object28 = view.p("props", (a3.a) item61);
            y.c item62 = (y.c) object28;
            y.b item63 = new y.b("", "", text7, item56, item58, item60, item62);
            return item63;
        }
        y.e$a item64 = y.e.j;
        Object object29 = view.p("user_agent", (a3.a) item64);
        kotlin.jvm.internal.p.c(object29);
        y.e item65 = (y.e) object29;
        y.d$a item66 = y.d.j;
        Object object30 = view.p("pageview", (a3.a) item66);
        y.d item67 = (y.d) object30;
        y.a$a item68 = y.a.j;
        Object object31 = view.p("event", (a3.a) item68);
        y.a item69 = (y.a) object31;
        y.c$a item70 = y.c.q;
        Object object32 = view.p("props", (a3.a) item70);
        y.c item71 = (y.c) object32;
        y.b item72 = new y.b("", "", "", item65, item67, item69, item71);
        return item72;
    }
}
