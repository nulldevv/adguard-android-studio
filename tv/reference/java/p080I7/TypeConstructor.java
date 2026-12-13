package p080I7;

import java.util.Collection;
import java.util.List;
import p089J7.KotlinTypeRefiner;
import p116M7.InterfaceC1004m;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;

/* JADX INFO: renamed from: I7.h0, reason: use source file name */
/* JADX INFO: compiled from: TypeConstructor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeConstructor extends InterfaceC1004m {
    List<TypeParameterDescriptor> getParameters();

    /* JADX INFO: renamed from: n */
    KotlinBuiltIns mo2519n();

    /* JADX INFO: renamed from: o */
    Collection<KotlinType2> mo2520o();

    /* JADX INFO: renamed from: p */
    TypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: q */
    ClassifierDescriptor mo1837q();

    /* JADX INFO: renamed from: r */
    boolean mo1838r();
}
