package p097K6;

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
import p007A6.JvmClassMapping;
import p079I6.KCallable;
import p079I6.KDeclarationContainer;
import p079I6.KFunction;
import p079I6.KProperty;
import p079I6.KProperty4;
import p079I6.KType;
import p079I6.TypesJVM4;
import p088J6.KClasses;
import p106L6.C7932N;
import p106L6.KCallableImpl;
import p106L6.KPackageImpl;
import p106L6.KPropertyImpl;
import p106L6.KTypeImpl;
import p115M6.Caller2;
import p205W6.ReflectKotlinClass2;
import p357k7.KotlinClassHeader;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: K6.c, reason: use source file name */
/* JADX INFO: compiled from: ReflectJvmMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a+\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u000b*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"/\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e\"\u0004\b\u0000\u0010\u001d*\b\u0012\u0004\u0012\u00028\u00000\b8F¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 \"\u0015\u0010(\u001a\u00020%*\u00020$8F¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u001b\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u001b\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010-\"-\u0010.\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\"\b\b\u0000\u0010\u001d*\u00020/*\b\u0012\u0004\u0012\u00028\u00000\u001e8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00062"}, m19802d2 = {"Ljava/lang/reflect/Member;", "LI6/e;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/reflect/Member;)LI6/e;", "", "LI6/c;", "Ljava/lang/reflect/Method;", "method", "LI6/f;", "a", "(Ljava/util/Collection;Ljava/lang/reflect/Method;)LI6/f;", "Ljava/lang/reflect/Field;", "field", "LI6/k;", "b", "(Ljava/util/Collection;Ljava/lang/reflect/Field;)LI6/k;", DateTokenConverter.CONVERTER_KEY, "(LI6/k;)Ljava/lang/reflect/Field;", "javaField", "e", "(LI6/k;)Ljava/lang/reflect/Method;", "javaGetter", "LI6/g;", "g", "(LI6/g;)Ljava/lang/reflect/Method;", "javaSetter", "f", "(LI6/f;)Ljava/lang/reflect/Method;", "javaMethod", "T", "Ljava/lang/reflect/Constructor;", "c", "(LI6/f;)Ljava/lang/reflect/Constructor;", "getJavaConstructor$annotations", "(LI6/f;)V", "javaConstructor", "LI6/n;", "Ljava/lang/reflect/Type;", "h", "(LI6/n;)Ljava/lang/reflect/Type;", "javaType", "l", "(Ljava/lang/reflect/Field;)LI6/k;", "kotlinProperty", "k", "(Ljava/lang/reflect/Method;)LI6/f;", "kotlinFunction", "", "j", "(Ljava/lang/reflect/Constructor;)LI6/f;", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ReflectJvmMapping {

    /* JADX INFO: renamed from: K6.c$a */
    /* JADX INFO: compiled from: ReflectJvmMapping.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2780a;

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
            f2780a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final KFunction<?> m3377a(Collection<? extends KCallable<?>> collection, Method method) {
        for (KCallable<?> kCallable : collection) {
            if ((kCallable instanceof KFunction) && Intrinsics.m19854a(kCallable.getName(), method.getName())) {
                KFunction<?> kFunction = (KFunction) kCallable;
                if (Intrinsics.m19854a(m3382f(kFunction), method)) {
                    return kFunction;
                }
            }
        }
        for (KCallable<?> kCallable2 : collection) {
            if ((kCallable2 instanceof KFunction) && !Intrinsics.m19854a(kCallable2.getName(), method.getName())) {
                KFunction<?> kFunction2 = (KFunction) kCallable2;
                if (Intrinsics.m19854a(m3382f(kFunction2), method)) {
                    return kFunction2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KProperty4<?> m3378b(Collection<? extends KCallable<?>> collection, Field field) {
        for (KCallable<?> kCallable : collection) {
            if ((kCallable instanceof KProperty4) && Intrinsics.m19854a(kCallable.getName(), field.getName())) {
                KProperty4<?> kProperty4 = (KProperty4) kCallable;
                if (Intrinsics.m19854a(m3380d(kProperty4), field)) {
                    return kProperty4;
                }
            }
        }
        for (KCallable<?> kCallable2 : collection) {
            if ((kCallable2 instanceof KProperty4) && !Intrinsics.m19854a(kCallable2.getName(), field.getName())) {
                KProperty4<?> kProperty5 = (KProperty4) kCallable2;
                if (Intrinsics.m19854a(m3380d(kProperty5), field)) {
                    return kProperty5;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Constructor<T> m3379c(KFunction<? extends T> kFunction) {
        Caller2<?> caller2Mo3683C;
        Intrinsics.m19859f(kFunction, "<this>");
        KCallableImpl<?> kCallableImplM3764b = C7932N.m3764b(kFunction);
        Member member = (kCallableImplM3764b == null || (caller2Mo3683C = kCallableImplM3764b.mo3683C()) == null) ? null : caller2Mo3683C.getMember();
        if (member instanceof Constructor) {
            return (Constructor) member;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final Field m3380d(KProperty4<?> kProperty4) {
        Intrinsics.m19859f(kProperty4, "<this>");
        KPropertyImpl<?> kPropertyImplM3766d = C7932N.m3766d(kProperty4);
        if (kPropertyImplM3766d != null) {
            return kPropertyImplM3766d.m3693O();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final Method m3381e(KProperty4<?> kProperty4) {
        Intrinsics.m19859f(kProperty4, "<this>");
        return m3382f(kProperty4.getGetter());
    }

    /* JADX INFO: renamed from: f */
    public static final Method m3382f(KFunction<?> kFunction) {
        Caller2<?> caller2Mo3683C;
        Intrinsics.m19859f(kFunction, "<this>");
        KCallableImpl<?> kCallableImplM3764b = C7932N.m3764b(kFunction);
        Member member = (kCallableImplM3764b == null || (caller2Mo3683C = kCallableImplM3764b.mo3683C()) == null) ? null : caller2Mo3683C.getMember();
        if (member instanceof Method) {
            return (Method) member;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final Method m3383g(KProperty<?> kProperty) {
        Intrinsics.m19859f(kProperty, "<this>");
        return m3382f(kProperty.getSetter());
    }

    /* JADX INFO: renamed from: h */
    public static final Type m3384h(KType kType) {
        Intrinsics.m19859f(kType, "<this>");
        Type typeMo3715q = ((KTypeImpl) kType).mo3715q();
        return typeMo3715q == null ? TypesJVM4.m2477f(kType) : typeMo3715q;
    }

    /* JADX INFO: renamed from: i */
    public static final KDeclarationContainer m3385i(Member member) {
        KotlinClassHeader kotlinClassHeaderMo7375b;
        ReflectKotlinClass2.a aVar = ReflectKotlinClass2.f6135c;
        Class<?> declaringClass = member.getDeclaringClass();
        Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
        ReflectKotlinClass2 reflectKotlinClass2M7379a = aVar.m7379a(declaringClass);
        KotlinClassHeader.a aVarM19763c = (reflectKotlinClass2M7379a == null || (kotlinClassHeaderMo7375b = reflectKotlinClass2M7379a.mo7375b()) == null) ? null : kotlinClassHeaderMo7375b.m19763c();
        int i9 = aVarM19763c == null ? -1 : a.f2780a[aVarM19763c.ordinal()];
        if (i9 != 1 && i9 != 2 && i9 != 3) {
            return null;
        }
        Class<?> declaringClass2 = member.getDeclaringClass();
        Intrinsics.m19858e(declaringClass2, "getDeclaringClass(...)");
        return new KPackageImpl(declaringClass2);
    }

    /* JADX INFO: renamed from: j */
    public static final <T> KFunction<T> m3386j(Constructor<T> constructor) {
        T next;
        Intrinsics.m19859f(constructor, "<this>");
        Class<T> declaringClass = constructor.getDeclaringClass();
        Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
        Iterator<T> it = JvmClassMapping.m222e(declaringClass).mo3861g().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m19854a(m3379c((KFunction) next), constructor)) {
                return (KFunction) next;
            }
        }
        next = null;
        return (KFunction) next;
    }

    /* JADX INFO: renamed from: k */
    public static final KFunction<?> m3387k(Method method) {
        KFunction<?> kFunctionM3377a;
        Intrinsics.m19859f(method, "<this>");
        if (Modifier.isStatic(method.getModifiers())) {
            KDeclarationContainer kDeclarationContainerM3385i = m3385i(method);
            if (kDeclarationContainerM3385i != null) {
                return m3377a(kDeclarationContainerM3385i.mo2454a(), method);
            }
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
            KClass<?> kClassM2951a = KClasses.m2951a(JvmClassMapping.m222e(declaringClass));
            if (kClassM2951a != null) {
                Class clsM219b = JvmClassMapping.m219b(kClassM2951a);
                String name = method.getName();
                Intrinsics.m19858e(name, "getName(...)");
                Class<?>[] parameterTypes = method.getParameterTypes();
                Intrinsics.m19858e(parameterTypes, "getParameterTypes(...)");
                Method methodM3772j = C7932N.m3772j(clsM219b, name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
                if (methodM3772j != null && (kFunctionM3377a = m3377a(KClasses.m2954d(kClassM2951a), methodM3772j)) != null) {
                    return kFunctionM3377a;
                }
            }
        }
        Class<?> declaringClass2 = method.getDeclaringClass();
        Intrinsics.m19858e(declaringClass2, "getDeclaringClass(...)");
        return m3377a(KClasses.m2954d(JvmClassMapping.m222e(declaringClass2)), method);
    }

    /* JADX INFO: renamed from: l */
    public static final KProperty4<?> m3388l(Field field) {
        KProperty4<?> kProperty4M3378b;
        Intrinsics.m19859f(field, "<this>");
        if (field.isSynthetic()) {
            return null;
        }
        if (Modifier.isStatic(field.getModifiers())) {
            KDeclarationContainer kDeclarationContainerM3385i = m3385i(field);
            if (kDeclarationContainerM3385i != null) {
                return m3378b(kDeclarationContainerM3385i.mo2454a(), field);
            }
            Class<?> declaringClass = field.getDeclaringClass();
            Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
            KClass<?> kClassM2951a = KClasses.m2951a(JvmClassMapping.m222e(declaringClass));
            if (kClassM2951a != null) {
                Class<?> declaringClass2 = field.getDeclaringClass();
                Intrinsics.m19858e(declaringClass2, "getDeclaringClass(...)");
                String name = field.getName();
                Intrinsics.m19858e(name, "getName(...)");
                Field fieldM3771i = C7932N.m3771i(declaringClass2, name);
                if (fieldM3771i != null && (kProperty4M3378b = m3378b(KClasses.m2955e(kClassM2951a), fieldM3771i)) != null) {
                    return kProperty4M3378b;
                }
            }
        }
        Class<?> declaringClass3 = field.getDeclaringClass();
        Intrinsics.m19858e(declaringClass3, "getDeclaringClass(...)");
        return m3378b(KClasses.m2955e(JvmClassMapping.m222e(declaringClass3)), field);
    }
}
