package p038D7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Method;
import p048E7.ValueClassAwareCaller2;
import p068G7.PrimitiveType;
import p068G7.StandardNames;
import p088I7.CloneableClassScope;
import p088I7.JavaToKotlinClassMap;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.PropertySetterDescriptor;
import p098J7.SourceElement;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p158P7.ReflectJavaClass2;
import p158P7.ReflectJavaConstructor;
import p158P7.ReflectJavaField;
import p158P7.ReflectJavaMethod;
import p158P7.reflectClassUtil;
import p188S7.JvmAbi;
import p188S7.specialBuiltinMembers;
import p208U7.JavaClassConstructorDescriptor;
import p208U7.JavaMethodDescriptor;
import p208U7.JavaPropertyDescriptor;
import p248Y7.JavaSourceElementFactory;
import p258Z7.InterfaceC2686l;
import p284b8.methodSignatureMapping4;
import p313d8.C7960d;
import p313d8.C7965i;
import p313d8.C7970n;
import p335f8.ProtoBufUtil;
import p346g8.JvmProtoBuf;
import p357h8.JvmMemberSignature;
import p357h8.JvmProtoBufUtil;
import p368i8.ClassId;
import p368i8.FqName;
import p390k8.GeneratedMessageLite2;
import p390k8.MessageLite2;
import p412m8.DescriptorFactory;
import p412m8.DescriptorUtils;
import p412m8.inlineClassesUtils;
import p456q8.DescriptorUtils2;
import p467r8.JvmPrimitiveType;
import p543y8.DeserializedMemberDescriptor;
import p543y8.DeserializedMemberDescriptor4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D7.K, reason: use source file name */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u001e\u0010#\u001a\u0004\u0018\u00010 *\u0006\u0012\u0002\b\u00030\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m34209d2 = {"LD7/K;", "", "<init>", "()V", "LJ7/y;", "possiblySubstitutedFunction", "LD7/h;", "g", "(LJ7/y;)LD7/h;", "LJ7/V;", "possiblyOverriddenProperty", "LD7/i;", "f", "(LJ7/V;)LD7/i;", "Ljava/lang/Class;", "klass", "Li8/b;", "c", "(Ljava/lang/Class;)Li8/b;", "descriptor", "", "b", "(LJ7/y;)Z", "LD7/h$e;", DateTokenConverter.CONVERTER_KEY, "(LJ7/y;)LD7/h$e;", "LJ7/b;", "", "e", "(LJ7/b;)Ljava/lang/String;", "Li8/b;", "JAVA_LANG_VOID", "LG7/i;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RuntimeTypeMapper {

    /* JADX INFO: renamed from: a */
    public static final RuntimeTypeMapper f1186a = new RuntimeTypeMapper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ClassId JAVA_LANG_VOID;

    static {
        ClassId classIdM29853m = ClassId.m29853m(new FqName("java.lang.Void"));
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        JAVA_LANG_VOID = classIdM29853m;
    }

    /* JADX INFO: renamed from: a */
    public final PrimitiveType m1908a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return JvmPrimitiveType.get(cls.getSimpleName()).getPrimitiveType();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1909b(FunctionDescriptor descriptor) {
        if (DescriptorFactory.m35163p(descriptor) || DescriptorFactory.m35164q(descriptor)) {
            return true;
        }
        return Intrinsics3.m34262b(descriptor.getName(), CloneableClassScope.f5446e.m6373a()) && descriptor.mo1444i().isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final ClassId m1910c(Class<?> klass) {
        Intrinsics3.m34267g(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            Intrinsics3.m34266f(componentType, "getComponentType(...)");
            PrimitiveType primitiveTypeM1908a = m1908a(componentType);
            if (primitiveTypeM1908a != null) {
                return new ClassId(StandardNames.f2752y, primitiveTypeM1908a.getArrayTypeName());
            }
            ClassId classIdM29853m = ClassId.m29853m(StandardNames.a.f2808i.m29886l());
            Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
            return classIdM29853m;
        }
        if (Intrinsics3.m34262b(klass, Void.TYPE)) {
            return JAVA_LANG_VOID;
        }
        PrimitiveType primitiveTypeM1908a2 = m1908a(klass);
        if (primitiveTypeM1908a2 != null) {
            return new ClassId(StandardNames.f2752y, primitiveTypeM1908a2.getTypeName());
        }
        ClassId classIdM9730a = reflectClassUtil.m9730a(klass);
        if (!classIdM9730a.m29861k()) {
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f5450a;
            FqName fqNameM29854b = classIdM9730a.m29854b();
            Intrinsics3.m34266f(fqNameM29854b, "asSingleFqName(...)");
            ClassId classIdM6389m = javaToKotlinClassMap.m6389m(fqNameM29854b);
            if (classIdM6389m != null) {
                return classIdM6389m;
            }
        }
        return classIdM9730a;
    }

    /* JADX INFO: renamed from: d */
    public final RuntimeTypeMapper3.e m1911d(FunctionDescriptor descriptor) {
        return new RuntimeTypeMapper3.e(new JvmMemberSignature.b(m1912e(descriptor), methodSignatureMapping4.m15870c(descriptor, false, false, 1, null)));
    }

    /* JADX INFO: renamed from: e */
    public final String m1912e(CallableMemberDescriptor descriptor) {
        String strM10875b = specialBuiltinMembers.m10875b(descriptor);
        if (strM10875b != null) {
            return strM10875b;
        }
        if (descriptor instanceof PropertyGetterDescriptor) {
            String strM29900d = DescriptorUtils2.m37647t(descriptor).getName().m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            return JvmAbi.m10842b(strM29900d);
        }
        if (descriptor instanceof PropertySetterDescriptor) {
            String strM29900d2 = DescriptorUtils2.m37647t(descriptor).getName().m29900d();
            Intrinsics3.m34266f(strM29900d2, "asString(...)");
            return JvmAbi.m10845e(strM29900d2);
        }
        String strM29900d3 = descriptor.getName().m29900d();
        Intrinsics3.m34266f(strM29900d3, "asString(...)");
        return strM29900d3;
    }

    /* JADX INFO: renamed from: f */
    public final RuntimeTypeMapper4 m1913f(PropertyDescriptor2 possiblyOverriddenProperty) {
        Intrinsics3.m34267g(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        PropertyDescriptor2 propertyDescriptor2Mo1426a = ((PropertyDescriptor2) DescriptorUtils.m35177L(possiblyOverriddenProperty)).mo7899H0();
        Intrinsics3.m34266f(propertyDescriptor2Mo1426a, "getOriginal(...)");
        if (propertyDescriptor2Mo1426a instanceof DeserializedMemberDescriptor4) {
            DeserializedMemberDescriptor4 deserializedMemberDescriptor4 = (DeserializedMemberDescriptor4) propertyDescriptor2Mo1426a;
            C7970n c7970nM40577c1 = deserializedMemberDescriptor4.mo40451C();
            GeneratedMessageLite2.f<C7970n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32435d;
            Intrinsics3.m34266f(propertySignature, "propertySignature");
            JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m28685a(c7970nM40577c1, propertySignature);
            if (dVar != null) {
                return new RuntimeTypeMapper4.c(propertyDescriptor2Mo1426a, c7970nM40577c1, dVar, deserializedMemberDescriptor4.mo40453V(), deserializedMemberDescriptor4.mo40452P());
            }
        } else if (propertyDescriptor2Mo1426a instanceof JavaPropertyDescriptor) {
            SourceElement source = ((JavaPropertyDescriptor) propertyDescriptor2Mo1426a).getSource();
            JavaSourceElementFactory javaSourceElementFactory = source instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source : null;
            InterfaceC2686l interfaceC2686lMo9325b = javaSourceElementFactory != null ? javaSourceElementFactory.mo9325b() : null;
            if (interfaceC2686lMo9325b instanceof ReflectJavaField) {
                return new RuntimeTypeMapper4.a(((ReflectJavaField) interfaceC2686lMo9325b).mo9792R());
            }
            if (interfaceC2686lMo9325b instanceof ReflectJavaMethod) {
                Method methodM9805T = ((ReflectJavaMethod) interfaceC2686lMo9325b).mo9792R();
                PropertySetterDescriptor setter = propertyDescriptor2Mo1426a.getSetter();
                SourceElement source2 = setter != null ? setter.getSource() : null;
                JavaSourceElementFactory javaSourceElementFactory2 = source2 instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source2 : null;
                InterfaceC2686l interfaceC2686lMo9325b2 = javaSourceElementFactory2 != null ? javaSourceElementFactory2.mo9325b() : null;
                ReflectJavaMethod reflectJavaMethod = interfaceC2686lMo9325b2 instanceof ReflectJavaMethod ? (ReflectJavaMethod) interfaceC2686lMo9325b2 : null;
                return new RuntimeTypeMapper4.b(methodM9805T, reflectJavaMethod != null ? reflectJavaMethod.mo9792R() : null);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + propertyDescriptor2Mo1426a + " (source = " + interfaceC2686lMo9325b + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        PropertyGetterDescriptor getter = propertyDescriptor2Mo1426a.getGetter();
        Intrinsics3.m34264d(getter);
        RuntimeTypeMapper3.e eVarM1911d = m1911d(getter);
        PropertySetterDescriptor setter2 = propertyDescriptor2Mo1426a.getSetter();
        return new RuntimeTypeMapper4.d(eVarM1911d, setter2 != null ? m1911d(setter2) : null);
    }

    /* JADX INFO: renamed from: g */
    public final RuntimeTypeMapper3 m1914g(FunctionDescriptor possiblySubstitutedFunction) {
        Method methodM9805T;
        JvmMemberSignature.b bVarM29629b;
        JvmMemberSignature.b bVarM29631e;
        Intrinsics3.m34267g(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        FunctionDescriptor functionDescriptorMo1426a = ((FunctionDescriptor) DescriptorUtils.m35177L(possiblySubstitutedFunction)).mo7899H0();
        Intrinsics3.m34266f(functionDescriptorMo1426a, "getOriginal(...)");
        if (!(functionDescriptorMo1426a instanceof DeserializedMemberDescriptor)) {
            if (functionDescriptorMo1426a instanceof JavaMethodDescriptor) {
                SourceElement source = ((JavaMethodDescriptor) functionDescriptorMo1426a).getSource();
                JavaSourceElementFactory javaSourceElementFactory = source instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source : null;
                InterfaceC2686l interfaceC2686lMo9325b = javaSourceElementFactory != null ? javaSourceElementFactory.mo9325b() : null;
                ReflectJavaMethod reflectJavaMethod = interfaceC2686lMo9325b instanceof ReflectJavaMethod ? (ReflectJavaMethod) interfaceC2686lMo9325b : null;
                if (reflectJavaMethod != null && (methodM9805T = reflectJavaMethod.mo9792R()) != null) {
                    return new RuntimeTypeMapper3.c(methodM9805T);
                }
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + functionDescriptorMo1426a);
            }
            if (!(functionDescriptorMo1426a instanceof JavaClassConstructorDescriptor)) {
                if (m1909b(functionDescriptorMo1426a)) {
                    return m1911d(functionDescriptorMo1426a);
                }
                throw new KotlinReflectionInternalError("Unknown origin of " + functionDescriptorMo1426a + " (" + functionDescriptorMo1426a.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            }
            SourceElement source2 = ((JavaClassConstructorDescriptor) functionDescriptorMo1426a).getSource();
            JavaSourceElementFactory javaSourceElementFactory2 = source2 instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source2 : null;
            InterfaceC2686l interfaceC2686lMo9325b2 = javaSourceElementFactory2 != null ? javaSourceElementFactory2.mo9325b() : null;
            if (interfaceC2686lMo9325b2 instanceof ReflectJavaConstructor) {
                return new RuntimeTypeMapper3.b(((ReflectJavaConstructor) interfaceC2686lMo9325b2).mo9792R());
            }
            if (interfaceC2686lMo9325b2 instanceof ReflectJavaClass2) {
                ReflectJavaClass2 reflectJavaClass2 = (ReflectJavaClass2) interfaceC2686lMo9325b2;
                if (reflectJavaClass2.mo9775t()) {
                    return new RuntimeTypeMapper3.a(reflectJavaClass2.mo9702y());
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + functionDescriptorMo1426a + " (" + interfaceC2686lMo9325b2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        DeserializedMemberDescriptor deserializedMemberDescriptor = (DeserializedMemberDescriptor) functionDescriptorMo1426a;
        MessageLite2 messageLite2Mo40451C = deserializedMemberDescriptor.mo40451C();
        if ((messageLite2Mo40451C instanceof C7965i) && (bVarM29631e = JvmProtoBufUtil.f32855a.m29631e((C7965i) messageLite2Mo40451C, deserializedMemberDescriptor.mo40453V(), deserializedMemberDescriptor.mo40452P())) != null) {
            return new RuntimeTypeMapper3.e(bVarM29631e);
        }
        if (!(messageLite2Mo40451C instanceof C7960d) || (bVarM29629b = JvmProtoBufUtil.f32855a.m29629b((C7960d) messageLite2Mo40451C, deserializedMemberDescriptor.mo40453V(), deserializedMemberDescriptor.mo40452P())) == null) {
            return m1911d(functionDescriptorMo1426a);
        }
        DeclarationDescriptor declarationDescriptorMo1427b = possiblySubstitutedFunction.mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        if (inlineClassesUtils.m35206b(declarationDescriptorMo1427b)) {
            return new RuntimeTypeMapper3.e(bVarM29629b);
        }
        DeclarationDescriptor declarationDescriptorMo1427b2 = possiblySubstitutedFunction.mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b2, "getContainingDeclaration(...)");
        if (!inlineClassesUtils.m35208d(declarationDescriptorMo1427b2)) {
            return new RuntimeTypeMapper3.d(bVarM29629b);
        }
        ConstructorDescriptor constructorDescriptor = (ConstructorDescriptor) possiblySubstitutedFunction;
        if (constructorDescriptor.mo6938y()) {
            if (!Intrinsics3.m34262b(bVarM29629b.mo29609c(), "constructor-impl") || !StringsJVM.m8995w(bVarM29629b.mo29608b(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM29629b).toString());
            }
        } else {
            if (!Intrinsics3.m34262b(bVarM29629b.mo29609c(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM29629b).toString());
            }
            ClassDescriptor classDescriptorMo6939z = constructorDescriptor.mo6939z();
            Intrinsics3.m34266f(classDescriptorMo6939z, "getConstructedClass(...)");
            String strM3054t = ValueClassAwareCaller2.m3054t(classDescriptorMo6939z);
            if (StringsJVM.m8995w(bVarM29629b.mo29608b(), ")V", false, 2, null)) {
                bVarM29629b = JvmMemberSignature.b.m29612e(bVarM29629b, null, Strings2.m9067u0(bVarM29629b.mo29608b(), "V") + strM3054t, 1, null);
            } else if (!StringsJVM.m8995w(bVarM29629b.mo29608b(), strM3054t, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM29629b).toString());
            }
        }
        return new RuntimeTypeMapper3.e(bVarM29629b);
    }
}
