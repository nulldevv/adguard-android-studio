package h0;

/** UiSettingsImpExData.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final h0.a$b e;

    static {
        h0.a$b item = new h0.a$b();
        e = item;
    }

    public a$b() {
        super(2);
    }

    public final void a(c4.b arrayView, com.adguard.android.model.Card card) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) card, "card");
        String text = ((Enum) card).name();
        arrayView.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        com.adguard.android.model.Card card = (com.adguard.android.model.Card) object2;
        this.a(item, card);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
