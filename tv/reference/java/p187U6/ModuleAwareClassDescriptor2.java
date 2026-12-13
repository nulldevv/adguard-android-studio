package p187U6;

import p017B7.MemberScope3;
import p080I7.TypeSubstitution3;
import p089J7.KotlinTypeRefiner;
import p160R6.ClassDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.u, reason: use source file name */
/* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleAwareClassDescriptor2 {
    /* JADX INFO: renamed from: a */
    public static final MemberScope3 m6817a(ClassDescriptor classDescriptor, TypeSubstitution3 typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        Intrinsics.m19859f(typeSubstitution, "typeSubstitution");
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ModuleAwareClassDescriptor.f5835e.m6815a(classDescriptor, typeSubstitution, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: b */
    public static final MemberScope3 m6818b(ClassDescriptor classDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ModuleAwareClassDescriptor.f5835e.m6816b(classDescriptor, kotlinTypeRefiner);
    }
}
