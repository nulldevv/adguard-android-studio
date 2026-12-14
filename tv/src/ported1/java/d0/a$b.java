package d0;

/** UiSettingsImpExData.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final d0.a$b e;

    static {
        d0.a$b item = new d0.a$b();
        e = item;
    }

    public a$b() {
        super(2);
    }

    public final void a(f3.b arrayView, com.adguard.android.model.Card card) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) card, "card");
        String text = ((Enum) card).name();
        arrayView.d(text);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        com.adguard.android.model.Card card = (com.adguard.android.model.Card) object2;
        this.a(item, card);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
