package p158P7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.b, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClass {

    /* JADX INFO: renamed from: a */
    public static final ReflectJavaClass f8412a = new ReflectJavaClass();

    /* JADX INFO: renamed from: b */
    public static a f8413b;

    /* JADX INFO: renamed from: P7.b$a */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f8414a;

        /* JADX INFO: renamed from: b */
        public final Method f8415b;

        /* JADX INFO: renamed from: c */
        public final Method f8416c;

        /* JADX INFO: renamed from: d */
        public final Method f8417d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f8414a = method;
            this.f8415b = method2;
            this.f8416c = method3;
            this.f8417d = method4;
        }

        /* JADX INFO: renamed from: a */
        public final Method m9722a() {
            return this.f8415b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m9723b() {
            return this.f8417d;
        }

        /* JADX INFO: renamed from: c */
        public final Method m9724c() {
            return this.f8416c;
        }

        /* JADX INFO: renamed from: d */
        public final Method m9725d() {
            return this.f8414a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m9716a() {
        try {
            return new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final a m9717b() {
        a aVar = f8413b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM9716a = m9716a();
        f8413b = aVarM9716a;
        return aVarM9716a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<?>[] m9718c(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics3.m34267g(clazz, "clazz");
        Method methodM9722a = m9717b().m9722a();
        if (methodM9722a == null) {
            return null;
        }
        Object objInvoke = methodM9722a.invoke(clazz, null);
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m9719d(Class<?> clazz) {
        Intrinsics3.m34267g(clazz, "clazz");
        Method methodM9723b = m9717b().m9723b();
        if (methodM9723b == null) {
            return null;
        }
        return (Object[]) methodM9723b.invoke(clazz, null);
    }

    /* JADX INFO: renamed from: e */
    public final Boolean m9720e(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics3.m34267g(clazz, "clazz");
        Method methodM9724c = m9717b().m9724c();
        if (methodM9724c == null) {
            return null;
        }
        Object objInvoke = methodM9724c.invoke(clazz, null);
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final Boolean m9721f(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics3.m34267g(clazz, "clazz");
        Method methodM9725d = m9717b().m9725d();
        if (methodM9725d == null) {
            return null;
        }
        Object objInvoke = methodM9725d.invoke(clazz, null);
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
