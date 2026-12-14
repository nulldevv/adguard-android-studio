package lowered.androidx.window.embedding;

/** androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl */
public final class ExtensionEmbeddingBackend$EmbeddingCallbackImpl {
    /** Ljava/util/List; */
    public Object lastInfo;
    /** Landroidx/window/embedding/ExtensionEmbeddingBackend; */
    public Object this$0;

    /** <init>(Landroidx/window/embedding/ExtensionEmbeddingBackend;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getLastInfo()Ljava/util/List; */
    public static Object getLastInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) self).lastInfo;
        return o0;
    }

    /** onSplitInfoChanged(Ljava/util/List;)V */
    public static void onSplitInfoChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "splitInfo";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) self).lastInfo = arg1;
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) self).this$0;
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) o0).getSplitChangeCallbacks();
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper.class);
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) o1).accept(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setLastInfo(Ljava/util/List;)V */
    public static void setLastInfo(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) self).lastInfo = arg1;
        return;
    }
}
