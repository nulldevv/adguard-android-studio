package p242a7;

import java.util.List;
import p080I7.KotlinType2;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.ValueParameterDescriptor;
import p266c7.JavaClassDescriptor;
import p266c7.JavaMethodDescriptor;
import p347j7.methodSignatureMapping2;
import p347j7.methodSignatureMapping4;
import p376m6.Tuples;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.ExternalOverridabilityCondition;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.t, reason: use source file name */
/* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: a */
    public static final a f7083a = new a(null);

    /* JADX INFO: renamed from: a7.t$a */
    /* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final boolean m8872a(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor) {
            Intrinsics.m19859f(superDescriptor, "superDescriptor");
            Intrinsics.m19859f(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof JavaMethodDescriptor) && (superDescriptor instanceof FunctionDescriptor)) {
                JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
                javaMethodDescriptor.mo3437i().size();
                FunctionDescriptor functionDescriptor = (FunctionDescriptor) superDescriptor;
                functionDescriptor.mo3437i().size();
                List<ValueParameterDescriptor> listMo3437i = javaMethodDescriptor.mo3423a().mo3437i();
                Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
                List<ValueParameterDescriptor> listMo3437i2 = functionDescriptor.mo3423a().mo3437i();
                Intrinsics.m19858e(listMo3437i2, "getValueParameters(...)");
                for (Tuples tuples : _Collections.m21918h1(listMo3437i, listMo3437i2)) {
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) tuples.m21608a();
                    ValueParameterDescriptor valueParameterDescriptor2 = (ValueParameterDescriptor) tuples.m21609b();
                    Intrinsics.m19856c(valueParameterDescriptor);
                    boolean z9 = m8874c((FunctionDescriptor) subDescriptor, valueParameterDescriptor) instanceof methodSignatureMapping2.d;
                    Intrinsics.m19856c(valueParameterDescriptor2);
                    if (z9 != (m8874c(functionDescriptor, valueParameterDescriptor2) instanceof methodSignatureMapping2.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m8873b(FunctionDescriptor functionDescriptor) {
            if (functionDescriptor.mo3437i().size() != 1) {
                return false;
            }
            DeclarationDescriptor declarationDescriptorMo1806b = functionDescriptor.mo1806b();
            ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
            if (classDescriptor == null) {
                return false;
            }
            List<ValueParameterDescriptor> listMo3437i = functionDescriptor.mo3437i();
            Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorMo1839w = ((ValueParameterDescriptor) _Collections.m21887M0(listMo3437i)).getType().mo2485J0().mo1839w();
            ClassDescriptor classDescriptor2 = classifierDescriptorMo1839w instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1839w : null;
            return classDescriptor2 != null && KotlinBuiltIns.m4891r0(classDescriptor) && Intrinsics.m19854a(DescriptorUtils2.m26264l(classDescriptor), DescriptorUtils2.m26264l(classDescriptor2));
        }

        /* JADX INFO: renamed from: c */
        public final methodSignatureMapping2 m8874c(FunctionDescriptor functionDescriptor, ValueParameterDescriptor valueParameterDescriptor) {
            if (methodSignatureMapping4.m19029e(functionDescriptor) || m8873b(functionDescriptor)) {
                KotlinType2 type = valueParameterDescriptor.getType();
                Intrinsics.m19858e(type, "getType(...)");
                return methodSignatureMapping4.m19031g(TypeUtils2.m4687w(type));
            }
            KotlinType2 type2 = valueParameterDescriptor.getType();
            Intrinsics.m19858e(type2, "getType(...)");
            return methodSignatureMapping4.m19031g(type2);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // p457u7.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.b mo8847a(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(superDescriptor, "superDescriptor");
        Intrinsics.m19859f(subDescriptor, "subDescriptor");
        if (m8871c(superDescriptor, subDescriptor, classDescriptor)) {
            return ExternalOverridabilityCondition.b.INCOMPATIBLE;
        }
        return f7083a.m8872a(superDescriptor, subDescriptor) ? ExternalOverridabilityCondition.b.INCOMPATIBLE : ExternalOverridabilityCondition.b.UNKNOWN;
    }

    @Override // p457u7.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.a mo8848b() {
        return ExternalOverridabilityCondition.a.CONFLICTS_ONLY;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8871c(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && !KotlinBuiltIns.m4880g0(callableDescriptor2)) {
            specialBuiltinMembers3 specialbuiltinmembers3 = specialBuiltinMembers3.f7055o;
            FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor2;
            Name2 name = functionDescriptor.getName();
            Intrinsics.m19858e(name, "getName(...)");
            if (!specialbuiltinmembers3.m8826l(name)) {
                SpecialGenericSignatures.a aVar = SpecialGenericSignatures.f7021a;
                Name2 name2 = functionDescriptor.getName();
                Intrinsics.m19858e(name2, "getName(...)");
                if (!aVar.m8774k(name2)) {
                    return false;
                }
            }
            CallableMemberDescriptor callableMemberDescriptorM8749e = specialBuiltinMembers.m8749e((CallableMemberDescriptor) callableDescriptor);
            boolean z9 = callableDescriptor instanceof FunctionDescriptor;
            FunctionDescriptor functionDescriptor2 = z9 ? (FunctionDescriptor) callableDescriptor : null;
            if ((!(functionDescriptor2 != null && functionDescriptor.mo5874u0() == functionDescriptor2.mo5874u0())) && (callableMemberDescriptorM8749e == null || !functionDescriptor.mo5874u0())) {
                return true;
            }
            if ((classDescriptor instanceof JavaClassDescriptor) && functionDescriptor.mo5873a0() == null && callableMemberDescriptorM8749e != null && !specialBuiltinMembers.m8750f(classDescriptor, callableMemberDescriptorM8749e)) {
                if ((callableMemberDescriptorM8749e instanceof FunctionDescriptor) && z9 && specialBuiltinMembers3.m8823k((FunctionDescriptor) callableMemberDescriptorM8749e) != null) {
                    String strM19027c = methodSignatureMapping4.m19027c(functionDescriptor, false, false, 2, null);
                    FunctionDescriptor functionDescriptorMo3423a = ((FunctionDescriptor) callableDescriptor).mo3423a();
                    Intrinsics.m19858e(functionDescriptorMo3423a, "getOriginal(...)");
                    if (Intrinsics.m19854a(strM19027c, methodSignatureMapping4.m19027c(functionDescriptorMo3423a, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
