package R6;

/** SupertypeLoopChecker.kt */
public final class e0$a implements R6.e0 {
    public static final R6.e0$a a;

    static {
        R6.e0$a item = new R6.e0$a();
        a = item;
    }

    public e0$a() {}

    public java.util.Collection a(I7.h0 currentTypeConstructor, java.util.Collection superTypes, kotlin.jvm.functions.Function1 neighbors, kotlin.jvm.functions.Function1 reportLoop) {
        kotlin.jvm.internal.p.f((Object) currentTypeConstructor, "currentTypeConstructor");
        kotlin.jvm.internal.p.f((Object) superTypes, "superTypes");
        kotlin.jvm.internal.p.f((Object) neighbors, "neighbors");
        kotlin.jvm.internal.p.f((Object) reportLoop, "reportLoop");
        return superTypes;
    }
}
