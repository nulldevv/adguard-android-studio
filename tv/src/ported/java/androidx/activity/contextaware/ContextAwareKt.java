package androidx.activity.contextaware;

/** ContextAware.kt */
public final class ContextAwareKt {
    private ContextAwareKt() {}

    public static final Object withContextAvailable(androidx.activity.contextaware.ContextAware contextAware, kotlin.jvm.functions.Function1 function1, r6.d item) {
        android.content.Context context = contextAware.peekAvailableContext();
        if (context == null) {
            r6.d item2 = s6.b.c(item);
            X7.m item3 = new X7.m(item2, 1);
            item3.z();
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 item4 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1((X7.l) item3, function1);
            contextAware.addOnContextAvailableListener((androidx.activity.contextaware.OnContextAvailableListener) item4);
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1 item5 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1(contextAware, item4);
            ((X7.l) item3).b((kotlin.jvm.functions.Function1) item5);
            Object object = item3.w();
            Object object2 = s6.b.d();
            if (object != object2) {
                return object;
            }
            t6.h.c(item);
            return object;
        }
        return function1.invoke((Object) context);
    }

    private static final Object withContextAvailable$$forInline(androidx.activity.contextaware.ContextAware contextAware, kotlin.jvm.functions.Function1 function1, r6.d item) {
        android.content.Context context = contextAware.peekAvailableContext();
        if (context == null) {
            kotlin.jvm.internal.o.c(0);
            r6.d item2 = s6.b.c(item);
            X7.m item3 = new X7.m(item2, 1);
            item3.z();
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 item4 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1((X7.l) item3, function1);
            contextAware.addOnContextAvailableListener((androidx.activity.contextaware.OnContextAvailableListener) item4);
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1 item5 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1(contextAware, item4);
            ((X7.l) item3).b((kotlin.jvm.functions.Function1) item5);
            m6.E item6 = m6.E.a;
            Object object = item3.w();
            Object object2 = s6.b.d();
            if (object != object2) {
                kotlin.jvm.internal.o.c(1);
                return object;
            }
            t6.h.c(item);
            kotlin.jvm.internal.o.c(1);
            return object;
        }
        return function1.invoke((Object) context);
    }
}
