package p347j7;

import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p133O6.StandardNames;
import p151Q6.JavaToKotlinClassMap;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.ValueParameterDescriptor;
import p242a7.specialBuiltinMembers;
import p242a7.specialBuiltinMembers3;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqNameUnsafe;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p507z7.JvmClassName;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.y, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureMapping4 {
    /* JADX INFO: renamed from: a */
    public static final void m19025a(StringBuilder sb, KotlinType2 kotlinType2) {
        sb.append(m19031g(kotlinType2));
    }

    /* JADX INFO: renamed from: b */
    public static final String m19026b(FunctionDescriptor functionDescriptor, boolean z9, boolean z10) {
        String strM23597e;
        Intrinsics.m19859f(functionDescriptor, "<this>");
        StringBuilder sb = new StringBuilder();
        if (z10) {
            if (functionDescriptor instanceof ConstructorDescriptor) {
                strM23597e = "<init>";
            } else {
                strM23597e = functionDescriptor.getName().m23597e();
                Intrinsics.m19858e(strM23597e, "asString(...)");
            }
            sb.append(strM23597e);
        }
        sb.append("(");
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = functionDescriptor.mo3436h0();
        if (receiverParameterDescriptorMo3436h0 != null) {
            KotlinType2 type = receiverParameterDescriptorMo3436h0.getType();
            Intrinsics.m19858e(type, "getType(...)");
            m19025a(sb, type);
        }
        Iterator<ValueParameterDescriptor> it = functionDescriptor.mo3437i().iterator();
        while (it.hasNext()) {
            KotlinType2 type2 = it.next().getType();
            Intrinsics.m19858e(type2, "getType(...)");
            m19025a(sb, type2);
        }
        sb.append(")");
        if (z9) {
            if (descriptorBasedTypeSignatureMapping2.m18950c(functionDescriptor)) {
                sb.append("V");
            } else {
                KotlinType2 returnType = functionDescriptor.getReturnType();
                Intrinsics.m19856c(returnType);
                m19025a(sb, returnType);
            }
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m19027c(FunctionDescriptor functionDescriptor, boolean z9, boolean z10, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = true;
        }
        if ((i9 & 2) != 0) {
            z10 = true;
        }
        return m19026b(functionDescriptor, z9, z10);
    }

    /* JADX INFO: renamed from: d */
    public static final String m19028d(CallableDescriptor callableDescriptor) {
        Intrinsics.m19859f(callableDescriptor, "<this>");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f16287a;
        if (DescriptorUtils.m25297E(callableDescriptor)) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo1806b = callableDescriptor.mo1806b();
        ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
        if (classDescriptor == null || classDescriptor.getName().m23600k()) {
            return null;
        }
        CallableDescriptor callableDescriptorMo3423a = callableDescriptor.mo3423a();
        SimpleFunctionDescriptor simpleFunctionDescriptor = callableDescriptorMo3423a instanceof SimpleFunctionDescriptor ? (SimpleFunctionDescriptor) callableDescriptorMo3423a : null;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        return methodSignatureBuildingUtils.m19024a(signatureBuildingComponents, classDescriptor, m19027c(simpleFunctionDescriptor, false, false, 3, null));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m19029e(CallableDescriptor f9) {
        FunctionDescriptor functionDescriptorM8823k;
        Intrinsics.m19859f(f9, "f");
        if (!(f9 instanceof FunctionDescriptor)) {
            return false;
        }
        FunctionDescriptor functionDescriptor = (FunctionDescriptor) f9;
        if (!Intrinsics.m19854a(functionDescriptor.getName().m23597e(), "remove") || functionDescriptor.mo3437i().size() != 1 || specialBuiltinMembers.m8752h((CallableMemberDescriptor) f9)) {
            return false;
        }
        List<ValueParameterDescriptor> listMo3437i = functionDescriptor.mo3423a().mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        KotlinType2 type = ((ValueParameterDescriptor) _Collections.m21887M0(listMo3437i)).getType();
        Intrinsics.m19858e(type, "getType(...)");
        methodSignatureMapping2 methodsignaturemapping2M19031g = m19031g(type);
        methodSignatureMapping2.d dVar = methodsignaturemapping2M19031g instanceof methodSignatureMapping2.d ? (methodSignatureMapping2.d) methodsignaturemapping2M19031g : null;
        if ((dVar != null ? dVar.m18999i() : null) != JvmPrimitiveType.INT || (functionDescriptorM8823k = specialBuiltinMembers3.m8823k(functionDescriptor)) == null) {
            return false;
        }
        List<ValueParameterDescriptor> listMo3437i2 = functionDescriptorM8823k.mo3423a().mo3437i();
        Intrinsics.m19858e(listMo3437i2, "getValueParameters(...)");
        KotlinType2 type2 = ((ValueParameterDescriptor) _Collections.m21887M0(listMo3437i2)).getType();
        Intrinsics.m19858e(type2, "getType(...)");
        methodSignatureMapping2 methodsignaturemapping2M19031g2 = m19031g(type2);
        DeclarationDescriptor declarationDescriptorMo1806b = functionDescriptorM8823k.mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        return Intrinsics.m19854a(DescriptorUtils2.m26265m(declarationDescriptorMo1806b), StandardNames.a.f4133d0.m23570j()) && (methodsignaturemapping2M19031g2 instanceof methodSignatureMapping2.c) && Intrinsics.m19854a(((methodSignatureMapping2.c) methodsignaturemapping2M19031g2).m18998i(), "java/lang/Object");
    }

    /* JADX INFO: renamed from: f */
    public static final String m19030f(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f4881a;
        FqNameUnsafe fqNameUnsafeM23570j = DescriptorUtils2.m26264l(classDescriptor).m23570j();
        Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
        ClassId classIdM5541n = javaToKotlinClassMap.m5541n(fqNameUnsafeM23570j);
        if (classIdM5541n == null) {
            return descriptorBasedTypeSignatureMapping2.m18949b(classDescriptor, null, 2, null);
        }
        String strM26405f = JvmClassName.m26401b(classIdM5541n).m26405f();
        Intrinsics.m19858e(strM26405f, "getInternalName(...)");
        return strM26405f;
    }

    /* JADX INFO: renamed from: g */
    public static final methodSignatureMapping2 m19031g(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return (methodSignatureMapping2) descriptorBasedTypeSignatureMapping2.m18952e(kotlinType2, methodSignatureMapping3.f16390a, TypeMappingMode.f16294o, methodSignatureMapping.f16289a, null, null, 32, null);
    }
}
