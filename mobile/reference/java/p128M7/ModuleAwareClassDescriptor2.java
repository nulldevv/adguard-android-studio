package p128M7;

import p009A8.TypeSubstitution3;
import p019B8.KotlinTypeRefiner;
import p098J7.ClassDescriptor;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.u, reason: use source file name */
/* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModuleAwareClassDescriptor2 {
    /* JADX INFO: renamed from: a */
    public static final MemberScope3 m8125a(ClassDescriptor classDescriptor, TypeSubstitution3 typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        Intrinsics3.m34267g(typeSubstitution, "typeSubstitution");
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ModuleAwareClassDescriptor.f7032e.m8123a(classDescriptor, typeSubstitution, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: b */
    public static final MemberScope3 m8126b(ClassDescriptor classDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ModuleAwareClassDescriptor.f7032e.m8124b(classDescriptor, kotlinTypeRefiner);
    }
}
