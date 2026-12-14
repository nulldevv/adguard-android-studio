package H0;

/** PlusState.kt */
public final class i$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H0.i e;
    public final f3.b i;

    public i$h$a(H0.i item, f3.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(f3.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        H0.i item = this.e;
        H0.i$f item2 = (H0.i$f) item;
        java.util.Date date = item2.a();
        if (date == null) {
            return;
        }
        f3.b item3 = this.i;
        java.util.Locale locale = java.util.Locale.US;
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ssZ", locale);
        String text = ((java.text.DateFormat) simpleDateFormat).format(date);
        item3.b("expirationDate", text);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
