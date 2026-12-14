package d7;

/** context.kt */
public final class g {
    public final d7.b a;
    public final d7.k b;
    public final m6.g c;
    public final m6.g d;
    public final f7.d e;

    public g(d7.b components, d7.k typeParameterResolver, m6.g delegateForDefaultTypeQualifiers) {
        kotlin.jvm.internal.p.f((Object) components, "components");
        kotlin.jvm.internal.p.f((Object) typeParameterResolver, "typeParameterResolver");
        kotlin.jvm.internal.p.f((Object) delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.a = components;
        this.b = typeParameterResolver;
        this.c = delegateForDefaultTypeQualifiers;
        this.d = delegateForDefaultTypeQualifiers;
        f7.d item = new f7.d(this, typeParameterResolver);
        this.e = item;
    }

    public final d7.b a() {
        return this.a;
    }

    public final a7.y b() {
        m6.g item = this.d;
        Object object = item.getValue();
        return (a7.y) object;
    }

    public final m6.g c() {
        return this.c;
    }

    public final R6.H d() {
        d7.b item = this.a;
        return item.m();
    }

    public final H7.n e() {
        d7.b item = this.a;
        return item.u();
    }

    public final d7.k f() {
        return this.b;
    }

    public final f7.d g() {
        return this.e;
    }
}
