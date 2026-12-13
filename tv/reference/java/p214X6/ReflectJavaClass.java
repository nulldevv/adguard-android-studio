package p214X6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.b, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClass {

    /* JADX INFO: renamed from: a */
    public static final ReflectJavaClass f6359a = new ReflectJavaClass();

    /* JADX INFO: renamed from: b */
    public static a f6360b;

    /* JADX INFO: renamed from: X6.b$a */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f6361a;

        /* JADX INFO: renamed from: b */
        public final Method f6362b;

        /* JADX INFO: renamed from: c */
        public final Method f6363c;

        /* JADX INFO: renamed from: d */
        public final Method f6364d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f6361a = method;
            this.f6362b = method2;
            this.f6363c = method3;
            this.f6364d = method4;
        }

        /* JADX INFO: renamed from: a */
        public final Method m7711a() {
            return this.f6362b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m7712b() {
            return this.f6364d;
        }

        /* JADX INFO: renamed from: c */
        public final Method m7713c() {
            return this.f6363c;
        }

        /* JADX INFO: renamed from: d */
        public final Method m7714d() {
            return this.f6361a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m7705a() {
        try {
            return new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final a m7706b() {
        a aVar = f6360b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM7705a = m7705a();
        f6360b = aVarM7705a;
        return aVarM7705a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<?>[] m7707c(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m19859f(clazz, "clazz");
        Method methodM7711a = m7706b().m7711a();
        if (methodM7711a == null) {
            return null;
        }
        Object objInvoke = methodM7711a.invoke(clazz, null);
        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m7708d(Class<?> clazz) {
        Intrinsics.m19859f(clazz, "clazz");
        Method methodM7712b = m7706b().m7712b();
        if (methodM7712b == null) {
            return null;
        }
        return (Object[]) methodM7712b.invoke(clazz, null);
    }

    /* JADX INFO: renamed from: e */
    public final Boolean m7709e(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m19859f(clazz, "clazz");
        Method methodM7713c = m7706b().m7713c();
        if (methodM7713c == null) {
            return null;
        }
        Object objInvoke = methodM7713c.invoke(clazz, null);
        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final Boolean m7710f(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m19859f(clazz, "clazz");
        Method methodM7714d = m7706b().m7714d();
        if (methodM7714d == null) {
            return null;
        }
        Object objInvoke = methodM7714d.invoke(clazz, null);
        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
