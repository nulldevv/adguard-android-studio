package p128M7;

import p009A8.TypeSubstitution3;
import p019B8.KotlinTypeRefiner;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.t, reason: use source file name */
/* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ModuleAwareClassDescriptor implements ClassDescriptor {

    /* JADX INFO: renamed from: e */
    public static final a f7032e = new a(null);

    /* JADX INFO: renamed from: M7.t$a */
    /* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final MemberScope3 m8123a(ClassDescriptor classDescriptor, TypeSubstitution3 typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope3 memberScope3Mo1393G;
            Intrinsics3.m34267g(classDescriptor, "<this>");
            Intrinsics3.m34267g(typeSubstitution, "typeSubstitution");
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScope3Mo1393G = moduleAwareClassDescriptor.mo1393G(typeSubstitution, kotlinTypeRefiner)) != null) {
                return memberScope3Mo1393G;
            }
            MemberScope3 memberScope3Mo6916x = classDescriptor.mo6916x(typeSubstitution);
            Intrinsics3.m34266f(memberScope3Mo6916x, "getMemberScope(...)");
            return memberScope3Mo6916x;
        }

        /* JADX INFO: renamed from: b */
        public final MemberScope3 m8124b(ClassDescriptor classDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope3 memberScope3Mo4442u0;
            Intrinsics3.m34267g(classDescriptor, "<this>");
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScope3Mo4442u0 = moduleAwareClassDescriptor.mo4442u0(kotlinTypeRefiner)) != null) {
                return memberScope3Mo4442u0;
            }
            MemberScope3 memberScope3Mo6917x0 = classDescriptor.mo6917x0();
            Intrinsics3.m34266f(memberScope3Mo6917x0, "getUnsubstitutedMemberScope(...)");
            return memberScope3Mo6917x0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: G */
    public abstract MemberScope3 mo1393G(TypeSubstitution3 typeSubstitution3, KotlinTypeRefiner kotlinTypeRefiner);

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo1426a() {
        return mo1426a();
    }

    /* JADX INFO: renamed from: u0 */
    public abstract MemberScope3 mo4442u0(KotlinTypeRefiner kotlinTypeRefiner);

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ DeclarationDescriptor mo1426a() {
        return mo1426a();
    }
}
