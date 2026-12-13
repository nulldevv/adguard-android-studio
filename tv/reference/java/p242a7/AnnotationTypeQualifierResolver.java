package p242a7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p160R6.ClassDescriptor;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.MutableCollections;
import p417q7.FqName;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p477w7.C7379b;
import p477w7.C7387j;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.d, reason: use source file name */
/* JADX INFO: compiled from: AnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationTypeQualifierResolver extends AbstractAnnotationTypeQualifierResolver<AnnotationDescriptor> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnotationTypeQualifierResolver(JavaTypeEnhancementState javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        Intrinsics.m19859f(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    @Override // p242a7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Iterable<String> mo8786b(AnnotationDescriptor annotationDescriptor, boolean z9) {
        Intrinsics.m19859f(annotationDescriptor, "<this>");
        Map<Name2, AbstractC7384g<?>> mapMo6136a = annotationDescriptor.mo6136a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Name2, AbstractC7384g<?>> entry : mapMo6136a.entrySet()) {
            MutableCollections.m22341C(arrayList, (!z9 || Intrinsics.m19854a(entry.getKey(), JvmAnnotationNames.f6972c)) ? m8817y(entry.getValue()) : Collections5.m22325m());
        }
        return arrayList;
    }

    @Override // p242a7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public FqName mo8793i(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.m19859f(annotationDescriptor, "<this>");
        return annotationDescriptor.mo6137d();
    }

    @Override // p242a7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Object mo8794j(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.m19859f(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM26261i = DescriptorUtils2.m26261i(annotationDescriptor);
        Intrinsics.m19856c(classDescriptorM26261i);
        return classDescriptorM26261i;
    }

    @Override // p242a7.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable<AnnotationDescriptor> mo8795k(AnnotationDescriptor annotationDescriptor) {
        Annotations3 annotations;
        Intrinsics.m19859f(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM26261i = DescriptorUtils2.m26261i(annotationDescriptor);
        return (classDescriptorM26261i == null || (annotations = classDescriptorM26261i.getAnnotations()) == null) ? Collections5.m22325m() : annotations;
    }

    /* JADX INFO: renamed from: y */
    public final List<String> m8817y(AbstractC7384g<?> abstractC7384g) {
        if (!(abstractC7384g instanceof C7379b)) {
            return abstractC7384g instanceof C7387j ? CollectionsJVM.m22317e(((C7387j) abstractC7384g).m25663c().m23599g()) : Collections5.m22325m();
        }
        List<? extends AbstractC7384g<?>> listMo25656b = ((C7379b) abstractC7384g).mo25656b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo25656b.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList, m8817y((AbstractC7384g) it.next()));
        }
        return arrayList;
    }
}
