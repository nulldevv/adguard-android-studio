package p158P7;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p129M8.C1287n;
import p129M8.Sequence2;
import p129M8._Sequences;
import p139N8.StringsJVM;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Arrays;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p477s7.JvmClassMapping;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10178b;
import p488t7.InterfaceC10179c;
import p488t7.InterfaceC10180d;
import p488t7.InterfaceC10181e;
import p488t7.InterfaceC10182f;
import p488t7.InterfaceC10183g;
import p488t7.InterfaceC10184h;
import p488t7.InterfaceC10185i;
import p488t7.InterfaceC10186j;
import p488t7.InterfaceC10187k;
import p488t7.InterfaceC10188l;
import p488t7.InterfaceC10189m;
import p488t7.InterfaceC10190n;
import p488t7.InterfaceC10191o;
import p488t7.InterfaceC10192p;
import p488t7.InterfaceC10193q;
import p488t7.InterfaceC10194r;
import p488t7.InterfaceC10195s;
import p488t7.InterfaceC10196t;
import p488t7.InterfaceC10197u;
import p568kotlin.Function;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: P7.d, reason: use source file name */
/* JADX INFO: compiled from: reflectClassUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class reflectClassUtil {

    /* JADX INFO: renamed from: a */
    public static final List<KClass<? extends Object>> f8422a;

    /* JADX INFO: renamed from: b */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f8423b;

    /* JADX INFO: renamed from: c */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f8424c;

    /* JADX INFO: renamed from: d */
    public static final Map<Class<? extends Function<?>>, Integer> f8425d;

    /* JADX INFO: renamed from: P7.d$a */
    /* JADX INFO: compiled from: reflectClassUtil.kt */
    public static final class a extends Lambda implements Function1<ParameterizedType, ParameterizedType> {

        /* JADX INFO: renamed from: e */
        public static final a f8426e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ParameterizedType invoke(ParameterizedType it) {
            Intrinsics3.m34267g(it, "it");
            Type ownerType = it.getOwnerType();
            if (ownerType instanceof ParameterizedType) {
                return (ParameterizedType) ownerType;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: P7.d$b */
    /* JADX INFO: compiled from: reflectClassUtil.kt */
    public static final class b extends Lambda implements Function1<ParameterizedType, Sequence2<? extends Type>> {

        /* JADX INFO: renamed from: e */
        public static final b f8427e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<Type> invoke(ParameterizedType it) {
            Intrinsics3.m34267g(it, "it");
            Type[] actualTypeArguments = it.getActualTypeArguments();
            Intrinsics3.m34266f(actualTypeArguments, "getActualTypeArguments(...)");
            return _Arrays.m28518y(actualTypeArguments);
        }
    }

    static {
        int i10 = 0;
        List<KClass<? extends Object>> listM28627p = Collections4.m28627p(Reflection.m34216b(Boolean.TYPE), Reflection.m34216b(Byte.TYPE), Reflection.m34216b(Character.TYPE), Reflection.m34216b(Double.TYPE), Reflection.m34216b(Float.TYPE), Reflection.m34216b(Integer.TYPE), Reflection.m34216b(Long.TYPE), Reflection.m34216b(Short.TYPE));
        f8422a = listM28627p;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28627p, 10));
        Iterator<T> it = listM28627p.iterator();
        while (it.hasNext()) {
            KClass kClass = (KClass) it.next();
            arrayList.add(Tuples3.m27680a(JvmClassMapping.m37984c(kClass), JvmClassMapping.m37985d(kClass)));
        }
        f8423b = Maps2.m28289s(arrayList);
        List<KClass<? extends Object>> list = f8422a;
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            KClass kClass2 = (KClass) it2.next();
            arrayList2.add(Tuples3.m27680a(JvmClassMapping.m37985d(kClass2), JvmClassMapping.m37984c(kClass2)));
        }
        f8424c = Maps2.m28289s(arrayList2);
        List listM28627p2 = Collections4.m28627p(InterfaceC10177a.class, Function1.class, Function2.class, InterfaceC10191o.class, InterfaceC10192p.class, InterfaceC10193q.class, InterfaceC10194r.class, InterfaceC10195s.class, InterfaceC10196t.class, InterfaceC10197u.class, InterfaceC10178b.class, InterfaceC10179c.class, InterfaceC10180d.class, InterfaceC10181e.class, InterfaceC10182f.class, InterfaceC10183g.class, InterfaceC10184h.class, InterfaceC10185i.class, InterfaceC10186j.class, InterfaceC10187k.class, InterfaceC10188l.class, InterfaceC10189m.class, InterfaceC10190n.class);
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listM28627p2, 10));
        for (Object obj : listM28627p2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            arrayList3.add(Tuples3.m27680a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f8425d = Maps2.m28289s(arrayList3);
    }

    /* JADX INFO: renamed from: a */
    public static final ClassId m9730a(Class<?> cls) {
        ClassId classIdM29853m;
        ClassId classIdM9730a;
        Intrinsics3.m34267g(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics3.m34266f(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass == null || (classIdM9730a = m9730a(declaringClass)) == null || (classIdM29853m = classIdM9730a.m29856d(Name2.m29897j(cls.getSimpleName()))) == null) {
                    classIdM29853m = ClassId.m29853m(new FqName(cls.getName()));
                }
                Intrinsics3.m34264d(classIdM29853m);
                return classIdM29853m;
            }
        }
        FqName fqName = new FqName(cls.getName());
        return new ClassId(fqName.m29868e(), FqName.m29864k(fqName.m29870g()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static final String m9731b(Class<?> cls) {
        Intrinsics3.m34267g(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics3.m34266f(name, "getName(...)");
                return StringsJVM.m8981D(name, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null);
            }
            StringBuilder sb = new StringBuilder();
            sb.append('L');
            String name2 = cls.getName();
            Intrinsics3.m34266f(name2, "getName(...)");
            sb.append(StringsJVM.m8981D(name2, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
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
    public static final List<Type> m9732c(Type type) {
        Intrinsics3.m34267g(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return Collections4.m28624m();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return _Sequences.m8222F(_Sequences.m8233s(C1287n.m8213h(type, a.f8426e), b.f8427e));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics3.m34266f(actualTypeArguments, "getActualTypeArguments(...)");
        return _Arrays.m28519y0(actualTypeArguments);
    }

    /* JADX INFO: renamed from: d */
    public static final Class<?> m9733d(Class<?> cls) {
        Intrinsics3.m34267g(cls, "<this>");
        return f8423b.get(cls);
    }

    /* JADX INFO: renamed from: e */
    public static final ClassLoader m9734e(Class<?> cls) {
        Intrinsics3.m34267g(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics3.m34266f(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    /* JADX INFO: renamed from: f */
    public static final Class<?> m9735f(Class<?> cls) {
        Intrinsics3.m34267g(cls, "<this>");
        return f8424c.get(cls);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m9736g(Class<?> cls) {
        Intrinsics3.m34267g(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
