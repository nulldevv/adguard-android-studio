package F0;

/** SubscriptionStatusResponse.kt */
public final class g$a implements a3.a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        F0.g item2 = this.b(item);
        return item2;
    }

    public F0.g b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        F0.g$c$a item = F0.g$c.Companion;
        String text = view.o("status");
        F0.g$c item2 = item.a(text);
        Long item3 = view.a("next_bill_time_millis");
        if (item3 == null) {
            F0.g$b$a item4 = F0.g$b.Companion;
            String text2 = view.o("duration");
            F0.g$b item5 = item4.a(text2);
            return new F0.g(item2, (java.util.Date) null, item5);
        }
        long value = ((Number) item3).longValue();
        java.util.Date date = new java.util.Date(value);
        F0.g$b$a item6 = F0.g$b.Companion;
        String text3 = view.o("duration");
        F0.g$b item7 = item6.a(text3);
        return new F0.g(item2, date, item7);
    }
}
