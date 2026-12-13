package p188S7;

import java.util.List;
import p009A8.KotlinType2;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.ValueParameterDescriptor;
import p208U7.JavaClassDescriptor;
import p208U7.JavaMethodDescriptor;
import p284b8.methodSignatureMapping2;
import p284b8.methodSignatureMapping4;
import p323e7.Tuples;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.ExternalOverridabilityCondition;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.t, reason: use source file name */
/* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: a */
    public static final a f9519a = new a(null);

    /* JADX INFO: renamed from: S7.t$a */
    /* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final boolean m11001a(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor) {
            Intrinsics3.m34267g(superDescriptor, "superDescriptor");
            Intrinsics3.m34267g(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof JavaMethodDescriptor) && (superDescriptor instanceof FunctionDescriptor)) {
                JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
                javaMethodDescriptor.mo1444i().size();
                FunctionDescriptor functionDescriptor = (FunctionDescriptor) superDescriptor;
                functionDescriptor.mo1444i().size();
                List<ValueParameterDescriptor> listMo1444i = javaMethodDescriptor.mo1426a().mo1444i();
                Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
                List<ValueParameterDescriptor> listMo1444i2 = functionDescriptor.mo7899H0().mo1444i();
                Intrinsics3.m34266f(listMo1444i2, "getValueParameters(...)");
                for (Tuples tuples : _Collections.m28210h1(listMo1444i, listMo1444i2)) {
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) tuples.m27664a();
                    ValueParameterDescriptor valueParameterDescriptor2 = (ValueParameterDescriptor) tuples.m27665b();
                    Intrinsics3.m34264d(valueParameterDescriptor);
                    boolean z9 = m11003c((FunctionDescriptor) subDescriptor, valueParameterDescriptor) instanceof methodSignatureMapping2.d;
                    Intrinsics3.m34264d(valueParameterDescriptor2);
                    if (z9 != (m11003c(functionDescriptor, valueParameterDescriptor2) instanceof methodSignatureMapping2.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m11002b(FunctionDescriptor functionDescriptor) {
            if (functionDescriptor.mo1444i().size() != 1) {
                return false;
            }
            DeclarationDescriptor declarationDescriptorMo1427b = functionDescriptor.mo1427b();
            ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
            if (classDescriptor == null) {
                return false;
            }
            List<ValueParameterDescriptor> listMo1444i = functionDescriptor.mo1444i();
            Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorMo290r = ((ValueParameterDescriptor) _Collections.m28179M0(listMo1444i)).getType().mo253J0().mo290r();
            ClassDescriptor classDescriptor2 = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
            return classDescriptor2 != null && KotlinBuiltIns.m3950r0(classDescriptor) && Intrinsics3.m34262b(DescriptorUtils2.m37639l(classDescriptor), DescriptorUtils2.m37639l(classDescriptor2));
        }

        /* JADX INFO: renamed from: c */
        public final methodSignatureMapping2 m11003c(FunctionDescriptor functionDescriptor, ValueParameterDescriptor valueParameterDescriptor) {
            if (methodSignatureMapping4.m15872e(functionDescriptor) || m11002b(functionDescriptor)) {
                KotlinType2 type = valueParameterDescriptor.getType();
                Intrinsics3.m34266f(type, "getType(...)");
                return methodSignatureMapping4.m15874g(TypeUtils2.m3316w(type));
            }
            KotlinType2 type2 = valueParameterDescriptor.getType();
            Intrinsics3.m34266f(type2, "getType(...)");
            return methodSignatureMapping4.m15874g(type2);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // p412m8.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.a mo10976a() {
        return ExternalOverridabilityCondition.a.CONFLICTS_ONLY;
    }

    @Override // p412m8.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.b mo10977b(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(superDescriptor, "superDescriptor");
        Intrinsics3.m34267g(subDescriptor, "subDescriptor");
        if (m11000c(superDescriptor, subDescriptor, classDescriptor)) {
            return ExternalOverridabilityCondition.b.INCOMPATIBLE;
        }
        return f9519a.m11001a(superDescriptor, subDescriptor) ? ExternalOverridabilityCondition.b.INCOMPATIBLE : ExternalOverridabilityCondition.b.UNKNOWN;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11000c(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && !KotlinBuiltIns.m3939g0(callableDescriptor2)) {
            specialBuiltinMembers3 specialbuiltinmembers3 = specialBuiltinMembers3.f9491o;
            FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor2;
            Name2 name = functionDescriptor.getName();
            Intrinsics3.m34266f(name, "getName(...)");
            if (!specialbuiltinmembers3.m10955l(name)) {
                SpecialGenericSignatures.a aVar = SpecialGenericSignatures.f9457a;
                Name2 name2 = functionDescriptor.getName();
                Intrinsics3.m34266f(name2, "getName(...)");
                if (!aVar.m10903k(name2)) {
                    return false;
                }
            }
            CallableMemberDescriptor callableMemberDescriptorM10878e = specialBuiltinMembers.m10878e((CallableMemberDescriptor) callableDescriptor);
            boolean z9 = callableDescriptor instanceof FunctionDescriptor;
            FunctionDescriptor functionDescriptor2 = z9 ? (FunctionDescriptor) callableDescriptor : null;
            if ((!(functionDescriptor2 != null && functionDescriptor.mo6994q0() == functionDescriptor2.mo6994q0())) && (callableMemberDescriptorM10878e == null || !functionDescriptor.mo6994q0())) {
                return true;
            }
            if ((classDescriptor instanceof JavaClassDescriptor) && functionDescriptor.mo6993Y() == null && callableMemberDescriptorM10878e != null && !specialBuiltinMembers.m10879f(classDescriptor, callableMemberDescriptorM10878e)) {
                if ((callableMemberDescriptorM10878e instanceof FunctionDescriptor) && z9 && specialBuiltinMembers3.m10952k((FunctionDescriptor) callableMemberDescriptorM10878e) != null) {
                    String strM15870c = methodSignatureMapping4.m15870c(functionDescriptor, false, false, 2, null);
                    FunctionDescriptor functionDescriptorMo7899H0 = ((FunctionDescriptor) callableDescriptor).mo7899H0();
                    Intrinsics3.m34266f(functionDescriptorMo7899H0, "getOriginal(...)");
                    if (Intrinsics3.m34262b(strM15870c, methodSignatureMapping4.m15870c(functionDescriptorMo7899H0, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
