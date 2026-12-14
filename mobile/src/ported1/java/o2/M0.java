package o2;

/** ToggleBehaviors.kt */
public final class M0 {
    private M0() {}

    public static final o2.t0$e a(o2.B0 route, t7.a state, kotlin.jvm.functions.Function1 write) {
        kotlin.jvm.internal.p.g((Object) route, "route");
        kotlin.jvm.internal.p.g((Object) state, "state");
        kotlin.jvm.internal.p.g((Object) write, "write");
        o2.M0$a item = new o2.M0$a(write);
        o2.t0$f item2 = new o2.t0$f(state, (kotlin.jvm.functions.Function2) item);
        return new o2.t0$e(route, item2);
    }

    public static final o2.t0$g b(t7.a state, kotlin.jvm.functions.Function1 write) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        kotlin.jvm.internal.p.g((Object) write, "write");
        o2.M0$b item = new o2.M0$b(write);
        o2.t0$f item2 = new o2.t0$f(state, (kotlin.jvm.functions.Function2) item);
        return new o2.t0$g(item2);
    }
}
