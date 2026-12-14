package N4;

/** SearchHandlers.kt */
public class U {
    public kotlin.jvm.functions.Function2 a;
    public N4.h b;
    public kotlin.jvm.functions.Function1 c;
    public N4.j d;
    public kotlin.jvm.functions.Function1 e;

    public U() {
        N4.U$a item = N4.U$a.e;
        this.a = item;
    }

    public final void a(kotlin.jvm.functions.Function1 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        N4.j item = new N4.j();
        lambda.invoke((Object) item);
        this.d = item;
    }

    public final void b(kotlin.jvm.functions.Function2 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.a = lambda;
    }

    public final kotlin.jvm.functions.Function1 c() {
        return this.e;
    }

    public final kotlin.jvm.functions.Function2 d() {
        return this.a;
    }

    public final N4.h e() {
        return this.b;
    }

    public final kotlin.jvm.functions.Function1 f() {
        return this.c;
    }

    public final N4.j g() {
        return this.d;
    }

    public final void h(N4.S placeholderEntity, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) placeholderEntity, "placeholderEntity");
        kotlin.jvm.internal.p.g((Object) block, "block");
        N4.h item = new N4.h(placeholderEntity);
        block.invoke((Object) item);
        this.b = item;
    }

    public final void i(kotlin.jvm.functions.Function1 lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.c = lambda;
    }
}
