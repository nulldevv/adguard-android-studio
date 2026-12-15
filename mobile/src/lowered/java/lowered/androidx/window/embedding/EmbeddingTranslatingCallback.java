package lowered.androidx.window.embedding;

/** EmbeddingTranslatingCallback.kt (androidx.window.embedding.EmbeddingTranslatingCallback) */
public final class EmbeddingTranslatingCallback {
    /** Landroidx/window/embedding/EmbeddingAdapter; */
    public Object adapter;
    /** Landroidx/window/embedding/EmbeddingInterfaceCompat$EmbeddingCallbackInterface; */
    public Object callback;

    /** <init>(Landroidx/window/embedding/EmbeddingInterfaceCompat$EmbeddingCallbackInterface;Landroidx/window/embedding/EmbeddingAdapter;)V */
    public static void initialize(Object self, Object callback, Object adapter) throws Throwable {
        Object o0 = null;
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
        o0 = "adapter";
        api.kotlin.jvm.internal.Intrinsics.g(adapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.embedding.EmbeddingTranslatingCallback) self).callback = callback;
        ((api.androidx.window.embedding.EmbeddingTranslatingCallback) self).adapter = adapter;
        return;
    }

    /** accept(Ljava/lang/Object;)V */
    public static void accept(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.androidx.window.embedding.EmbeddingTranslatingCallback) self).accept(arg1);
        return;
    }

    /** accept(Ljava/util/List;)V */
    public static void accept2(Object self, Object splitInfoList) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "splitInfoList";
        api.kotlin.jvm.internal.Intrinsics.g(splitInfoList, o0);
        o0 = ((api.androidx.window.embedding.EmbeddingTranslatingCallback) self).callback;
        o1 = ((api.androidx.window.embedding.EmbeddingTranslatingCallback) self).adapter;
        splitInfoList = ((api.androidx.window.embedding.EmbeddingAdapter) o1).translate3(splitInfoList);
        ((api.androidx.window.embedding.EmbeddingInterfaceCompat$EmbeddingCallbackInterface) o0).onSplitInfoChanged(splitInfoList);
        return;
    }
}
