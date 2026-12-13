package p038D7;

import java.lang.reflect.Method;
import p158P7.reflectClassUtil;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.L, reason: use source file name */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m34209d2 = {"Ljava/lang/reflect/Method;", "", "b", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "signature", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RuntimeTypeMapper2 {

    /* JADX INFO: renamed from: D7.L$a */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\u0010\u0002\u001a\u0012\u0012\u0002\b\u0003 \u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/lang/Class;", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/Class;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Class<?>, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f1188e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Class<?> cls) {
            Intrinsics3.m34264d(cls);
            return reflectClassUtil.m9731b(cls);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m1916b(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics3.m34266f(parameterTypes, "getParameterTypes(...)");
        sb.append(_Arrays.m28497e0(parameterTypes, "", "(", ")", 0, null, a.f1188e, 24, null));
        Class<?> returnType = method.getReturnType();
        Intrinsics3.m34266f(returnType, "getReturnType(...)");
        sb.append(reflectClassUtil.m9731b(returnType));
        return sb.toString();
    }
}
