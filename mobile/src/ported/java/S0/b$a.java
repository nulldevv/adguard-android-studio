package S0;

/** PromotionResponse.kt */
public final class b$a implements X3.a {
    public static final S0.b$a e;

    static {
        S0.b$a item = new S0.b$a();
        e = item;
    }

    public b$a() {}

    public Object a(c4.a item) {
        S0.b item2 = this.b(item);
        return item2;
    }

    public S0.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        String text2 = view.p("coupon");
        String text3 = view.p("locale");
        String text4 = view.p("title");
        String text5 = view.p("description");
        S0.a$a item = S0.a.c;
        Object object = view.q("cta", (X3.a) item);
        S0.a item2 = (S0.a) object;
        Long item3 = view.a("start_time_millis");
        Long item4 = view.a("end_time_millis");
        S0.b$c item5 = new S0.b$c(text, text2, text3, text4, text5, item2, item3, item4);
        return item5;
    }
}
