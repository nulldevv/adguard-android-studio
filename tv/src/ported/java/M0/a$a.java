package M0;

/** PromotionCtaResponse.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        M0.a item2 = this.b(item);
        return item2;
    }

    public M0.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("button_text");
        String text2 = view.o("button_url");
        return new M0.a(text, text2);
    }
}
