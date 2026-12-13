package p412m8;

import java.util.Collection;
import p009A8.TypeConstructor;
import p019B8.KotlinTypeRefiner;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.MemberDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p334f7._Collections;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m8.d, reason: use source file name */
/* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorEquivalenceForOverrides {

    /* JADX INFO: renamed from: a */
    public static final DescriptorEquivalenceForOverrides f37440a = new DescriptorEquivalenceForOverrides();

    /* JADX INFO: renamed from: m8.d$a */
    /* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
    public static final class a extends Lambda implements Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f37441e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: m8.d$b */
    /* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
    public static final class b extends Lambda implements Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CallableDescriptor f37442e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CallableDescriptor f37443i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
            super(2);
            this.f37442e = callableDescriptor;
            this.f37443i = callableDescriptor2;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            return Boolean.valueOf(Intrinsics3.m34262b(declarationDescriptor, this.f37442e) && Intrinsics3.m34262b(declarationDescriptor2, this.f37443i));
        }
    }

    /* JADX INFO: renamed from: m8.d$c */
    /* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
    public static final class c extends Lambda implements Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f37444e = new c();

        public c() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m35134c(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z9, boolean z10, boolean z11, KotlinTypeRefiner kotlinTypeRefiner, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        return descriptorEquivalenceForOverrides.m35138b(callableDescriptor, callableDescriptor2, z9, z12, z11, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m35135d(boolean z9, CallableDescriptor a10, CallableDescriptor b10, TypeConstructor c10, TypeConstructor c11) {
        Intrinsics3.m34267g(a10, "$a");
        Intrinsics3.m34267g(b10, "$b");
        Intrinsics3.m34267g(c10, "c1");
        Intrinsics3.m34267g(c11, "c2");
        if (Intrinsics3.m34262b(c10, c11)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo290r = c10.mo290r();
        ClassifierDescriptor classifierDescriptorMo290r2 = c11.mo290r();
        if ((classifierDescriptorMo290r instanceof TypeParameterDescriptor) && (classifierDescriptorMo290r2 instanceof TypeParameterDescriptor)) {
            return f37440a.m35142i((TypeParameterDescriptor) classifierDescriptorMo290r, (TypeParameterDescriptor) classifierDescriptorMo290r2, z9, new b(a10, b10));
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ boolean m35136g(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z9, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return descriptorEquivalenceForOverrides.m35140f(declarationDescriptor, declarationDescriptor2, z9, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m35137j(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, boolean z9, Function2 function2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function2 = c.f37444e;
        }
        return descriptorEquivalenceForOverrides.m35142i(typeParameterDescriptor, typeParameterDescriptor2, z9, function2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m35138b(CallableDescriptor a10, CallableDescriptor b10, boolean z9, boolean z10, boolean z11, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (Intrinsics3.m34262b(a10, b10)) {
            return true;
        }
        if (!Intrinsics3.m34262b(a10.getName(), b10.getName())) {
            return false;
        }
        if (z10 && (a10 instanceof MemberDescriptor) && (b10 instanceof MemberDescriptor) && ((MemberDescriptor) a10).mo1436J() != ((MemberDescriptor) b10).mo1436J()) {
            return false;
        }
        if ((Intrinsics3.m34262b(a10.mo1427b(), b10.mo1427b()) && (!z9 || !Intrinsics3.m34262b(m35144l(a10), m35144l(b10)))) || DescriptorUtils.m35170E(a10) || DescriptorUtils.m35170E(b10) || !m35143k(a10, b10, a.f37441e, z9)) {
            return false;
        }
        OverridingUtil overridingUtilM35238i = OverridingUtil.m35238i(kotlinTypeRefiner, new C9628c(z9, a10, b10));
        Intrinsics3.m34266f(overridingUtilM35238i, "create(...)");
        OverridingUtil.i.a aVarM35270c = overridingUtilM35238i.m35254E(a10, b10, null, !z11).m35270c();
        OverridingUtil.i.a aVar = OverridingUtil.i.a.OVERRIDABLE;
        return aVarM35270c == aVar && overridingUtilM35238i.m35254E(b10, a10, null, z11 ^ true).m35270c() == aVar;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m35139e(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        return Intrinsics3.m34262b(classDescriptor.mo4437h(), classDescriptor2.mo4437h());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m35140f(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z9, boolean z10) {
        if ((declarationDescriptor instanceof ClassDescriptor) && (declarationDescriptor2 instanceof ClassDescriptor)) {
            return m35139e((ClassDescriptor) declarationDescriptor, (ClassDescriptor) declarationDescriptor2);
        }
        if ((declarationDescriptor instanceof TypeParameterDescriptor) && (declarationDescriptor2 instanceof TypeParameterDescriptor)) {
            return m35137j(this, (TypeParameterDescriptor) declarationDescriptor, (TypeParameterDescriptor) declarationDescriptor2, z9, null, 8, null);
        }
        if ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) {
            return m35134c(this, (CallableDescriptor) declarationDescriptor, (CallableDescriptor) declarationDescriptor2, z9, z10, false, KotlinTypeRefiner.a.f562a, 16, null);
        }
        return ((declarationDescriptor instanceof PackageFragmentDescriptor) && (declarationDescriptor2 instanceof PackageFragmentDescriptor)) ? Intrinsics3.m34262b(((PackageFragmentDescriptor) declarationDescriptor).mo6879d(), ((PackageFragmentDescriptor) declarationDescriptor2).mo6879d()) : Intrinsics3.m34262b(declarationDescriptor, declarationDescriptor2);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m35141h(TypeParameterDescriptor a10, TypeParameterDescriptor b10, boolean z9) {
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        return m35137j(this, a10, b10, z9, null, 8, null);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m35142i(TypeParameterDescriptor a10, TypeParameterDescriptor b10, boolean z9, Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> equivalentCallables) {
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        Intrinsics3.m34267g(equivalentCallables, "equivalentCallables");
        if (Intrinsics3.m34262b(a10, b10)) {
            return true;
        }
        return !Intrinsics3.m34262b(a10.mo1427b(), b10.mo1427b()) && m35143k(a10, b10, equivalentCallables, z9) && a10.mo6909f() == b10.mo6909f();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m35143k(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> function2, boolean z9) {
        DeclarationDescriptor declarationDescriptorMo1427b = declarationDescriptor.mo1427b();
        DeclarationDescriptor declarationDescriptorMo1427b2 = declarationDescriptor2.mo1427b();
        return ((declarationDescriptorMo1427b instanceof CallableMemberDescriptor) || (declarationDescriptorMo1427b2 instanceof CallableMemberDescriptor)) ? function2.mo40893invoke(declarationDescriptorMo1427b, declarationDescriptorMo1427b2).booleanValue() : m35136g(this, declarationDescriptorMo1427b, declarationDescriptorMo1427b2, z9, false, 8, null);
    }

    /* JADX INFO: renamed from: l */
    public final SourceElement m35144l(CallableDescriptor callableDescriptor) {
        while (callableDescriptor instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) callableDescriptor;
            if (callableMemberDescriptor.mo1446j() != CallableMemberDescriptor.a.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends CallableMemberDescriptor> collectionMo1441e = callableMemberDescriptor.mo1441e();
            Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
            callableDescriptor = (CallableMemberDescriptor) _Collections.m28180N0(collectionMo1441e);
            if (callableDescriptor == null) {
                return null;
            }
        }
        return callableDescriptor.getSource();
    }
}
