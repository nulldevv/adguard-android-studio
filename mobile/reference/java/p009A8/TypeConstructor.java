package p009A8;

import java.util.Collection;
import java.util.List;
import p019B8.KotlinTypeRefiner;
import p049E8.InterfaceC0515m;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;

/* JADX INFO: renamed from: A8.h0, reason: use source file name */
/* JADX INFO: compiled from: TypeConstructor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeConstructor extends InterfaceC0515m {
    List<TypeParameterDescriptor> getParameters();

    /* JADX INFO: renamed from: o */
    KotlinBuiltIns mo287o();

    /* JADX INFO: renamed from: p */
    Collection<KotlinType2> mo288p();

    /* JADX INFO: renamed from: q */
    TypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: r */
    ClassifierDescriptor mo290r();

    /* JADX INFO: renamed from: s */
    boolean mo291s();
}
