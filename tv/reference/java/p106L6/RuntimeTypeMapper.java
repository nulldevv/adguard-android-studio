package p106L6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Method;
import p062G7.DeserializedMemberDescriptor;
import p062G7.DeserializedMemberDescriptor4;
import p115M6.ValueClassAwareCaller2;
import p133O6.PrimitiveType;
import p133O6.StandardNames;
import p151Q6.CloneableClassScope;
import p151Q6.JavaToKotlinClassMap;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.PropertySetterDescriptor;
import p160R6.SourceElement;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p214X6.ReflectJavaClass2;
import p214X6.ReflectJavaConstructor;
import p214X6.ReflectJavaField;
import p214X6.ReflectJavaMethod;
import p214X6.reflectClassUtil;
import p242a7.JvmAbi;
import p242a7.specialBuiltinMembers;
import p266c7.JavaClassConstructorDescriptor;
import p266c7.JavaMethodDescriptor;
import p266c7.JavaPropertyDescriptor;
import p317g7.JavaSourceElementFactory;
import p327h7.InterfaceC5535l;
import p347j7.methodSignatureMapping4;
import p367l7.C6530d;
import p367l7.C6535i;
import p367l7.C6540n;
import p387n7.ProtoBufUtil;
import p397o7.JvmProtoBuf;
import p407p7.JvmMemberSignature;
import p407p7.JvmProtoBufUtil;
import p417q7.ClassId;
import p417q7.FqName;
import p437s7.GeneratedMessageLite2;
import p437s7.MessageLite2;
import p457u7.DescriptorFactory;
import p457u7.DescriptorUtils;
import p457u7.inlineClassesUtils;
import p497y7.DescriptorUtils2;
import p507z7.JvmPrimitiveType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.K, reason: use source file name */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u001e\u0010#\u001a\u0004\u0018\u00010 *\u0006\u0012\u0002\b\u00030\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m19802d2 = {"LL6/K;", "", "<init>", "()V", "LR6/y;", "possiblySubstitutedFunction", "LL6/h;", "g", "(LR6/y;)LL6/h;", "LR6/V;", "possiblyOverriddenProperty", "LL6/i;", "f", "(LR6/V;)LL6/i;", "Ljava/lang/Class;", "klass", "Lq7/b;", "c", "(Ljava/lang/Class;)Lq7/b;", "descriptor", "", "b", "(LR6/y;)Z", "LL6/h$e;", DateTokenConverter.CONVERTER_KEY, "(LR6/y;)LL6/h$e;", "LR6/b;", "", "e", "(LR6/b;)Ljava/lang/String;", "Lq7/b;", "JAVA_LANG_VOID", "LO6/i;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RuntimeTypeMapper {

    /* JADX INFO: renamed from: a */
    public static final RuntimeTypeMapper f3074a = new RuntimeTypeMapper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ClassId JAVA_LANG_VOID;

    static {
        ClassId classIdM23550m = ClassId.m23550m(new FqName("java.lang.Void"));
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        JAVA_LANG_VOID = classIdM23550m;
    }

    /* JADX INFO: renamed from: a */
    public final PrimitiveType m3752a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return JvmPrimitiveType.get(cls.getSimpleName()).getPrimitiveType();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3753b(FunctionDescriptor descriptor) {
        if (DescriptorFactory.m25290p(descriptor) || DescriptorFactory.m25291q(descriptor)) {
            return true;
        }
        return Intrinsics.m19854a(descriptor.getName(), CloneableClassScope.f4877e.m5524a()) && descriptor.mo3437i().isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final ClassId m3754c(Class<?> klass) {
        Intrinsics.m19859f(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            Intrinsics.m19858e(componentType, "getComponentType(...)");
            PrimitiveType primitiveTypeM3752a = m3752a(componentType);
            if (primitiveTypeM3752a != null) {
                return new ClassId(StandardNames.f4086y, primitiveTypeM3752a.getArrayTypeName());
            }
            ClassId classIdM23550m = ClassId.m23550m(StandardNames.a.f4142i.m23583l());
            Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
            return classIdM23550m;
        }
        if (Intrinsics.m19854a(klass, Void.TYPE)) {
            return JAVA_LANG_VOID;
        }
        PrimitiveType primitiveTypeM3752a2 = m3752a(klass);
        if (primitiveTypeM3752a2 != null) {
            return new ClassId(StandardNames.f4086y, primitiveTypeM3752a2.getTypeName());
        }
        ClassId classIdM7719a = reflectClassUtil.m7719a(klass);
        if (!classIdM7719a.m23558k()) {
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f4881a;
            FqName fqNameM23551b = classIdM7719a.m23551b();
            Intrinsics.m19858e(fqNameM23551b, "asSingleFqName(...)");
            ClassId classIdM5540m = javaToKotlinClassMap.m5540m(fqNameM23551b);
            if (classIdM5540m != null) {
                return classIdM5540m;
            }
        }
        return classIdM7719a;
    }

    /* JADX INFO: renamed from: d */
    public final RuntimeTypeMapper3.e m3755d(FunctionDescriptor descriptor) {
        return new RuntimeTypeMapper3.e(new JvmMemberSignature.b(m3756e(descriptor), methodSignatureMapping4.m19027c(descriptor, false, false, 1, null)));
    }

    /* JADX INFO: renamed from: e */
    public final String m3756e(CallableMemberDescriptor descriptor) {
        String strM8746b = specialBuiltinMembers.m8746b(descriptor);
        if (strM8746b != null) {
            return strM8746b;
        }
        if (descriptor instanceof PropertyGetterDescriptor) {
            String strM23597e = DescriptorUtils2.m26272t(descriptor).getName().m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            return JvmAbi.m8713b(strM23597e);
        }
        if (descriptor instanceof PropertySetterDescriptor) {
            String strM23597e2 = DescriptorUtils2.m26272t(descriptor).getName().m23597e();
            Intrinsics.m19858e(strM23597e2, "asString(...)");
            return JvmAbi.m8716e(strM23597e2);
        }
        String strM23597e3 = descriptor.getName().m23597e();
        Intrinsics.m19858e(strM23597e3, "asString(...)");
        return strM23597e3;
    }

    /* JADX INFO: renamed from: f */
    public final RuntimeTypeMapper4 m3757f(PropertyDescriptor2 possiblyOverriddenProperty) {
        Intrinsics.m19859f(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        PropertyDescriptor2 propertyDescriptor2Mo3423a = ((PropertyDescriptor2) DescriptorUtils.m25304L(possiblyOverriddenProperty)).mo3423a();
        Intrinsics.m19858e(propertyDescriptor2Mo3423a, "getOriginal(...)");
        if (propertyDescriptor2Mo3423a instanceof DeserializedMemberDescriptor4) {
            DeserializedMemberDescriptor4 deserializedMemberDescriptor4 = (DeserializedMemberDescriptor4) propertyDescriptor2Mo3423a;
            C6540n c6540nM1923c1 = deserializedMemberDescriptor4.mo1767A();
            GeneratedMessageLite2.f<C6540n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f19177d;
            Intrinsics.m19858e(propertySignature, "propertySignature");
            JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m22386a(c6540nM1923c1, propertySignature);
            if (dVar != null) {
                return new RuntimeTypeMapper4.c(propertyDescriptor2Mo3423a, c6540nM1923c1, dVar, deserializedMemberDescriptor4.mo1771X(), deserializedMemberDescriptor4.mo1770Q());
            }
        } else if (propertyDescriptor2Mo3423a instanceof JavaPropertyDescriptor) {
            SourceElement source = ((JavaPropertyDescriptor) propertyDescriptor2Mo3423a).getSource();
            JavaSourceElementFactory javaSourceElementFactory = source instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source : null;
            InterfaceC5535l interfaceC5535lMo7391b = javaSourceElementFactory != null ? javaSourceElementFactory.mo7391b() : null;
            if (interfaceC5535lMo7391b instanceof ReflectJavaField) {
                return new RuntimeTypeMapper4.a(((ReflectJavaField) interfaceC5535lMo7391b).mo7781R());
            }
            if (interfaceC5535lMo7391b instanceof ReflectJavaMethod) {
                Method methodM7794T = ((ReflectJavaMethod) interfaceC5535lMo7391b).mo7781R();
                PropertySetterDescriptor setter = propertyDescriptor2Mo3423a.getSetter();
                SourceElement source2 = setter != null ? setter.getSource() : null;
                JavaSourceElementFactory javaSourceElementFactory2 = source2 instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source2 : null;
                InterfaceC5535l interfaceC5535lMo7391b2 = javaSourceElementFactory2 != null ? javaSourceElementFactory2.mo7391b() : null;
                ReflectJavaMethod reflectJavaMethod = interfaceC5535lMo7391b2 instanceof ReflectJavaMethod ? (ReflectJavaMethod) interfaceC5535lMo7391b2 : null;
                return new RuntimeTypeMapper4.b(methodM7794T, reflectJavaMethod != null ? reflectJavaMethod.mo7781R() : null);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + propertyDescriptor2Mo3423a + " (source = " + interfaceC5535lMo7391b + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        PropertyGetterDescriptor getter = propertyDescriptor2Mo3423a.getGetter();
        Intrinsics.m19856c(getter);
        RuntimeTypeMapper3.e eVarM3755d = m3755d(getter);
        PropertySetterDescriptor setter2 = propertyDescriptor2Mo3423a.getSetter();
        return new RuntimeTypeMapper4.d(eVarM3755d, setter2 != null ? m3755d(setter2) : null);
    }

    /* JADX INFO: renamed from: g */
    public final RuntimeTypeMapper3 m3758g(FunctionDescriptor possiblySubstitutedFunction) {
        Method methodM7794T;
        JvmMemberSignature.b bVarM23229b;
        JvmMemberSignature.b bVarM23231e;
        Intrinsics.m19859f(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        FunctionDescriptor functionDescriptorMo3423a = ((FunctionDescriptor) DescriptorUtils.m25304L(possiblySubstitutedFunction)).mo3423a();
        Intrinsics.m19858e(functionDescriptorMo3423a, "getOriginal(...)");
        if (!(functionDescriptorMo3423a instanceof DeserializedMemberDescriptor)) {
            if (functionDescriptorMo3423a instanceof JavaMethodDescriptor) {
                SourceElement source = ((JavaMethodDescriptor) functionDescriptorMo3423a).getSource();
                JavaSourceElementFactory javaSourceElementFactory = source instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source : null;
                InterfaceC5535l interfaceC5535lMo7391b = javaSourceElementFactory != null ? javaSourceElementFactory.mo7391b() : null;
                ReflectJavaMethod reflectJavaMethod = interfaceC5535lMo7391b instanceof ReflectJavaMethod ? (ReflectJavaMethod) interfaceC5535lMo7391b : null;
                if (reflectJavaMethod != null && (methodM7794T = reflectJavaMethod.mo7781R()) != null) {
                    return new RuntimeTypeMapper3.c(methodM7794T);
                }
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + functionDescriptorMo3423a);
            }
            if (!(functionDescriptorMo3423a instanceof JavaClassConstructorDescriptor)) {
                if (m3753b(functionDescriptorMo3423a)) {
                    return m3755d(functionDescriptorMo3423a);
                }
                throw new KotlinReflectionInternalError("Unknown origin of " + functionDescriptorMo3423a + " (" + functionDescriptorMo3423a.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            }
            SourceElement source2 = ((JavaClassConstructorDescriptor) functionDescriptorMo3423a).getSource();
            JavaSourceElementFactory javaSourceElementFactory2 = source2 instanceof JavaSourceElementFactory ? (JavaSourceElementFactory) source2 : null;
            InterfaceC5535l interfaceC5535lMo7391b2 = javaSourceElementFactory2 != null ? javaSourceElementFactory2.mo7391b() : null;
            if (interfaceC5535lMo7391b2 instanceof ReflectJavaConstructor) {
                return new RuntimeTypeMapper3.b(((ReflectJavaConstructor) interfaceC5535lMo7391b2).mo7781R());
            }
            if (interfaceC5535lMo7391b2 instanceof ReflectJavaClass2) {
                ReflectJavaClass2 reflectJavaClass2 = (ReflectJavaClass2) interfaceC5535lMo7391b2;
                if (reflectJavaClass2.mo7764t()) {
                    return new RuntimeTypeMapper3.a(reflectJavaClass2.mo7691y());
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + functionDescriptorMo3423a + " (" + interfaceC5535lMo7391b2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        DeserializedMemberDescriptor deserializedMemberDescriptor = (DeserializedMemberDescriptor) functionDescriptorMo3423a;
        MessageLite2 messageLite2Mo1767A = deserializedMemberDescriptor.mo1767A();
        if ((messageLite2Mo1767A instanceof C6535i) && (bVarM23231e = JvmProtoBufUtil.f19526a.m23231e((C6535i) messageLite2Mo1767A, deserializedMemberDescriptor.mo1771X(), deserializedMemberDescriptor.mo1770Q())) != null) {
            return new RuntimeTypeMapper3.e(bVarM23231e);
        }
        if (!(messageLite2Mo1767A instanceof C6530d) || (bVarM23229b = JvmProtoBufUtil.f19526a.m23229b((C6530d) messageLite2Mo1767A, deserializedMemberDescriptor.mo1771X(), deserializedMemberDescriptor.mo1770Q())) == null) {
            return m3755d(functionDescriptorMo3423a);
        }
        DeclarationDescriptor declarationDescriptorMo1806b = possiblySubstitutedFunction.mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        if (inlineClassesUtils.m25333b(declarationDescriptorMo1806b)) {
            return new RuntimeTypeMapper3.e(bVarM23229b);
        }
        DeclarationDescriptor declarationDescriptorMo1806b2 = possiblySubstitutedFunction.mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b2, "getContainingDeclaration(...)");
        if (!inlineClassesUtils.m25335d(declarationDescriptorMo1806b2)) {
            return new RuntimeTypeMapper3.d(bVarM23229b);
        }
        ConstructorDescriptor constructorDescriptor = (ConstructorDescriptor) possiblySubstitutedFunction;
        if (constructorDescriptor.mo5817x()) {
            if (!Intrinsics.m19854a(bVarM23229b.mo23209c(), "constructor-impl") || !StringsJVM.m7141w(bVarM23229b.mo23208b(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM23229b).toString());
            }
        } else {
            if (!Intrinsics.m19854a(bVarM23229b.mo23209c(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM23229b).toString());
            }
            ClassDescriptor classDescriptorMo5818y = constructorDescriptor.mo5818y();
            Intrinsics.m19858e(classDescriptorMo5818y, "getConstructedClass(...)");
            String strM4255t = ValueClassAwareCaller2.m4255t(classDescriptorMo5818y);
            if (StringsJVM.m7141w(bVarM23229b.mo23208b(), ")V", false, 2, null)) {
                bVarM23229b = JvmMemberSignature.b.m23212e(bVarM23229b, null, Strings2.m7213u0(bVarM23229b.mo23208b(), "V") + strM4255t, 1, null);
            } else if (!StringsJVM.m7141w(bVarM23229b.mo23208b(), strM4255t, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM23229b).toString());
            }
        }
        return new RuntimeTypeMapper3.e(bVarM23229b);
    }
}
