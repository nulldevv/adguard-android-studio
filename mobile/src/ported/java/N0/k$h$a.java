package N0;

/** PlusState.kt */
public final class k$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.k e;
    public final c4.b i;

    public k$h$a(N0.k item, c4.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(c4.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        N0.k item = this.e;
        N0.k$f item2 = (N0.k$f) item;
        java.util.Date date = item2.a();
        if (date == null) {
            return;
        }
        c4.b item3 = this.i;
        java.util.Locale locale = java.util.Locale.US;
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ssZ", locale);
        String text = ((java.text.DateFormat) simpleDateFormat).format(date);
        item3.e("expirationDate", text);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
