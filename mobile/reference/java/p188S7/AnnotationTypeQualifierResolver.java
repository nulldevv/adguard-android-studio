package p188S7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p098J7.ClassDescriptor;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.MutableCollections;
import p368i8.FqName;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p434o8.C9869b;
import p434o8.C9877j;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.d, reason: use source file name */
/* JADX INFO: compiled from: AnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationTypeQualifierResolver extends AbstractAnnotationTypeQualifierResolver<AnnotationDescriptor> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnotationTypeQualifierResolver(JavaTypeEnhancementState javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        Intrinsics3.m34267g(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    @Override // p188S7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Iterable<String> mo10915b(AnnotationDescriptor annotationDescriptor, boolean z9) {
        Intrinsics3.m34267g(annotationDescriptor, "<this>");
        Map<Name2, AbstractC9874g<?>> mapMo7208a = annotationDescriptor.mo7208a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Name2, AbstractC9874g<?>> entry : mapMo7208a.entrySet()) {
            MutableCollections.m28640C(arrayList, (!z9 || Intrinsics3.m34262b(entry.getKey(), JvmAnnotationNames.f9408c)) ? m10946y(entry.getValue()) : Collections4.m28624m());
        }
        return arrayList;
    }

    @Override // p188S7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public FqName mo10922i(AnnotationDescriptor annotationDescriptor) {
        Intrinsics3.m34267g(annotationDescriptor, "<this>");
        return annotationDescriptor.mo7209d();
    }

    @Override // p188S7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Object mo10923j(AnnotationDescriptor annotationDescriptor) {
        Intrinsics3.m34267g(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM37636i = DescriptorUtils2.m37636i(annotationDescriptor);
        Intrinsics3.m34264d(classDescriptorM37636i);
        return classDescriptorM37636i;
    }

    @Override // p188S7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable<AnnotationDescriptor> mo10924k(AnnotationDescriptor annotationDescriptor) {
        Annotations3 annotations;
        Intrinsics3.m34267g(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM37636i = DescriptorUtils2.m37636i(annotationDescriptor);
        return (classDescriptorM37636i == null || (annotations = classDescriptorM37636i.getAnnotations()) == null) ? Collections4.m28624m() : annotations;
    }

    /* JADX INFO: renamed from: y */
    public final List<String> m10946y(AbstractC9874g<?> abstractC9874g) {
        if (!(abstractC9874g instanceof C9869b)) {
            return abstractC9874g instanceof C9877j ? CollectionsJVM.m28616e(((C9877j) abstractC9874g).m36806c().m29902f()) : Collections4.m28624m();
        }
        List<? extends AbstractC9874g<?>> listMo36799b = ((C9869b) abstractC9874g).mo36799b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo36799b.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList, m10946y((AbstractC9874g) it.next()));
        }
        return arrayList;
    }
}
