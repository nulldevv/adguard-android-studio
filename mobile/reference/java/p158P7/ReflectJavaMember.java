package p158P7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.c, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaMember {

    /* JADX INFO: renamed from: a */
    public static final ReflectJavaMember f8418a = new ReflectJavaMember();

    /* JADX INFO: renamed from: b */
    public static a f8419b;

    /* JADX INFO: renamed from: P7.c$a */
    /* JADX INFO: compiled from: ReflectJavaMember.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f8420a;

        /* JADX INFO: renamed from: b */
        public final Method f8421b;

        public a(Method method, Method method2) {
            this.f8420a = method;
            this.f8421b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m9728a() {
            return this.f8421b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m9729b() {
            return this.f8420a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m9726a(Member member) {
        Intrinsics3.m34267g(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", null), reflectClassUtil.m9734e(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m9727b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodM9728a;
        Intrinsics3.m34267g(member, "member");
        a aVarM9726a = f8419b;
        if (aVarM9726a == null) {
            synchronized (this) {
                aVarM9726a = f8419b;
                if (aVarM9726a == null) {
                    aVarM9726a = f8418a.m9726a(member);
                    f8419b = aVarM9726a;
                }
            }
        }
        Method methodM9729b = aVarM9726a.m9729b();
        if (methodM9729b == null || (methodM9728a = aVarM9726a.m9728a()) == null) {
            return null;
        }
        Object objInvoke = methodM9729b.invoke(member, null);
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodM9728a.invoke(obj, null);
            Intrinsics3.m34265e(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
