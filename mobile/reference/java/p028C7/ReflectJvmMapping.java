package p028C7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p008A7.KCallable;
import p008A7.KDeclarationContainer;
import p008A7.KFunction;
import p008A7.KProperty;
import p008A7.KProperty4;
import p008A7.KType;
import p008A7.TypesJVM4;
import p018B7.KClasses;
import p038D7.C11746N;
import p038D7.KCallableImpl;
import p038D7.KPackageImpl;
import p038D7.KPropertyImpl;
import p038D7.KTypeImpl;
import p048E7.Caller2;
import p148O7.ReflectKotlinClass2;
import p295c8.KotlinClassHeader;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: C7.c, reason: use source file name */
/* JADX INFO: compiled from: ReflectJvmMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a+\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u000b*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"/\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e\"\u0004\b\u0000\u0010\u001d*\b\u0012\u0004\u0012\u00028\u00000\b8F¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 \"\u0015\u0010(\u001a\u00020%*\u00020$8F¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u001b\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u001b\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010-\"-\u0010.\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\"\b\b\u0000\u0010\u001d*\u00020/*\b\u0012\u0004\u0012\u00028\u00000\u001e8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00062"}, m34209d2 = {"Ljava/lang/reflect/Member;", "LA7/e;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/reflect/Member;)LA7/e;", "", "LA7/c;", "Ljava/lang/reflect/Method;", "method", "LA7/f;", "a", "(Ljava/util/Collection;Ljava/lang/reflect/Method;)LA7/f;", "Ljava/lang/reflect/Field;", "field", "LA7/k;", "b", "(Ljava/util/Collection;Ljava/lang/reflect/Field;)LA7/k;", DateTokenConverter.CONVERTER_KEY, "(LA7/k;)Ljava/lang/reflect/Field;", "javaField", "e", "(LA7/k;)Ljava/lang/reflect/Method;", "javaGetter", "LA7/g;", "g", "(LA7/g;)Ljava/lang/reflect/Method;", "javaSetter", "f", "(LA7/f;)Ljava/lang/reflect/Method;", "javaMethod", "T", "Ljava/lang/reflect/Constructor;", "c", "(LA7/f;)Ljava/lang/reflect/Constructor;", "getJavaConstructor$annotations", "(LA7/f;)V", "javaConstructor", "LA7/n;", "Ljava/lang/reflect/Type;", "h", "(LA7/n;)Ljava/lang/reflect/Type;", "javaType", "l", "(Ljava/lang/reflect/Field;)LA7/k;", "kotlinProperty", "k", "(Ljava/lang/reflect/Method;)LA7/f;", "kotlinFunction", "", "j", "(Ljava/lang/reflect/Constructor;)LA7/f;", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ReflectJvmMapping {

    /* JADX INFO: renamed from: C7.c$a */
    /* JADX INFO: compiled from: ReflectJvmMapping.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f867a;

        static {
            int[] iArr = new int[KotlinClassHeader.a.values().length];
            try {
                iArr[KotlinClassHeader.a.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.a.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.a.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f867a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final KFunction<?> m1379a(Collection<? extends KCallable<?>> collection, Method method) {
        for (KCallable<?> kCallable : collection) {
            if ((kCallable instanceof KFunction) && Intrinsics3.m34262b(kCallable.getName(), method.getName())) {
                KFunction<?> kFunction = (KFunction) kCallable;
                if (Intrinsics3.m34262b(m1384f(kFunction), method)) {
                    return kFunction;
                }
            }
        }
        for (KCallable<?> kCallable2 : collection) {
            if ((kCallable2 instanceof KFunction) && !Intrinsics3.m34262b(kCallable2.getName(), method.getName())) {
                KFunction<?> kFunction2 = (KFunction) kCallable2;
                if (Intrinsics3.m34262b(m1384f(kFunction2), method)) {
                    return kFunction2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KProperty4<?> m1380b(Collection<? extends KCallable<?>> collection, Field field) {
        for (KCallable<?> kCallable : collection) {
            if ((kCallable instanceof KProperty4) && Intrinsics3.m34262b(kCallable.getName(), field.getName())) {
                KProperty4<?> kProperty4 = (KProperty4) kCallable;
                if (Intrinsics3.m34262b(m1382d(kProperty4), field)) {
                    return kProperty4;
                }
            }
        }
        for (KCallable<?> kCallable2 : collection) {
            if ((kCallable2 instanceof KProperty4) && !Intrinsics3.m34262b(kCallable2.getName(), field.getName())) {
                KProperty4<?> kProperty5 = (KProperty4) kCallable2;
                if (Intrinsics3.m34262b(m1382d(kProperty5), field)) {
                    return kProperty5;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Constructor<T> m1381c(KFunction<? extends T> kFunction) {
        Caller2<?> caller2Mo1839C;
        Intrinsics3.m34267g(kFunction, "<this>");
        KCallableImpl<?> kCallableImplM1920b = C11746N.m1920b(kFunction);
        Member member = (kCallableImplM1920b == null || (caller2Mo1839C = kCallableImplM1920b.mo1839C()) == null) ? null : caller2Mo1839C.getMember();
        if (member instanceof Constructor) {
            return (Constructor) member;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final Field m1382d(KProperty4<?> kProperty4) {
        Intrinsics3.m34267g(kProperty4, "<this>");
        KPropertyImpl<?> kPropertyImplM1922d = C11746N.m1922d(kProperty4);
        if (kPropertyImplM1922d != null) {
            return kPropertyImplM1922d.m1849O();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final Method m1383e(KProperty4<?> kProperty4) {
        Intrinsics3.m34267g(kProperty4, "<this>");
        return m1384f(kProperty4.getGetter());
    }

    /* JADX INFO: renamed from: f */
    public static final Method m1384f(KFunction<?> kFunction) {
        Caller2<?> caller2Mo1839C;
        Intrinsics3.m34267g(kFunction, "<this>");
        KCallableImpl<?> kCallableImplM1920b = C11746N.m1920b(kFunction);
        Member member = (kCallableImplM1920b == null || (caller2Mo1839C = kCallableImplM1920b.mo1839C()) == null) ? null : caller2Mo1839C.getMember();
        if (member instanceof Method) {
            return (Method) member;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final Method m1385g(KProperty<?> kProperty) {
        Intrinsics3.m34267g(kProperty, "<this>");
        return m1384f(kProperty.getSetter());
    }

    /* JADX INFO: renamed from: h */
    public static final Type m1386h(KType kType) {
        Intrinsics3.m34267g(kType, "<this>");
        Type typeMo1871q = ((KTypeImpl) kType).mo1871q();
        return typeMo1871q == null ? TypesJVM4.m245f(kType) : typeMo1871q;
    }

    /* JADX INFO: renamed from: i */
    public static final KDeclarationContainer m1387i(Member member) {
        KotlinClassHeader kotlinClassHeaderMo9306b;
        ReflectKotlinClass2.a aVar = ReflectKotlinClass2.f7965c;
        Class<?> declaringClass = member.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
        ReflectKotlinClass2 reflectKotlinClass2M9310a = aVar.m9310a(declaringClass);
        KotlinClassHeader.a aVarM16393c = (reflectKotlinClass2M9310a == null || (kotlinClassHeaderMo9306b = reflectKotlinClass2M9310a.mo9306b()) == null) ? null : kotlinClassHeaderMo9306b.m16393c();
        int i10 = aVarM16393c == null ? -1 : a.f867a[aVarM16393c.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            return null;
        }
        Class<?> declaringClass2 = member.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass2, "getDeclaringClass(...)");
        return new KPackageImpl(declaringClass2);
    }

    /* JADX INFO: renamed from: j */
    public static final <T> KFunction<T> m1388j(Constructor<T> constructor) {
        T next;
        Intrinsics3.m34267g(constructor, "<this>");
        Class<T> declaringClass = constructor.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
        Iterator<T> it = JvmClassMapping.m37986e(declaringClass).mo2016g().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics3.m34262b(m1381c((KFunction) next), constructor)) {
                return (KFunction) next;
            }
        }
        next = null;
        return (KFunction) next;
    }

    /* JADX INFO: renamed from: k */
    public static final KFunction<?> m1389k(Method method) {
        KFunction<?> kFunctionM1379a;
        Intrinsics3.m34267g(method, "<this>");
        if (Modifier.isStatic(method.getModifiers())) {
            KDeclarationContainer kDeclarationContainerM1387i = m1387i(method);
            if (kDeclarationContainerM1387i != null) {
                return m1379a(kDeclarationContainerM1387i.mo222a(), method);
            }
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
            KClass<?> kClassM765a = KClasses.m765a(JvmClassMapping.m37986e(declaringClass));
            if (kClassM765a != null) {
                Class clsM37983b = JvmClassMapping.m37983b(kClassM765a);
                String name = method.getName();
                Intrinsics3.m34266f(name, "getName(...)");
                Class<?>[] parameterTypes = method.getParameterTypes();
                Intrinsics3.m34266f(parameterTypes, "getParameterTypes(...)");
                Method methodM1928j = C11746N.m1928j(clsM37983b, name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
                if (methodM1928j != null && (kFunctionM1379a = m1379a(KClasses.m768d(kClassM765a), methodM1928j)) != null) {
                    return kFunctionM1379a;
                }
            }
        }
        Class<?> declaringClass2 = method.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass2, "getDeclaringClass(...)");
        return m1379a(KClasses.m768d(JvmClassMapping.m37986e(declaringClass2)), method);
    }

    /* JADX INFO: renamed from: l */
    public static final KProperty4<?> m1390l(Field field) {
        KProperty4<?> kProperty4M1380b;
        Intrinsics3.m34267g(field, "<this>");
        if (field.isSynthetic()) {
            return null;
        }
        if (Modifier.isStatic(field.getModifiers())) {
            KDeclarationContainer kDeclarationContainerM1387i = m1387i(field);
            if (kDeclarationContainerM1387i != null) {
                return m1380b(kDeclarationContainerM1387i.mo222a(), field);
            }
            Class<?> declaringClass = field.getDeclaringClass();
            Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
            KClass<?> kClassM765a = KClasses.m765a(JvmClassMapping.m37986e(declaringClass));
            if (kClassM765a != null) {
                Class<?> declaringClass2 = field.getDeclaringClass();
                Intrinsics3.m34266f(declaringClass2, "getDeclaringClass(...)");
                String name = field.getName();
                Intrinsics3.m34266f(name, "getName(...)");
                Field fieldM1927i = C11746N.m1927i(declaringClass2, name);
                if (fieldM1927i != null && (kProperty4M1380b = m1380b(KClasses.m769e(kClassM765a), fieldM1927i)) != null) {
                    return kProperty4M1380b;
                }
            }
        }
        Class<?> declaringClass3 = field.getDeclaringClass();
        Intrinsics3.m34266f(declaringClass3, "getDeclaringClass(...)");
        return m1380b(KClasses.m769e(JvmClassMapping.m37986e(declaringClass3)), field);
    }
}
