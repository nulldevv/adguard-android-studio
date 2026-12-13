package p148O7;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p068G7.PrimitiveType;
import p068G7.StandardNames;
import p088I7.JavaToKotlinClassMap;
import p158P7.reflectClassUtil;
import p284b8.KotlinJvmBinaryClass;
import p334f7._Arrays;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p368i8.SpecialNames;
import p434o8.ClassLiteralValue;
import p467r8.JvmPrimitiveType;
import p477s7.JvmClassMapping;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.c, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClass {

    /* JADX INFO: renamed from: a */
    public static final ReflectKotlinClass f7963a = new ReflectKotlinClass();

    /* JADX INFO: renamed from: a */
    public final ClassLiteralValue m9292a(Class<?> cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
            Intrinsics3.m34266f(cls, "getComponentType(...)");
        }
        if (!cls.isPrimitive()) {
            ClassId classIdM9730a = reflectClassUtil.m9730a(cls);
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f5450a;
            FqName fqNameM29854b = classIdM9730a.m29854b();
            Intrinsics3.m34266f(fqNameM29854b, "asSingleFqName(...)");
            ClassId classIdM6389m = javaToKotlinClassMap.m6389m(fqNameM29854b);
            if (classIdM6389m != null) {
                classIdM9730a = classIdM6389m;
            }
            return new ClassLiteralValue(classIdM9730a, i10);
        }
        if (Intrinsics3.m34262b(cls, Void.TYPE)) {
            ClassId classIdM29853m = ClassId.m29853m(StandardNames.a.f2802f.m29886l());
            Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
            return new ClassLiteralValue(classIdM29853m, i10);
        }
        PrimitiveType primitiveType = JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
        Intrinsics3.m34266f(primitiveType, "getPrimitiveType(...)");
        if (i10 > 0) {
            ClassId classIdM29853m2 = ClassId.m29853m(primitiveType.getArrayTypeFqName());
            Intrinsics3.m34266f(classIdM29853m2, "topLevel(...)");
            return new ClassLiteralValue(classIdM29853m2, i10 - 1);
        }
        ClassId classIdM29853m3 = ClassId.m29853m(primitiveType.getTypeFqName());
        Intrinsics3.m34266f(classIdM29853m3, "topLevel(...)");
        return new ClassLiteralValue(classIdM29853m3, i10);
    }

    /* JADX INFO: renamed from: b */
    public final void m9293b(Class<?> klass, KotlinJvmBinaryClass.c visitor) {
        Intrinsics3.m34267g(klass, "klass");
        Intrinsics3.m34267g(visitor, "visitor");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        Intrinsics3.m34266f(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            Intrinsics3.m34264d(annotation);
            m9297f(visitor, annotation);
        }
        visitor.mo3292a();
    }

    /* JADX INFO: renamed from: c */
    public final void m9294c(Class<?> cls, KotlinJvmBinaryClass.d dVar) throws InvocationTargetException {
        Constructor<?>[] constructorArr;
        int i10;
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        Intrinsics3.m34266f(declaredConstructors, "getDeclaredConstructors(...)");
        int length = declaredConstructors.length;
        int i11 = 0;
        while (i11 < length) {
            Constructor<?> constructor = declaredConstructors[i11];
            Name2 name2 = SpecialNames.f33782i;
            ReflectKotlinClass4 reflectKotlinClass4 = ReflectKotlinClass4.f7977a;
            Intrinsics3.m34264d(constructor);
            KotlinJvmBinaryClass.e eVarMo15731b = dVar.mo15731b(name2, reflectKotlinClass4.m9327a(constructor));
            if (eVarMo15731b == null) {
                constructorArr = declaredConstructors;
                i10 = length;
            } else {
                Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                Intrinsics3.m34266f(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics3.m34264d(annotation);
                    m9297f(eVarMo15731b, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                Intrinsics3.m34264d(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length2 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length3 = parameterAnnotations.length;
                    for (int i12 = 0; i12 < length3; i12++) {
                        Annotation[] annotationArr = parameterAnnotations[i12];
                        Intrinsics3.m34264d(annotationArr);
                        int length4 = annotationArr.length;
                        int i13 = 0;
                        while (i13 < length4) {
                            Annotation annotation2 = annotationArr[i13];
                            Class<?> clsM37983b = JvmClassMapping.m37983b(JvmClassMapping.m37982a(annotation2));
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            ClassId classIdM9730a = reflectClassUtil.m9730a(clsM37983b);
                            int i14 = length;
                            Intrinsics3.m34264d(annotation2);
                            KotlinJvmBinaryClass.a aVarMo15732b = eVarMo15731b.mo15732b(i12 + length2, classIdM9730a, new ReflectAnnotationSource(annotation2));
                            if (aVarMo15732b != null) {
                                f7963a.m9299h(aVarMo15732b, annotation2, clsM37983b);
                            }
                            i13++;
                            declaredConstructors = constructorArr2;
                            length = i14;
                        }
                    }
                }
                constructorArr = declaredConstructors;
                i10 = length;
                eVarMo15731b.mo3292a();
            }
            i11++;
            declaredConstructors = constructorArr;
            length = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9295d(Class<?> cls, KotlinJvmBinaryClass.d dVar) throws InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics3.m34266f(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            Name2 name2M29897j = Name2.m29897j(field.getName());
            Intrinsics3.m34266f(name2M29897j, "identifier(...)");
            ReflectKotlinClass4 reflectKotlinClass4 = ReflectKotlinClass4.f7977a;
            Intrinsics3.m34264d(field);
            KotlinJvmBinaryClass.c cVarMo15730a = dVar.mo15730a(name2M29897j, reflectKotlinClass4.m9328b(field), null);
            if (cVarMo15730a != null) {
                Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                Intrinsics3.m34266f(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics3.m34264d(annotation);
                    m9297f(cVarMo15730a, annotation);
                }
                cVarMo15730a.mo3292a();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m9296e(Class<?> cls, KotlinJvmBinaryClass.d dVar) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics3.m34266f(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            Name2 name2M29897j = Name2.m29897j(method.getName());
            Intrinsics3.m34266f(name2M29897j, "identifier(...)");
            ReflectKotlinClass4 reflectKotlinClass4 = ReflectKotlinClass4.f7977a;
            Intrinsics3.m34264d(method);
            KotlinJvmBinaryClass.e eVarMo15731b = dVar.mo15731b(name2M29897j, reflectKotlinClass4.m9329c(method));
            if (eVarMo15731b != null) {
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                Intrinsics3.m34266f(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics3.m34264d(annotation);
                    m9297f(eVarMo15731b, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                Intrinsics3.m34266f(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    Annotation[] annotationArr2 = annotationArr[i10];
                    Intrinsics3.m34264d(annotationArr2);
                    for (Annotation annotation2 : annotationArr2) {
                        Class<?> clsM37983b = JvmClassMapping.m37983b(JvmClassMapping.m37982a(annotation2));
                        ClassId classIdM9730a = reflectClassUtil.m9730a(clsM37983b);
                        Intrinsics3.m34264d(annotation2);
                        KotlinJvmBinaryClass.a aVarMo15732b = eVarMo15731b.mo15732b(i10, classIdM9730a, new ReflectAnnotationSource(annotation2));
                        if (aVarMo15732b != null) {
                            f7963a.m9299h(aVarMo15732b, annotation2, clsM37983b);
                        }
                    }
                }
                eVarMo15731b.mo3292a();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m9297f(KotlinJvmBinaryClass.c cVar, Annotation annotation) throws InvocationTargetException {
        Class<?> clsM37983b = JvmClassMapping.m37983b(JvmClassMapping.m37982a(annotation));
        KotlinJvmBinaryClass.a aVarMo3293c = cVar.mo3293c(reflectClassUtil.m9730a(clsM37983b), new ReflectAnnotationSource(annotation));
        if (aVarMo3293c != null) {
            f7963a.m9299h(aVarMo3293c, annotation, clsM37983b);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9298g(KotlinJvmBinaryClass.a aVar, Name2 name2, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (Intrinsics3.m34262b(enclosingClass, Class.class)) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.mo15775d(name2, m9292a((Class) obj));
            return;
        }
        if (ReflectKotlinClass3.f7970a.contains(enclosingClass)) {
            aVar.mo15777f(name2, obj);
            return;
        }
        if (reflectClassUtil.m9736g(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            Intrinsics3.m34264d(enclosingClass);
            ClassId classIdM9730a = reflectClassUtil.m9730a(enclosingClass);
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            Name2 name2M29897j = Name2.m29897j(((Enum) obj).name());
            Intrinsics3.m34266f(name2M29897j, "identifier(...)");
            aVar.mo15773b(name2, classIdM9730a, name2M29897j);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            Intrinsics3.m34266f(interfaces, "getInterfaces(...)");
            Class<?> cls = (Class) _Arrays.m28503k0(interfaces);
            Intrinsics3.m34264d(cls);
            KotlinJvmBinaryClass.a aVarMo15774c = aVar.mo15774c(name2, reflectClassUtil.m9730a(cls));
            if (aVarMo15774c == null) {
                return;
            }
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Annotation");
            m9299h(aVarMo15774c, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        KotlinJvmBinaryClass.b bVarMo15776e = aVar.mo15776e(name2);
        if (bVarMo15776e == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i10 = 0;
        if (componentType.isEnum()) {
            Intrinsics3.m34264d(componentType);
            ClassId classIdM9730a2 = reflectClassUtil.m9730a(componentType);
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i10 < length) {
                Object obj2 = objArr[i10];
                Intrinsics3.m34265e(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                Name2 name2M29897j2 = Name2.m29897j(((Enum) obj2).name());
                Intrinsics3.m34266f(name2M29897j2, "identifier(...)");
                bVarMo15776e.mo15786e(classIdM9730a2, name2M29897j2);
                i10++;
            }
        } else if (Intrinsics3.m34262b(componentType, Class.class)) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i10 < length2) {
                Object obj3 = objArr2[i10];
                Intrinsics3.m34265e(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                bVarMo15776e.mo15784c(m9292a((Class) obj3));
                i10++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i10 < length3) {
                Object obj4 = objArr3[i10];
                Intrinsics3.m34264d(componentType);
                KotlinJvmBinaryClass.a aVarMo15785d = bVarMo15776e.mo15785d(reflectClassUtil.m9730a(componentType));
                if (aVarMo15785d != null) {
                    Intrinsics3.m34265e(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    m9299h(aVarMo15785d, (Annotation) obj4, componentType);
                }
                i10++;
            }
        } else {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i10 < length4) {
                bVarMo15776e.mo15783b(objArr4[i10]);
                i10++;
            }
        }
        bVarMo15776e.mo15782a();
    }

    /* JADX INFO: renamed from: h */
    public final void m9299h(KotlinJvmBinaryClass.a aVar, Annotation annotation, Class<?> cls) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics3.m34266f(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                Intrinsics3.m34264d(objInvoke);
                Name2 name2M29897j = Name2.m29897j(method.getName());
                Intrinsics3.m34266f(name2M29897j, "identifier(...)");
                m9298g(aVar, name2M29897j, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.mo15780a();
    }

    /* JADX INFO: renamed from: i */
    public final void m9300i(Class<?> klass, KotlinJvmBinaryClass.d memberVisitor) {
        Intrinsics3.m34267g(klass, "klass");
        Intrinsics3.m34267g(memberVisitor, "memberVisitor");
        m9296e(klass, memberVisitor);
        m9294c(klass, memberVisitor);
        m9295d(klass, memberVisitor);
    }
}
