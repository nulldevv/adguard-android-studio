package p214X6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.a, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaRecordComponent {

    /* JADX INFO: renamed from: a */
    public static final ReflectJavaRecordComponent f6355a = new ReflectJavaRecordComponent();

    /* JADX INFO: renamed from: b */
    public static a f6356b;

    /* JADX INFO: renamed from: X6.a$a */
    /* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f6357a;

        /* JADX INFO: renamed from: b */
        public final Method f6358b;

        public a(Method method, Method method2) {
            this.f6357a = method;
            this.f6358b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m7703a() {
            return this.f6358b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m7704b() {
            return this.f6357a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m7699a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final a m7700b(Object obj) {
        a aVar = f6356b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM7699a = m7699a(obj);
        f6356b = aVarM7699a;
        return aVarM7699a;
    }

    /* JADX INFO: renamed from: c */
    public final Method m7701c(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m19859f(recordComponent, "recordComponent");
        Method methodM7703a = m7700b(recordComponent).m7703a();
        if (methodM7703a == null) {
            return null;
        }
        Object objInvoke = methodM7703a.invoke(recordComponent, null);
        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Class<?> m7702d(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m19859f(recordComponent, "recordComponent");
        Method methodM7704b = m7700b(recordComponent).m7704b();
        if (methodM7704b == null) {
            return null;
        }
        Object objInvoke = methodM7704b.invoke(recordComponent, null);
        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
