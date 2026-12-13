package p287d7;

import p160R6.ClassDescriptor;
import p327h7.InterfaceC5530g;
import p507z7.JavaDescriptorResolver;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d7.j, reason: use source file name */
/* JADX INFO: compiled from: ModuleClassResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleClassResolver2 implements ModuleClassResolver {

    /* JADX INFO: renamed from: a */
    public JavaDescriptorResolver f12188a;

    @Override // p287d7.ModuleClassResolver
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo14425a(InterfaceC5530g javaClass) {
        Intrinsics.m19859f(javaClass, "javaClass");
        return m14426b().m26399b(javaClass);
    }

    /* JADX INFO: renamed from: b */
    public final JavaDescriptorResolver m14426b() {
        JavaDescriptorResolver javaDescriptorResolver = this.f12188a;
        if (javaDescriptorResolver != null) {
            return javaDescriptorResolver;
        }
        Intrinsics.m19876w("resolver");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m14427c(JavaDescriptorResolver javaDescriptorResolver) {
        Intrinsics.m19859f(javaDescriptorResolver, "<set-?>");
        this.f12188a = javaDescriptorResolver;
    }
}
