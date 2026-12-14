package q7;

/** FileTreeWalk.kt */
public class l extends q7.k {
    public l() {
        super();
    }

    public static final q7.g j(java.io.File file, q7.h direction) {
        kotlin.jvm.internal.p.g((Object) file, "<this>");
        kotlin.jvm.internal.p.g((Object) direction, "direction");
        return new q7.g(file, direction);
    }

    public static final q7.g k(java.io.File file) {
        kotlin.jvm.internal.p.g((Object) file, "<this>");
        q7.h item = q7.h.BOTTOM_UP;
        return q7.l.j(file, item);
    }
}
