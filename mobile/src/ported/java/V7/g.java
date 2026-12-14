package V7;

/** context.kt */
public final class g {
    public final V7.b a;
    public final V7.k b;
    public final e7.g c;
    public final e7.g d;
    public final X7.d e;

    public g(V7.b components, V7.k typeParameterResolver, e7.g delegateForDefaultTypeQualifiers) {
        kotlin.jvm.internal.p.g((Object) components, "components");
        kotlin.jvm.internal.p.g((Object) typeParameterResolver, "typeParameterResolver");
        kotlin.jvm.internal.p.g((Object) delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.a = components;
        this.b = typeParameterResolver;
        this.c = delegateForDefaultTypeQualifiers;
        this.d = delegateForDefaultTypeQualifiers;
        X7.d item = new X7.d(this, typeParameterResolver);
        this.e = item;
    }

    public final V7.b a() {
        return this.a;
    }

    public final S7.y b() {
        e7.g item = this.d;
        Object object = item.getValue();
        return (S7.y) object;
    }

    public final e7.g c() {
        return this.c;
    }

    public final J7.H d() {
        V7.b item = this.a;
        return item.m();
    }

    public final z8.n e() {
        V7.b item = this.a;
        return item.u();
    }

    public final V7.k f() {
        return this.b;
    }

    public final X7.d g() {
        return this.e;
    }
}
