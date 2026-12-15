package lowered.androidx.window.embedding;

/** SplitController.kt (androidx.window.embedding.SplitController) */
public final class SplitController {
    /** Landroidx/window/embedding/SplitController$Companion; */
    public static Object Companion;
    /** Landroidx/window/embedding/SplitController; */
    public static volatile Object globalInstance;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public static Object globalLock;
    public static boolean sDebug;
    /** Landroidx/window/embedding/EmbeddingBackend; */
    public Object embeddingBackend;
    /** Ljava/util/Set; */
    public Object staticSplitRules;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.window.embedding.SplitController$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.window.embedding.SplitController$Companion) o0).$init(o1);
        api.androidx.window.embedding.SplitController.Companion = o0;
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        api.androidx.window.embedding.SplitController.globalLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.Companion;
        o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$Companion) o0).getInstance();
        ((api.androidx.window.embedding.SplitController) self).embeddingBackend = o0;
        o0 = api.n6.V.d();
        ((api.androidx.window.embedding.SplitController) self).staticSplitRules = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.embedding.SplitController) self).$init();
        return;
    }

    /** access$getGlobalInstance$cp()Landroidx/window/embedding/SplitController; */
    public static Object access$getGlobalInstance$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.embedding.SplitController.globalInstance;
        return o0;
    }

    /** access$getGlobalLock$cp()Ljava/util/concurrent/locks/ReentrantLock; */
    public static Object access$getGlobalLock$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.embedding.SplitController.globalLock;
        return o0;
    }

    /** access$setGlobalInstance$cp(Landroidx/window/embedding/SplitController;)V */
    public static void access$setGlobalInstance$cp(Object arg1) throws Throwable {
        api.androidx.window.embedding.SplitController.globalInstance = arg1;
        return;
    }

    /** access$setStaticSplitRules(Landroidx/window/embedding/SplitController;Ljava/util/Set;)V */
    public static void access$setStaticSplitRules(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.window.embedding.SplitController) arg1).setStaticSplitRules(arg2);
        return;
    }

    /** getInstance()Landroidx/window/embedding/SplitController; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.embedding.SplitController.Companion;
        o0 = ((api.androidx.window.embedding.SplitController$Companion) o0).getInstance();
        return o0;
    }

    /** initialize(Landroid/content/Context;I)V */
    public static void initialize$3(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.embedding.SplitController.Companion;
        ((api.androidx.window.embedding.SplitController$Companion) o0).initialize(arg1, arg2);
        return;
    }

    /** setStaticSplitRules(Ljava/util/Set;)V */
    public static void setStaticSplitRules(Object self, Object staticRules) throws Throwable {
        Object o0 = null;
        ((api.androidx.window.embedding.SplitController) self).staticSplitRules = staticRules;
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        ((api.androidx.window.embedding.EmbeddingBackend) o0).setSplitRules(staticRules);
        return;
    }

    /** addSplitListener(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void addSplitListener(Object self, Object activity, Object executor, Object consumer) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        o0 = "consumer";
        api.kotlin.jvm.internal.Intrinsics.f(consumer, o0);
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        ((api.androidx.window.embedding.EmbeddingBackend) o0).registerSplitListenerForActivity(activity, executor, consumer);
        return;
    }

    /** clearRegisteredRules()V */
    public static void clearRegisteredRules(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        o1 = ((api.androidx.window.embedding.SplitController) self).staticSplitRules;
        ((api.androidx.window.embedding.EmbeddingBackend) o0).setSplitRules(o1);
        return;
    }

    /** getSplitRules()Ljava/util/Set; */
    public static Object getSplitRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        o0 = ((api.androidx.window.embedding.EmbeddingBackend) o0).getSplitRules();
        o0 = api.n6.q.d1(o0);
        return o0;
    }

    /** isSplitSupported()Z */
    public static int isSplitSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        i0 = ((api.androidx.window.embedding.EmbeddingBackend) o0).isSplitSupported();
        return i0;
    }

    /** registerRule(Landroidx/window/embedding/EmbeddingRule;)V */
    public static void registerRule(Object self, Object rule) throws Throwable {
        Object o0 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        ((api.androidx.window.embedding.EmbeddingBackend) o0).registerRule(rule);
        return;
    }

    /** removeSplitListener(Landroidx/core/util/Consumer;)V */
    public static void removeSplitListener(Object self, Object consumer) throws Throwable {
        Object o0 = null;
        o0 = "consumer";
        api.kotlin.jvm.internal.Intrinsics.f(consumer, o0);
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        ((api.androidx.window.embedding.EmbeddingBackend) o0).unregisterSplitListenerForActivity(consumer);
        return;
    }

    /** unregisterRule(Landroidx/window/embedding/EmbeddingRule;)V */
    public static void unregisterRule(Object self, Object rule) throws Throwable {
        Object o0 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
        o0 = ((api.androidx.window.embedding.SplitController) self).embeddingBackend;
        ((api.androidx.window.embedding.EmbeddingBackend) o0).unregisterRule(rule);
        return;
    }
}
