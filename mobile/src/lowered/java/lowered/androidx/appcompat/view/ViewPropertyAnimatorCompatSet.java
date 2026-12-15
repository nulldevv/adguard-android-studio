package lowered.androidx.appcompat.view;

/** ViewPropertyAnimatorCompatSet.java (androidx.appcompat.view.ViewPropertyAnimatorCompatSet) */
public final class ViewPropertyAnimatorCompatSet {
    /** Ljava/util/ArrayList; */
    public Object mAnimators;
    public long mDuration;
    /** Landroid/view/animation/Interpolator; */
    public Object mInterpolator;
    public boolean mIsStarted;
    /** Landroidx/core/view/ViewPropertyAnimatorListener; */
    public Object mListener;
    /** Landroidx/core/view/ViewPropertyAnimatorListenerAdapter; */
    public Object mProxyListener;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = -1L;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mDuration = l0;
        o0 = api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1.$allocate();
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) o0).$init(self);
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mProxyListener = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mAnimators = o0;
        return;
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mAnimators;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.ViewPropertyAnimatorCompat.class);
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).cancel();
                    block = 3; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted = i0;
                    return;
            }
        }
    }

    /** onAnimationsEnded()V */
    public static void onAnimationsEnded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted = i0;
        return;
    }

    /** play(Landroidx/core/view/ViewPropertyAnimatorCompat;)Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet; */
    public static Object play(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mAnimators;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** playSequentially(Landroidx/core/view/ViewPropertyAnimatorCompat;Landroidx/core/view/ViewPropertyAnimatorCompat;)Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet; */
    public static Object playSequentially(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mAnimators;
        ((api.java.util.ArrayList) o0).add(arg1);
        l0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).getDuration();
        ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg2).setStartDelay(l0);
        arg1 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mAnimators;
        ((api.java.util.ArrayList) arg1).add(arg2);
        return self;
    }

    /** setDuration(J)Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet; */
    public static Object setDuration(Object self, long arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mDuration = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** setInterpolator(Landroid/view/animation/Interpolator;)Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet; */
    public static Object setInterpolator(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mInterpolator = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** setListener(Landroidx/core/view/ViewPropertyAnimatorListener;)Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet; */
    public static Object setListener(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mListener = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mAnimators;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.ViewPropertyAnimatorCompat.class);
                    l2 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mDuration;
                    l4 = 0L;
                    i4 = Long.compare(l2, l4);
                    if (i4 < 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).setDuration(l2);
                case 6:
                    o2 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mInterpolator;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).setInterpolator(o2);
                case 8:
                    o2 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mListener;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mProxyListener;
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).setListener(o2);
                case 10:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).start();
                    block = 3; continue;
                case 11:
                    i0 = 1;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) self).mIsStarted = i0;
                    return;
            }
        }
    }
}
