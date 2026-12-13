package p347j7;

import java.util.List;
import java.util.Map;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.d, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractBinaryClassAnnotationLoader3<A, C> extends AbstractBinaryClassAnnotationLoader.a<A> {

    /* JADX INFO: renamed from: a */
    public final Map<MemberSignature, List<A>> f16329a;

    /* JADX INFO: renamed from: b */
    public final Map<MemberSignature, C> f16330b;

    /* JADX INFO: renamed from: c */
    public final Map<MemberSignature, C> f16331c;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractBinaryClassAnnotationLoader3(Map<MemberSignature, ? extends List<? extends A>> memberAnnotations, Map<MemberSignature, ? extends C> propertyConstants, Map<MemberSignature, ? extends C> annotationParametersDefaultValues) {
        Intrinsics.m19859f(memberAnnotations, "memberAnnotations");
        Intrinsics.m19859f(propertyConstants, "propertyConstants");
        Intrinsics.m19859f(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f16329a = memberAnnotations;
        this.f16330b = propertyConstants;
        this.f16331c = annotationParametersDefaultValues;
    }

    @Override // p347j7.AbstractBinaryClassAnnotationLoader.a
    /* JADX INFO: renamed from: a */
    public Map<MemberSignature, List<A>> mo18920a() {
        return this.f16329a;
    }

    /* JADX INFO: renamed from: b */
    public final Map<MemberSignature, C> m18924b() {
        return this.f16331c;
    }

    /* JADX INFO: renamed from: c */
    public final Map<MemberSignature, C> m18925c() {
        return this.f16330b;
    }
}
