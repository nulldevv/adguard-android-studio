package p080I7;

import p160R6.DeclarationDescriptor;
import p169S6.Annotations3;
import p386n6.CollectionsJVM;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.o, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributeTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributeTranslator2 implements TypeAttributeTranslator {

    /* JADX INFO: renamed from: a */
    public static final TypeAttributeTranslator2 f2324a = new TypeAttributeTranslator2();

    @Override // p080I7.TypeAttributeTranslator
    /* JADX INFO: renamed from: a */
    public TypeAttributes2 mo2625a(Annotations3 annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(annotations, "annotations");
        return annotations.isEmpty() ? TypeAttributes2.f2252i.m2640i() : TypeAttributes2.f2252i.m2639h(CollectionsJVM.m22317e(new AnnotationsTypeAttribute(annotations)));
    }
}
