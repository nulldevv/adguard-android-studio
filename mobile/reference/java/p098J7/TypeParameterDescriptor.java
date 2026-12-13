package p098J7;

import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p009A8.Variance;
import p049E8.InterfaceC0516n;
import p553z8.StorageManager;

/* JADX INFO: renamed from: J7.g0, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeParameterDescriptor extends ClassifierDescriptor, InterfaceC0516n {
    /* JADX INFO: renamed from: D */
    boolean mo6907D();

    @Override // p098J7.ClassifierDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    TypeParameterDescriptor mo1426a();

    /* JADX INFO: renamed from: b0 */
    StorageManager mo6908b0();

    /* JADX INFO: renamed from: f */
    int mo6909f();

    /* JADX INFO: renamed from: g0 */
    boolean mo6910g0();

    List<KotlinType2> getUpperBounds();

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    TypeConstructor mo4437h();

    /* JADX INFO: renamed from: n */
    Variance mo6911n();
}
