package p079I6;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p007A6.JvmClassMapping;
import p188U7.C1583n;
import p188U7.Sequence2;
import p188U7._Sequences;
import p197V7.StringsJVM;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.KTypeBase;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: I6.u, reason: use source file name */
/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\t8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"LI6/n;", "", "forceWrapper", "Ljava/lang/reflect/Type;", "c", "(LI6/n;Z)Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "jClass", "", "LI6/p;", "arguments", "e", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", "h", "(Ljava/lang/reflect/Type;)Ljava/lang/String;", "f", "(LI6/n;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(LI6/n;)V", "javaType", "g", "(LI6/p;)Ljava/lang/reflect/Type;", "(LI6/p;)V", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TypesJVM4 {

    /* JADX INFO: renamed from: I6.u$a */
    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2180a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2180a = iArr;
        }
    }

    /* JADX INFO: renamed from: I6.u$b */
    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Class<?>, Class<?>> {

        /* JADX INFO: renamed from: e */
        public static final b f2181e = new b();

        public b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke(Class<?> p9) {
            Intrinsics.m19859f(p9, "p0");
            return p9.getComponentType();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Type m2474c(KType kType, boolean z9) {
        KClassifier kClassifierMo2460e = kType.mo2460e();
        if (kClassifierMo2460e instanceof KTypeParameter) {
            return new TypesJVM3((KTypeParameter) kClassifierMo2460e);
        }
        if (!(kClassifierMo2460e instanceof KClass)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + kType);
        }
        KClass kClass = (KClass) kClassifierMo2460e;
        Class clsM220c = z9 ? JvmClassMapping.m220c(kClass) : JvmClassMapping.m219b(kClass);
        List<KTypeProjection> arguments = kType.getArguments();
        if (arguments.isEmpty()) {
            return clsM220c;
        }
        if (!clsM220c.isArray()) {
            return m2476e(clsM220c, arguments);
        }
        if (clsM220c.getComponentType().isPrimitive()) {
            return clsM220c;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) _Collections.m21889O0(arguments);
        if (kTypeProjection == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + kType);
        }
        KVariance variance = kTypeProjection.getVariance();
        KType type = kTypeProjection.getType();
        int i9 = variance == null ? -1 : a.f2180a[variance.ordinal()];
        if (i9 == -1 || i9 == 1) {
            return clsM220c;
        }
        if (i9 != 2 && i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.m19856c(type);
        Type typeM2475d = m2475d(type, false, 1, null);
        return typeM2475d instanceof Class ? clsM220c : new TypesJVM(typeM2475d);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Type m2475d(KType kType, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        return m2474c(kType, z9);
    }

    /* JADX INFO: renamed from: e */
    public static final Type m2476e(Class<?> cls, List<KTypeProjection> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m2478g((KTypeProjection) it.next()));
            }
            return new TypesJVM2(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m2478g((KTypeProjection) it2.next()));
            }
            return new TypesJVM2(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeM2476e = m2476e(declaringClass, list.subList(length, list.size()));
        List<KTypeProjection> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m2478g((KTypeProjection) it3.next()));
        }
        return new TypesJVM2(cls, typeM2476e, arrayList3);
    }

    /* JADX INFO: renamed from: f */
    public static final Type m2477f(KType kType) {
        Type typeMo3715q;
        Intrinsics.m19859f(kType, "<this>");
        return (!(kType instanceof KTypeBase) || (typeMo3715q = ((KTypeBase) kType).mo3715q()) == null) ? m2475d(kType, false, 1, null) : typeMo3715q;
    }

    /* JADX INFO: renamed from: g */
    public static final Type m2478g(KTypeProjection kTypeProjection) {
        KVariance kVarianceM2466d = kTypeProjection.m2466d();
        if (kVarianceM2466d == null) {
            return TypesJVM5.f2182j.m2482a();
        }
        KType kTypeM2465c = kTypeProjection.m2465c();
        Intrinsics.m19856c(kTypeM2465c);
        int i9 = a.f2180a[kVarianceM2466d.ordinal()];
        if (i9 == 1) {
            return new TypesJVM5(null, m2474c(kTypeM2465c, true));
        }
        if (i9 == 2) {
            return m2474c(kTypeM2465c, true);
        }
        if (i9 == 3) {
            return new TypesJVM5(m2474c(kTypeM2465c, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    public static final String m2479h(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            Sequence2 sequence2M6903i = C1583n.m6903i(type, b.f2181e);
            name = ((Class) _Sequences.m6926x(sequence2M6903i)).getName() + StringsJVM.m7124A("[]", _Sequences.m6915m(sequence2M6903i));
        } else {
            name = cls.getName();
        }
        Intrinsics.m19856c(name);
        return name;
    }
}
