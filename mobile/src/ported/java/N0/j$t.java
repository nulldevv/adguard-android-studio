package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final N0.j$t e;

    static {
        N0.j$t item = new N0.j$t();
        e = item;
    }

    public j$t() {
        super(2);
    }

    public final void a(j1.c item, z1.j it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.z2(it);
    }

    public Object invoke(Object object, Object object2) {
        j1.c item = (j1.c) object;
        z1.j item2 = (z1.j) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
