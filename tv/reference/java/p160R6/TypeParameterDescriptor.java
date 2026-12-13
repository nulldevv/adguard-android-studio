package p160R6;

import java.util.List;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p080I7.Variance;
import p116M7.InterfaceC1005n;

/* JADX INFO: renamed from: R6.g0, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeParameterDescriptor extends ClassifierDescriptor, InterfaceC1005n {
    /* JADX INFO: renamed from: B */
    boolean mo5791B();

    @Override // p160R6.ClassifierDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    TypeParameterDescriptor mo3423a();

    /* JADX INFO: renamed from: e0 */
    StorageManager mo5792e0();

    /* JADX INFO: renamed from: f */
    int mo5793f();

    List<KotlinType2> getUpperBounds();

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    TypeConstructor mo1811h();

    /* JADX INFO: renamed from: j0 */
    boolean mo5794j0();

    /* JADX INFO: renamed from: m */
    Variance mo5795m();
}
