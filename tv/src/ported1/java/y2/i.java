package y2;

/** DIRuntimeHolder.kt */
public final class i {
    public volatile y2.h a;

    public i() {}

    public final y2.h a() {
        y2.h item = this.a;
        if (item == null) {
            y2.k item2 = new y2.k("DI runtime is not installed: call DI.install() in the composition root before using DI");
            throw item2;
        }
        return item;
    }

    public final void b(y2.h runtime) {
        kotlin.jvm.internal.p.f((Object) runtime, "runtime");
        this.a = runtime;
    }
}
