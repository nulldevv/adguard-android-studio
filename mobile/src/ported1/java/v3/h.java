package v3;

/** DIRuntime.kt */
public final class h {
    public final kotlin.jvm.functions.Function2 a;
    public final kotlin.jvm.functions.Function1 b;
    public final kotlin.jvm.functions.Function1 c;

    public h(kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 typeHash, kotlin.jvm.functions.Function1 weakReference) {
        kotlin.jvm.internal.p.g((Object) function2, "synchronized");
        kotlin.jvm.internal.p.g((Object) typeHash, "typeHash");
        kotlin.jvm.internal.p.g((Object) weakReference, "weakReference");
        this.a = function2;
        this.b = typeHash;
        this.c = weakReference;
    }

    public final kotlin.jvm.functions.Function2 a() {
        return this.a;
    }

    public final kotlin.jvm.functions.Function1 b() {
        return this.b;
    }

    public final kotlin.jvm.functions.Function1 c() {
        return this.c;
    }
}
