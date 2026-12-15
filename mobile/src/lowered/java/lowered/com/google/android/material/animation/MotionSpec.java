package lowered.com.google.android.material.animation;

/** MotionSpec.java (com.google.android.material.animation.MotionSpec) */
public final class MotionSpec {
    public static final String TAG = "MotionSpec";
    /** Landroidx/collection/SimpleArrayMap; */
    public Object propertyValues;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object timings;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.com.google.android.material.animation.MotionSpec) self).timings = o0;
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.com.google.android.material.animation.MotionSpec) self).propertyValues = o0;
        return;
    }

    /** addInfoFromAnimator(Lcom/google/android/material/animation/MotionSpec;Landroid/animation/Animator;)V */
    public static void addInfoFromAnimator(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.android.animation.ObjectAnimator ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.android.animation.ObjectAnimator.class);
                    o0 = ((api.android.animation.ObjectAnimator) arg2).getPropertyName();
                    o1 = ((api.android.animation.ValueAnimator) arg2).getValues();
                    ((api.com.google.android.material.animation.MotionSpec) arg1).setPropertyValues(o0, o1);
                    o0 = ((api.android.animation.ObjectAnimator) arg2).getPropertyName();
                    arg2 = api.com.google.android.material.animation.MotionTiming.createFromAnimator(arg2);
                    ((api.com.google.android.material.animation.MotionSpec) arg1).setTiming(o0, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Animator must be an ObjectAnimator: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** clonePropertyValuesHolder([Landroid/animation/PropertyValuesHolder;)[Landroid/animation/PropertyValuesHolder; */
    public static Object clonePropertyValuesHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.android.animation.PropertyValuesHolder[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = ((api.android.animation.PropertyValuesHolder) o2).$clone();
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** createFromAttribute(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/google/android/material/animation/MotionSpec; */
    public static Object createFromAttribute(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.google.android.material.animation.MotionSpec.createFromResource(arg1, iA1);
                    return arg1;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** createFromResource(Landroid/content/Context;I)Lcom/google/android/material/animation/MotionSpec; */
    public static Object createFromResource(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = api.android.animation.AnimatorInflater.loadAnimator(arg1, arg2);
                        i1 = (arg1 instanceof api.android.animation.AnimatorSet ? 1 : 0);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.android.animation.AnimatorSet.class);
                        arg1 = ((api.android.animation.AnimatorSet) arg1).getChildAnimations();
                        arg1 = api.com.google.android.material.animation.MotionSpec.createSpecFromAnimators(arg1);
                        return arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        ((api.java.util.List) o1).add(arg1);
                        arg1 = api.com.google.android.material.animation.MotionSpec.createSpecFromAnimators(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    return o0;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can\'t load animation resource ID #0x";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    oA1 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "MotionSpec";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, oA1, arg1);
                    return o0;
            }
        }
    }

    /** createSpecFromAnimators(Ljava/util/List;)Lcom/google/android/material/animation/MotionSpec; */
    public static Object createSpecFromAnimators(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.animation.MotionSpec.$allocate();
                    ((api.com.google.android.material.animation.MotionSpec) o0).$init();
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.animation.Animator.class);
                    api.com.google.android.material.animation.MotionSpec.addInfoFromAnimator(o0, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.com.google.android.material.animation.MotionSpec ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.animation.MotionSpec.class);
                    o0 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
                    arg1 = ((api.com.google.android.material.animation.MotionSpec) arg1).timings;
                    iA1 = ((api.androidx.collection.SimpleArrayMap) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getAnimator(Ljava/lang/String;Ljava/lang/Object;Landroid/util/Property;)Landroid/animation/ObjectAnimator; */
    public static Object getAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.animation.MotionSpec) self).getPropertyValues(arg1);
        arg2 = api.android.animation.ObjectAnimator.ofPropertyValuesHolder(arg2, o0);
        ((api.android.animation.ObjectAnimator) arg2).setProperty(arg3);
        arg1 = ((api.com.google.android.material.animation.MotionSpec) self).getTiming(arg1);
        ((api.com.google.android.material.animation.MotionTiming) arg1).apply(arg2);
        return arg2;
    }

    /** getPropertyValues(Ljava/lang/String;)[Landroid/animation/PropertyValuesHolder; */
    public static Object getPropertyValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.animation.MotionSpec) self).hasPropertyValues(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.animation.MotionSpec) self).propertyValues;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.animation.PropertyValuesHolder[].class);
                    arg1 = ((api.com.google.android.material.animation.MotionSpec) self).clonePropertyValuesHolder(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTiming(Ljava/lang/String;)Lcom/google/android/material/animation/MotionTiming; */
    public static Object getTiming(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.animation.MotionSpec) self).hasTiming(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.animation.MotionTiming.class);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTotalDuration()J */
    public static long getTotalDuration(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
                    o4 = ((api.androidx.collection.SimpleArrayMap) o4).valueAt(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.animation.MotionTiming.class);
                    l5 = ((api.com.google.android.material.animation.MotionTiming) o4).getDelay();
                    l7 = ((api.com.google.android.material.animation.MotionTiming) o4).getDuration();
                    l5 = l5 + l7;
                    l1 = api.java.lang.Math.max(l1, l5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return l1;
            }
        }
    }

    /** hasPropertyValues(Ljava/lang/String;)Z */
    public static int hasPropertyValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.animation.MotionSpec) self).propertyValues;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hasTiming(Ljava/lang/String;)Z */
    public static int hasTiming(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
        i0 = ((api.androidx.collection.SimpleArrayMap) o0).$hashCode();
        return i0;
    }

    /** setPropertyValues(Ljava/lang/String;[Landroid/animation/PropertyValuesHolder;)V */
    public static void setPropertyValues(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.animation.MotionSpec) self).propertyValues;
        ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, arg2);
        return;
    }

    /** setTiming(Ljava/lang/String;Lcom/google/android/material/animation/MotionTiming;)V */
    public static void setTiming(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
        ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, arg2);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 10;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 123;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        i1 = api.java.lang.System.identityHashCode(self);
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " timings: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.google.android.material.animation.MotionSpec) self).timings;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "}\n";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
