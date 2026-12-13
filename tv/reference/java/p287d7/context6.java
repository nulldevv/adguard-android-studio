package p287d7;

import p071H7.StorageManager;
import p160R6.ModuleDescriptor;
import p242a7.JavaTypeQualifiersByElementType;
import p307f7.JavaTypeResolver;
import p376m6.Lazy5;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d7.g, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context6 {

    /* JADX INFO: renamed from: a */
    public final context4 f12177a;

    /* JADX INFO: renamed from: b */
    public final resolvers2 f12178b;

    /* JADX INFO: renamed from: c */
    public final Lazy5<JavaTypeQualifiersByElementType> f12179c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f12180d;

    /* JADX INFO: renamed from: e */
    public final JavaTypeResolver f12181e;

    public context6(context4 components, resolvers2 typeParameterResolver, Lazy5<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers) {
        Intrinsics.m19859f(components, "components");
        Intrinsics.m19859f(typeParameterResolver, "typeParameterResolver");
        Intrinsics.m19859f(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f12177a = components;
        this.f12178b = typeParameterResolver;
        this.f12179c = delegateForDefaultTypeQualifiers;
        this.f12180d = delegateForDefaultTypeQualifiers;
        this.f12181e = new JavaTypeResolver(this, typeParameterResolver);
    }

    /* JADX INFO: renamed from: a */
    public final context4 m14412a() {
        return this.f12177a;
    }

    /* JADX INFO: renamed from: b */
    public final JavaTypeQualifiersByElementType m14413b() {
        return (JavaTypeQualifiersByElementType) this.f12180d.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Lazy5<JavaTypeQualifiersByElementType> m14414c() {
        return this.f12179c;
    }

    /* JADX INFO: renamed from: d */
    public final ModuleDescriptor m14415d() {
        return this.f12177a.m14388m();
    }

    /* JADX INFO: renamed from: e */
    public final StorageManager m14416e() {
        return this.f12177a.m14396u();
    }

    /* JADX INFO: renamed from: f */
    public final resolvers2 m14417f() {
        return this.f12178b;
    }

    /* JADX INFO: renamed from: g */
    public final JavaTypeResolver m14418g() {
        return this.f12181e;
    }
}
