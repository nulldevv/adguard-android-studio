package p158P7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.a, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaRecordComponent {

    /* JADX INFO: renamed from: a */
    public static final ReflectJavaRecordComponent f8408a = new ReflectJavaRecordComponent();

    /* JADX INFO: renamed from: b */
    public static a f8409b;

    /* JADX INFO: renamed from: P7.a$a */
    /* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f8410a;

        /* JADX INFO: renamed from: b */
        public final Method f8411b;

        public a(Method method, Method method2) {
            this.f8410a = method;
            this.f8411b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m9714a() {
            return this.f8411b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m9715b() {
            return this.f8410a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m9710a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final a m9711b(Object obj) {
        a aVar = f8409b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM9710a = m9710a(obj);
        f8409b = aVarM9710a;
        return aVarM9710a;
    }

    /* JADX INFO: renamed from: c */
    public final Method m9712c(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics3.m34267g(recordComponent, "recordComponent");
        Method methodM9714a = m9711b(recordComponent).m9714a();
        if (methodM9714a == null) {
            return null;
        }
        Object objInvoke = methodM9714a.invoke(recordComponent, null);
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Class<?> m9713d(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics3.m34267g(recordComponent, "recordComponent");
        Method methodM9715b = m9711b(recordComponent).m9715b();
        if (methodM9715b == null) {
            return null;
        }
        Object objInvoke = methodM9715b.invoke(recordComponent, null);
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
