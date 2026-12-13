package p062G7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p044E7.NameResolverUtil;
import p044E7.ProtoEnumFlags;
import p044E7.TypeDeserializer2;
import p044E7.context2;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p160R6.DeclarationDescriptor;
import p160R6.SourceElement;
import p160R6.SupertypeLoopChecker;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p187U6.AbstractLazyTypeParameterDescriptor;
import p367l7.C6543q;
import p367l7.C6545s;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6._Collections;
import p387n7.protoTypeTableUtil;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G7.m, reason: use source file name */
/* JADX INFO: compiled from: DeserializedTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: r */
    public final context2 f1636r;

    /* JADX INFO: renamed from: s */
    public final C6545s f1637s;

    /* JADX INFO: renamed from: t */
    public final DeserializedAnnotations f1638t;

    /* JADX INFO: renamed from: G7.m$a */
    /* JADX INFO: compiled from: DeserializedTypeParameterDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends AnnotationDescriptor> invoke() {
            return _Collections.m21902Z0(DeserializedTypeParameterDescriptor.this.f1636r.m1313c().m1285d().mo1250d(DeserializedTypeParameterDescriptor.this.m1941L0(), DeserializedTypeParameterDescriptor.this.f1636r.m1317g()));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeParameterDescriptor(context2 c9, C6545s proto, int i9) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(proto, "proto");
        StorageManager storageManagerM1318h = c9.m1318h();
        DeclarationDescriptor declarationDescriptorM1315e = c9.m1315e();
        Annotations3 annotations3M6144b = Annotations3.f5341b.m6144b();
        Name2 name2M1357b = NameResolverUtil.m1357b(c9.m1317g(), proto.m20971N());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f1003a;
        C6545s.c cVarM20977T = proto.m20977T();
        Intrinsics.m19858e(cVarM20977T, "getVariance(...)");
        super(storageManagerM1318h, declarationDescriptorM1315e, annotations3M6144b, name2M1357b, protoEnumFlags.m1205d(cVarM20977T), proto.m20972O(), i9, SourceElement.f5097a, SupertypeLoopChecker.a.f5102a);
        this.f1636r = c9;
        this.f1637s = proto;
        this.f1638t = new DeserializedAnnotations(c9.m1318h(), new a());
    }

    @Override // p187U6.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: I0 */
    public List<KotlinType2> mo1939I0() {
        List<C6543q> listM22406s = protoTypeTableUtil.m22406s(this.f1637s, this.f1636r.m1320j());
        if (listM22406s.isEmpty()) {
            return CollectionsJVM.m22317e(DescriptorUtils2.m26262j(this).m4942y());
        }
        TypeDeserializer2 typeDeserializer2M1319i = this.f1636r.m1319i();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22406s, 10));
        Iterator<T> it = listM22406s.iterator();
        while (it.hasNext()) {
            arrayList.add(typeDeserializer2M1319i.m1225q((C6543q) it.next()));
        }
        return arrayList;
    }

    @Override // p169S6.AnnotatedImpl, p169S6.Annotations2
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public DeserializedAnnotations getAnnotations() {
        return this.f1638t;
    }

    /* JADX INFO: renamed from: L0 */
    public final C6545s m1941L0() {
        return this.f1637s;
    }

    @Override // p187U6.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public Void mo1938H0(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
