package C4;

/** SceneDialogPackager.kt */
public final class g extends C4.h {
    public static final C4.g$b x;
    public static final C3.n y;
    public static final e7.g z;
    public final y4.f t;
    public final m3.e u;
    public final y4.e v;
    public final Integer w;

    static {
        C4.g$b item = new C4.g$b((kotlin.jvm.internal.h) null);
        x = item;
        C3.q item2 = C3.q.a;
        Class type = C4.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        y = item3;
        C4.g$a item4 = C4.g$a.e;
        e7.g item5 = e7.h.b((t7.a) item4);
        z = item5;
    }

    public g(android.app.Activity activity, String name, y4.f themeStrategy, m3.e bus, y4.e dialogLaunchGuard, Integer integer) {
        super(activity, name, bus);
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) themeStrategy, "themeStrategy");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) dialogLaunchGuard, "dialogLaunchGuard");
        this.t = themeStrategy;
        this.u = bus;
        this.v = dialogLaunchGuard;
        this.w = integer;
    }

    public static final m3.e p(C4.g item) {
        return item.u;
    }

    public static final y4.e q(C4.g item) {
        return item.v;
    }

    public static final C3.n r() {
        return C4.g.y;
    }

    public static final e7.g s() {
        return C4.g.z;
    }

    public static final Integer t(C4.g item) {
        return item.w;
    }

    public static final y4.f u(C4.g item) {
        return item.t;
    }

    public final y4.q v() {
        y4.q item = new y4.q();
        C4.g$b item2 = C4.g.x;
        m3.L item3 = C4.g$b.a(item2);
        C4.g$c item4 = new C4.g$c(this, item);
        ((m3.P) item3).d((t7.a) item4);
        return item;
    }
}
