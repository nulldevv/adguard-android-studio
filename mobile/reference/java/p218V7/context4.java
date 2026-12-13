package p218V7;

import p098J7.ModuleDescriptor;
import p188S7.JavaTypeQualifiersByElementType;
import p238X7.JavaTypeResolver;
import p323e7.Lazy5;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: V7.g, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context4 {

    /* JADX INFO: renamed from: a */
    public final context2 f11287a;

    /* JADX INFO: renamed from: b */
    public final resolvers2 f11288b;

    /* JADX INFO: renamed from: c */
    public final Lazy5<JavaTypeQualifiersByElementType> f11289c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f11290d;

    /* JADX INFO: renamed from: e */
    public final JavaTypeResolver f11291e;

    public context4(context2 components, resolvers2 typeParameterResolver, Lazy5<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers) {
        Intrinsics3.m34267g(components, "components");
        Intrinsics3.m34267g(typeParameterResolver, "typeParameterResolver");
        Intrinsics3.m34267g(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f11287a = components;
        this.f11288b = typeParameterResolver;
        this.f11289c = delegateForDefaultTypeQualifiers;
        this.f11290d = delegateForDefaultTypeQualifiers;
        this.f11291e = new JavaTypeResolver(this, typeParameterResolver);
    }

    /* JADX INFO: renamed from: a */
    public final context2 m12752a() {
        return this.f11287a;
    }

    /* JADX INFO: renamed from: b */
    public final JavaTypeQualifiersByElementType m12753b() {
        return (JavaTypeQualifiersByElementType) this.f11290d.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Lazy5<JavaTypeQualifiersByElementType> m12754c() {
        return this.f11289c;
    }

    /* JADX INFO: renamed from: d */
    public final ModuleDescriptor m12755d() {
        return this.f11287a.m12728m();
    }

    /* JADX INFO: renamed from: e */
    public final StorageManager m12756e() {
        return this.f11287a.m12736u();
    }

    /* JADX INFO: renamed from: f */
    public final resolvers2 m12757f() {
        return this.f11288b;
    }

    /* JADX INFO: renamed from: g */
    public final JavaTypeResolver m12758g() {
        return this.f11291e;
    }
}
