package y6;

/** FileTreeWalk.kt */
public class l extends y6.k {
    public l() {
        super();
    }

    public static final y6.g j(java.io.File file, y6.h direction) {
        kotlin.jvm.internal.p.f((Object) file, "<this>");
        kotlin.jvm.internal.p.f((Object) direction, "direction");
        return new y6.g(file, direction);
    }

    public static final y6.g k(java.io.File file) {
        kotlin.jvm.internal.p.f((Object) file, "<this>");
        y6.h item = y6.h.BOTTOM_UP;
        return y6.l.j(file, item);
    }
}
