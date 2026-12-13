package p089J7;

import java.util.Collection;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p080I7.AbstractTypeRefiner;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p116M7.InterfaceC1000i;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.ModuleDescriptor;
import p417q7.ClassId;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.g, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinTypeRefiner extends AbstractTypeRefiner {

    /* JADX INFO: renamed from: J7.g$a */
    /* JADX INFO: compiled from: KotlinTypeRefiner.kt */
    public static final class a extends KotlinTypeRefiner {

        /* JADX INFO: renamed from: a */
        public static final a f2460a = new a();

        @Override // p089J7.KotlinTypeRefiner
        /* JADX INFO: renamed from: b */
        public ClassDescriptor mo3050b(ClassId classId) {
            Intrinsics.m19859f(classId, "classId");
            return null;
        }

        @Override // p089J7.KotlinTypeRefiner
        /* JADX INFO: renamed from: c */
        public <S extends MemberScope3> S mo3051c(ClassDescriptor classDescriptor, InterfaceC0107a<? extends S> compute) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            Intrinsics.m19859f(compute, "compute");
            return compute.invoke();
        }

        @Override // p089J7.KotlinTypeRefiner
        /* JADX INFO: renamed from: d */
        public boolean mo3052d(ModuleDescriptor moduleDescriptor) {
            Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // p089J7.KotlinTypeRefiner
        /* JADX INFO: renamed from: e */
        public boolean mo3053e(TypeConstructor typeConstructor) {
            Intrinsics.m19859f(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // p089J7.KotlinTypeRefiner
        /* JADX INFO: renamed from: g */
        public Collection<KotlinType2> mo3055g(ClassDescriptor classDescriptor) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            Collection<KotlinType2> collectionMo2520o = classDescriptor.mo1811h().mo2520o();
            Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
            return collectionMo2520o;
        }

        @Override // p080I7.AbstractTypeRefiner
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public KotlinType2 mo2713a(InterfaceC1000i type) {
            Intrinsics.m19859f(type, "type");
            return (KotlinType2) type;
        }

        @Override // p089J7.KotlinTypeRefiner
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor mo3054f(DeclarationDescriptor descriptor) {
            Intrinsics.m19859f(descriptor, "descriptor");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract ClassDescriptor mo3050b(ClassId classId);

    /* JADX INFO: renamed from: c */
    public abstract <S extends MemberScope3> S mo3051c(ClassDescriptor classDescriptor, InterfaceC0107a<? extends S> interfaceC0107a);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo3052d(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo3053e(TypeConstructor typeConstructor);

    /* JADX INFO: renamed from: f */
    public abstract ClassifierDescriptor mo3054f(DeclarationDescriptor declarationDescriptor);

    /* JADX INFO: renamed from: g */
    public abstract Collection<KotlinType2> mo3055g(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: h */
    public abstract KotlinType2 mo2713a(InterfaceC1000i interfaceC1000i);
}
