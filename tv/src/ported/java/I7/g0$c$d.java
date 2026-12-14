package I7;

/** AbstractTypeChecker.kt */
public final class g0$c$d extends I7.g0$c {
    public static final I7.g0$c$d a;

    static {
        I7.g0$c$d item = new I7.g0$c$d();
        a = item;
    }

    public g0$c$d() {
        super((kotlin.jvm.internal.h) null);
    }

    public M7.j a(I7.g0 state, M7.i type) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        kotlin.jvm.internal.p.f((Object) type, "type");
        M7.o item = state.j();
        return item.D(type);
    }
}
