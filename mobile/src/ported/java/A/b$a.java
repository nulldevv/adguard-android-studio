package A;

/** EventInfo.kt */
public final class b$a implements X3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.b item2 = this.b(item);
        return item2;
    }

    public A.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("synthetic_id");
        if (text != null) {
            String text2 = view.p("app_type");
            if (text2 != null) {
                String text3 = view.p("version");
                if (text3 != null) {
                    A.e$a item = A.e.j;
                    Object object = view.q("user_agent", (X3.a) item);
                    kotlin.jvm.internal.p.d(object);
                    A.e item2 = (A.e) object;
                    A.d$a item3 = A.d.j;
                    Object object2 = view.q("pageview", (X3.a) item3);
                    A.d item4 = (A.d) object2;
                    A.a$a item5 = A.a.j;
                    Object object3 = view.q("event", (X3.a) item5);
                    A.a item6 = (A.a) object3;
                    A.c$a item7 = A.c.q;
                    Object object4 = view.q("props", (X3.a) item7);
                    A.c item8 = (A.c) object4;
                    A.b item9 = new A.b(text, text2, text3, item2, item4, item6, item8);
                    return item9;
                }
                A.e$a item10 = A.e.j;
                Object object5 = view.q("user_agent", (X3.a) item10);
                kotlin.jvm.internal.p.d(object5);
                A.e item11 = (A.e) object5;
                A.d$a item12 = A.d.j;
                Object object6 = view.q("pageview", (X3.a) item12);
                A.d item13 = (A.d) object6;
                A.a$a item14 = A.a.j;
                Object object7 = view.q("event", (X3.a) item14);
                A.a item15 = (A.a) object7;
                A.c$a item16 = A.c.q;
                Object object8 = view.q("props", (X3.a) item16);
                A.c item17 = (A.c) object8;
                A.b item18 = new A.b(text, text2, "", item11, item13, item15, item17);
                return item18;
            }
            String text4 = view.p("version");
            if (text4 != null) {
                A.e$a item19 = A.e.j;
                Object object9 = view.q("user_agent", (X3.a) item19);
                kotlin.jvm.internal.p.d(object9);
                A.e item20 = (A.e) object9;
                A.d$a item21 = A.d.j;
                Object object10 = view.q("pageview", (X3.a) item21);
                A.d item22 = (A.d) object10;
                A.a$a item23 = A.a.j;
                Object object11 = view.q("event", (X3.a) item23);
                A.a item24 = (A.a) object11;
                A.c$a item25 = A.c.q;
                Object object12 = view.q("props", (X3.a) item25);
                A.c item26 = (A.c) object12;
                A.b item27 = new A.b(text, "", text4, item20, item22, item24, item26);
                return item27;
            }
            A.e$a item28 = A.e.j;
            Object object13 = view.q("user_agent", (X3.a) item28);
            kotlin.jvm.internal.p.d(object13);
            A.e item29 = (A.e) object13;
            A.d$a item30 = A.d.j;
            Object object14 = view.q("pageview", (X3.a) item30);
            A.d item31 = (A.d) object14;
            A.a$a item32 = A.a.j;
            Object object15 = view.q("event", (X3.a) item32);
            A.a item33 = (A.a) object15;
            A.c$a item34 = A.c.q;
            Object object16 = view.q("props", (X3.a) item34);
            A.c item35 = (A.c) object16;
            A.b item36 = new A.b(text, "", "", item29, item31, item33, item35);
            return item36;
        }
        String text5 = view.p("app_type");
        if (text5 != null) {
            String text6 = view.p("version");
            if (text6 != null) {
                A.e$a item37 = A.e.j;
                Object object17 = view.q("user_agent", (X3.a) item37);
                kotlin.jvm.internal.p.d(object17);
                A.e item38 = (A.e) object17;
                A.d$a item39 = A.d.j;
                Object object18 = view.q("pageview", (X3.a) item39);
                A.d item40 = (A.d) object18;
                A.a$a item41 = A.a.j;
                Object object19 = view.q("event", (X3.a) item41);
                A.a item42 = (A.a) object19;
                A.c$a item43 = A.c.q;
                Object object20 = view.q("props", (X3.a) item43);
                A.c item44 = (A.c) object20;
                A.b item45 = new A.b("", text5, text6, item38, item40, item42, item44);
                return item45;
            }
            A.e$a item46 = A.e.j;
            Object object21 = view.q("user_agent", (X3.a) item46);
            kotlin.jvm.internal.p.d(object21);
            A.e item47 = (A.e) object21;
            A.d$a item48 = A.d.j;
            Object object22 = view.q("pageview", (X3.a) item48);
            A.d item49 = (A.d) object22;
            A.a$a item50 = A.a.j;
            Object object23 = view.q("event", (X3.a) item50);
            A.a item51 = (A.a) object23;
            A.c$a item52 = A.c.q;
            Object object24 = view.q("props", (X3.a) item52);
            A.c item53 = (A.c) object24;
            A.b item54 = new A.b("", text5, "", item47, item49, item51, item53);
            return item54;
        }
        String text7 = view.p("version");
        if (text7 != null) {
            A.e$a item55 = A.e.j;
            Object object25 = view.q("user_agent", (X3.a) item55);
            kotlin.jvm.internal.p.d(object25);
            A.e item56 = (A.e) object25;
            A.d$a item57 = A.d.j;
            Object object26 = view.q("pageview", (X3.a) item57);
            A.d item58 = (A.d) object26;
            A.a$a item59 = A.a.j;
            Object object27 = view.q("event", (X3.a) item59);
            A.a item60 = (A.a) object27;
            A.c$a item61 = A.c.q;
            Object object28 = view.q("props", (X3.a) item61);
            A.c item62 = (A.c) object28;
            A.b item63 = new A.b("", "", text7, item56, item58, item60, item62);
            return item63;
        }
        A.e$a item64 = A.e.j;
        Object object29 = view.q("user_agent", (X3.a) item64);
        kotlin.jvm.internal.p.d(object29);
        A.e item65 = (A.e) object29;
        A.d$a item66 = A.d.j;
        Object object30 = view.q("pageview", (X3.a) item66);
        A.d item67 = (A.d) object30;
        A.a$a item68 = A.a.j;
        Object object31 = view.q("event", (X3.a) item68);
        A.a item69 = (A.a) object31;
        A.c$a item70 = A.c.q;
        Object object32 = view.q("props", (X3.a) item70);
        A.c item71 = (A.c) object32;
        A.b item72 = new A.b("", "", "", item65, item67, item69, item71);
        return item72;
    }
}
