package x2;

/** EnsureDataModelDecorator.kt */
public final class e implements x2.d {
    public final x2.d a;
    public final kotlin.jvm.functions.Function1 b;

    public e(x2.d base, kotlin.jvm.functions.Function1 initializer) {
        kotlin.jvm.internal.p.f((Object) base, "base");
        kotlin.jvm.internal.p.f((Object) initializer, "initializer");
        this.a = base;
        this.b = initializer;
    }

    public Object a(kotlin.jvm.functions.Function1 update) {
        kotlin.jvm.internal.p.f((Object) update, "update");
        this.c();
        x2.d item = this.a;
        return item.a(update);
    }

    public Object b(kotlin.jvm.functions.Function1 calculate) {
        kotlin.jvm.internal.p.f((Object) calculate, "calculate");
        x2.d item = this.a;
        return item.b(calculate);
    }

    public final void c() {
        x2.d item = this.a;
        Object object = item.get();
        if (object != null) {
            return;
        }
        x2.d item2 = this.a;
        kotlin.jvm.functions.Function1 function1 = this.b;
        item2.b(function1);
    }

    public Object get() {
        x2.d item = this.a;
        return item.get();
    }
}
