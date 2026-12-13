package p205W6;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p214X6.reflectClassUtil;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.m, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClass4 {

    /* JADX INFO: renamed from: a */
    public static final ReflectKotlinClass4 f6147a = new ReflectKotlinClass4();

    /* JADX INFO: renamed from: a */
    public final String m7393a(Constructor<?> constructor) {
        Intrinsics.m19859f(constructor, "constructor");
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Intrinsics.m19858e(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            Intrinsics.m19856c(cls);
            sb.append(reflectClassUtil.m7720b(cls));
        }
        sb.append(")V");
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final String m7394b(Field field) {
        Intrinsics.m19859f(field, "field");
        Class<?> type = field.getType();
        Intrinsics.m19858e(type, "getType(...)");
        return reflectClassUtil.m7720b(type);
    }

    /* JADX INFO: renamed from: c */
    public final String m7395c(Method method) {
        Intrinsics.m19859f(method, "method");
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.m19858e(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            Intrinsics.m19856c(cls);
            sb.append(reflectClassUtil.m7720b(cls));
        }
        sb.append(")");
        Class<?> returnType = method.getReturnType();
        Intrinsics.m19858e(returnType, "getReturnType(...)");
        sb.append(reflectClassUtil.m7720b(returnType));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
