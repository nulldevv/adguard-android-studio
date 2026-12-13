package p009A8;

import p098J7.DeclarationDescriptor;
import p108K7.Annotations3;
import p334f7.CollectionsJVM;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.o, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributeTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributeTranslator2 implements TypeAttributeTranslator {

    /* JADX INFO: renamed from: a */
    public static final TypeAttributeTranslator2 f407a = new TypeAttributeTranslator2();

    @Override // p009A8.TypeAttributeTranslator
    /* JADX INFO: renamed from: a */
    public TypeAttributes2 mo396a(Annotations3 annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(annotations, "annotations");
        return annotations.isEmpty() ? TypeAttributes2.f335i.m411i() : TypeAttributes2.f335i.m410h(CollectionsJVM.m28616e(new AnnotationsTypeAttribute(annotations)));
    }
}
