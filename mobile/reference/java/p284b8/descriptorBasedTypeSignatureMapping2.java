package p284b8;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p009A8.IntersectionTypeConstructor;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeUtils;
import p009A8.Variance;
import p009A8.expandedTypeUtils;
import p019B8.NewKotlinTypeChecker4;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p068G7.functionTypes;
import p068G7.suspendFunctionTypes;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.PropertyGetterDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p109K8.functions;
import p139N8.StringsJVM;
import p323e7.Unit;
import p368i8.FqName;
import p368i8.SpecialNames;
import p412m8.inlineClassesUtils;
import p488t7.InterfaceC10191o;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.g, reason: use source file name */
/* JADX INFO: compiled from: descriptorBasedTypeSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class descriptorBasedTypeSignatureMapping2 {
    /* JADX INFO: renamed from: a */
    public static final String m15788a(ClassDescriptor klass, descriptorBasedTypeSignatureMapping<?> typeMappingConfiguration) {
        Intrinsics3.m34267g(klass, "klass");
        Intrinsics3.m34267g(typeMappingConfiguration, "typeMappingConfiguration");
        String strMo15704b = typeMappingConfiguration.mo15704b(klass);
        if (strMo15704b != null) {
            return strMo15704b;
        }
        DeclarationDescriptor declarationDescriptorMo1427b = klass.mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        String strM29902f = SpecialNames.m29906b(klass.getName()).m29902f();
        Intrinsics3.m34266f(strM29902f, "getIdentifier(...)");
        if (declarationDescriptorMo1427b instanceof PackageFragmentDescriptor) {
            FqName fqNameMo6879d = ((PackageFragmentDescriptor) declarationDescriptorMo1427b).mo6879d();
            if (fqNameMo6879d.m29867d()) {
                return strM29902f;
            }
            StringBuilder sb = new StringBuilder();
            String strM29865b = fqNameMo6879d.m29865b();
            Intrinsics3.m34266f(strM29865b, "asString(...)");
            sb.append(StringsJVM.m8981D(strM29865b, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
            sb.append(JsonPointer.SEPARATOR);
            sb.append(strM29902f);
            return sb.toString();
        }
        ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
        if (classDescriptor == null) {
            throw new IllegalArgumentException("Unexpected container: " + declarationDescriptorMo1427b + " for " + klass);
        }
        String strMo15703a = typeMappingConfiguration.mo15703a(classDescriptor);
        if (strMo15703a == null) {
            strMo15703a = m15788a(classDescriptor, typeMappingConfiguration);
        }
        return strMo15703a + CoreConstants.DOLLAR + strM29902f;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m15789b(ClassDescriptor classDescriptor, descriptorBasedTypeSignatureMapping descriptorbasedtypesignaturemapping, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            descriptorbasedtypesignaturemapping = methodSignatureMapping.f14324a;
        }
        return m15788a(classDescriptor, descriptorbasedtypesignaturemapping);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15790c(CallableDescriptor descriptor) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        if (descriptor instanceof ConstructorDescriptor) {
            return true;
        }
        KotlinType2 returnType = descriptor.getReturnType();
        Intrinsics3.m34264d(returnType);
        if (KotlinBuiltIns.m3923C0(returnType)) {
            KotlinType2 returnType2 = descriptor.getReturnType();
            Intrinsics3.m34264d(returnType2);
            if (!TypeUtils.m580l(returnType2) && !(descriptor instanceof PropertyGetterDescriptor)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public static final <T> T m15791d(KotlinType2 kotlinType, typeSignatureMapping3<T> factory, TypeMappingMode mode, descriptorBasedTypeSignatureMapping<? extends T> typeMappingConfiguration, typeSignatureMapping2<T> typesignaturemapping2, InterfaceC10191o<? super KotlinType2, ? super T, ? super TypeMappingMode, Unit> writeGenericType) {
        T t10;
        KotlinType2 kotlinType2;
        Object objM15791d;
        Intrinsics3.m34267g(kotlinType, "kotlinType");
        Intrinsics3.m34267g(factory, "factory");
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics3.m34267g(writeGenericType, "writeGenericType");
        KotlinType2 kotlinType2Mo15706d = typeMappingConfiguration.mo15706d(kotlinType);
        if (kotlinType2Mo15706d != null) {
            return (T) m15791d(kotlinType2Mo15706d, factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        if (functionTypes.m3916r(kotlinType)) {
            return (T) m15791d(suspendFunctionTypes.m4029a(kotlinType), factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        NewKotlinTypeChecker4 newKotlinTypeChecker4 = NewKotlinTypeChecker4.f588a;
        Object objM15718b = typeSignatureMapping.m15718b(newKotlinTypeChecker4, kotlinType, factory, mode);
        if (objM15718b != null) {
            ?? r10 = (Object) typeSignatureMapping.m15717a(factory, objM15718b, mode.m15713d());
            writeGenericType.invoke(kotlinType, r10, mode);
            return r10;
        }
        TypeConstructor typeConstructorMo253J0 = kotlinType.mo253J0();
        if (typeConstructorMo253J0 instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo253J0;
            KotlinType2 kotlinType2M283e = intersectionTypeConstructor.m283e();
            if (kotlinType2M283e == null) {
                kotlinType2M283e = typeMappingConfiguration.mo15705c(intersectionTypeConstructor.mo288p());
            }
            return (T) m15791d(TypeUtils2.m3318y(kotlinType2M283e), factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        ClassifierDescriptor classifierDescriptorMo290r = typeConstructorMo253J0.mo290r();
        if (classifierDescriptorMo290r == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (ErrorUtils.m1471m(classifierDescriptorMo290r)) {
            T t11 = (T) factory.mo15846d("error/NonExistentClass");
            typeMappingConfiguration.mo15708f(kotlinType, (ClassDescriptor) classifierDescriptorMo290r);
            return t11;
        }
        boolean z9 = classifierDescriptorMo290r instanceof ClassDescriptor;
        if (z9 && KotlinBuiltIns.m3933c0(kotlinType)) {
            if (kotlinType.mo251H0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            TypeProjection typeProjection = kotlinType.mo251H0().get(0);
            KotlinType2 type = typeProjection.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            if (typeProjection.mo344a() == Variance.IN_VARIANCE) {
                objM15791d = factory.mo15846d("java/lang/Object");
            } else {
                Variance varianceMo344a = typeProjection.mo344a();
                Intrinsics3.m34266f(varianceMo344a, "getProjectionKind(...)");
                objM15791d = m15791d(type, factory, mode.m15715f(varianceMo344a, true), typeMappingConfiguration, typesignaturemapping2, writeGenericType);
            }
            return (T) factory.mo15845c('[' + factory.mo15843a(objM15791d));
        }
        if (!z9) {
            if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
                KotlinType2 kotlinType2M3303j = TypeUtils2.m3303j((TypeParameterDescriptor) classifierDescriptorMo290r);
                if (kotlinType.mo254K0()) {
                    kotlinType2M3303j = TypeUtils2.m3316w(kotlinType2M3303j);
                }
                return (T) m15791d(kotlinType2M3303j, factory, mode, typeMappingConfiguration, null, functions.m7248b());
            }
            if ((classifierDescriptorMo290r instanceof TypeAliasDescriptor) && mode.m15711b()) {
                return (T) m15791d(((TypeAliasDescriptor) classifierDescriptorMo290r).mo6919S(), factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (inlineClassesUtils.m35206b(classifierDescriptorMo290r) && !mode.m15712c() && (kotlinType2 = (KotlinType2) expandedTypeUtils.m610a(newKotlinTypeChecker4, kotlinType)) != null) {
            return (T) m15791d(kotlinType2, factory, mode.m15716g(), typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        if (mode.m15714e() && KotlinBuiltIns.m3944l0((ClassDescriptor) classifierDescriptorMo290r)) {
            t10 = (Object) factory.mo15848f();
        } else {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo290r;
            ClassDescriptor classDescriptorMo1426a = classDescriptor.mo7899H0();
            Intrinsics3.m34266f(classDescriptorMo1426a, "getOriginal(...)");
            T tMo15707e = typeMappingConfiguration.mo15707e(classDescriptorMo1426a);
            if (tMo15707e == null) {
                if (classDescriptor.mo4438j() == ClassKind.ENUM_ENTRY) {
                    DeclarationDescriptor declarationDescriptorMo1427b = classDescriptor.mo1427b();
                    Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    classDescriptor = (ClassDescriptor) declarationDescriptorMo1427b;
                }
                ClassDescriptor classDescriptorMo1426a2 = classDescriptor.mo7899H0();
                Intrinsics3.m34266f(classDescriptorMo1426a2, "getOriginal(...)");
                t10 = (Object) factory.mo15846d(m15788a(classDescriptorMo1426a2, typeMappingConfiguration));
            } else {
                t10 = (Object) tMo15707e;
            }
        }
        writeGenericType.invoke(kotlinType, t10, mode);
        return t10;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m15792e(KotlinType2 kotlinType2, typeSignatureMapping3 typesignaturemapping3, TypeMappingMode typeMappingMode, descriptorBasedTypeSignatureMapping descriptorbasedtypesignaturemapping, typeSignatureMapping2 typesignaturemapping2, InterfaceC10191o interfaceC10191o, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            interfaceC10191o = functions.m7248b();
        }
        return m15791d(kotlinType2, typesignaturemapping3, typeMappingMode, descriptorbasedtypesignaturemapping, typesignaturemapping2, interfaceC10191o);
    }
}
