package lowered.androidx.window.embedding;

/** EmbeddingCompat.kt (androidx.window.embedding.EmbeddingCompat) */
public final class EmbeddingCompat {
    /** Landroidx/window/embedding/EmbeddingCompat$Companion; */
    public static Object Companion;
    public static final boolean DEBUG = true;
    public static final String TAG = "EmbeddingCompat";
    /** Landroidx/window/embedding/EmbeddingAdapter; */
    public Object adapter;
    /** Landroidx/window/extensions/embedding/ActivityEmbeddingComponent; */
    public Object embeddingExtension;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.window.embedding.EmbeddingCompat$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.window.embedding.EmbeddingCompat$Companion) o0).$init(o1);
        api.androidx.window.embedding.EmbeddingCompat.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.window.embedding.EmbeddingCompat.Companion;
        o0 = ((api.androidx.window.embedding.EmbeddingCompat$Companion) o0).embeddingComponent();
        o1 = api.androidx.window.embedding.EmbeddingAdapter.$allocate();
        ((api.androidx.window.embedding.EmbeddingAdapter) o1).$init();
        ((api.androidx.window.embedding.EmbeddingCompat) self).$init(o0, o1);
        return;
    }

    /** <init>(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroidx/window/embedding/EmbeddingAdapter;)V */
    public static void initialize$2(Object self, Object embeddingExtension, Object adapter) throws Throwable {
        Object o0 = null;
        o0 = "embeddingExtension";
        api.kotlin.jvm.internal.Intrinsics.g(embeddingExtension, o0);
        o0 = "adapter";
        api.kotlin.jvm.internal.Intrinsics.g(adapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.embedding.EmbeddingCompat) self).embeddingExtension = embeddingExtension;
        ((api.androidx.window.embedding.EmbeddingCompat) self).adapter = adapter;
        return;
    }

    /** setEmbeddingCallback(Landroidx/window/embedding/EmbeddingInterfaceCompat$EmbeddingCallbackInterface;)V */
    public static void setEmbeddingCallback(Object self, Object embeddingCallback) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "embeddingCallback";
        api.kotlin.jvm.internal.Intrinsics.g(embeddingCallback, o0);
        o0 = api.androidx.window.embedding.EmbeddingTranslatingCallback.$allocate();
        o1 = ((api.androidx.window.embedding.EmbeddingCompat) self).adapter;
        ((api.androidx.window.embedding.EmbeddingTranslatingCallback) o0).$init(embeddingCallback, o1);
        embeddingCallback = ((api.androidx.window.embedding.EmbeddingCompat) self).embeddingExtension;
        ((api.androidx.window.extensions.embedding.ActivityEmbeddingComponent) embeddingCallback).setSplitInfoCallback(o0);
        return;
    }

    /** setSplitRules(Ljava/util/Set;)V */
    public static void setSplitRules(Object self, Object rules) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rules";
        api.kotlin.jvm.internal.Intrinsics.g(rules, o0);
        o0 = ((api.androidx.window.embedding.EmbeddingCompat) self).embeddingExtension;
        o1 = ((api.androidx.window.embedding.EmbeddingCompat) self).adapter;
        rules = ((api.androidx.window.embedding.EmbeddingAdapter) o1).translate2(rules);
        ((api.androidx.window.extensions.embedding.ActivityEmbeddingComponent) o0).setEmbeddingRules(rules);
        return;
    }
}
