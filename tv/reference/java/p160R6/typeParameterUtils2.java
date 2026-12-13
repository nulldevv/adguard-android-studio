package p160R6;

import java.util.List;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.TypeConstructor;
import p080I7.Variance;
import p169S6.Annotations3;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.c, reason: use source file name */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeParameterUtils2 implements TypeParameterDescriptor {

    /* JADX INFO: renamed from: e */
    public final TypeParameterDescriptor f5098e;

    /* JADX INFO: renamed from: i */
    public final DeclarationDescriptor f5099i;

    /* JADX INFO: renamed from: j */
    public final int f5100j;

    public typeParameterUtils2(TypeParameterDescriptor originalDescriptor, DeclarationDescriptor declarationDescriptor, int i9) {
        Intrinsics.m19859f(originalDescriptor, "originalDescriptor");
        Intrinsics.m19859f(declarationDescriptor, "declarationDescriptor");
        this.f5098e = originalDescriptor;
        this.f5099i = declarationDescriptor;
        this.f5100j = i9;
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo5791B() {
        return this.f5098e.mo5791B();
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return (R) this.f5098e.mo3422N(declarationDescriptorVisitor, d9);
    }

    @Override // p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        return this.f5099i;
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: e0 */
    public StorageManager mo5792e0() {
        return this.f5098e.mo5792e0();
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: f */
    public int mo5793f() {
        return this.f5100j + this.f5098e.mo5793f();
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        return this.f5098e.getAnnotations();
    }

    @Override // p160R6.Named2
    public Name2 getName() {
        return this.f5098e.getName();
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return this.f5098e.getSource();
    }

    @Override // p160R6.TypeParameterDescriptor
    public List<KotlinType2> getUpperBounds() {
        return this.f5098e.getUpperBounds();
    }

    @Override // p160R6.TypeParameterDescriptor, p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        return this.f5098e.mo1811h();
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: j0 */
    public boolean mo5794j0() {
        return true;
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: m */
    public Variance mo5795m() {
        return this.f5098e.mo5795m();
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo1936r() {
        return this.f5098e.mo1936r();
    }

    public String toString() {
        return this.f5098e + "[inner-copy]";
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo3423a() {
        TypeParameterDescriptor typeParameterDescriptorMo3423a = this.f5098e.mo3423a();
        Intrinsics.m19858e(typeParameterDescriptorMo3423a, "getOriginal(...)");
        return typeParameterDescriptorMo3423a;
    }
}
