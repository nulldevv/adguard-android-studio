package lowered.androidx.dynamicanimation.animation;

/** androidx.dynamicanimation.animation.AnimationHandler */
public final class AnimationHandler {
    public static final long FRAME_DELAY_MS = 10L;
    /** Ljava/lang/ThreadLocal; */
    public static Object sAnimatorHandler;
    /** Ljava/util/ArrayList; */
    public Object mAnimationCallbacks;
    /** Landroidx/dynamicanimation/animation/AnimationHandler$AnimationCallbackDispatcher; */
    public Object mCallbackDispatcher;
    public long mCurrentFrameTime;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mDelayedCallbackStartTime;
    public boolean mListDirty;
    /** Landroidx/dynamicanimation/animation/AnimationHandler$AnimationFrameCallbackProvider; */
    public Object mProvider;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.dynamicanimation.animation.AnimationHandler.sAnimatorHandler = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mDelayedCallbackStartTime = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks = o0;
        o0 = api.androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher.$allocate();
        ((api.androidx.dynamicanimation.animation.AnimationHandler$AnimationCallbackDispatcher) o0).$init(self);
        ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mCallbackDispatcher = o0;
        l0 = 0L;
        ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mCurrentFrameTime = l0;
        i0 = 0;
        o0 = null;
        ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mListDirty = i0;
        return;
    }

    /** cleanUpList()V */
    public static void cleanUpList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mListDirty;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    ((api.java.util.ArrayList) o1).remove(i0);
                case 5:
                    i0 = i0 + -1;
                    block = 2; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mListDirty = i0;
                case 7:
                    return;
            }
        }
    }

    /** getFrameTime()J */
    public static long getFrameTime() throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.dynamicanimation.animation.AnimationHandler.sAnimatorHandler;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    return l0;
                case 2:
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.dynamicanimation.animation.AnimationHandler.class);
                    l0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) o0).mCurrentFrameTime;
                    return l0;
            }
        }
    }

    /** getInstance()Landroidx/dynamicanimation/animation/AnimationHandler; */
    public static Object getInstance() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.dynamicanimation.animation.AnimationHandler.sAnimatorHandler;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.dynamicanimation.animation.AnimationHandler.$allocate();
                    ((api.androidx.dynamicanimation.animation.AnimationHandler) o1).$init();
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 2:
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.dynamicanimation.animation.AnimationHandler.class);
                    return o0;
            }
        }
    }

    /** isCallbackDue(Landroidx/dynamicanimation/animation/AnimationHandler$AnimationFrameCallback;J)Z */
    public static int isCallbackDue(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mDelayedCallbackStartTime;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    l2 = ((api.java.lang.Long) o0).longValue();
                    iA2 = Long.compare(l2, arg2);
                    if (iA2 >= 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mDelayedCallbackStartTime;
                    ((api.androidx.collection.SimpleArrayMap) oA2).remove(arg1);
                    return i1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** addAnimationFrameCallback(Landroidx/dynamicanimation/animation/AnimationHandler$AnimationFrameCallback;J)V */
    public static void addAnimationFrameCallback(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).getProvider();
                    ((api.androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallbackProvider) o0).postFrameCallback();
                case 2:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 4:
                    l0 = 0L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mDelayedCallbackStartTime;
                    l1 = api.android.os.SystemClock.uptimeMillis();
                    l1 = l1 + arg2;
                    oA2 = api.java.lang.Long.valueOf(l1);
                    ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, oA2);
                case 6:
                    return;
            }
        }
    }

    /** doAnimationFrame(J)V */
    public static void doAnimationFrame(Object self, long arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    if (i2 >= i3) { block = 7; continue; }
                case 2:
                    o3 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i4 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).isCallbackDue(o3, l0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback) o3).doAnimationFrame(arg1);
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    ((api.androidx.dynamicanimation.animation.AnimationHandler) self).cleanUpList();
                    return;
            }
        }
    }

    /** getProvider()Landroidx/dynamicanimation/animation/AnimationHandler$AnimationFrameCallbackProvider; */
    public static Object getProvider(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mProvider;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16.$allocate();
                    o1 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mCallbackDispatcher;
                    ((api.androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider16) o0).$init(o1);
                    ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mProvider = o0;
                case 2:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mProvider;
                    return o0;
            }
        }
    }

    /** removeCallback(Landroidx/dynamicanimation/animation/AnimationHandler$AnimationFrameCallback;)V */
    public static void removeCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mDelayedCallbackStartTime;
                    ((api.androidx.collection.SimpleArrayMap) o0).remove(arg1);
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    iA1 = ((api.java.util.ArrayList) o0).indexOf(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mAnimationCallbacks;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.ArrayList) o0).set(iA1, o1);
                    iA1 = 1;
                    ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mListDirty = iA1;
                case 2:
                    return;
            }
        }
    }

    /** setProvider(Landroidx/dynamicanimation/animation/AnimationHandler$AnimationFrameCallbackProvider;)V */
    public static void setProvider(Object self, Object arg1) throws Throwable {
        ((api.androidx.dynamicanimation.animation.AnimationHandler) self).mProvider = arg1;
        return;
    }
}
