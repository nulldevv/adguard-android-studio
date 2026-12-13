package p214X6;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p007A6.JvmClassMapping;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0108b;
import p016B6.InterfaceC0109c;
import p016B6.InterfaceC0110d;
import p016B6.InterfaceC0111e;
import p016B6.InterfaceC0112f;
import p016B6.InterfaceC0113g;
import p016B6.InterfaceC0114h;
import p016B6.InterfaceC0115i;
import p016B6.InterfaceC0116j;
import p016B6.InterfaceC0117k;
import p016B6.InterfaceC0118l;
import p016B6.InterfaceC0119m;
import p016B6.InterfaceC0120n;
import p016B6.InterfaceC0121o;
import p016B6.InterfaceC0122p;
import p016B6.InterfaceC0123q;
import p016B6.InterfaceC0124r;
import p016B6.InterfaceC0125s;
import p016B6.InterfaceC0126t;
import p016B6.InterfaceC0127u;
import p188U7.C1583n;
import p188U7.Sequence2;
import p188U7._Sequences;
import p197V7.StringsJVM;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Arrays;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.Function;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: X6.d, reason: use source file name */
/* JADX INFO: compiled from: reflectClassUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class reflectClassUtil {

    /* JADX INFO: renamed from: a */
    public static final List<KClass<? extends Object>> f6369a;

    /* JADX INFO: renamed from: b */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f6370b;

    /* JADX INFO: renamed from: c */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f6371c;

    /* JADX INFO: renamed from: d */
    public static final Map<Class<? extends Function<?>>, Integer> f6372d;

    /* JADX INFO: renamed from: X6.d$a */
    /* JADX INFO: compiled from: reflectClassUtil.kt */
    public static final class a extends Lambda implements Function1<ParameterizedType, ParameterizedType> {

        /* JADX INFO: renamed from: e */
        public static final a f6373e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ParameterizedType invoke(ParameterizedType it) {
            Intrinsics.m19859f(it, "it");
            Type ownerType = it.getOwnerType();
            if (ownerType instanceof ParameterizedType) {
                return (ParameterizedType) ownerType;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: X6.d$b */
    /* JADX INFO: compiled from: reflectClassUtil.kt */
    public static final class b extends Lambda implements Function1<ParameterizedType, Sequence2<? extends Type>> {

        /* JADX INFO: renamed from: e */
        public static final b f6374e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<Type> invoke(ParameterizedType it) {
            Intrinsics.m19859f(it, "it");
            Type[] actualTypeArguments = it.getActualTypeArguments();
            Intrinsics.m19858e(actualTypeArguments, "getActualTypeArguments(...)");
            return _Arrays.m22219y(actualTypeArguments);
        }
    }

    static {
        int i9 = 0;
        List<KClass<? extends Object>> listM22328p = Collections5.m22328p(Reflection.m19809b(Boolean.TYPE), Reflection.m19809b(Byte.TYPE), Reflection.m19809b(Character.TYPE), Reflection.m19809b(Double.TYPE), Reflection.m19809b(Float.TYPE), Reflection.m19809b(Integer.TYPE), Reflection.m19809b(Long.TYPE), Reflection.m19809b(Short.TYPE));
        f6369a = listM22328p;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22328p, 10));
        Iterator<T> it = listM22328p.iterator();
        while (it.hasNext()) {
            KClass kClass = (KClass) it.next();
            arrayList.add(Tuples3.m21624a(JvmClassMapping.m220c(kClass), JvmClassMapping.m221d(kClass)));
        }
        f6370b = Maps2.m21997s(arrayList);
        List<KClass<? extends Object>> list = f6369a;
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            KClass kClass2 = (KClass) it2.next();
            arrayList2.add(Tuples3.m21624a(JvmClassMapping.m221d(kClass2), JvmClassMapping.m220c(kClass2)));
        }
        f6371c = Maps2.m21997s(arrayList2);
        List listM22328p2 = Collections5.m22328p(InterfaceC0107a.class, Function1.class, Function2.class, InterfaceC0121o.class, InterfaceC0122p.class, InterfaceC0123q.class, InterfaceC0124r.class, InterfaceC0125s.class, InterfaceC0126t.class, InterfaceC0127u.class, InterfaceC0108b.class, InterfaceC0109c.class, InterfaceC0110d.class, InterfaceC0111e.class, InterfaceC0112f.class, InterfaceC0113g.class, InterfaceC0114h.class, InterfaceC0115i.class, InterfaceC0116j.class, InterfaceC0117k.class, InterfaceC0118l.class, InterfaceC0119m.class, InterfaceC0120n.class);
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(listM22328p2, 10));
        for (Object obj : listM22328p2) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            arrayList3.add(Tuples3.m21624a((Class) obj, Integer.valueOf(i9)));
            i9 = i10;
        }
        f6372d = Maps2.m21997s(arrayList3);
    }

    /* JADX INFO: renamed from: a */
    public static final ClassId m7719a(Class<?> cls) {
        ClassId classIdM23550m;
        ClassId classIdM7719a;
        Intrinsics.m19859f(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics.m19858e(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass == null || (classIdM7719a = m7719a(declaringClass)) == null || (classIdM23550m = classIdM7719a.m23553d(Name2.m23594j(cls.getSimpleName()))) == null) {
                    classIdM23550m = ClassId.m23550m(new FqName(cls.getName()));
                }
                Intrinsics.m19856c(classIdM23550m);
                return classIdM23550m;
            }
        }
        FqName fqName = new FqName(cls.getName());
        return new ClassId(fqName.m23565e(), FqName.m23561k(fqName.m23567g()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static final String m7720b(Class<?> cls) {
        Intrinsics.m19859f(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics.m19858e(name, "getName(...)");
                return StringsJVM.m7127D(name, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null);
            }
            StringBuilder sb = new StringBuilder();
            sb.append('L');
            String name2 = cls.getName();
            Intrinsics.m19858e(name2, "getName(...)");
            sb.append(StringsJVM.m7127D(name2, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
            sb.append(';');
            return sb.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals(TypedValues.Custom.S_BOOLEAN)) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals(TypedValues.Custom.S_FLOAT)) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    /* JADX INFO: renamed from: c */
    public static final List<Type> m7721c(Type type) {
        Intrinsics.m19859f(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return Collections5.m22325m();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return _Sequences.m6910E(_Sequences.m6921s(C1583n.m6903i(type, a.f6373e), b.f6374e));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.m19858e(actualTypeArguments, "getActualTypeArguments(...)");
        return _Arrays.m22214u0(actualTypeArguments);
    }

    /* JADX INFO: renamed from: d */
    public static final Class<?> m7722d(Class<?> cls) {
        Intrinsics.m19859f(cls, "<this>");
        return f6370b.get(cls);
    }

    /* JADX INFO: renamed from: e */
    public static final ClassLoader m7723e(Class<?> cls) {
        Intrinsics.m19859f(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.m19858e(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    /* JADX INFO: renamed from: f */
    public static final Class<?> m7724f(Class<?> cls) {
        Intrinsics.m19859f(cls, "<this>");
        return f6371c.get(cls);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m7725g(Class<?> cls) {
        Intrinsics.m19859f(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
