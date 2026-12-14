package S7;

/** JavaNullabilityAnnotationSettings.kt */
public final class E implements S7.D {
    public final java.util.Map b;
    public final z8.f c;
    public final z8.h d;

    public E(java.util.Map states) {
        kotlin.jvm.internal.p.g((Object) states, "states");
        this.b = states;
        z8.f item = new z8.f("Java nullability annotation states");
        this.c = item;
        S7.E$a item2 = new S7.E$a(this);
        z8.h item3 = item.i((kotlin.jvm.functions.Function1) item2);
        kotlin.jvm.internal.p.f((Object) item3, "createMemoizedFunctionWithNullableValues(...)");
        this.d = item3;
    }

    public Object a(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        z8.h item = this.d;
        return ((kotlin.jvm.functions.Function1) item).invoke((Object) fqName);
    }

    public final java.util.Map b() {
        return this.b;
    }
}
