package lowered.androidx.window.embedding;

/** ExtensionEmbeddingBackend.kt (androidx.window.embedding.ExtensionEmbeddingBackend) */
public final class ExtensionEmbeddingBackend {
    /** Landroidx/window/embedding/ExtensionEmbeddingBackend$Companion; */
    public static Object Companion;
    public static final String TAG = "EmbeddingBackend";
    /** Landroidx/window/embedding/ExtensionEmbeddingBackend; */
    public static volatile Object globalInstance;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public static Object globalLock;
    /** Landroidx/window/embedding/EmbeddingInterfaceCompat; */
    public Object embeddingExtension;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object splitChangeCallbacks;
    /** Landroidx/window/embedding/ExtensionEmbeddingBackend$EmbeddingCallbackImpl; */
    public Object splitInfoEmbeddingCallback;
    /** Ljava/util/concurrent/CopyOnWriteArraySet; */
    public Object splitRules;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$Companion) o0).$init(o1);
        api.androidx.window.embedding.ExtensionEmbeddingBackend.Companion = o0;
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        api.androidx.window.embedding.ExtensionEmbeddingBackend.globalLock = o0;
        return;
    }

    /** <init>(Landroidx/window/embedding/EmbeddingInterfaceCompat;)V */
    public static void initialize(Object self, Object embeddingExtension) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension = embeddingExtension;
                    embeddingExtension = api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl.$allocate();
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) embeddingExtension).$init(self);
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitInfoEmbeddingCallback = embeddingExtension;
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitChangeCallbacks = o0;
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.androidx.window.embedding.EmbeddingInterfaceCompat) o0).setEmbeddingCallback(embeddingExtension);
                case 3:
                    embeddingExtension = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArraySet) embeddingExtension).$init();
                    ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules = embeddingExtension;
                    return;
            }
        }
    }

    /** access$getGlobalInstance$cp()Landroidx/window/embedding/ExtensionEmbeddingBackend; */
    public static Object access$getGlobalInstance$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.globalInstance;
        return o0;
    }

    /** access$getGlobalLock$cp()Ljava/util/concurrent/locks/ReentrantLock; */
    public static Object access$getGlobalLock$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.globalLock;
        return o0;
    }

    /** access$setGlobalInstance$cp(Landroidx/window/embedding/ExtensionEmbeddingBackend;)V */
    public static void access$setGlobalInstance$cp(Object arg1) throws Throwable {
        api.androidx.window.embedding.ExtensionEmbeddingBackend.globalInstance = arg1;
        return;
    }

    /** getSplitChangeCallbacks$annotations()V */
    public static void getSplitChangeCallbacks$annotations() throws Throwable {
        return;
    }

    /** getEmbeddingExtension()Landroidx/window/embedding/EmbeddingInterfaceCompat; */
    public static Object getEmbeddingExtension(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension;
        return o0;
    }

    /** getSplitChangeCallbacks()Ljava/util/concurrent/CopyOnWriteArrayList; */
    public static Object getSplitChangeCallbacks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitChangeCallbacks;
        return o0;
    }

    /** getSplitRules()Ljava/util/Set; */
    public static Object getSplitRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
        return o0;
    }

    /** isSplitSupported()Z */
    public static int isSplitSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** registerRule(Landroidx/window/embedding/EmbeddingRule;)V */
    public static void registerRule(Object self, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArraySet) o0).contains(rule);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    ((api.java.util.concurrent.CopyOnWriteArraySet) o0).add(rule);
                    rule = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension;
                    if (rule != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    ((api.androidx.window.embedding.EmbeddingInterfaceCompat) rule).setSplitRules(o0);
                case 4:
                    return;
            }
        }
    }

    /** registerSplitListenerForActivity(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void registerSplitListenerForActivity(Object self, Object activity, Object executor, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
                    o0 = "executor";
                    api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.globalLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).getEmbeddingExtension();
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        activity = "EmbeddingBackend";
                        executor = "Extension not loaded, skipping callback registration.";
                        api.android.util.Log.v(activity, executor);
                        activity = api.f7.q.m();
                        ((api.androidx.core.util.Consumer) arg3).accept(activity);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 4:
                    activity = caughtError;
                    block = 10; continue;
                case 5:
                    try {
                        o1 = api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper.$allocate();
                        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) o1).$init(activity, executor, arg3);
                        activity = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).getSplitChangeCallbacks();
                        ((api.java.util.concurrent.CopyOnWriteArrayList) activity).add(o1);
                        activity = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitInfoEmbeddingCallback;
                        activity = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) activity).getLastInfo();
                        if (activity == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        activity = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitInfoEmbeddingCallback;
                        activity = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$EmbeddingCallbackImpl) activity).getLastInfo();
                        api.kotlin.jvm.internal.Intrinsics.d(activity);
                        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) o1).accept(activity);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        activity = api.f7.q.m();
                        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) o1).accept(activity);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        activity = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 10:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) activity;
            }
        }
    }

    /** setEmbeddingExtension(Landroidx/window/embedding/EmbeddingInterfaceCompat;)V */
    public static void setEmbeddingExtension(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension = arg1;
        return;
    }

    /** setSplitRules(Ljava/util/Set;)V */
    public static void setSplitRules(Object self, Object rules) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rules";
                    api.kotlin.jvm.internal.Intrinsics.g(rules, o0);
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    ((api.java.util.concurrent.CopyOnWriteArraySet) o0).clear();
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    ((api.java.util.concurrent.CopyOnWriteArraySet) o0).addAll(rules);
                    rules = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension;
                    if (rules != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    ((api.androidx.window.embedding.EmbeddingInterfaceCompat) rules).setSplitRules(o0);
                case 3:
                    return;
            }
        }
    }

    /** unregisterRule(Landroidx/window/embedding/EmbeddingRule;)V */
    public static void unregisterRule(Object self, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArraySet) o0).contains(rule);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    ((api.java.util.concurrent.CopyOnWriteArraySet) o0).remove(rule);
                    rule = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).embeddingExtension;
                    if (rule != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).splitRules;
                    ((api.androidx.window.embedding.EmbeddingInterfaceCompat) rule).setSplitRules(o0);
                case 4:
                    return;
            }
        }
    }

    /** unregisterSplitListenerForActivity(Landroidx/core/util/Consumer;)V */
    public static void unregisterSplitListenerForActivity(Object self, Object consumer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "consumer";
                    api.kotlin.jvm.internal.Intrinsics.g(consumer, o0);
                    o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.globalLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).getSplitChangeCallbacks();
                        o1 = ((api.java.util.concurrent.CopyOnWriteArrayList) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper.class);
                        o3 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper) o2).getCallback();
                        i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, consumer);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        consumer = ((api.androidx.window.embedding.ExtensionEmbeddingBackend) self).getSplitChangeCallbacks();
                        ((api.java.util.concurrent.CopyOnWriteArrayList) consumer).remove(o2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        consumer = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        consumer = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 8:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) consumer;
            }
        }
    }
}
