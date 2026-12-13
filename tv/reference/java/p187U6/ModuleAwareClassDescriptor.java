package p187U6;

import p017B7.MemberScope3;
import p080I7.TypeSubstitution3;
import p089J7.KotlinTypeRefiner;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.t, reason: use source file name */
/* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ModuleAwareClassDescriptor implements ClassDescriptor {

    /* JADX INFO: renamed from: e */
    public static final a f5835e = new a(null);

    /* JADX INFO: renamed from: U6.t$a */
    /* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final MemberScope3 m6815a(ClassDescriptor classDescriptor, TypeSubstitution3 typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope3 memberScope3Mo3391E;
            Intrinsics.m19859f(classDescriptor, "<this>");
            Intrinsics.m19859f(typeSubstitution, "typeSubstitution");
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScope3Mo3391E = moduleAwareClassDescriptor.mo3391E(typeSubstitution, kotlinTypeRefiner)) != null) {
                return memberScope3Mo3391E;
            }
            MemberScope3 memberScope3Mo5797D = classDescriptor.mo5797D(typeSubstitution);
            Intrinsics.m19858e(memberScope3Mo5797D, "getMemberScope(...)");
            return memberScope3Mo5797D;
        }

        /* JADX INFO: renamed from: b */
        public final MemberScope3 m6816b(ClassDescriptor classDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope3 memberScope3Mo1815n0;
            Intrinsics.m19859f(classDescriptor, "<this>");
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScope3Mo1815n0 = moduleAwareClassDescriptor.mo1815n0(kotlinTypeRefiner)) != null) {
                return memberScope3Mo1815n0;
            }
            MemberScope3 memberScope3Mo5796B0 = classDescriptor.mo5796B0();
            Intrinsics.m19858e(memberScope3Mo5796B0, "getUnsubstitutedMemberScope(...)");
            return memberScope3Mo5796B0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: E */
    public abstract MemberScope3 mo3391E(TypeSubstitution3 typeSubstitution3, KotlinTypeRefiner kotlinTypeRefiner);

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo3423a() {
        return mo3423a();
    }

    /* JADX INFO: renamed from: n0 */
    public abstract MemberScope3 mo1815n0(KotlinTypeRefiner kotlinTypeRefiner);

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ DeclarationDescriptor mo3423a() {
        return mo3423a();
    }
}
