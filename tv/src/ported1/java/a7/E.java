package a7;

/** JavaNullabilityAnnotationSettings.kt */
public final class E implements a7.D {
    public final java.util.Map b;
    public final H7.f c;
    public final H7.h d;

    public E(java.util.Map states) {
        kotlin.jvm.internal.p.f((Object) states, "states");
        this.b = states;
        H7.f item = new H7.f("Java nullability annotation states");
        this.c = item;
        a7.E$a item2 = new a7.E$a(this);
        H7.h item3 = item.i((kotlin.jvm.functions.Function1) item2);
        kotlin.jvm.internal.p.e((Object) item3, "createMemoizedFunctionWithNullableValues(...)");
        this.d = item3;
    }

    public Object a(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        H7.h item = this.d;
        return ((kotlin.jvm.functions.Function1) item).invoke((Object) fqName);
    }

    public final java.util.Map b() {
        return this.b;
    }
}
