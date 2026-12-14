package P3;

/** BaseNotificationManager.kt */
public final class b$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final P3.d e;

    public b$f(P3.d item) {
        super(2);
        this.e = item;
    }

    public final void a(J3.a item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$generateBlockToCreateNotificationBuilder");
        kotlin.jvm.internal.p.f((Object) it, "it");
        e4.b item2 = item.p();
        P3.d item3 = this.e;
        int value = item3.d();
        item2.f(value);
        e4.b item4 = item.j();
        P3.d item5 = this.e;
        int value2 = item5.b();
        item4.f(value2);
        P3.d item6 = this.e;
        Integer integer = item6.c();
        if (integer == null) {
            return;
        }
        int value3 = ((Number) integer).intValue();
        e4.b item7 = item.o();
        item7.f(value3);
    }

    public Object invoke(Object object, Object object2) {
        J3.a item = (J3.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
