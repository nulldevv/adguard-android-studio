package L0;

/** SubscriptionStatusResponse.kt */
public final class g$a implements X3.a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L0.g item2 = this.b(item);
        return item2;
    }

    public L0.g b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L0.g$c$a item = L0.g$c.Companion;
        String text = view.p("status");
        L0.g$c item2 = item.a(text);
        Long item3 = view.a("next_bill_time_millis");
        if (item3 == null) {
            L0.g$b$a item4 = L0.g$b.Companion;
            String text2 = view.p("duration");
            L0.g$b item5 = item4.a(text2);
            return new L0.g(item2, (java.util.Date) null, item5);
        }
        long value = ((Number) item3).longValue();
        java.util.Date date = new java.util.Date(value);
        L0.g$b$a item6 = L0.g$b.Companion;
        String text3 = view.p("duration");
        L0.g$b item7 = item6.a(text3);
        return new L0.g(item2, date, item7);
    }
}
