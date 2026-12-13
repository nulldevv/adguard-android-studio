package p019B8;

import java.util.Collection;
import p009A8.AbstractTypeRefiner;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p049E8.InterfaceC0511i;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.ModuleDescriptor;
import p368i8.ClassId;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.g, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinTypeRefiner extends AbstractTypeRefiner {

    /* JADX INFO: renamed from: B8.g$a */
    /* JADX INFO: compiled from: KotlinTypeRefiner.kt */
    public static final class a extends KotlinTypeRefiner {

        /* JADX INFO: renamed from: a */
        public static final a f562a = new a();

        @Override // p019B8.KotlinTypeRefiner
        /* JADX INFO: renamed from: b */
        public ClassDescriptor mo864b(ClassId classId) {
            Intrinsics3.m34267g(classId, "classId");
            return null;
        }

        @Override // p019B8.KotlinTypeRefiner
        /* JADX INFO: renamed from: c */
        public <S extends MemberScope3> S mo865c(ClassDescriptor classDescriptor, InterfaceC10177a<? extends S> compute) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            Intrinsics3.m34267g(compute, "compute");
            return compute.invoke();
        }

        @Override // p019B8.KotlinTypeRefiner
        /* JADX INFO: renamed from: d */
        public boolean mo866d(ModuleDescriptor moduleDescriptor) {
            Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // p019B8.KotlinTypeRefiner
        /* JADX INFO: renamed from: e */
        public boolean mo867e(TypeConstructor typeConstructor) {
            Intrinsics3.m34267g(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // p019B8.KotlinTypeRefiner
        /* JADX INFO: renamed from: g */
        public Collection<KotlinType2> mo869g(ClassDescriptor classDescriptor) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            Collection<KotlinType2> collectionMo288p = classDescriptor.mo4437h().mo288p();
            Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
            return collectionMo288p;
        }

        @Override // p009A8.AbstractTypeRefiner
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public KotlinType2 mo486a(InterfaceC0511i type) {
            Intrinsics3.m34267g(type, "type");
            return (KotlinType2) type;
        }

        @Override // p019B8.KotlinTypeRefiner
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor mo868f(DeclarationDescriptor descriptor) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract ClassDescriptor mo864b(ClassId classId);

    /* JADX INFO: renamed from: c */
    public abstract <S extends MemberScope3> S mo865c(ClassDescriptor classDescriptor, InterfaceC10177a<? extends S> interfaceC10177a);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo866d(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo867e(TypeConstructor typeConstructor);

    /* JADX INFO: renamed from: f */
    public abstract ClassifierDescriptor mo868f(DeclarationDescriptor declarationDescriptor);

    /* JADX INFO: renamed from: g */
    public abstract Collection<KotlinType2> mo869g(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: h */
    public abstract KotlinType2 mo486a(InterfaceC0511i interfaceC0511i);
}
