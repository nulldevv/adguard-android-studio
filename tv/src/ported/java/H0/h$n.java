package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final H0.h$n e;

    static {
        H0.h$n item = new H0.h$n();
        e = item;
    }

    public h$n() {
        super(2);
    }

    public final void a(d1.c item, o1.b it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.f((Object) it, "it");
        item.z(it);
    }

    public Object invoke(Object object, Object object2) {
        d1.c item = (d1.c) object;
        o1.b item2 = (o1.b) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
