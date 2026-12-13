package p457u7;

import java.util.Collection;
import p080I7.TypeConstructor;
import p089J7.KotlinTypeRefiner;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.MemberDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u7.d, reason: use source file name */
/* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorEquivalenceForOverrides {

    /* JADX INFO: renamed from: a */
    public static final DescriptorEquivalenceForOverrides f21014a = new DescriptorEquivalenceForOverrides();

    /* JADX INFO: renamed from: u7.d$a */
    /* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
    public static final class a extends Lambda implements Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f21015e = new a();

        public a() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: u7.d$b */
    /* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
    public static final class b extends Lambda implements Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CallableDescriptor f21016e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CallableDescriptor f21017i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
            super(2);
            this.f21016e = callableDescriptor;
            this.f21017i = callableDescriptor2;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            return Boolean.valueOf(Intrinsics.m19854a(declarationDescriptor, this.f21016e) && Intrinsics.m19854a(declarationDescriptor2, this.f21017i));
        }
    }

    /* JADX INFO: renamed from: u7.d$c */
    /* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
    public static final class c extends Lambda implements Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f21018e = new c();

        public c() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m25261c(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z9, boolean z10, boolean z11, KotlinTypeRefiner kotlinTypeRefiner, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i9 & 16) != 0) {
            z11 = false;
        }
        return descriptorEquivalenceForOverrides.m25265b(callableDescriptor, callableDescriptor2, z9, z12, z11, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25262d(boolean z9, CallableDescriptor a9, CallableDescriptor b9, TypeConstructor c9, TypeConstructor c10) {
        Intrinsics.m19859f(a9, "$a");
        Intrinsics.m19859f(b9, "$b");
        Intrinsics.m19859f(c9, "c1");
        Intrinsics.m19859f(c10, "c2");
        if (Intrinsics.m19854a(c9, c10)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo1837q = c9.mo1837q();
        ClassifierDescriptor classifierDescriptorMo1837q2 = c10.mo1837q();
        if ((classifierDescriptorMo1837q instanceof TypeParameterDescriptor) && (classifierDescriptorMo1837q2 instanceof TypeParameterDescriptor)) {
            return f21014a.m25269i((TypeParameterDescriptor) classifierDescriptorMo1837q, (TypeParameterDescriptor) classifierDescriptorMo1837q2, z9, new b(a9, b9));
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ boolean m25263g(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z9, boolean z10, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            z10 = true;
        }
        return descriptorEquivalenceForOverrides.m25267f(declarationDescriptor, declarationDescriptor2, z9, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m25264j(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, boolean z9, Function2 function2, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            function2 = c.f21018e;
        }
        return descriptorEquivalenceForOverrides.m25269i(typeParameterDescriptor, typeParameterDescriptor2, z9, function2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m25265b(CallableDescriptor a9, CallableDescriptor b9, boolean z9, boolean z10, boolean z11, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (Intrinsics.m19854a(a9, b9)) {
            return true;
        }
        if (!Intrinsics.m19854a(a9.getName(), b9.getName())) {
            return false;
        }
        if (z10 && (a9 instanceof MemberDescriptor) && (b9 instanceof MemberDescriptor) && ((MemberDescriptor) a9).mo1790I() != ((MemberDescriptor) b9).mo1790I()) {
            return false;
        }
        if ((Intrinsics.m19854a(a9.mo1806b(), b9.mo1806b()) && (!z9 || !Intrinsics.m19854a(m25271l(a9), m25271l(b9)))) || DescriptorUtils.m25297E(a9) || DescriptorUtils.m25297E(b9) || !m25270k(a9, b9, a.f21015e, z9)) {
            return false;
        }
        OverridingUtil overridingUtilM25365i = OverridingUtil.m25365i(kotlinTypeRefiner, new C7290c(z9, a9, b9));
        Intrinsics.m19858e(overridingUtilM25365i, "create(...)");
        OverridingUtil.i.a aVarM25397c = overridingUtilM25365i.m25381E(a9, b9, null, !z11).m25397c();
        OverridingUtil.i.a aVar = OverridingUtil.i.a.OVERRIDABLE;
        return aVarM25397c == aVar && overridingUtilM25365i.m25381E(b9, a9, null, z11 ^ true).m25397c() == aVar;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25266e(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        return Intrinsics.m19854a(classDescriptor.mo1811h(), classDescriptor2.mo1811h());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m25267f(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z9, boolean z10) {
        if ((declarationDescriptor instanceof ClassDescriptor) && (declarationDescriptor2 instanceof ClassDescriptor)) {
            return m25266e((ClassDescriptor) declarationDescriptor, (ClassDescriptor) declarationDescriptor2);
        }
        if ((declarationDescriptor instanceof TypeParameterDescriptor) && (declarationDescriptor2 instanceof TypeParameterDescriptor)) {
            return m25264j(this, (TypeParameterDescriptor) declarationDescriptor, (TypeParameterDescriptor) declarationDescriptor2, z9, null, 8, null);
        }
        if ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) {
            return m25261c(this, (CallableDescriptor) declarationDescriptor, (CallableDescriptor) declarationDescriptor2, z9, z10, false, KotlinTypeRefiner.a.f2460a, 16, null);
        }
        return ((declarationDescriptor instanceof PackageFragmentDescriptor) && (declarationDescriptor2 instanceof PackageFragmentDescriptor)) ? Intrinsics.m19854a(((PackageFragmentDescriptor) declarationDescriptor).mo5767d(), ((PackageFragmentDescriptor) declarationDescriptor2).mo5767d()) : Intrinsics.m19854a(declarationDescriptor, declarationDescriptor2);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m25268h(TypeParameterDescriptor a9, TypeParameterDescriptor b9, boolean z9) {
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        return m25264j(this, a9, b9, z9, null, 8, null);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m25269i(TypeParameterDescriptor a9, TypeParameterDescriptor b9, boolean z9, Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> equivalentCallables) {
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        Intrinsics.m19859f(equivalentCallables, "equivalentCallables");
        if (Intrinsics.m19854a(a9, b9)) {
            return true;
        }
        return !Intrinsics.m19854a(a9.mo1806b(), b9.mo1806b()) && m25270k(a9, b9, equivalentCallables, z9) && a9.mo5793f() == b9.mo5793f();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m25270k(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> function2, boolean z9) {
        DeclarationDescriptor declarationDescriptorMo1806b = declarationDescriptor.mo1806b();
        DeclarationDescriptor declarationDescriptorMo1806b2 = declarationDescriptor2.mo1806b();
        return ((declarationDescriptorMo1806b instanceof CallableMemberDescriptor) || (declarationDescriptorMo1806b2 instanceof CallableMemberDescriptor)) ? function2.mo26418invoke(declarationDescriptorMo1806b, declarationDescriptorMo1806b2).booleanValue() : m25263g(this, declarationDescriptorMo1806b, declarationDescriptorMo1806b2, z9, false, 8, null);
    }

    /* JADX INFO: renamed from: l */
    public final SourceElement m25271l(CallableDescriptor callableDescriptor) {
        while (callableDescriptor instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) callableDescriptor;
            if (callableMemberDescriptor.mo3439j() != CallableMemberDescriptor.a.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends CallableMemberDescriptor> collectionMo3434e = callableMemberDescriptor.mo3434e();
            Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
            callableDescriptor = (CallableMemberDescriptor) _Collections.m21888N0(collectionMo3434e);
            if (callableDescriptor == null) {
                return null;
            }
        }
        return callableDescriptor.getSource();
    }
}
