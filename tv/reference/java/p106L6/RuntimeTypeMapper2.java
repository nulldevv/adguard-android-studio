package p106L6;

import java.lang.reflect.Method;
import p214X6.reflectClassUtil;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.L, reason: use source file name */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m19802d2 = {"Ljava/lang/reflect/Method;", "", "b", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "signature", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class RuntimeTypeMapper2 {

    /* JADX INFO: renamed from: L6.L$a */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\u0010\u0002\u001a\u0012\u0012\u0002\b\u0003 \u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ljava/lang/Class;", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/Class;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Class<?>, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f3076e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Class<?> cls) {
            Intrinsics.m19856c(cls);
            return reflectClassUtil.m7720b(cls);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m3760b(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.m19858e(parameterTypes, "getParameterTypes(...)");
        sb.append(_Arrays.m22195b0(parameterTypes, "", "(", ")", 0, null, a.f3076e, 24, null));
        Class<?> returnType = method.getReturnType();
        Intrinsics.m19858e(returnType, "getReturnType(...)");
        sb.append(reflectClassUtil.m7720b(returnType));
        return sb.toString();
    }
}
