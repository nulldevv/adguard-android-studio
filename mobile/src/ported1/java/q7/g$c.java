package q7;

/** FileTreeWalk.kt */
public abstract class g$c {
    public final java.io.File a;

    public g$c(java.io.File root) {
        kotlin.jvm.internal.p.g((Object) root, "root");
        this.a = root;
    }

    public final java.io.File a() {
        return this.a;
    }

    public abstract java.io.File b();
}
