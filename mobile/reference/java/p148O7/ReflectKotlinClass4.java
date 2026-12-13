package p148O7;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p158P7.reflectClassUtil;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.m, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClass4 {

    /* JADX INFO: renamed from: a */
    public static final ReflectKotlinClass4 f7977a = new ReflectKotlinClass4();

    /* JADX INFO: renamed from: a */
    public final String m9327a(Constructor<?> constructor) {
        Intrinsics3.m34267g(constructor, "constructor");
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Intrinsics3.m34266f(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            Intrinsics3.m34264d(cls);
            sb.append(reflectClassUtil.m9731b(cls));
        }
        sb.append(")V");
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final String m9328b(Field field) {
        Intrinsics3.m34267g(field, "field");
        Class<?> type = field.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        return reflectClassUtil.m9731b(type);
    }

    /* JADX INFO: renamed from: c */
    public final String m9329c(Method method) {
        Intrinsics3.m34267g(method, "method");
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics3.m34266f(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            Intrinsics3.m34264d(cls);
            sb.append(reflectClassUtil.m9731b(cls));
        }
        sb.append(")");
        Class<?> returnType = method.getReturnType();
        Intrinsics3.m34266f(returnType, "getReturnType(...)");
        sb.append(reflectClassUtil.m9731b(returnType));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
