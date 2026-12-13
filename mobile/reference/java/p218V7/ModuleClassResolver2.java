package p218V7;

import p098J7.ClassDescriptor;
import p258Z7.InterfaceC2681g;
import p467r8.JavaDescriptorResolver;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: V7.j, reason: use source file name */
/* JADX INFO: compiled from: ModuleClassResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleClassResolver2 implements ModuleClassResolver {

    /* JADX INFO: renamed from: a */
    public JavaDescriptorResolver f11298a;

    @Override // p218V7.ModuleClassResolver
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo12765a(InterfaceC2681g javaClass) {
        Intrinsics3.m34267g(javaClass, "javaClass");
        return m12766b().m37794b(javaClass);
    }

    /* JADX INFO: renamed from: b */
    public final JavaDescriptorResolver m12766b() {
        JavaDescriptorResolver javaDescriptorResolver = this.f11298a;
        if (javaDescriptorResolver != null) {
            return javaDescriptorResolver;
        }
        Intrinsics3.m34284x("resolver");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m12767c(JavaDescriptorResolver javaDescriptorResolver) {
        Intrinsics3.m34267g(javaDescriptorResolver, "<set-?>");
        this.f11298a = javaDescriptorResolver;
    }
}
