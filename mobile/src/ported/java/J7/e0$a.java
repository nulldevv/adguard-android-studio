package J7;

/** SupertypeLoopChecker.kt */
public final class e0$a implements J7.e0 {
    public static final J7.e0$a a;

    static {
        J7.e0$a item = new J7.e0$a();
        a = item;
    }

    public e0$a() {}

    public java.util.Collection a(A8.h0 currentTypeConstructor, java.util.Collection superTypes, kotlin.jvm.functions.Function1 neighbors, kotlin.jvm.functions.Function1 reportLoop) {
        kotlin.jvm.internal.p.g((Object) currentTypeConstructor, "currentTypeConstructor");
        kotlin.jvm.internal.p.g((Object) superTypes, "superTypes");
        kotlin.jvm.internal.p.g((Object) neighbors, "neighbors");
        kotlin.jvm.internal.p.g((Object) reportLoop, "reportLoop");
        return superTypes;
    }
}
