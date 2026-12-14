package lowered.androidx.window.embedding;

/** androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper */
public final class ExtensionEmbeddingBackend$SplitListenerWrapper {
    /** Landroid/app/Activity; */
    public Object activity;
    /** Landroidx/core/util/Consumer; */
    public Object callback;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Ljava/util/List; */
    public Object lastValue;

    /** <init>(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).activity = arg1;
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).executor = arg2;
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).callback = arg3;
        return;
    }

    /** a(Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;Ljava/util/List;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper.accept$lambda$u002d1(arg1, arg2);
        return;
    }

    /** accept$lambda-1(Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;Ljava/util/List;)V */
    public static void accept$lambda$u002d1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$splitsWithActivity";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg1 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) arg1).callback;
        ((api.androidx.core.util.Consumer) arg1).accept(arg2);
        return;
    }

    /** accept(Ljava/util/List;)V */
    public static void accept(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "splitInfoList";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.window.embedding.SplitInfo.class);
                    o3 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).activity;
                    i2 = ((api.androidx.window.embedding.SplitInfo) o2).contains(o3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).lastValue;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).lastValue = o0;
                    arg1 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).executor;
                    o1 = api.androidx.window.embedding.f.$allocate();
                    ((api.androidx.window.embedding.f) o1).$init(self, o0);
                    ((api.java.util.concurrent.Executor) arg1).execute(o1);
                    return;
            }
        }
    }

    /** getCallback()Landroidx/core/util/Consumer; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) self).callback;
        return o0;
    }
}
