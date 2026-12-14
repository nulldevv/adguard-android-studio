package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final N0.j$n e;

    static {
        N0.j$n item = new N0.j$n();
        e = item;
    }

    public j$n() {
        super(2);
    }

    public final void a(j1.c item, z1.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.u1(it);
    }

    public Object invoke(Object object, Object object2) {
        j1.c item = (j1.c) object;
        z1.b item2 = (z1.b) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
