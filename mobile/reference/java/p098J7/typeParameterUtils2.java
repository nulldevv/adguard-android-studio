package p098J7;

import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.TypeConstructor;
import p009A8.Variance;
import p108K7.Annotations3;
import p368i8.Name2;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.c, reason: use source file name */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeParameterUtils2 implements TypeParameterDescriptor {

    /* JADX INFO: renamed from: e */
    public final TypeParameterDescriptor f5861e;

    /* JADX INFO: renamed from: i */
    public final DeclarationDescriptor f5862i;

    /* JADX INFO: renamed from: j */
    public final int f5863j;

    public typeParameterUtils2(TypeParameterDescriptor originalDescriptor, DeclarationDescriptor declarationDescriptor, int i10) {
        Intrinsics3.m34267g(originalDescriptor, "originalDescriptor");
        Intrinsics3.m34267g(declarationDescriptor, "declarationDescriptor");
        this.f5861e = originalDescriptor;
        this.f5862i = declarationDescriptor;
        this.f5863j = i10;
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: D */
    public boolean mo6907D() {
        return this.f5861e.mo6907D();
    }

    @Override // p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        return this.f5862i;
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: b0 */
    public StorageManager mo6908b0() {
        return this.f5861e.mo6908b0();
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: f */
    public int mo6909f() {
        return this.f5863j + this.f5861e.mo6909f();
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: g0 */
    public boolean mo6910g0() {
        return true;
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        return this.f5861e.getAnnotations();
    }

    @Override // p098J7.Named2
    public Name2 getName() {
        return this.f5861e.getName();
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return this.f5861e.getSource();
    }

    @Override // p098J7.TypeParameterDescriptor
    public List<KotlinType2> getUpperBounds() {
        return this.f5861e.getUpperBounds();
    }

    @Override // p098J7.TypeParameterDescriptor, p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        return this.f5861e.mo4437h();
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: n */
    public Variance mo6911n() {
        return this.f5861e.mo6911n();
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return (R) this.f5861e.mo1432p0(declarationDescriptorVisitor, d10);
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo6912r() {
        return this.f5861e.mo6912r();
    }

    public String toString() {
        return this.f5861e + "[inner-copy]";
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo1426a() {
        TypeParameterDescriptor typeParameterDescriptorMo1426a = this.f5861e.mo1426a();
        Intrinsics3.m34266f(typeParameterDescriptorMo1426a, "getOriginal(...)");
        return typeParameterDescriptorMo1426a;
    }
}
