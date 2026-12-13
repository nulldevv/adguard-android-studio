package p008A7;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p129M8.C1287n;
import p129M8.Sequence2;
import p129M8._Sequences;
import p139N8.StringsJVM;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Iterables2;
import p334f7._Collections;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.KTypeBase;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: A7.u, reason: use source file name */
/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\t8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LA7/n;", "", "forceWrapper", "Ljava/lang/reflect/Type;", "c", "(LA7/n;Z)Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "jClass", "", "LA7/p;", "arguments", "e", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", "h", "(Ljava/lang/reflect/Type;)Ljava/lang/String;", "f", "(LA7/n;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(LA7/n;)V", "javaType", "g", "(LA7/p;)Ljava/lang/reflect/Type;", "(LA7/p;)V", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class TypesJVM4 {

    /* JADX INFO: renamed from: A7.u$a */
    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f263a;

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
            f263a = iArr;
        }
    }

    /* JADX INFO: renamed from: A7.u$b */
    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Class<?>, Class<?>> {

        /* JADX INFO: renamed from: e */
        public static final b f264e = new b();

        public b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke(Class<?> p10) {
            Intrinsics3.m34267g(p10, "p0");
            return p10.getComponentType();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Type m242c(KType kType, boolean z9) {
        KClassifier kClassifierMo228e = kType.mo228e();
        if (kClassifierMo228e instanceof KTypeParameter) {
            return new TypesJVM3((KTypeParameter) kClassifierMo228e);
        }
        if (!(kClassifierMo228e instanceof KClass)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + kType);
        }
        KClass kClass = (KClass) kClassifierMo228e;
        Class clsM37984c = z9 ? JvmClassMapping.m37984c(kClass) : JvmClassMapping.m37983b(kClass);
        List<KTypeProjection> arguments = kType.getArguments();
        if (arguments.isEmpty()) {
            return clsM37984c;
        }
        if (!clsM37984c.isArray()) {
            return m244e(clsM37984c, arguments);
        }
        if (clsM37984c.getComponentType().isPrimitive()) {
            return clsM37984c;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) _Collections.m28181O0(arguments);
        if (kTypeProjection == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + kType);
        }
        KVariance variance = kTypeProjection.getVariance();
        KType type = kTypeProjection.getType();
        int i10 = variance == null ? -1 : a.f263a[variance.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsM37984c;
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics3.m34264d(type);
        Type typeM243d = m243d(type, false, 1, null);
        return typeM243d instanceof Class ? clsM37984c : new TypesJVM(typeM243d);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Type m243d(KType kType, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        return m242c(kType, z9);
    }

    /* JADX INFO: renamed from: e */
    public static final Type m244e(Class<?> cls, List<KTypeProjection> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m246g((KTypeProjection) it.next()));
            }
            return new TypesJVM2(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m246g((KTypeProjection) it2.next()));
            }
            return new TypesJVM2(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeM244e = m244e(declaringClass, list.subList(length, list.size()));
        List<KTypeProjection> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m246g((KTypeProjection) it3.next()));
        }
        return new TypesJVM2(cls, typeM244e, arrayList3);
    }

    /* JADX INFO: renamed from: f */
    public static final Type m245f(KType kType) {
        Type typeMo1871q;
        Intrinsics3.m34267g(kType, "<this>");
        return (!(kType instanceof KTypeBase) || (typeMo1871q = ((KTypeBase) kType).mo1871q()) == null) ? m243d(kType, false, 1, null) : typeMo1871q;
    }

    /* JADX INFO: renamed from: g */
    public static final Type m246g(KTypeProjection kTypeProjection) {
        KVariance kVarianceM234d = kTypeProjection.m234d();
        if (kVarianceM234d == null) {
            return TypesJVM5.f265j.m250a();
        }
        KType kTypeM233c = kTypeProjection.m233c();
        Intrinsics3.m34264d(kTypeM233c);
        int i10 = a.f263a[kVarianceM234d.ordinal()];
        if (i10 == 1) {
            return new TypesJVM5(null, m242c(kTypeM233c, true));
        }
        if (i10 == 2) {
            return m242c(kTypeM233c, true);
        }
        if (i10 == 3) {
            return new TypesJVM5(m242c(kTypeM233c, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    public static final String m247h(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            Sequence2 sequence2M8213h = C1287n.m8213h(type, b.f264e);
            name = ((Class) _Sequences.m8238x(sequence2M8213h)).getName() + StringsJVM.m8978A("[]", _Sequences.m8227m(sequence2M8213h));
        } else {
            name = cls.getName();
        }
        Intrinsics3.m34264d(name);
        return name;
    }
}
