package p205W6;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p007A6.JvmClassMapping;
import p133O6.PrimitiveType;
import p133O6.StandardNames;
import p151Q6.JavaToKotlinClassMap;
import p214X6.reflectClassUtil;
import p347j7.KotlinJvmBinaryClass;
import p386n6._Arrays;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p417q7.SpecialNames;
import p477w7.ClassLiteralValue;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.c, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClass {

    /* JADX INFO: renamed from: a */
    public static final ReflectKotlinClass f6133a = new ReflectKotlinClass();

    /* JADX INFO: renamed from: a */
    public final ClassLiteralValue m7361a(Class<?> cls) {
        int i9 = 0;
        while (cls.isArray()) {
            i9++;
            cls = cls.getComponentType();
            Intrinsics.m19858e(cls, "getComponentType(...)");
        }
        if (!cls.isPrimitive()) {
            ClassId classIdM7719a = reflectClassUtil.m7719a(cls);
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f4881a;
            FqName fqNameM23551b = classIdM7719a.m23551b();
            Intrinsics.m19858e(fqNameM23551b, "asSingleFqName(...)");
            ClassId classIdM5540m = javaToKotlinClassMap.m5540m(fqNameM23551b);
            if (classIdM5540m != null) {
                classIdM7719a = classIdM5540m;
            }
            return new ClassLiteralValue(classIdM7719a, i9);
        }
        if (Intrinsics.m19854a(cls, Void.TYPE)) {
            ClassId classIdM23550m = ClassId.m23550m(StandardNames.a.f4136f.m23583l());
            Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
            return new ClassLiteralValue(classIdM23550m, i9);
        }
        PrimitiveType primitiveType = JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
        Intrinsics.m19858e(primitiveType, "getPrimitiveType(...)");
        if (i9 > 0) {
            ClassId classIdM23550m2 = ClassId.m23550m(primitiveType.getArrayTypeFqName());
            Intrinsics.m19858e(classIdM23550m2, "topLevel(...)");
            return new ClassLiteralValue(classIdM23550m2, i9 - 1);
        }
        ClassId classIdM23550m3 = ClassId.m23550m(primitiveType.getTypeFqName());
        Intrinsics.m19858e(classIdM23550m3, "topLevel(...)");
        return new ClassLiteralValue(classIdM23550m3, i9);
    }

    /* JADX INFO: renamed from: b */
    public final void m7362b(Class<?> klass, KotlinJvmBinaryClass.c visitor) {
        Intrinsics.m19859f(klass, "klass");
        Intrinsics.m19859f(visitor, "visitor");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        Intrinsics.m19858e(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            Intrinsics.m19856c(annotation);
            m7366f(visitor, annotation);
        }
        visitor.mo4663a();
    }

    /* JADX INFO: renamed from: c */
    public final void m7363c(Class<?> cls, KotlinJvmBinaryClass.d dVar) throws InvocationTargetException {
        Constructor<?>[] constructorArr;
        int i9;
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        Intrinsics.m19858e(declaredConstructors, "getDeclaredConstructors(...)");
        int length = declaredConstructors.length;
        int i10 = 0;
        while (i10 < length) {
            Constructor<?> constructor = declaredConstructors[i10];
            Name2 name2 = SpecialNames.f19920i;
            ReflectKotlinClass4 reflectKotlinClass4 = ReflectKotlinClass4.f6147a;
            Intrinsics.m19856c(constructor);
            KotlinJvmBinaryClass.e eVarMo18900b = dVar.mo18900b(name2, reflectKotlinClass4.m7393a(constructor));
            if (eVarMo18900b == null) {
                constructorArr = declaredConstructors;
                i9 = length;
            } else {
                Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                Intrinsics.m19858e(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics.m19856c(annotation);
                    m7366f(eVarMo18900b, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                Intrinsics.m19856c(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length2 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length3 = parameterAnnotations.length;
                    for (int i11 = 0; i11 < length3; i11++) {
                        Annotation[] annotationArr = parameterAnnotations[i11];
                        Intrinsics.m19856c(annotationArr);
                        int length4 = annotationArr.length;
                        int i12 = 0;
                        while (i12 < length4) {
                            Annotation annotation2 = annotationArr[i12];
                            Class<?> clsM219b = JvmClassMapping.m219b(JvmClassMapping.m218a(annotation2));
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            ClassId classIdM7719a = reflectClassUtil.m7719a(clsM219b);
                            int i13 = length;
                            Intrinsics.m19856c(annotation2);
                            KotlinJvmBinaryClass.a aVarMo18901b = eVarMo18900b.mo18901b(i11 + length2, classIdM7719a, new ReflectAnnotationSource(annotation2));
                            if (aVarMo18901b != null) {
                                f6133a.m7368h(aVarMo18901b, annotation2, clsM219b);
                            }
                            i12++;
                            declaredConstructors = constructorArr2;
                            length = i13;
                        }
                    }
                }
                constructorArr = declaredConstructors;
                i9 = length;
                eVarMo18900b.mo4663a();
            }
            i10++;
            declaredConstructors = constructorArr;
            length = i9;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7364d(Class<?> cls, KotlinJvmBinaryClass.d dVar) throws InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.m19858e(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            Name2 name2M23594j = Name2.m23594j(field.getName());
            Intrinsics.m19858e(name2M23594j, "identifier(...)");
            ReflectKotlinClass4 reflectKotlinClass4 = ReflectKotlinClass4.f6147a;
            Intrinsics.m19856c(field);
            KotlinJvmBinaryClass.c cVarMo18899a = dVar.mo18899a(name2M23594j, reflectKotlinClass4.m7394b(field), null);
            if (cVarMo18899a != null) {
                Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                Intrinsics.m19858e(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics.m19856c(annotation);
                    m7366f(cVarMo18899a, annotation);
                }
                cVarMo18899a.mo4663a();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7365e(Class<?> cls, KotlinJvmBinaryClass.d dVar) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics.m19858e(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            Name2 name2M23594j = Name2.m23594j(method.getName());
            Intrinsics.m19858e(name2M23594j, "identifier(...)");
            ReflectKotlinClass4 reflectKotlinClass4 = ReflectKotlinClass4.f6147a;
            Intrinsics.m19856c(method);
            KotlinJvmBinaryClass.e eVarMo18900b = dVar.mo18900b(name2M23594j, reflectKotlinClass4.m7395c(method));
            if (eVarMo18900b != null) {
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                Intrinsics.m19858e(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics.m19856c(annotation);
                    m7366f(eVarMo18900b, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                Intrinsics.m19858e(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i9 = 0; i9 < length; i9++) {
                    Annotation[] annotationArr2 = annotationArr[i9];
                    Intrinsics.m19856c(annotationArr2);
                    for (Annotation annotation2 : annotationArr2) {
                        Class<?> clsM219b = JvmClassMapping.m219b(JvmClassMapping.m218a(annotation2));
                        ClassId classIdM7719a = reflectClassUtil.m7719a(clsM219b);
                        Intrinsics.m19856c(annotation2);
                        KotlinJvmBinaryClass.a aVarMo18901b = eVarMo18900b.mo18901b(i9, classIdM7719a, new ReflectAnnotationSource(annotation2));
                        if (aVarMo18901b != null) {
                            f6133a.m7368h(aVarMo18901b, annotation2, clsM219b);
                        }
                    }
                }
                eVarMo18900b.mo4663a();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7366f(KotlinJvmBinaryClass.c cVar, Annotation annotation) throws InvocationTargetException {
        Class<?> clsM219b = JvmClassMapping.m219b(JvmClassMapping.m218a(annotation));
        KotlinJvmBinaryClass.a aVarMo4664c = cVar.mo4664c(reflectClassUtil.m7719a(clsM219b), new ReflectAnnotationSource(annotation));
        if (aVarMo4664c != null) {
            f6133a.m7368h(aVarMo4664c, annotation, clsM219b);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7367g(KotlinJvmBinaryClass.a aVar, Name2 name2, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (Intrinsics.m19854a(enclosingClass, Class.class)) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.mo18937f(name2, m7361a((Class) obj));
            return;
        }
        if (ReflectKotlinClass3.f6140a.contains(enclosingClass)) {
            aVar.mo18934c(name2, obj);
            return;
        }
        if (reflectClassUtil.m7725g(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            Intrinsics.m19856c(enclosingClass);
            ClassId classIdM7719a = reflectClassUtil.m7719a(enclosingClass);
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            Name2 name2M23594j = Name2.m23594j(((Enum) obj).name());
            Intrinsics.m19858e(name2M23594j, "identifier(...)");
            aVar.mo18936e(name2, classIdM7719a, name2M23594j);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            Intrinsics.m19858e(interfaces, "getInterfaces(...)");
            Class<?> cls = (Class) _Arrays.m22201h0(interfaces);
            Intrinsics.m19856c(cls);
            KotlinJvmBinaryClass.a aVarMo18935d = aVar.mo18935d(name2, reflectClassUtil.m7719a(cls));
            if (aVarMo18935d == null) {
                return;
            }
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Annotation");
            m7368h(aVarMo18935d, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        KotlinJvmBinaryClass.b bVarMo18933b = aVar.mo18933b(name2);
        if (bVarMo18933b == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i9 = 0;
        if (componentType.isEnum()) {
            Intrinsics.m19856c(componentType);
            ClassId classIdM7719a2 = reflectClassUtil.m7719a(componentType);
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i9 < length) {
                Object obj2 = objArr[i9];
                Intrinsics.m19857d(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                Name2 name2M23594j2 = Name2.m23594j(((Enum) obj2).name());
                Intrinsics.m19858e(name2M23594j2, "identifier(...)");
                bVarMo18933b.mo18944c(classIdM7719a2, name2M23594j2);
                i9++;
            }
        } else if (Intrinsics.m19854a(componentType, Class.class)) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i9 < length2) {
                Object obj3 = objArr2[i9];
                Intrinsics.m19857d(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                bVarMo18933b.mo18946e(m7361a((Class) obj3));
                i9++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i9 < length3) {
                Object obj4 = objArr3[i9];
                Intrinsics.m19856c(componentType);
                KotlinJvmBinaryClass.a aVarMo18945d = bVarMo18933b.mo18945d(reflectClassUtil.m7719a(componentType));
                if (aVarMo18945d != null) {
                    Intrinsics.m19857d(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    m7368h(aVarMo18945d, (Annotation) obj4, componentType);
                }
                i9++;
            }
        } else {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i9 < length4) {
                bVarMo18933b.mo18943b(objArr4[i9]);
                i9++;
            }
        }
        bVarMo18933b.mo18942a();
    }

    /* JADX INFO: renamed from: h */
    public final void m7368h(KotlinJvmBinaryClass.a aVar, Annotation annotation, Class<?> cls) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics.m19858e(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                Intrinsics.m19856c(objInvoke);
                Name2 name2M23594j = Name2.m23594j(method.getName());
                Intrinsics.m19858e(name2M23594j, "identifier(...)");
                m7367g(aVar, name2M23594j, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.mo18940a();
    }

    /* JADX INFO: renamed from: i */
    public final void m7369i(Class<?> klass, KotlinJvmBinaryClass.d memberVisitor) {
        Intrinsics.m19859f(klass, "klass");
        Intrinsics.m19859f(memberVisitor, "memberVisitor");
        m7365e(klass, memberVisitor);
        m7363c(klass, memberVisitor);
        m7364d(klass, memberVisitor);
    }
}
