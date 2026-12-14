package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$G1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.z0 e;

    public a0$G1(o2.z0 item) {
        super(2);
        this.e = item;
    }

    public final j5.b a(y4.b dialog, android.view.View noteView) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) noteView, "noteView");
        o2.z0 item = this.e;
        o2.a0$G1$a item2 = new o2.a0$G1$a(dialog, item);
        e7.n item3 = e7.t.a((Object) "configureRouting", (Object) item2);
        e7.n[] array = new e7.n[] {item3};
        return new j5.b(noteView, array);
    }

    public Object invoke(Object object, Object object2) {
        y4.b item = (y4.b) object;
        android.view.View view = (android.view.View) object2;
        j5.b item2 = this.a(item, view);
        return item2;
    }
}
