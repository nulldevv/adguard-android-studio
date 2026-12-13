package p466v6;

import java.lang.reflect.Method;
import p052F6.PlatformRandom2;
import p052F6.Random;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v6.a, reason: use source file name */
/* JADX INFO: compiled from: PlatformImplementations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lv6/a;", "", "<init>", "()V", "", "cause", "exception", "Lm6/E;", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "LF6/c;", "b", "()LF6/c;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public class PlatformImplementations {

    /* JADX INFO: renamed from: v6.a$a */
    /* JADX INFO: compiled from: PlatformImplementations.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, m19802d2 = {"Lv6/a$a;", "", "<init>", "()V", "Ljava/lang/reflect/Method;", "b", "Ljava/lang/reflect/Method;", "addSuppressed", "c", "getSuppressed", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f21154a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Method addSuppressed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Method getSuppressed;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            Intrinsics.m19856c(methods);
            int length = methods.length;
            int i9 = 0;
            while (true) {
                method = null;
                if (i9 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i9];
                if (Intrinsics.m19854a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Intrinsics.m19858e(parameterTypes, "getParameterTypes(...)");
                    if (Intrinsics.m19854a(_Arrays.m22202i0(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i9++;
            }
            addSuppressed = method2;
            for (Method method3 : methods) {
                if (Intrinsics.m19854a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            getSuppressed = method;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo25460a(Throwable cause, Throwable exception) {
        Intrinsics.m19859f(cause, "cause");
        Intrinsics.m19859f(exception, "exception");
        Method method = a.addSuppressed;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    /* JADX INFO: renamed from: b */
    public Random mo25461b() {
        return new PlatformRandom2();
    }
}
