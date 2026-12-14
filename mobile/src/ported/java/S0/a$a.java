package S0;

/** PromotionCtaResponse.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        S0.a item2 = this.b(item);
        return item2;
    }

    public S0.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("button_text");
        String text2 = view.p("button_url");
        return new S0.a(text, text2);
    }
}
