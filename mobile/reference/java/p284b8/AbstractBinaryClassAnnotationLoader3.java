package p284b8;

import java.util.List;
import java.util.Map;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.d, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractBinaryClassAnnotationLoader3<A, C> extends AbstractBinaryClassAnnotationLoader.a<A> {

    /* JADX INFO: renamed from: a */
    public final Map<MemberSignature, List<A>> f14364a;

    /* JADX INFO: renamed from: b */
    public final Map<MemberSignature, C> f14365b;

    /* JADX INFO: renamed from: c */
    public final Map<MemberSignature, C> f14366c;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractBinaryClassAnnotationLoader3(Map<MemberSignature, ? extends List<? extends A>> memberAnnotations, Map<MemberSignature, ? extends C> propertyConstants, Map<MemberSignature, ? extends C> annotationParametersDefaultValues) {
        Intrinsics3.m34267g(memberAnnotations, "memberAnnotations");
        Intrinsics3.m34267g(propertyConstants, "propertyConstants");
        Intrinsics3.m34267g(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f14364a = memberAnnotations;
        this.f14365b = propertyConstants;
        this.f14366c = annotationParametersDefaultValues;
    }

    @Override // p284b8.AbstractBinaryClassAnnotationLoader.a
    /* JADX INFO: renamed from: a */
    public Map<MemberSignature, List<A>> mo15760a() {
        return this.f14364a;
    }

    /* JADX INFO: renamed from: b */
    public final Map<MemberSignature, C> m15764b() {
        return this.f14366c;
    }

    /* JADX INFO: renamed from: c */
    public final Map<MemberSignature, C> m15765c() {
        return this.f14365b;
    }
}
