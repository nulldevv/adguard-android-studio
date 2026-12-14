package v3;

/** DIRuntimeHolder.kt */
public final class i {
    public volatile v3.h a;

    public i() {}

    public final v3.h a() {
        v3.h item = this.a;
        if (item == null) {
            v3.k item2 = new v3.k("DI runtime is not installed: call DI.install() in the composition root before using DI");
            throw item2;
        }
        return item;
    }

    public final void b(v3.h runtime) {
        kotlin.jvm.internal.p.g((Object) runtime, "runtime");
        this.a = runtime;
    }
}
