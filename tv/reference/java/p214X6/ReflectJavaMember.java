package p214X6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.c, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaMember {

    /* JADX INFO: renamed from: a */
    public static final ReflectJavaMember f6365a = new ReflectJavaMember();

    /* JADX INFO: renamed from: b */
    public static a f6366b;

    /* JADX INFO: renamed from: X6.c$a */
    /* JADX INFO: compiled from: ReflectJavaMember.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f6367a;

        /* JADX INFO: renamed from: b */
        public final Method f6368b;

        public a(Method method, Method method2) {
            this.f6367a = method;
            this.f6368b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m7717a() {
            return this.f6368b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m7718b() {
            return this.f6367a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m7715a(Member member) {
        Intrinsics.m19859f(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", null), reflectClassUtil.m7723e(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m7716b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodM7717a;
        Intrinsics.m19859f(member, "member");
        a aVarM7715a = f6366b;
        if (aVarM7715a == null) {
            synchronized (this) {
                aVarM7715a = f6366b;
                if (aVarM7715a == null) {
                    aVarM7715a = f6365a.m7715a(member);
                    f6366b = aVarM7715a;
                }
            }
        }
        Method methodM7718b = aVarM7715a.m7718b();
        if (methodM7718b == null || (methodM7717a = aVarM7715a.m7717a()) == null) {
            return null;
        }
        Object objInvoke = methodM7718b.invoke(member, null);
        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodM7717a.invoke(obj, null);
            Intrinsics.m19857d(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
