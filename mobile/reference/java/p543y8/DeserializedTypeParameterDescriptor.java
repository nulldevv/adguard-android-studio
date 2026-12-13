package p543y8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.DeclarationDescriptor;
import p098J7.SourceElement;
import p098J7.SupertypeLoopChecker;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p128M7.AbstractLazyTypeParameterDescriptor;
import p313d8.C7973q;
import p313d8.C7975s;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p335f8.protoTypeTableUtil;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p522w8.NameResolverUtil;
import p522w8.ProtoEnumFlags;
import p522w8.TypeDeserializer2;
import p522w8.context6;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y8.m, reason: use source file name */
/* JADX INFO: compiled from: DeserializedTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: r */
    public final context6 f42235r;

    /* JADX INFO: renamed from: s */
    public final C7975s f42236s;

    /* JADX INFO: renamed from: t */
    public final DeserializedAnnotations f42237t;

    /* JADX INFO: renamed from: y8.m$a */
    /* JADX INFO: compiled from: DeserializedTypeParameterDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AnnotationDescriptor> invoke() {
            return _Collections.m28194Z0(DeserializedTypeParameterDescriptor.this.f42235r.m39677c().m39649d().mo15746j(DeserializedTypeParameterDescriptor.this.m40587L0(), DeserializedTypeParameterDescriptor.this.f42235r.m39681g()));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeParameterDescriptor(context6 c10, C7975s proto, int i10) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(proto, "proto");
        StorageManager storageManagerM39682h = c10.m39682h();
        DeclarationDescriptor declarationDescriptorM39679e = c10.m39679e();
        Annotations3 annotations3M7218b = Annotations3.f6132a.m7218b();
        Name2 name2M39716b = NameResolverUtil.m39716b(c10.m39681g(), proto.m27358N());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f41545a;
        C7975s.c cVarM27364T = proto.m27364T();
        Intrinsics3.m34266f(cVarM27364T, "getVariance(...)");
        super(storageManagerM39682h, declarationDescriptorM39679e, annotations3M7218b, name2M39716b, protoEnumFlags.m39586d(cVarM27364T), proto.m27359O(), i10, SourceElement.f5860a, SupertypeLoopChecker.a.f5865a);
        this.f42235r = c10;
        this.f42236s = proto;
        this.f42237t = new DeserializedAnnotations(c10.m39682h(), new a());
    }

    @Override // p128M7.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: I0 */
    public List<KotlinType2> mo7979I0() {
        List<C7973q> listM28705s = protoTypeTableUtil.m28705s(this.f42236s, this.f42235r.m39684j());
        if (listM28705s.isEmpty()) {
            return CollectionsJVM.m28616e(DescriptorUtils2.m37637j(this).m4001y());
        }
        TypeDeserializer2 typeDeserializer2M39683i = this.f42235r.m39683i();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28705s, 10));
        Iterator<T> it = listM28705s.iterator();
        while (it.hasNext()) {
            arrayList.add(typeDeserializer2M39683i.m39606q((C7973q) it.next()));
        }
        return arrayList;
    }

    @Override // p108K7.AnnotatedImpl, p108K7.Annotations2
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public DeserializedAnnotations getAnnotations() {
        return this.f42237t;
    }

    /* JADX INFO: renamed from: L0 */
    public final C7975s m40587L0() {
        return this.f42236s;
    }

    @Override // p128M7.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public Void mo7978H0(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
