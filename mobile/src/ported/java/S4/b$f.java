package S4;

/** BaseNotificationManager.kt */
public final class b$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final S4.d e;

    public b$f(S4.d item) {
        super(2);
        this.e = item;
    }

    public final void a(J4.a item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$generateBlockToCreateNotificationBuilder");
        kotlin.jvm.internal.p.g((Object) it, "it");
        i5.c item2 = item.p();
        S4.d item3 = this.e;
        int value = item3.d();
        item2.g(value);
        i5.c item4 = item.j();
        S4.d item5 = this.e;
        int value2 = item5.b();
        item4.g(value2);
        S4.d item6 = this.e;
        Integer integer = item6.c();
        if (integer == null) {
            return;
        }
        int value3 = ((Number) integer).intValue();
        i5.c item7 = item.o();
        item7.g(value3);
    }

    public Object invoke(Object object, Object object2) {
        J4.a item = (J4.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
