package F4;

/** SceneStartPackager.kt */
public final class d {
    public boolean a;
    public kotlin.jvm.functions.Function1 b;

    public d() {
        this.a = true;
    }

    public final E4.j a() {
        kotlin.jvm.functions.Function1 function1 = this.b;
        if (function1 == null) {
            return null;
        }
        boolean flag = this.a;
        E4.j item = new E4.j(flag, function1);
        return item;
    }

    public final void b(kotlin.jvm.functions.Function1 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.b = lambda;
    }

    public final void c(boolean flag) {
        this.a = flag;
    }
}
