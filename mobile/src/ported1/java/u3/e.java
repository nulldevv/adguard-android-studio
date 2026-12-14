package u3;

/** EnsureDataModelDecorator.kt */
public final class e implements u3.d {
    public final u3.d a;
    public final kotlin.jvm.functions.Function1 b;

    public e(u3.d base, kotlin.jvm.functions.Function1 initializer) {
        kotlin.jvm.internal.p.g((Object) base, "base");
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        this.a = base;
        this.b = initializer;
    }

    public Object a(kotlin.jvm.functions.Function1 update) {
        kotlin.jvm.internal.p.g((Object) update, "update");
        this.g();
        u3.d item = this.a;
        return item.a(update);
    }

    public u3.f b(kotlin.jvm.functions.Function1 calculate, kotlin.jvm.functions.Function1 convert) {
        kotlin.jvm.internal.p.g((Object) calculate, "calculate");
        kotlin.jvm.internal.p.g((Object) convert, "convert");
        u3.d item = this.a;
        return item.b(calculate, convert);
    }

    public Object c(kotlin.jvm.functions.Function1 calculate) {
        kotlin.jvm.internal.p.g((Object) calculate, "calculate");
        u3.d item = this.a;
        return item.c(calculate);
    }

    public Object d(kotlin.jvm.functions.Function1 calculate) {
        kotlin.jvm.internal.p.g((Object) calculate, "calculate");
        u3.d item = this.a;
        return item.d(calculate);
    }

    public m3.s e(kotlin.jvm.functions.Function1 update, kotlin.jvm.functions.Function1 convert) {
        kotlin.jvm.internal.p.g((Object) update, "update");
        kotlin.jvm.internal.p.g((Object) convert, "convert");
        this.g();
        u3.d item = this.a;
        return item.e(update, convert);
    }

    public u3.f f(kotlin.jvm.functions.Function1 calculate, kotlin.jvm.functions.Function1 convert) {
        kotlin.jvm.internal.p.g((Object) calculate, "calculate");
        kotlin.jvm.internal.p.g((Object) convert, "convert");
        u3.d item = this.a;
        return item.f(calculate, convert);
    }

    public final void g() {
        u3.d item = this.a;
        Object object = item.get();
        if (object != null) {
            return;
        }
        u3.d item2 = this.a;
        kotlin.jvm.functions.Function1 function1 = this.b;
        item2.c(function1);
    }

    public Object get() {
        u3.d item = this.a;
        return item.get();
    }
}
