package p284b8;

import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p068G7.StandardNames;
import p088I7.JavaToKotlinClassMap;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.ValueParameterDescriptor;
import p188S7.specialBuiltinMembers;
import p188S7.specialBuiltinMembers3;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqNameUnsafe;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p467r8.JvmClassName;
import p467r8.JvmPrimitiveType;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.y, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureMapping4 {
    /* JADX INFO: renamed from: a */
    public static final void m15868a(StringBuilder sb, KotlinType2 kotlinType2) {
        sb.append(m15874g(kotlinType2));
    }

    /* JADX INFO: renamed from: b */
    public static final String m15869b(FunctionDescriptor functionDescriptor, boolean z9, boolean z10) {
        String strM29900d;
        Intrinsics3.m34267g(functionDescriptor, "<this>");
        StringBuilder sb = new StringBuilder();
        if (z10) {
            if (functionDescriptor instanceof ConstructorDescriptor) {
                strM29900d = "<init>";
            } else {
                strM29900d = functionDescriptor.getName().m29900d();
                Intrinsics3.m34266f(strM29900d, "asString(...)");
            }
            sb.append(strM29900d);
        }
        sb.append("(");
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = functionDescriptor.mo1442e0();
        if (receiverParameterDescriptorMo1442e0 != null) {
            KotlinType2 type = receiverParameterDescriptorMo1442e0.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            m15868a(sb, type);
        }
        Iterator<ValueParameterDescriptor> it = functionDescriptor.mo1444i().iterator();
        while (it.hasNext()) {
            KotlinType2 type2 = it.next().getType();
            Intrinsics3.m34266f(type2, "getType(...)");
            m15868a(sb, type2);
        }
        sb.append(")");
        if (z9) {
            if (descriptorBasedTypeSignatureMapping2.m15790c(functionDescriptor)) {
                sb.append("V");
            } else {
                KotlinType2 returnType = functionDescriptor.getReturnType();
                Intrinsics3.m34264d(returnType);
                m15868a(sb, returnType);
            }
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m15870c(FunctionDescriptor functionDescriptor, boolean z9, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = true;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return m15869b(functionDescriptor, z9, z10);
    }

    /* JADX INFO: renamed from: d */
    public static final String m15871d(CallableDescriptor callableDescriptor) {
        Intrinsics3.m34267g(callableDescriptor, "<this>");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f14322a;
        if (DescriptorUtils.m35170E(callableDescriptor)) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo1427b = callableDescriptor.mo1427b();
        ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
        if (classDescriptor == null || classDescriptor.getName().m29903k()) {
            return null;
        }
        CallableDescriptor callableDescriptorMo1426a = callableDescriptor.mo1426a();
        SimpleFunctionDescriptor simpleFunctionDescriptor = callableDescriptorMo1426a instanceof SimpleFunctionDescriptor ? (SimpleFunctionDescriptor) callableDescriptorMo1426a : null;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        return methodSignatureBuildingUtils.m15867a(signatureBuildingComponents, classDescriptor, m15870c(simpleFunctionDescriptor, false, false, 3, null));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m15872e(CallableDescriptor f10) {
        FunctionDescriptor functionDescriptorM10952k;
        Intrinsics3.m34267g(f10, "f");
        if (!(f10 instanceof FunctionDescriptor)) {
            return false;
        }
        FunctionDescriptor functionDescriptor = (FunctionDescriptor) f10;
        if (!Intrinsics3.m34262b(functionDescriptor.getName().m29900d(), "remove") || functionDescriptor.mo1444i().size() != 1 || specialBuiltinMembers.m10881h((CallableMemberDescriptor) f10)) {
            return false;
        }
        List<ValueParameterDescriptor> listMo1444i = functionDescriptor.mo1426a().mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        KotlinType2 type = ((ValueParameterDescriptor) _Collections.m28179M0(listMo1444i)).getType();
        Intrinsics3.m34266f(type, "getType(...)");
        methodSignatureMapping2 methodsignaturemapping2M15874g = m15874g(type);
        methodSignatureMapping2.d dVar = methodsignaturemapping2M15874g instanceof methodSignatureMapping2.d ? (methodSignatureMapping2.d) methodsignaturemapping2M15874g : null;
        if ((dVar != null ? dVar.m15842i() : null) != JvmPrimitiveType.INT || (functionDescriptorM10952k = specialBuiltinMembers3.m10952k(functionDescriptor)) == null) {
            return false;
        }
        List<ValueParameterDescriptor> listMo1444i2 = functionDescriptorM10952k.mo1426a().mo1444i();
        Intrinsics3.m34266f(listMo1444i2, "getValueParameters(...)");
        KotlinType2 type2 = ((ValueParameterDescriptor) _Collections.m28179M0(listMo1444i2)).getType();
        Intrinsics3.m34266f(type2, "getType(...)");
        methodSignatureMapping2 methodsignaturemapping2M15874g2 = m15874g(type2);
        DeclarationDescriptor declarationDescriptorMo1427b = functionDescriptorM10952k.mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        return Intrinsics3.m34262b(DescriptorUtils2.m37640m(declarationDescriptorMo1427b), StandardNames.a.f2799d0.m29873j()) && (methodsignaturemapping2M15874g2 instanceof methodSignatureMapping2.c) && Intrinsics3.m34262b(((methodSignatureMapping2.c) methodsignaturemapping2M15874g2).m15841i(), "java/lang/Object");
    }

    /* JADX INFO: renamed from: f */
    public static final String m15873f(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f5450a;
        FqNameUnsafe fqNameUnsafeM29873j = DescriptorUtils2.m37639l(classDescriptor).m29873j();
        Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
        ClassId classIdM6390n = javaToKotlinClassMap.m6390n(fqNameUnsafeM29873j);
        if (classIdM6390n == null) {
            return descriptorBasedTypeSignatureMapping2.m15789b(classDescriptor, null, 2, null);
        }
        String strM37800f = JvmClassName.m37796b(classIdM6390n).m37800f();
        Intrinsics3.m34266f(strM37800f, "getInternalName(...)");
        return strM37800f;
    }

    /* JADX INFO: renamed from: g */
    public static final methodSignatureMapping2 m15874g(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return (methodSignatureMapping2) descriptorBasedTypeSignatureMapping2.m15792e(kotlinType2, methodSignatureMapping3.f14425a, TypeMappingMode.f14329o, methodSignatureMapping.f14324a, null, null, 32, null);
    }
}
