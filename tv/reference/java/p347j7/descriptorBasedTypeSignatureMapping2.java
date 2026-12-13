package p347j7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p016B6.InterfaceC0121o;
import p080I7.IntersectionTypeConstructor;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeUtils;
import p080I7.Variance;
import p080I7.expandedTypeUtils;
import p089J7.NewKotlinTypeChecker4;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p133O6.functionTypes;
import p133O6.suspendFunctionTypes;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.PropertyGetterDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p170S7.functions;
import p197V7.StringsJVM;
import p376m6.Unit;
import p417q7.FqName;
import p417q7.SpecialNames;
import p457u7.inlineClassesUtils;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.g, reason: use source file name */
/* JADX INFO: compiled from: descriptorBasedTypeSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class descriptorBasedTypeSignatureMapping2 {
    /* JADX INFO: renamed from: a */
    public static final String m18948a(ClassDescriptor klass, descriptorBasedTypeSignatureMapping<?> typeMappingConfiguration) {
        Intrinsics.m19859f(klass, "klass");
        Intrinsics.m19859f(typeMappingConfiguration, "typeMappingConfiguration");
        String strMo18876c = typeMappingConfiguration.mo18876c(klass);
        if (strMo18876c != null) {
            return strMo18876c;
        }
        DeclarationDescriptor declarationDescriptorMo1806b = klass.mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        String strM23599g = SpecialNames.m23603b(klass.getName()).m23599g();
        Intrinsics.m19858e(strM23599g, "getIdentifier(...)");
        if (declarationDescriptorMo1806b instanceof PackageFragmentDescriptor) {
            FqName fqNameMo5767d = ((PackageFragmentDescriptor) declarationDescriptorMo1806b).mo5767d();
            if (fqNameMo5767d.m23564d()) {
                return strM23599g;
            }
            StringBuilder sb = new StringBuilder();
            String strM23562b = fqNameMo5767d.m23562b();
            Intrinsics.m19858e(strM23562b, "asString(...)");
            sb.append(StringsJVM.m7127D(strM23562b, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
            sb.append(JsonPointer.SEPARATOR);
            sb.append(strM23599g);
            return sb.toString();
        }
        ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
        if (classDescriptor == null) {
            throw new IllegalArgumentException("Unexpected container: " + declarationDescriptorMo1806b + " for " + klass);
        }
        String strMo18874a = typeMappingConfiguration.mo18874a(classDescriptor);
        if (strMo18874a == null) {
            strMo18874a = m18948a(classDescriptor, typeMappingConfiguration);
        }
        return strMo18874a + CoreConstants.DOLLAR + strM23599g;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m18949b(ClassDescriptor classDescriptor, descriptorBasedTypeSignatureMapping descriptorbasedtypesignaturemapping, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            descriptorbasedtypesignaturemapping = methodSignatureMapping.f16289a;
        }
        return m18948a(classDescriptor, descriptorbasedtypesignaturemapping);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m18950c(CallableDescriptor descriptor) {
        Intrinsics.m19859f(descriptor, "descriptor");
        if (descriptor instanceof ConstructorDescriptor) {
            return true;
        }
        KotlinType2 returnType = descriptor.getReturnType();
        Intrinsics.m19856c(returnType);
        if (KotlinBuiltIns.m4864C0(returnType)) {
            KotlinType2 returnType2 = descriptor.getReturnType();
            Intrinsics.m19856c(returnType2);
            if (!TypeUtils.m2807l(returnType2) && !(descriptor instanceof PropertyGetterDescriptor)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public static final <T> T m18951d(KotlinType2 kotlinType, typeSignatureMapping3<T> factory, TypeMappingMode mode, descriptorBasedTypeSignatureMapping<? extends T> typeMappingConfiguration, typeSignatureMapping2<T> typesignaturemapping2, InterfaceC0121o<? super KotlinType2, ? super T, ? super TypeMappingMode, Unit> writeGenericType) {
        T t9;
        KotlinType2 kotlinType2;
        Object objM18951d;
        Intrinsics.m19859f(kotlinType, "kotlinType");
        Intrinsics.m19859f(factory, "factory");
        Intrinsics.m19859f(mode, "mode");
        Intrinsics.m19859f(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.m19859f(writeGenericType, "writeGenericType");
        KotlinType2 kotlinType2Mo18875b = typeMappingConfiguration.mo18875b(kotlinType);
        if (kotlinType2Mo18875b != null) {
            return (T) m18951d(kotlinType2Mo18875b, factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        if (functionTypes.m4857r(kotlinType)) {
            return (T) m18951d(suspendFunctionTypes.m4970a(kotlinType), factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        NewKotlinTypeChecker4 newKotlinTypeChecker4 = NewKotlinTypeChecker4.f2486a;
        Object objM18889b = typeSignatureMapping.m18889b(newKotlinTypeChecker4, kotlinType, factory, mode);
        if (objM18889b != null) {
            ?? r9 = (Object) typeSignatureMapping.m18888a(factory, objM18889b, mode.m18884d());
            writeGenericType.invoke(kotlinType, r9, mode);
            return r9;
        }
        TypeConstructor typeConstructorMo2485J0 = kotlinType.mo2485J0();
        if (typeConstructorMo2485J0 instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo2485J0;
            KotlinType2 kotlinType2M2515e = intersectionTypeConstructor.m2515e();
            if (kotlinType2M2515e == null) {
                kotlinType2M2515e = typeMappingConfiguration.mo18877d(intersectionTypeConstructor.mo2520o());
            }
            return (T) m18951d(TypeUtils2.m4689y(kotlinType2M2515e), factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = typeConstructorMo2485J0.mo1839w();
        if (classifierDescriptorMo1837q == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (ErrorUtils.m3456m(classifierDescriptorMo1837q)) {
            T t10 = (T) factory.mo19003d("error/NonExistentClass");
            typeMappingConfiguration.mo18879f(kotlinType, (ClassDescriptor) classifierDescriptorMo1837q);
            return t10;
        }
        boolean z9 = classifierDescriptorMo1837q instanceof ClassDescriptor;
        if (z9 && KotlinBuiltIns.m4874c0(kotlinType)) {
            if (kotlinType.mo2483H0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            TypeProjection typeProjection = kotlinType.mo2483H0().get(0);
            KotlinType2 type = typeProjection.getType();
            Intrinsics.m19858e(type, "getType(...)");
            if (typeProjection.mo2574a() == Variance.IN_VARIANCE) {
                objM18951d = factory.mo19003d("java/lang/Object");
            } else {
                Variance varianceMo2574a = typeProjection.mo2574a();
                Intrinsics.m19858e(varianceMo2574a, "getProjectionKind(...)");
                objM18951d = m18951d(type, factory, mode.m18886f(varianceMo2574a, true), typeMappingConfiguration, typesignaturemapping2, writeGenericType);
            }
            return (T) factory.mo19002c('[' + factory.mo19000a(objM18951d));
        }
        if (!z9) {
            if (classifierDescriptorMo1837q instanceof TypeParameterDescriptor) {
                KotlinType2 kotlinType2M4674j = TypeUtils2.m4674j((TypeParameterDescriptor) classifierDescriptorMo1837q);
                if (kotlinType.mo2486K0()) {
                    kotlinType2M4674j = TypeUtils2.m4687w(kotlinType2M4674j);
                }
                return (T) m18951d(kotlinType2M4674j, factory, mode, typeMappingConfiguration, null, functions.m6174b());
            }
            if ((classifierDescriptorMo1837q instanceof TypeAliasDescriptor) && mode.m18882b()) {
                return (T) m18951d(((TypeAliasDescriptor) classifierDescriptorMo1837q).mo1932T(), factory, mode, typeMappingConfiguration, typesignaturemapping2, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (inlineClassesUtils.m25333b(classifierDescriptorMo1837q) && !mode.m18883c() && (kotlinType2 = (KotlinType2) expandedTypeUtils.m2837a(newKotlinTypeChecker4, kotlinType)) != null) {
            return (T) m18951d(kotlinType2, factory, mode.m18887g(), typeMappingConfiguration, typesignaturemapping2, writeGenericType);
        }
        if (mode.m18885e() && KotlinBuiltIns.m4885l0((ClassDescriptor) classifierDescriptorMo1837q)) {
            t9 = (Object) factory.mo19005f();
        } else {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo1837q;
            ClassDescriptor classDescriptorMo3423a = classDescriptor.mo3423a();
            Intrinsics.m19858e(classDescriptorMo3423a, "getOriginal(...)");
            T tMo18878e = typeMappingConfiguration.mo18878e(classDescriptorMo3423a);
            if (tMo18878e == null) {
                if (classDescriptor.mo1812j() == ClassKind.ENUM_ENTRY) {
                    DeclarationDescriptor declarationDescriptorMo1806b = classDescriptor.mo1806b();
                    Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    classDescriptor = (ClassDescriptor) declarationDescriptorMo1806b;
                }
                ClassDescriptor classDescriptorMo3423a2 = classDescriptor.mo3423a();
                Intrinsics.m19858e(classDescriptorMo3423a2, "getOriginal(...)");
                t9 = (Object) factory.mo19003d(m18948a(classDescriptorMo3423a2, typeMappingConfiguration));
            } else {
                t9 = (Object) tMo18878e;
            }
        }
        writeGenericType.invoke(kotlinType, t9, mode);
        return t9;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m18952e(KotlinType2 kotlinType2, typeSignatureMapping3 typesignaturemapping3, TypeMappingMode typeMappingMode, descriptorBasedTypeSignatureMapping descriptorbasedtypesignaturemapping, typeSignatureMapping2 typesignaturemapping2, InterfaceC0121o interfaceC0121o, int i9, Object obj) {
        if ((i9 & 32) != 0) {
            interfaceC0121o = functions.m6174b();
        }
        return m18951d(kotlinType2, typesignaturemapping3, typeMappingMode, descriptorbasedtypesignaturemapping, typesignaturemapping2, interfaceC0121o);
    }
}
