package lowered.androidx.window.embedding;

/** EmbeddingCompat.kt (androidx.window.embedding.EmptyEmbeddingComponent) */
public final class EmptyEmbeddingComponent {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** setEmbeddingRules(Ljava/util/Set;)V */
    public static void setEmbeddingRules(Object self, Object splitRules) throws Throwable {
        Object o0 = null;
        o0 = "splitRules";
        api.kotlin.jvm.internal.Intrinsics.g(splitRules, o0);
        return;
    }

    /** setSplitInfoCallback(Ljava/util/function/Consumer;)V */
    public static void setSplitInfoCallback(Object self, Object consumer) throws Throwable {
        Object o0 = null;
        o0 = "consumer";
        api.kotlin.jvm.internal.Intrinsics.g(consumer, o0);
        return;
    }
}
