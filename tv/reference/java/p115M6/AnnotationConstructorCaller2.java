package p115M6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p007A6.JvmClassMapping;
import p016B6.InterfaceC0107a;
import p106L6.KotlinReflectionInternalError;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Iterables2;
import p386n6._Arrays;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: M6.c, reason: use source file name */
/* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00000\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u0016\u0010\u0016\u001a\u00020\u0005\"\b\b\u0000\u0010\r*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0017\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\u00008\nX\u008a\u0084\u0002"}, m19802d2 = {"", "Ljava/lang/Class;", "expectedType", "k", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "", "index", "", Action.NAME_ATTRIBUTE, "expectedJvmType", "", "j", "(ILjava/lang/String;Ljava/lang/Class;)Ljava/lang/Void;", "T", "annotationClass", "", "values", "", "Ljava/lang/reflect/Method;", "methods", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "hashCode", "toString", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class AnnotationConstructorCaller2 {

    /* JADX INFO: renamed from: M6.c$a */
    /* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "T", "", "a", "()Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, Object> f3478e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, ? extends Object> map) {
            super(0);
            this.f3478e = map;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            int iHashCode;
            Iterator<T> it = this.f3478e.entrySet().iterator();
            int iHashCode2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    iHashCode = Arrays.hashCode((boolean[]) value);
                } else if (value instanceof char[]) {
                    iHashCode = Arrays.hashCode((char[]) value);
                } else if (value instanceof byte[]) {
                    iHashCode = Arrays.hashCode((byte[]) value);
                } else if (value instanceof short[]) {
                    iHashCode = Arrays.hashCode((short[]) value);
                } else if (value instanceof int[]) {
                    iHashCode = Arrays.hashCode((int[]) value);
                } else if (value instanceof float[]) {
                    iHashCode = Arrays.hashCode((float[]) value);
                } else if (value instanceof long[]) {
                    iHashCode = Arrays.hashCode((long[]) value);
                } else if (value instanceof double[]) {
                    iHashCode = Arrays.hashCode((double[]) value);
                } else {
                    iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
                }
                iHashCode2 += iHashCode ^ (str.hashCode() * 127);
            }
            return Integer.valueOf(iHashCode2);
        }
    }

    /* JADX INFO: renamed from: M6.c$b */
    /* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "T", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Class<T> f3479e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Map<String, Object> f3480i;

        /* JADX INFO: renamed from: M6.c$b$a */
        /* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"", "T", "", "", "entry", "", "a", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Map.Entry<? extends String, ? extends Object>, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final a f3481e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Map.Entry<String, ? extends Object> entry) {
                String string;
                Intrinsics.m19859f(entry, "entry");
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    string = Arrays.toString((boolean[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof char[]) {
                    string = Arrays.toString((char[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof byte[]) {
                    string = Arrays.toString((byte[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof short[]) {
                    string = Arrays.toString((short[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof int[]) {
                    string = Arrays.toString((int[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof float[]) {
                    string = Arrays.toString((float[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof long[]) {
                    string = Arrays.toString((long[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof double[]) {
                    string = Arrays.toString((double[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else if (value instanceof Object[]) {
                    string = Arrays.toString((Object[]) value);
                    Intrinsics.m19858e(string, "toString(...)");
                } else {
                    string = value.toString();
                }
                return key + '=' + string;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Class<T> cls, Map<String, ? extends Object> map) {
            super(0);
            this.f3479e = cls;
            this.f3480i = map;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() throws IOException {
            Class<T> cls = this.f3479e;
            Map<String, Object> map = this.f3480i;
            StringBuilder sb = new StringBuilder();
            sb.append('@');
            sb.append(cls.getCanonicalName());
            _Collections.m21929s0(map.entrySet(), sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : a.f3481e);
            String string = sb.toString();
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final <T> T m4205d(Class<T> annotationClass, Map<String, ? extends Object> values, List<Method> methods) {
        Intrinsics.m19859f(annotationClass, "annotationClass");
        Intrinsics.m19859f(values, "values");
        Intrinsics.m19859f(methods, "methods");
        Lazy5 lazy5M21605a = LazyJVM.m21605a(new a(values));
        T t9 = (T) Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new C0982b(annotationClass, values, LazyJVM.m21605a(new b(annotationClass, values)), lazy5M21605a, methods));
        Intrinsics.m19857d(t9, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return t9;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m4206e(Class cls, Map map, List list, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list = arrayList;
        }
        return m4205d(cls, map, list);
    }

    /* JADX INFO: renamed from: f */
    public static final <T> boolean m4207f(Class<T> cls, List<Method> list, Map<String, ? extends Object> map, Object obj) throws IllegalAccessException, InvocationTargetException {
        boolean zM19854a;
        KClass kClassM218a;
        Annotation annotation = obj instanceof Annotation ? (Annotation) obj : null;
        if (Intrinsics.m19854a((annotation == null || (kClassM218a = JvmClassMapping.m218a(annotation)) == null) ? null : JvmClassMapping.m219b(kClassM218a), cls)) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (Method method : list) {
                    Object obj2 = map.get(method.getName());
                    Object objInvoke = method.invoke(obj, null);
                    if (obj2 instanceof boolean[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        zM19854a = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                        zM19854a = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        zM19854a = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        zM19854a = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                        zM19854a = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        zM19854a = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                        zM19854a = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        zM19854a = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        zM19854a = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zM19854a = Intrinsics.m19854a(obj2, objInvoke);
                    }
                    if (!zM19854a) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final int m4208g(Lazy5<Integer> lazy5) {
        return lazy5.getValue().intValue();
    }

    /* JADX INFO: renamed from: h */
    public static final String m4209h(Lazy5<String> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: renamed from: i */
    public static final Object m4210i(Class annotationClass, Map values, Lazy5 toString$delegate, Lazy5 hashCode$delegate, List methods, Object obj, Method method, Object[] objArr) {
        Intrinsics.m19859f(annotationClass, "$annotationClass");
        Intrinsics.m19859f(values, "$values");
        Intrinsics.m19859f(toString$delegate, "$toString$delegate");
        Intrinsics.m19859f(hashCode$delegate, "$hashCode$delegate");
        Intrinsics.m19859f(methods, "$methods");
        String name = method.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return annotationClass;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(m4208g(hashCode$delegate));
                }
            } else if (name.equals("toString")) {
                return m4209h(toString$delegate);
            }
        }
        if (Intrinsics.m19854a(name, "equals") && objArr != null && objArr.length == 1) {
            Intrinsics.m19856c(objArr);
            return Boolean.valueOf(m4207f(annotationClass, methods, values, _Arrays.m22201h0(objArr)));
        }
        if (values.containsKey(name)) {
            return values.get(name);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Method is not supported: ");
        sb.append(method);
        sb.append(" (args: ");
        if (objArr == null) {
            objArr = new Object[0];
        }
        sb.append(_Arrays.m22214u0(objArr));
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* JADX INFO: renamed from: j */
    public static final Void m4211j(int i9, String str, Class<?> cls) {
        KClass kClassM19809b;
        String strMo3858b;
        if (Intrinsics.m19854a(cls, Class.class)) {
            kClassM19809b = Reflection.m19809b(KClass.class);
        } else {
            kClassM19809b = (cls.isArray() && Intrinsics.m19854a(cls.getComponentType(), Class.class)) ? Reflection.m19809b(KClass[].class) : JvmClassMapping.m222e(cls);
        }
        if (Intrinsics.m19854a(kClassM19809b.mo3858b(), Reflection.m19809b(Object[].class).mo3858b())) {
            StringBuilder sb = new StringBuilder();
            sb.append(kClassM19809b.mo3858b());
            sb.append('<');
            Class<?> componentType = JvmClassMapping.m219b(kClassM19809b).getComponentType();
            Intrinsics.m19858e(componentType, "getComponentType(...)");
            sb.append(JvmClassMapping.m222e(componentType).mo3858b());
            sb.append('>');
            strMo3858b = sb.toString();
        } else {
            strMo3858b = kClassM19809b.mo3858b();
        }
        throw new IllegalArgumentException("Argument #" + i9 + ' ' + str + " is not of the required type " + strMo3858b);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m4212k(Object obj, Class<?> cls) {
        if (obj instanceof Class) {
            return null;
        }
        if (obj instanceof KClass) {
            obj = JvmClassMapping.m219b((KClass) obj);
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Class[]) {
                return null;
            }
            if (objArr instanceof KClass[]) {
                Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                KClass[] kClassArr = (KClass[]) obj;
                ArrayList arrayList = new ArrayList(kClassArr.length);
                for (KClass kClass : kClassArr) {
                    arrayList.add(JvmClassMapping.m219b(kClass));
                }
                obj = arrayList.toArray(new Class[0]);
            } else {
                obj = objArr;
            }
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }
}
