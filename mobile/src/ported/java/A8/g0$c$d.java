package A8;

/** AbstractTypeChecker.kt */
public final class g0$c$d extends A8.g0$c {
    public static final A8.g0$c$d a;

    static {
        A8.g0$c$d item = new A8.g0$c$d();
        a = item;
    }

    public g0$c$d() {
        super((kotlin.jvm.internal.h) null);
    }

    public E8.j a(A8.g0 state, E8.i type) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        kotlin.jvm.internal.p.g((Object) type, "type");
        E8.o item = state.j();
        return item.h(type);
    }
}
