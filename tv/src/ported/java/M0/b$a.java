package M0;

/** PromotionResponse.kt */
public final class b$a implements a3.a {
    public static final M0.b$a e;

    static {
        M0.b$a item = new M0.b$a();
        e = item;
    }

    public b$a() {}

    public Object a(f3.a item) {
        M0.b item2 = this.b(item);
        return item2;
    }

    public M0.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        String text2 = view.o("coupon");
        String text3 = view.o("locale");
        String text4 = view.o("title");
        String text5 = view.o("description");
        M0.a$a item = M0.a.c;
        Object object = view.p("cta", (a3.a) item);
        M0.a item2 = (M0.a) object;
        Long item3 = view.a("start_time_millis");
        Long item4 = view.a("end_time_millis");
        M0.b$c item5 = new M0.b$c(text, text2, text3, text4, text5, item2, item3, item4);
        return item5;
    }
}
