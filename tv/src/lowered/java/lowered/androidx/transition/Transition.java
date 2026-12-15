package lowered.androidx.transition;

/** Transition.java (androidx.transition.Transition) */
public abstract class Transition {
    public static final boolean DBG = false;
    /** [I */
    public static int[] DEFAULT_MATCH_ORDER;
    public static final String LOG_TAG = "Transition";
    public static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    public static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    public static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    public static final String MATCH_ITEM_ID_STR = "itemId";
    public static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    public static final String MATCH_NAME_STR = "name";
    /** Landroidx/transition/PathMotion; */
    public static Object STRAIGHT_PATH_MOTION;
    /** Ljava/lang/ThreadLocal; */
    public static Object sRunningAnimators;
    /** Ljava/util/ArrayList; */
    public Object mAnimators;
    public boolean mCanRemoveViews;
    /** Ljava/util/ArrayList; */
    public Object mCurrentAnimators;
    public long mDuration;
    /** Landroidx/transition/TransitionValuesMaps; */
    public Object mEndValues;
    /** Ljava/util/ArrayList; */
    public Object mEndValuesList;
    public boolean mEnded;
    /** Landroidx/transition/Transition$EpicenterCallback; */
    public Object mEpicenterCallback;
    /** Landroid/animation/TimeInterpolator; */
    public Object mInterpolator;
    /** Ljava/util/ArrayList; */
    public Object mListeners;
    /** [I */
    public int[] mMatchOrder;
    public String mName;
    /** Landroidx/collection/ArrayMap; */
    public Object mNameOverrides;
    public int mNumInstances;
    /** Landroidx/transition/TransitionSet; */
    public Object mParent;
    /** Landroidx/transition/PathMotion; */
    public Object mPathMotion;
    public boolean mPaused;
    /** Landroidx/transition/TransitionPropagation; */
    public Object mPropagation;
    public long mStartDelay;
    /** Landroidx/transition/TransitionValuesMaps; */
    public Object mStartValues;
    /** Ljava/util/ArrayList; */
    public Object mStartValuesList;
    /** Ljava/util/ArrayList; */
    public Object mTargetChildExcludes;
    /** Ljava/util/ArrayList; */
    public Object mTargetExcludes;
    /** Ljava/util/ArrayList; */
    public Object mTargetIdChildExcludes;
    /** Ljava/util/ArrayList; */
    public Object mTargetIdExcludes;
    /** Ljava/util/ArrayList; */
    public Object mTargetIds;
    /** Ljava/util/ArrayList; */
    public Object mTargetNameExcludes;
    /** Ljava/util/ArrayList; */
    public Object mTargetNames;
    /** Ljava/util/ArrayList; */
    public Object mTargetTypeChildExcludes;
    /** Ljava/util/ArrayList; */
    public Object mTargetTypeExcludes;
    /** Ljava/util/ArrayList; */
    public Object mTargetTypes;
    /** Ljava/util/ArrayList; */
    public Object mTargets;

    /** captureEndValues(Landroidx/transition/TransitionValues;)V */
    public abstract void captureEndValues(Object arg1);

    /** captureStartValues(Landroidx/transition/TransitionValues;)V */
    public abstract void captureStartValues(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = 3;
        i1 = 4;
        i2 = 2;
        i3 = 1;
        o0 = new int[] {i2, i3, i0, i1};
        api.androidx.transition.Transition.DEFAULT_MATCH_ORDER = o0;
        o0 = api.androidx.transition.Transition$1.$allocate();
        ((api.androidx.transition.Transition$1) o0).$init();
        api.androidx.transition.Transition.STRAIGHT_PATH_MOTION = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.transition.Transition.sRunningAnimators = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).getName();
        ((api.androidx.transition.Transition) self).mName = o0;
        l0 = -1L;
        ((api.androidx.transition.Transition) self).mStartDelay = l0;
        ((api.androidx.transition.Transition) self).mDuration = l0;
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.Transition) self).mInterpolator = o0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.transition.Transition) self).mTargetIds = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.transition.Transition) self).mTargets = o1;
        ((api.androidx.transition.Transition) self).mTargetNames = o0;
        ((api.androidx.transition.Transition) self).mTargetTypes = o0;
        ((api.androidx.transition.Transition) self).mTargetIdExcludes = o0;
        ((api.androidx.transition.Transition) self).mTargetExcludes = o0;
        ((api.androidx.transition.Transition) self).mTargetTypeExcludes = o0;
        ((api.androidx.transition.Transition) self).mTargetNameExcludes = o0;
        ((api.androidx.transition.Transition) self).mTargetIdChildExcludes = o0;
        ((api.androidx.transition.Transition) self).mTargetChildExcludes = o0;
        ((api.androidx.transition.Transition) self).mTargetTypeChildExcludes = o0;
        o1 = api.androidx.transition.TransitionValuesMaps.$allocate();
        ((api.androidx.transition.TransitionValuesMaps) o1).$init();
        ((api.androidx.transition.Transition) self).mStartValues = o1;
        o1 = api.androidx.transition.TransitionValuesMaps.$allocate();
        ((api.androidx.transition.TransitionValuesMaps) o1).$init();
        ((api.androidx.transition.Transition) self).mEndValues = o1;
        ((api.androidx.transition.Transition) self).mParent = o0;
        o1 = api.androidx.transition.Transition.DEFAULT_MATCH_ORDER;
        ((api.androidx.transition.Transition) self).mMatchOrder = o1;
        i1 = 0;
        o1 = null;
        ((api.androidx.transition.Transition) self).mCanRemoveViews = i1;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.transition.Transition) self).mCurrentAnimators = o2;
        ((api.androidx.transition.Transition) self).mNumInstances = i1;
        ((api.androidx.transition.Transition) self).mPaused = i1;
        ((api.androidx.transition.Transition) self).mEnded = i1;
        ((api.androidx.transition.Transition) self).mListeners = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.transition.Transition) self).mAnimators = o0;
        o0 = api.androidx.transition.Transition.STRAIGHT_PATH_MOTION;
        ((api.androidx.transition.Transition) self).mPathMotion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.androidx.transition.Transition) self).mName = o0;
                    l0 = -1L;
                    ((api.androidx.transition.Transition) self).mStartDelay = l0;
                    ((api.androidx.transition.Transition) self).mDuration = l0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.transition.Transition) self).mInterpolator = o0;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.transition.Transition) self).mTargetIds = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.transition.Transition) self).mTargets = o1;
                    ((api.androidx.transition.Transition) self).mTargetNames = o0;
                    ((api.androidx.transition.Transition) self).mTargetTypes = o0;
                    ((api.androidx.transition.Transition) self).mTargetIdExcludes = o0;
                    ((api.androidx.transition.Transition) self).mTargetExcludes = o0;
                    ((api.androidx.transition.Transition) self).mTargetTypeExcludes = o0;
                    ((api.androidx.transition.Transition) self).mTargetNameExcludes = o0;
                    ((api.androidx.transition.Transition) self).mTargetIdChildExcludes = o0;
                    ((api.androidx.transition.Transition) self).mTargetChildExcludes = o0;
                    ((api.androidx.transition.Transition) self).mTargetTypeChildExcludes = o0;
                    o1 = api.androidx.transition.TransitionValuesMaps.$allocate();
                    ((api.androidx.transition.TransitionValuesMaps) o1).$init();
                    ((api.androidx.transition.Transition) self).mStartValues = o1;
                    o1 = api.androidx.transition.TransitionValuesMaps.$allocate();
                    ((api.androidx.transition.TransitionValuesMaps) o1).$init();
                    ((api.androidx.transition.Transition) self).mEndValues = o1;
                    ((api.androidx.transition.Transition) self).mParent = o0;
                    o1 = api.androidx.transition.Transition.DEFAULT_MATCH_ORDER;
                    ((api.androidx.transition.Transition) self).mMatchOrder = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.transition.Transition) self).mCanRemoveViews = i1;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.androidx.transition.Transition) self).mCurrentAnimators = o2;
                    ((api.androidx.transition.Transition) self).mNumInstances = i1;
                    ((api.androidx.transition.Transition) self).mPaused = i1;
                    ((api.androidx.transition.Transition) self).mEnded = i1;
                    ((api.androidx.transition.Transition) self).mListeners = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.transition.Transition) self).mAnimators = o0;
                    o0 = api.androidx.transition.Transition.STRAIGHT_PATH_MOTION;
                    ((api.androidx.transition.Transition) self).mPathMotion = o0;
                    o0 = api.androidx.transition.Styleable.TRANSITION;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.android.content.res.XmlResourceParser.class);
                    o2 = "duration";
                    i3 = 1;
                    i4 = -1;
                    i2 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(o0, arg2, o2, i3, i4);
                    l2 = (long) i2;
                    l5 = 0L;
                    i7 = Long.compare(l2, l5);
                    if (i7 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.Transition) self).setDuration(l2);
                case 2:
                    o2 = "startDelay";
                    i3 = 2;
                    i2 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(o0, arg2, o2, i3, i4);
                    l2 = (long) i2;
                    i4 = Long.compare(l2, l5);
                    if (i4 <= 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.transition.Transition) self).setStartDelay(l2);
                case 4:
                    o2 = "interpolator";
                    i1 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(o0, arg2, o2, i1, i1);
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = api.android.view.animation.AnimationUtils.loadInterpolator(arg1, i1);
                    ((api.androidx.transition.Transition) self).setInterpolator(arg1);
                case 6:
                    arg1 = "matchOrder";
                    i1 = 3;
                    arg1 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(o0, arg2, arg1, i1);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.androidx.transition.Transition.parseMatchOrder(arg1);
                    ((api.androidx.transition.Transition) self).setMatchOrder(arg1);
                case 8:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    return;
            }
        }
    }

    /** addUnmatched(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V */
    public static void addUnmatched(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.collection.SimpleArrayMap) arg1).size();
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.collection.SimpleArrayMap) arg1).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.TransitionValues.class);
                    o4 = ((api.androidx.transition.TransitionValues) o2).view;
                    i4 = ((api.androidx.transition.Transition) self).isValidTarget(o4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    ((api.java.util.ArrayList) o4).add(o2);
                    o2 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    ((api.java.util.ArrayList) o2).add(o3);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) arg2).size();
                    if (i0 >= iA1) { block = 9; continue; }
                case 6:
                    arg1 = ((api.androidx.collection.SimpleArrayMap) arg2).valueAt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionValues.class);
                    o1 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i1 = ((api.androidx.transition.Transition) self).isValidTarget(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    ((api.java.util.ArrayList) o1).add(arg1);
                    arg1 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    ((api.java.util.ArrayList) arg1).add(o3);
                case 8:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 9:
                    return;
            }
        }
    }

    /** addViewValues(Landroidx/transition/TransitionValuesMaps;Landroid/view/View;Landroidx/transition/TransitionValues;)V */
    public static void addViewValues(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValuesMaps) arg1).mViewValues;
                    ((api.androidx.collection.SimpleArrayMap) o0).put(arg2, arg3);
                    iA2 = ((api.android.view.View) arg2).getId();
                    i0 = 0;
                    o0 = null;
                    if (iA2 < 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mIdValues;
                    i1 = ((api.android.util.SparseArray) o1).indexOfKey(iA2);
                    if (i1 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mIdValues;
                    ((api.android.util.SparseArray) o1).put(iA2, o0);
                    block = 4; continue;
                case 3:
                    o1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mIdValues;
                    ((api.android.util.SparseArray) o1).put(iA2, arg2);
                case 4:
                    arg3 = api.androidx.core.view.ViewCompat.getTransitionName(arg2);
                    if (arg3 == null) { block = 8; continue; }
                case 5:
                    o1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mNameValues;
                    i1 = ((api.androidx.collection.SimpleArrayMap) o1).containsKey(arg3);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mNameValues;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg3, o0);
                    block = 8; continue;
                case 7:
                    o1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mNameValues;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg3, arg2);
                case 8:
                    arg3 = ((api.android.view.View) arg2).getParent();
                    iA2 = (arg3 instanceof api.android.widget.ListView ? 1 : 0);
                    if (iA2 == 0) { block = 14; continue; }
                case 9:
                    arg3 = ((api.android.view.View) arg2).getParent();
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.ListView.class);
                    o1 = ((api.android.widget.ListView) arg3).getAdapter();
                    i1 = ((api.android.widget.Adapter) o1).hasStableIds();
                    if (i1 == 0) { block = 14; continue; }
                case 10:
                    i1 = ((api.android.widget.AdapterView) arg3).getPositionForView(arg2);
                    l1 = ((api.android.widget.AdapterView) arg3).getItemIdAtPosition(i1);
                    arg3 = ((api.androidx.transition.TransitionValuesMaps) arg1).mItemIdValues;
                    iA2 = ((api.androidx.collection.LongSparseArray) arg3).indexOfKey(l1);
                    if (iA2 < 0) { block = 13; continue; }
                case 11:
                    arg2 = ((api.androidx.transition.TransitionValuesMaps) arg1).mItemIdValues;
                    arg2 = ((api.androidx.collection.LongSparseArray) arg2).get(l1);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
                    if (arg2 == null) { block = 14; continue; }
                case 12:
                    iA2 = 0;
                    arg3 = null;
                    api.androidx.core.view.ViewCompat.setHasTransientState(arg2, iA2);
                    arg1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mItemIdValues;
                    ((api.androidx.collection.LongSparseArray) arg1).put(l1, o0);
                    block = 14; continue;
                case 13:
                    iA2 = 1;
                    api.androidx.core.view.ViewCompat.setHasTransientState(arg2, iA2);
                    arg1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mItemIdValues;
                    ((api.androidx.collection.LongSparseArray) arg1).put(l1, arg2);
                case 14:
                    return;
            }
        }
    }

    /** alreadyContains([II)Z */
    public static int alreadyContains(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((int[]) arg1)[arg2];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= arg2) { block = 5; continue; }
                case 2:
                    i3 = ((int[]) arg1)[i2];
                    if (i3 != i0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** captureHierarchy(Landroid/view/View;Z)V */
    public static void captureHierarchy(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.View) arg1).getId();
                    o1 = ((api.androidx.transition.Transition) self).mTargetIdExcludes;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o2 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.util.ArrayList) o1).contains(o2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.androidx.transition.Transition) self).mTargetExcludes;
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    i1 = ((api.java.util.ArrayList) o1).contains(arg1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o1 = ((api.androidx.transition.Transition) self).mTargetTypeExcludes;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 14; continue; }
                case 9:
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i3 = i2;
                case 10:
                    if (i3 >= i1) { block = 14; continue; }
                case 11:
                    o4 = ((api.androidx.transition.Transition) self).mTargetTypeExcludes;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Class.class);
                    i4 = ((api.java.lang.Class) o4).isInstance(arg1);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    i3 = i3 + 1;
                    block = 10; continue;
                case 14:
                    o1 = ((api.android.view.View) arg1).getParent();
                    i1 = (o1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 21; continue; }
                case 15:
                    o1 = api.androidx.transition.TransitionValues.$allocate();
                    ((api.androidx.transition.TransitionValues) o1).$init(arg1);
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.transition.Transition) self).captureStartValues(o1);
                    block = 18; continue;
                case 17:
                    ((api.androidx.transition.Transition) self).captureEndValues(o1);
                case 18:
                    o3 = ((api.androidx.transition.TransitionValues) o1).mTargetedTransitions;
                    ((api.java.util.ArrayList) o3).add(self);
                    ((api.androidx.transition.Transition) self).capturePropagationValues(o1);
                    if (arg2 == 0) { block = 20; continue; }
                case 19:
                    o3 = ((api.androidx.transition.Transition) self).mStartValues;
                    api.androidx.transition.Transition.addViewValues(o3, arg1, o1);
                    block = 21; continue;
                case 20:
                    o3 = ((api.androidx.transition.Transition) self).mEndValues;
                    api.androidx.transition.Transition.addViewValues(o3, arg1, o1);
                case 21:
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 37; continue; }
                case 22:
                    o1 = ((api.androidx.transition.Transition) self).mTargetIdChildExcludes;
                    if (o1 == null) { block = 25; continue; }
                case 23:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i0 = ((api.java.util.ArrayList) o1).contains(o0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    return;
                case 25:
                    o0 = ((api.androidx.transition.Transition) self).mTargetChildExcludes;
                    if (o0 == null) { block = 28; continue; }
                case 26:
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    return;
                case 28:
                    o0 = ((api.androidx.transition.Transition) self).mTargetTypeChildExcludes;
                    if (o0 == null) { block = 34; continue; }
                case 29:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = i2;
                case 30:
                    if (i1 >= i0) { block = 34; continue; }
                case 31:
                    o3 = ((api.androidx.transition.Transition) self).mTargetTypeChildExcludes;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Class.class);
                    i3 = ((api.java.lang.Class) o3).isInstance(arg1);
                    if (i3 == 0) { block = 33; continue; }
                case 32:
                    return;
                case 33:
                    i1 = i1 + 1;
                    block = 30; continue;
                case 34:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                case 35:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i2 >= i0) { block = 37; continue; }
                case 36:
                    o0 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    ((api.androidx.transition.Transition) self).captureHierarchy(o0, arg2);
                    i2 = i2 + 1;
                    block = 35; continue;
                case 37:
                    return;
            }
        }
    }

    /** excludeId(Ljava/util/ArrayList;IZ)Ljava/util/ArrayList; */
    public static Object excludeId(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 <= 0) { block = 4; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = api.androidx.transition.Transition$ArrayListManager.add(arg1, oA2);
                    block = 4; continue;
                case 3:
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = api.androidx.transition.Transition$ArrayListManager.remove(arg1, oA2);
                case 4:
                    return arg1;
            }
        }
    }

    /** excludeObject(Ljava/util/ArrayList;Ljava/lang/Object;Z)Ljava/util/ArrayList; */
    public static Object excludeObject(Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.transition.Transition$ArrayListManager.add(arg1, arg2);
                    block = 4; continue;
                case 3:
                    arg1 = api.androidx.transition.Transition$ArrayListManager.remove(arg1, arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** excludeType(Ljava/util/ArrayList;Ljava/lang/Class;Z)Ljava/util/ArrayList; */
    public static Object excludeType(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.transition.Transition$ArrayListManager.add(arg1, arg2);
                    block = 4; continue;
                case 3:
                    arg1 = api.androidx.transition.Transition$ArrayListManager.remove(arg1, arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** excludeView(Ljava/util/ArrayList;Landroid/view/View;Z)Ljava/util/ArrayList; */
    public static Object excludeView(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.transition.Transition$ArrayListManager.add(arg1, arg2);
                    block = 4; continue;
                case 3:
                    arg1 = api.androidx.transition.Transition$ArrayListManager.remove(arg1, arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** getRunningAnimators()Landroidx/collection/ArrayMap; */
    public static Object getRunningAnimators() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.Transition.sRunningAnimators;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.collection.ArrayMap.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o0).$init();
                    o1 = api.androidx.transition.Transition.sRunningAnimators;
                    ((api.java.lang.ThreadLocal) o1).set(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** isValidMatch(I)Z */
    public static int isValidMatch(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i1 = 4;
                    if (arg1 > i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isValueChanged(Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;Ljava/lang/String;)Z */
    public static int isValueChanged(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    arg1 = ((api.java.util.Map) arg1).get(arg3);
                    arg2 = ((api.androidx.transition.TransitionValues) arg2).values;
                    arg2 = ((api.java.util.Map) arg2).get(arg3);
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 3:
                    iA2 = 1;
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    iA0 = iA0 ^ iA2;
                    block = 8; continue;
                case 7:
                    iA0 = iA2;
                case 8:
                    return iA0;
            }
        }
    }

    /** matchIds(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Landroid/util/SparseArray;Landroid/util/SparseArray;)V */
    public static void matchIds(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseArray) arg3).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 10; continue; }
                case 2:
                    o2 = ((api.android.util.SparseArray) arg3).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    if (o2 == null) { block = 9; continue; }
                case 3:
                    i3 = ((api.androidx.transition.Transition) self).isValidTarget(o2);
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    i3 = ((api.android.util.SparseArray) arg3).keyAt(i1);
                    o3 = ((api.android.util.SparseArray) arg4).get(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    if (o3 == null) { block = 9; continue; }
                case 5:
                    i4 = ((api.androidx.transition.Transition) self).isValidTarget(o3);
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    o4 = ((api.androidx.collection.SimpleArrayMap) arg1).get(o2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.transition.TransitionValues.class);
                    o5 = ((api.androidx.collection.SimpleArrayMap) arg2).get(o3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.transition.TransitionValues.class);
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o6 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    ((api.java.util.ArrayList) o6).add(o4);
                    o4 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    ((api.java.util.ArrayList) o4).add(o5);
                    ((api.androidx.collection.SimpleArrayMap) arg1).remove(o2);
                    ((api.androidx.collection.SimpleArrayMap) arg2).remove(o3);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** matchInstances(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V */
    public static void matchInstances(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) arg1).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.collection.SimpleArrayMap) arg1).keyAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    if (o1 == null) { block = 7; continue; }
                case 3:
                    i2 = ((api.androidx.transition.Transition) self).isValidTarget(o1);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.collection.SimpleArrayMap) arg2).remove(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.TransitionValues.class);
                    if (o1 == null) { block = 7; continue; }
                case 5:
                    o2 = ((api.androidx.transition.TransitionValues) o1).view;
                    i2 = ((api.androidx.transition.Transition) self).isValidTarget(o2);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.collection.SimpleArrayMap) arg1).removeAt(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.TransitionValues.class);
                    o3 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    ((api.java.util.ArrayList) o3).add(o2);
                    o2 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    ((api.java.util.ArrayList) o2).add(o1);
                case 7:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** matchItemIds(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Landroidx/collection/LongSparseArray;Landroidx/collection/LongSparseArray;)V */
    public static void matchItemIds(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.LongSparseArray) arg3).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 10; continue; }
                case 2:
                    o2 = ((api.androidx.collection.LongSparseArray) arg3).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    if (o2 == null) { block = 9; continue; }
                case 3:
                    i3 = ((api.androidx.transition.Transition) self).isValidTarget(o2);
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    l3 = ((api.androidx.collection.LongSparseArray) arg3).keyAt(i1);
                    o3 = ((api.androidx.collection.LongSparseArray) arg4).get(l3);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    if (o3 == null) { block = 9; continue; }
                case 5:
                    i4 = ((api.androidx.transition.Transition) self).isValidTarget(o3);
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    o4 = ((api.androidx.collection.SimpleArrayMap) arg1).get(o2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.transition.TransitionValues.class);
                    o5 = ((api.androidx.collection.SimpleArrayMap) arg2).get(o3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.transition.TransitionValues.class);
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o6 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    ((api.java.util.ArrayList) o6).add(o4);
                    o4 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    ((api.java.util.ArrayList) o4).add(o5);
                    ((api.androidx.collection.SimpleArrayMap) arg1).remove(o2);
                    ((api.androidx.collection.SimpleArrayMap) arg2).remove(o3);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** matchNames(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V */
    public static void matchNames(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) arg3).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 10; continue; }
                case 2:
                    o2 = ((api.androidx.collection.SimpleArrayMap) arg3).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    if (o2 == null) { block = 9; continue; }
                case 3:
                    i3 = ((api.androidx.transition.Transition) self).isValidTarget(o2);
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    o3 = ((api.androidx.collection.SimpleArrayMap) arg3).keyAt(i1);
                    o3 = ((api.androidx.collection.SimpleArrayMap) arg4).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    if (o3 == null) { block = 9; continue; }
                case 5:
                    i4 = ((api.androidx.transition.Transition) self).isValidTarget(o3);
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    o4 = ((api.androidx.collection.SimpleArrayMap) arg1).get(o2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.transition.TransitionValues.class);
                    o5 = ((api.androidx.collection.SimpleArrayMap) arg2).get(o3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.transition.TransitionValues.class);
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o6 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    ((api.java.util.ArrayList) o6).add(o4);
                    o4 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    ((api.java.util.ArrayList) o4).add(o5);
                    ((api.androidx.collection.SimpleArrayMap) arg1).remove(o2);
                    ((api.androidx.collection.SimpleArrayMap) arg2).remove(o3);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** matchStartAndEnd(Landroidx/transition/TransitionValuesMaps;Landroidx/transition/TransitionValuesMaps;)V */
    public static void matchStartAndEnd(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.collection.ArrayMap.$allocate();
                    o1 = ((api.androidx.transition.TransitionValuesMaps) arg1).mViewValues;
                    ((api.androidx.collection.ArrayMap) o0).$init(o1);
                    o1 = api.androidx.collection.ArrayMap.$allocate();
                    o2 = ((api.androidx.transition.TransitionValuesMaps) arg2).mViewValues;
                    ((api.androidx.collection.ArrayMap) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.androidx.transition.Transition) self).mMatchOrder;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i2 >= i4) { block = 12; continue; }
                case 2:
                    i3 = ((int[]) o3)[i2];
                    i4 = 1;
                    if (i3 == i4) { block = 10; continue; }
                case 3:
                    i4 = 2;
                    if (i3 == i4) { block = 9; continue; }
                case 4:
                    i4 = 3;
                    if (i3 == i4) { block = 8; continue; }
                case 5:
                    i4 = 4;
                    if (i3 == i4) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    o3 = ((api.androidx.transition.TransitionValuesMaps) arg1).mItemIdValues;
                    o4 = ((api.androidx.transition.TransitionValuesMaps) arg2).mItemIdValues;
                    ((api.androidx.transition.Transition) self).matchItemIds(o0, o1, o3, o4);
                    block = 11; continue;
                case 8:
                    o3 = ((api.androidx.transition.TransitionValuesMaps) arg1).mIdValues;
                    o4 = ((api.androidx.transition.TransitionValuesMaps) arg2).mIdValues;
                    ((api.androidx.transition.Transition) self).matchIds(o0, o1, o3, o4);
                    block = 11; continue;
                case 9:
                    o3 = ((api.androidx.transition.TransitionValuesMaps) arg1).mNameValues;
                    o4 = ((api.androidx.transition.TransitionValuesMaps) arg2).mNameValues;
                    ((api.androidx.transition.Transition) self).matchNames(o0, o1, o3, o4);
                    block = 11; continue;
                case 10:
                    ((api.androidx.transition.Transition) self).matchInstances(o0, o1);
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    ((api.androidx.transition.Transition) self).addUnmatched(o0, o1);
                    return;
            }
        }
    }

    /** parseMatchOrder(Ljava/lang/String;)[I */
    public static Object parseMatchOrder(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.StringTokenizer.$allocate();
                    o1 = ",";
                    ((api.java.util.StringTokenizer) o0).$init(arg1, o1);
                    iA0 = ((api.java.util.StringTokenizer) o0).countTokens();
                    arg1 = new int[iA0];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.StringTokenizer) o0).hasMoreTokens();
                    if (i3 == 0) { block = 14; continue; }
                case 2:
                    o3 = ((api.java.util.StringTokenizer) o0).nextToken();
                    o3 = ((api.java.lang.String) o3).trim();
                    o4 = "id";
                    i4 = ((api.java.lang.String) o4).equalsIgnoreCase(o3);
                    i5 = 1;
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i3 = 3;
                    ((int[]) arg1)[i2] = i3;
                    block = 12; continue;
                case 4:
                    o4 = "instance";
                    i4 = ((api.java.lang.String) o4).equalsIgnoreCase(o3);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    ((int[]) arg1)[i2] = i5;
                    block = 12; continue;
                case 6:
                    o4 = "name";
                    i4 = ((api.java.lang.String) o4).equalsIgnoreCase(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i3 = 2;
                    ((int[]) arg1)[i2] = i3;
                    block = 12; continue;
                case 8:
                    o4 = "itemId";
                    i4 = ((api.java.lang.String) o4).equalsIgnoreCase(o3);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    i3 = 4;
                    ((int[]) arg1)[i2] = i3;
                    block = 12; continue;
                case 10:
                    i4 = ((api.java.lang.String) o3).isEmpty();
                    if (i4 == 0) { block = 13; continue; }
                case 11:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i3 - i5;
                    o3 = new int[i3];
                    api.java.lang.System.arraycopy(arg1, i1, o3, i1, i2);
                    i2 = i2 + -1;
                    arg1 = o3;
                case 12:
                    i2 = i2 + i5;
                    block = 1; continue;
                case 13:
                    arg1 = api.android.view.InflateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown match type in matchOrder: \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.android.view.InflateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 14:
                    return arg1;
            }
        }
    }

    /** runAnimator(Landroid/animation/Animator;Landroidx/collection/ArrayMap;)V */
    public static void runAnimator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.transition.Transition$2.$allocate();
                    ((api.androidx.transition.Transition$2) o0).$init(self, arg2);
                    ((api.android.animation.Animator) arg1).addListener(o0);
                    ((api.androidx.transition.Transition) self).animate(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addListener(Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/Transition; */
    public static Object addListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.transition.Transition) self).mListeners = o0;
                case 2:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** addTarget(I)Landroidx/transition/Transition; */
    public static Object addTarget(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.Transition) self).mTargetIds;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.java.util.ArrayList) o0).add(oA1);
                case 2:
                    return self;
            }
        }
    }

    /** addTarget(Landroid/view/View;)Landroidx/transition/Transition; */
    public static Object addTarget$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargets;
        ((api.java.util.ArrayList) o0).add(arg1);
        return self;
    }

    /** addTarget(Ljava/lang/Class;)Landroidx/transition/Transition; */
    public static Object addTarget$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.transition.Transition) self).mTargetTypes = o0;
                case 2:
                    o0 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** addTarget(Ljava/lang/String;)Landroidx/transition/Transition; */
    public static Object addTarget$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mTargetNames;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.transition.Transition) self).mTargetNames = o0;
                case 2:
                    o0 = ((api.androidx.transition.Transition) self).mTargetNames;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** animate(Landroid/animation/Animator;)V */
    public static void animate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.Transition) self).end();
                    block = 9; continue;
                case 2:
                    l0 = ((api.androidx.transition.Transition) self).getDuration();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    l0 = ((api.androidx.transition.Transition) self).getDuration();
                    ((api.android.animation.Animator) arg1).setDuration(l0);
                case 4:
                    l0 = ((api.androidx.transition.Transition) self).getStartDelay();
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 6; continue; }
                case 5:
                    l0 = ((api.androidx.transition.Transition) self).getStartDelay();
                    l2 = ((api.android.animation.Animator) arg1).getStartDelay();
                    l0 = l0 + l2;
                    ((api.android.animation.Animator) arg1).setStartDelay(l0);
                case 6:
                    o0 = ((api.androidx.transition.Transition) self).getInterpolator();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.transition.Transition) self).getInterpolator();
                    ((api.android.animation.Animator) arg1).setInterpolator(o0);
                case 8:
                    o0 = api.androidx.transition.Transition$3.$allocate();
                    ((api.androidx.transition.Transition$3) o0).$init(self);
                    ((api.android.animation.Animator) arg1).addListener(o0);
                    ((api.android.animation.Animator) arg1).start();
                case 9:
                    return;
            }
        }
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mCurrentAnimators;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.Transition) self).mCurrentAnimators;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.android.animation.Animator.class);
                    ((api.android.animation.Animator) o1).cancel();
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    o0 = ((api.java.util.ArrayList) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i2 = 0;
                    o2 = null;
                case 6:
                    if (i2 >= i1) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.ArrayList) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.transition.Transition$TransitionListener.class);
                    ((api.androidx.transition.Transition$TransitionListener) o3).onTransitionCancel(self);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** capturePropagationValues(Landroidx/transition/TransitionValues;)V */
    public static void capturePropagationValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mPropagation;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.androidx.transition.TransitionValues) arg1).values;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.androidx.transition.Transition) self).mPropagation;
                    o0 = ((api.androidx.transition.TransitionPropagation) o0).getPropagationProperties();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 9; continue; }
                case 6:
                    o2 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o3 = ((Object[]) o0)[i1];
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.transition.Transition) self).mPropagation;
                    ((api.androidx.transition.TransitionPropagation) o0).captureValues(arg1);
                    block = 9; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    return;
            }
        }
    }

    /** captureValues(Landroid/view/ViewGroup;Z)V */
    public static void captureValues(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).clearValues(arg2);
                    o0 = ((api.androidx.transition.Transition) self).mTargetIds;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.Transition) self).mTargets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.androidx.transition.Transition) self).mTargetNames;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.androidx.transition.Transition) self).captureHierarchy(arg1, arg2);
                    block = 27; continue;
                case 8:
                    i0 = i1;
                case 9:
                    o2 = ((api.androidx.transition.Transition) self).mTargetIds;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i0 >= i2) { block = 18; continue; }
                case 10:
                    o2 = ((api.androidx.transition.Transition) self).mTargetIds;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o2 = ((api.android.view.View) arg1).findViewById(i2);
                    if (o2 == null) { block = 17; continue; }
                case 11:
                    o3 = api.androidx.transition.TransitionValues.$allocate();
                    ((api.androidx.transition.TransitionValues) o3).$init(o2);
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.transition.Transition) self).captureStartValues(o3);
                    block = 14; continue;
                case 13:
                    ((api.androidx.transition.Transition) self).captureEndValues(o3);
                case 14:
                    o4 = ((api.androidx.transition.TransitionValues) o3).mTargetedTransitions;
                    ((api.java.util.ArrayList) o4).add(self);
                    ((api.androidx.transition.Transition) self).capturePropagationValues(o3);
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    o4 = ((api.androidx.transition.Transition) self).mStartValues;
                    api.androidx.transition.Transition.addViewValues(o4, o2, o3);
                    block = 17; continue;
                case 16:
                    o4 = ((api.androidx.transition.Transition) self).mEndValues;
                    api.androidx.transition.Transition.addViewValues(o4, o2, o3);
                case 17:
                    i0 = i0 + 1;
                    block = 9; continue;
                case 18:
                    iA1 = i1;
                case 19:
                    o0 = ((api.androidx.transition.Transition) self).mTargets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (iA1 >= i0) { block = 27; continue; }
                case 20:
                    o0 = ((api.androidx.transition.Transition) self).mTargets;
                    o0 = ((api.java.util.ArrayList) o0).get(iA1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o2 = api.androidx.transition.TransitionValues.$allocate();
                    ((api.androidx.transition.TransitionValues) o2).$init(o0);
                    if (arg2 == 0) { block = 22; continue; }
                case 21:
                    ((api.androidx.transition.Transition) self).captureStartValues(o2);
                    block = 23; continue;
                case 22:
                    ((api.androidx.transition.Transition) self).captureEndValues(o2);
                case 23:
                    o3 = ((api.androidx.transition.TransitionValues) o2).mTargetedTransitions;
                    ((api.java.util.ArrayList) o3).add(self);
                    ((api.androidx.transition.Transition) self).capturePropagationValues(o2);
                    if (arg2 == 0) { block = 25; continue; }
                case 24:
                    o3 = ((api.androidx.transition.Transition) self).mStartValues;
                    api.androidx.transition.Transition.addViewValues(o3, o0, o2);
                    block = 26; continue;
                case 25:
                    o3 = ((api.androidx.transition.Transition) self).mEndValues;
                    api.androidx.transition.Transition.addViewValues(o3, o0, o2);
                case 26:
                    iA1 = iA1 + 1;
                    block = 19; continue;
                case 27:
                    if (arg2 != 0) { block = 36; continue; }
                case 28:
                    arg1 = ((api.androidx.transition.Transition) self).mNameOverrides;
                    if (arg1 == null) { block = 36; continue; }
                case 29:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) arg1).size();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init(iA1);
                    i0 = i1;
                case 30:
                    if (i0 >= iA1) { block = 32; continue; }
                case 31:
                    o2 = ((api.androidx.transition.Transition) self).mNameOverrides;
                    o2 = ((api.androidx.collection.SimpleArrayMap) o2).keyAt(i0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.androidx.transition.Transition) self).mStartValues;
                    o3 = ((api.androidx.transition.TransitionValuesMaps) o3).mNameValues;
                    o2 = ((api.androidx.collection.SimpleArrayMap) o3).remove(o2);
                    ((api.java.util.ArrayList) oA2).add(o2);
                    i0 = i0 + 1;
                    block = 30; continue;
                case 32:
                    if (i1 >= iA1) { block = 36; continue; }
                case 33:
                    o0 = ((api.java.util.ArrayList) oA2).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 == null) { block = 35; continue; }
                case 34:
                    o2 = ((api.androidx.transition.Transition) self).mNameOverrides;
                    o2 = ((api.androidx.collection.SimpleArrayMap) o2).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.androidx.transition.Transition) self).mStartValues;
                    o3 = ((api.androidx.transition.TransitionValuesMaps) o3).mNameValues;
                    ((api.androidx.collection.SimpleArrayMap) o3).put(o2, o0);
                case 35:
                    i1 = i1 + 1;
                    block = 32; continue;
                case 36:
                    return;
            }
        }
    }

    /** clearValues(Z)V */
    public static void clearValues(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.transition.Transition) self).mStartValues;
                    oA1 = ((api.androidx.transition.TransitionValuesMaps) oA1).mViewValues;
                    ((api.androidx.collection.SimpleArrayMap) oA1).clear();
                    oA1 = ((api.androidx.transition.Transition) self).mStartValues;
                    oA1 = ((api.androidx.transition.TransitionValuesMaps) oA1).mIdValues;
                    ((api.android.util.SparseArray) oA1).clear();
                    oA1 = ((api.androidx.transition.Transition) self).mStartValues;
                    oA1 = ((api.androidx.transition.TransitionValuesMaps) oA1).mItemIdValues;
                    ((api.androidx.collection.LongSparseArray) oA1).clear();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.androidx.transition.Transition) self).mEndValues;
                    oA1 = ((api.androidx.transition.TransitionValuesMaps) oA1).mViewValues;
                    ((api.androidx.collection.SimpleArrayMap) oA1).clear();
                    oA1 = ((api.androidx.transition.Transition) self).mEndValues;
                    oA1 = ((api.androidx.transition.TransitionValuesMaps) oA1).mIdValues;
                    ((api.android.util.SparseArray) oA1).clear();
                    oA1 = ((api.androidx.transition.Transition) self).mEndValues;
                    oA1 = ((api.androidx.transition.TransitionValuesMaps) oA1).mItemIdValues;
                    ((api.androidx.collection.LongSparseArray) oA1).clear();
                case 3:
                    return;
            }
        }
    }

    /** clone()Landroidx/transition/Transition; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.java.lang.Object) self).$parent$$clone();
                        o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        ((api.androidx.transition.Transition) o1).mAnimators = o2;
                        o2 = api.androidx.transition.TransitionValuesMaps.$allocate();
                        ((api.androidx.transition.TransitionValuesMaps) o2).$init();
                        ((api.androidx.transition.Transition) o1).mStartValues = o2;
                        o2 = api.androidx.transition.TransitionValuesMaps.$allocate();
                        ((api.androidx.transition.TransitionValuesMaps) o2).$init();
                        ((api.androidx.transition.Transition) o1).mEndValues = o2;
                        ((api.androidx.transition.Transition) o1).mStartValuesList = o0;
                        ((api.androidx.transition.Transition) o1).mEndValuesList = o0;
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    return o0;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).$clone();
        return o0;
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** createAnimators(Landroid/view/ViewGroup;Landroidx/transition/TransitionValuesMaps;Landroidx/transition/TransitionValuesMaps;Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public static void createAnimators(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l7 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    o8 = api.androidx.transition.Transition.getRunningAnimators();
                    o9 = api.android.util.SparseIntArray.$allocate();
                    ((api.android.util.SparseIntArray) o9).$init();
                    i10 = ((api.java.util.ArrayList) arg4).size();
                    l0 = 9223372036854775807L;
                    i12 = 0;
                    o12 = null;
                case 1:
                    if (i12 >= i10) { block = 39; continue; }
                case 2:
                    o13 = arg4;
                    o2 = ((api.java.util.ArrayList) o13).get(i12);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.TransitionValues.class);
                    o14 = arg5;
                    o3 = ((api.java.util.ArrayList) o14).get(i12);
                    o3 = bridge.Runtime.cast(o3, api.androidx.transition.TransitionValues.class);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o5 = ((api.androidx.transition.TransitionValues) o2).mTargetedTransitions;
                    i5 = ((api.java.util.ArrayList) o5).contains(o6);
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (o3 == null) { block = 8; continue; }
                case 6:
                    o5 = ((api.androidx.transition.TransitionValues) o3).mTargetedTransitions;
                    i5 = ((api.java.util.ArrayList) o5).contains(o6);
                    if (i5 != 0) { block = 8; continue; }
                case 7:
                    i3 = 0;
                    o3 = null;
                case 8:
                    if (o2 != null) { block = 11; continue; }
                case 9:
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    i16 = i10;
                    block = 38; continue;
                case 11:
                    if (o2 == null) { block = 14; continue; }
                case 12:
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    i5 = ((api.androidx.transition.Transition) o6).isTransitionRequired(o2, o3);
                    if (i5 == 0) { block = 10; continue; }
                case 14:
                    o5 = ((api.androidx.transition.Transition) o6).createAnimator(o7, o2, o3);
                    if (o5 == null) { block = 10; continue; }
                case 15:
                    if (o3 == null) { block = 33; continue; }
                case 16:
                    o15 = ((api.androidx.transition.TransitionValues) o3).view;
                    o4 = ((api.androidx.transition.Transition) self).getTransitionProperties();
                    if (o4 == null) { block = 31; continue; }
                case 17:
                    i11 = java.lang.reflect.Array.getLength(o4);
                    if (i11 <= 0) { block = 31; continue; }
                case 18:
                    o11 = api.androidx.transition.TransitionValues.$allocate();
                    ((api.androidx.transition.TransitionValues) o11).$init(o15);
                    o17 = o5;
                    i16 = i10;
                    o10 = arg3;
                    o5 = ((api.androidx.transition.TransitionValuesMaps) o10).mViewValues;
                    o5 = ((api.androidx.collection.SimpleArrayMap) o5).get(o15);
                    o5 = bridge.Runtime.cast(o5, api.androidx.transition.TransitionValues.class);
                    if (o5 == null) { block = 22; continue; }
                case 19:
                    i10 = 0;
                    o10 = null;
                case 20:
                    i13 = java.lang.reflect.Array.getLength(o4);
                    if (i10 >= i13) { block = 22; continue; }
                case 21:
                    o13 = ((api.androidx.transition.TransitionValues) o11).values;
                    o14 = ((Object[]) o4)[i10];
                    o18 = o4;
                    o4 = ((api.androidx.transition.TransitionValues) o5).values;
                    o4 = ((api.java.util.Map) o4).get(o14);
                    ((api.java.util.Map) o13).put(o14, o4);
                    i10 = i10 + 1;
                    o14 = arg5;
                    o4 = o18;
                    block = 20; continue;
                case 22:
                    i4 = ((api.androidx.collection.SimpleArrayMap) o8).size();
                    i5 = 0;
                    o5 = null;
                case 23:
                    if (i5 >= i4) { block = 30; continue; }
                case 24:
                    o10 = ((api.androidx.collection.SimpleArrayMap) o8).keyAt(i5);
                    o10 = bridge.Runtime.cast(o10, api.android.animation.Animator.class);
                    o10 = ((api.androidx.collection.SimpleArrayMap) o8).get(o10);
                    o10 = bridge.Runtime.cast(o10, api.androidx.transition.Transition$AnimationInfo.class);
                    o13 = ((api.androidx.transition.Transition$AnimationInfo) o10).mValues;
                    if (o13 == null) { block = 29; continue; }
                case 25:
                    o13 = ((api.androidx.transition.Transition$AnimationInfo) o10).mView;
                    if (o13 != o15) { block = 29; continue; }
                case 26:
                    o13 = ((api.androidx.transition.Transition$AnimationInfo) o10).mName;
                    o14 = ((api.androidx.transition.Transition) self).getName();
                    i13 = ((api.java.lang.String) o13).$equals(o14);
                    if (i13 == 0) { block = 29; continue; }
                case 27:
                    o10 = ((api.androidx.transition.Transition$AnimationInfo) o10).mValues;
                    i10 = ((api.androidx.transition.TransitionValues) o10).$equals(o11);
                    if (i10 == 0) { block = 29; continue; }
                case 28:
                    i4 = 0;
                    o4 = null;
                    block = 32; continue;
                case 29:
                    i5 = i5 + 1;
                    block = 23; continue;
                case 30:
                    o4 = o17;
                    block = 32; continue;
                case 31:
                    o17 = o5;
                    i16 = i10;
                    o4 = o17;
                    i11 = 0;
                    o11 = null;
                case 32:
                    o10 = o4;
                    o5 = o11;
                    block = 34; continue;
                case 33:
                    o17 = o5;
                    i16 = i10;
                    o4 = ((api.androidx.transition.TransitionValues) o2).view;
                    o15 = o4;
                    o10 = o17;
                    i5 = 0;
                    o5 = null;
                case 34:
                    if (o10 == null) { block = 38; continue; }
                case 35:
                    o4 = ((api.androidx.transition.Transition) o6).mPropagation;
                    if (o4 == null) { block = 37; continue; }
                case 36:
                    l2 = ((api.androidx.transition.TransitionPropagation) o4).getStartDelay(o7, o6, o2, o3);
                    o4 = ((api.androidx.transition.Transition) o6).mAnimators;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    i11 = (int) l2;
                    ((api.android.util.SparseIntArray) o9).put(i4, i11);
                    l0 = api.java.lang.Math.min(l2, l0);
                case 37:
                    l13 = l0;
                    o11 = api.androidx.transition.Transition$AnimationInfo.$allocate();
                    o2 = ((api.androidx.transition.Transition) self).getName();
                    o4 = api.androidx.transition.ViewUtils.getWindowId(arg1);
                    o0 = o11;
                    o1 = o15;
                    o3 = self;
                    ((api.androidx.transition.Transition$AnimationInfo) o0).$init(o1, o2, o3, o4, o5);
                    ((api.androidx.collection.SimpleArrayMap) o8).put(o10, o11);
                    o0 = ((api.androidx.transition.Transition) o6).mAnimators;
                    ((api.java.util.ArrayList) o0).add(o10);
                    l0 = l13;
                case 38:
                    i12 = i12 + 1;
                    i10 = i16;
                    block = 1; continue;
                case 39:
                    i2 = ((api.android.util.SparseIntArray) o9).size();
                    if (i2 == 0) { block = 43; continue; }
                case 40:
                    i11 = 0;
                    o11 = null;
                case 41:
                    i2 = ((api.android.util.SparseIntArray) o9).size();
                    if (i11 >= i2) { block = 43; continue; }
                case 42:
                    i2 = ((api.android.util.SparseIntArray) o9).keyAt(i11);
                    o3 = ((api.androidx.transition.Transition) o6).mAnimators;
                    o2 = ((api.java.util.ArrayList) o3).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.animation.Animator.class);
                    i3 = ((api.android.util.SparseIntArray) o9).valueAt(i11);
                    l3 = (long) i3;
                    l3 = l3 - l0;
                    l7 = ((api.android.animation.Animator) o2).getStartDelay();
                    l3 = l3 + l7;
                    ((api.android.animation.Animator) o2).setStartDelay(l3);
                    i11 = i11 + 1;
                    block = 41; continue;
                case 43:
                    return;
            }
        }
    }

    /** end()V */
    public static void end(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.Transition) self).mNumInstances;
                    i1 = 1;
                    i0 = i0 - i1;
                    ((api.androidx.transition.Transition) self).mNumInstances = i0;
                    if (i0 != 0) { block = 17; continue; }
                case 1:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    o0 = ((api.java.util.ArrayList) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    i3 = ((api.java.util.ArrayList) o0).size();
                    i4 = i2;
                case 4:
                    if (i4 >= i3) { block = 6; continue; }
                case 5:
                    o5 = ((api.java.util.ArrayList) o0).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.transition.Transition$TransitionListener.class);
                    ((api.androidx.transition.Transition$TransitionListener) o5).onTransitionEnd(self);
                    i4 = i4 + 1;
                    block = 4; continue;
                case 6:
                    i0 = i2;
                case 7:
                    o3 = ((api.androidx.transition.Transition) self).mStartValues;
                    o3 = ((api.androidx.transition.TransitionValuesMaps) o3).mItemIdValues;
                    i3 = ((api.androidx.collection.LongSparseArray) o3).size();
                    if (i0 >= i3) { block = 11; continue; }
                case 8:
                    o3 = ((api.androidx.transition.Transition) self).mStartValues;
                    o3 = ((api.androidx.transition.TransitionValuesMaps) o3).mItemIdValues;
                    o3 = ((api.androidx.collection.LongSparseArray) o3).valueAt(i0);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    api.androidx.core.view.ViewCompat.setHasTransientState(o3, i2);
                case 10:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 11:
                    i0 = i2;
                case 12:
                    o3 = ((api.androidx.transition.Transition) self).mEndValues;
                    o3 = ((api.androidx.transition.TransitionValuesMaps) o3).mItemIdValues;
                    i3 = ((api.androidx.collection.LongSparseArray) o3).size();
                    if (i0 >= i3) { block = 16; continue; }
                case 13:
                    o3 = ((api.androidx.transition.Transition) self).mEndValues;
                    o3 = ((api.androidx.transition.TransitionValuesMaps) o3).mItemIdValues;
                    o3 = ((api.androidx.collection.LongSparseArray) o3).valueAt(i0);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    api.androidx.core.view.ViewCompat.setHasTransientState(o3, i2);
                case 15:
                    i0 = i0 + 1;
                    block = 12; continue;
                case 16:
                    ((api.androidx.transition.Transition) self).mEnded = i1;
                case 17:
                    return;
            }
        }
    }

    /** excludeChildren(IZ)Landroidx/transition/Transition; */
    public static Object excludeChildren(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetIdChildExcludes;
        oA1 = ((api.androidx.transition.Transition) self).excludeId(o0, arg1, arg2);
        ((api.androidx.transition.Transition) self).mTargetIdChildExcludes = oA1;
        return self;
    }

    /** excludeChildren(Landroid/view/View;Z)Landroidx/transition/Transition; */
    public static Object excludeChildren$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetChildExcludes;
        arg1 = ((api.androidx.transition.Transition) self).excludeView(o0, arg1, arg2);
        ((api.androidx.transition.Transition) self).mTargetChildExcludes = arg1;
        return self;
    }

    /** excludeChildren(Ljava/lang/Class;Z)Landroidx/transition/Transition; */
    public static Object excludeChildren$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetTypeChildExcludes;
        arg1 = ((api.androidx.transition.Transition) self).excludeType(o0, arg1, arg2);
        ((api.androidx.transition.Transition) self).mTargetTypeChildExcludes = arg1;
        return self;
    }

    /** excludeTarget(IZ)Landroidx/transition/Transition; */
    public static Object excludeTarget(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetIdExcludes;
        oA1 = ((api.androidx.transition.Transition) self).excludeId(o0, arg1, arg2);
        ((api.androidx.transition.Transition) self).mTargetIdExcludes = oA1;
        return self;
    }

    /** excludeTarget(Landroid/view/View;Z)Landroidx/transition/Transition; */
    public static Object excludeTarget$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetExcludes;
        arg1 = ((api.androidx.transition.Transition) self).excludeView(o0, arg1, arg2);
        ((api.androidx.transition.Transition) self).mTargetExcludes = arg1;
        return self;
    }

    /** excludeTarget(Ljava/lang/Class;Z)Landroidx/transition/Transition; */
    public static Object excludeTarget$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetTypeExcludes;
        arg1 = ((api.androidx.transition.Transition) self).excludeType(o0, arg1, arg2);
        ((api.androidx.transition.Transition) self).mTargetTypeExcludes = arg1;
        return self;
    }

    /** excludeTarget(Ljava/lang/String;Z)Landroidx/transition/Transition; */
    public static Object excludeTarget$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetNameExcludes;
        arg1 = api.androidx.transition.Transition.excludeObject(o0, arg1, arg2);
        ((api.androidx.transition.Transition) self).mTargetNameExcludes = arg1;
        return self;
    }

    /** forceToEnd(Landroid/view/ViewGroup;)V */
    public static void forceToEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.Transition.getRunningAnimators();
                    i1 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    arg1 = api.androidx.transition.ViewUtils.getWindowId(arg1);
                    o2 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o2).$init(o0);
                    ((api.androidx.collection.SimpleArrayMap) o0).clear();
                    i1 = i1 + -1;
                case 4:
                    if (i1 < 0) { block = 10; continue; }
                case 5:
                    o0 = ((api.androidx.collection.SimpleArrayMap) o2).valueAt(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.transition.Transition$AnimationInfo.class);
                    o3 = ((api.androidx.transition.Transition$AnimationInfo) o0).mView;
                    if (o3 == null) { block = 9; continue; }
                case 6:
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.androidx.transition.Transition$AnimationInfo) o0).mWindowId;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.collection.SimpleArrayMap) o2).keyAt(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.animation.Animator.class);
                    ((api.android.animation.Animator) o0).end();
                case 9:
                    i1 = i1 + -1;
                    block = 4; continue;
                case 10:
                    return;
            }
        }
    }

    /** getDuration()J */
    public static long getDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.transition.Transition) self).mDuration;
        return l0;
    }

    /** getEpicenter()Landroid/graphics/Rect; */
    public static Object getEpicenter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mEpicenterCallback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.transition.Transition$EpicenterCallback) o0).onGetEpicenter(self);
                    return o0;
            }
        }
    }

    /** getEpicenterCallback()Landroidx/transition/Transition$EpicenterCallback; */
    public static Object getEpicenterCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mEpicenterCallback;
        return o0;
    }

    /** getInterpolator()Landroid/animation/TimeInterpolator; */
    public static Object getInterpolator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mInterpolator;
        return o0;
    }

    /** getMatchedTransitionValues(Landroid/view/View;Z)Landroidx/transition/TransitionValues; */
    public static Object getMatchedTransitionValues(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mParent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.transition.Transition) o0).getMatchedTransitionValues(arg1, arg2);
                    return arg1;
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.transition.Transition) self).mEndValuesList;
                case 5:
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    i2 = ((api.java.util.ArrayList) o0).size();
                    i3 = 0;
                    o3 = null;
                case 8:
                    if (i3 >= i2) { block = 14; continue; }
                case 9:
                    o4 = ((api.java.util.ArrayList) o0).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.transition.TransitionValues.class);
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o4 = ((api.androidx.transition.TransitionValues) o4).view;
                    if (o4 != arg1) { block = 13; continue; }
                case 12:
                    block = 15; continue;
                case 13:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 14:
                    i3 = -1;
                case 15:
                    if (i3 < 0) { block = 20; continue; }
                case 16:
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    arg1 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    block = 19; continue;
                case 18:
                    arg1 = ((api.androidx.transition.Transition) self).mStartValuesList;
                case 19:
                    arg1 = ((api.java.util.ArrayList) arg1).get(i3);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.TransitionValues.class);
                case 20:
                    return o1;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mName;
        return o0;
    }

    /** getPathMotion()Landroidx/transition/PathMotion; */
    public static Object getPathMotion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mPathMotion;
        return o0;
    }

    /** getPropagation()Landroidx/transition/TransitionPropagation; */
    public static Object getPropagation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mPropagation;
        return o0;
    }

    /** getStartDelay()J */
    public static long getStartDelay(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.transition.Transition) self).mStartDelay;
        return l0;
    }

    /** getTargetIds()Ljava/util/List; */
    public static Object getTargetIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetIds;
        return o0;
    }

    /** getTargetNames()Ljava/util/List; */
    public static Object getTargetNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetNames;
        return o0;
    }

    /** getTargetTypes()Ljava/util/List; */
    public static Object getTargetTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargetTypes;
        return o0;
    }

    /** getTargets()Ljava/util/List; */
    public static Object getTargets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargets;
        return o0;
    }

    /** getTransitionProperties()[Ljava/lang/String; */
    public static Object getTransitionProperties(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getTransitionValues(Landroid/view/View;Z)Landroidx/transition/TransitionValues; */
    public static Object getTransitionValues(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mParent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.transition.Transition) o0).getTransitionValues(arg1, arg2);
                    return arg1;
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.transition.Transition) self).mStartValues;
                    block = 5; continue;
                case 4:
                    oA2 = ((api.androidx.transition.Transition) self).mEndValues;
                case 5:
                    oA2 = ((api.androidx.transition.TransitionValuesMaps) oA2).mViewValues;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionValues.class);
                    return arg1;
            }
        }
    }

    /** isTransitionRequired(Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Z */
    public static int isTransitionRequired(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    if (arg2 == null) { block = 12; continue; }
                case 2:
                    o1 = ((api.androidx.transition.Transition) self).getTransitionProperties();
                    i2 = 1;
                    if (o1 == null) { block = 8; continue; }
                case 3:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i0;
                case 4:
                    if (i4 >= i3) { block = 12; continue; }
                case 5:
                    o5 = ((Object[]) o1)[i4];
                    i5 = api.androidx.transition.Transition.isValueChanged(arg1, arg2, o5);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 8:
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o1 = ((api.java.util.Map) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.androidx.transition.Transition.isValueChanged(arg1, arg2, o3);
                    if (i3 == 0) { block = 9; continue; }
                case 11:
                    i0 = i2;
                case 12:
                    return i0;
            }
        }
    }

    /** isValidTarget(Landroid/view/View;)Z */
    public static int isValidTarget(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getId();
                    o1 = ((api.androidx.transition.Transition) self).mTargetIdExcludes;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o3 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.util.ArrayList) o1).contains(o3);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o1 = ((api.androidx.transition.Transition) self).mTargetExcludes;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.java.util.ArrayList) o1).contains(arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.transition.Transition) self).mTargetTypeExcludes;
                    if (o1 == null) { block = 12; continue; }
                case 7:
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i3 = i2;
                case 8:
                    if (i3 >= i1) { block = 12; continue; }
                case 9:
                    o4 = ((api.androidx.transition.Transition) self).mTargetTypeExcludes;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Class.class);
                    i4 = ((api.java.lang.Class) o4).isInstance(arg1);
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 12:
                    o1 = ((api.androidx.transition.Transition) self).mTargetNameExcludes;
                    if (o1 == null) { block = 16; continue; }
                case 13:
                    o1 = api.androidx.core.view.ViewCompat.getTransitionName(arg1);
                    if (o1 == null) { block = 16; continue; }
                case 14:
                    o1 = ((api.androidx.transition.Transition) self).mTargetNameExcludes;
                    o3 = api.androidx.core.view.ViewCompat.getTransitionName(arg1);
                    i1 = ((api.java.util.ArrayList) o1).contains(o3);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.androidx.transition.Transition) self).mTargetIds;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i3 = 1;
                    if (i1 != 0) { block = 23; continue; }
                case 17:
                    o1 = ((api.androidx.transition.Transition) self).mTargets;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 != 0) { block = 23; continue; }
                case 18:
                    o1 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    o1 = ((api.androidx.transition.Transition) self).mTargetNames;
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    return i3;
                case 23:
                    o1 = ((api.androidx.transition.Transition) self).mTargetIds;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i0 = ((api.java.util.ArrayList) o1).contains(o0);
                    if (i0 != 0) { block = 36; continue; }
                case 24:
                    o0 = ((api.androidx.transition.Transition) self).mTargets;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 36; continue;
                case 26:
                    o0 = ((api.androidx.transition.Transition) self).mTargetNames;
                    if (o0 == null) { block = 29; continue; }
                case 27:
                    o1 = api.androidx.core.view.ViewCompat.getTransitionName(arg1);
                    i0 = ((api.java.util.ArrayList) o0).contains(o1);
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    return i3;
                case 29:
                    o0 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    if (o0 == null) { block = 35; continue; }
                case 30:
                    i0 = i2;
                case 31:
                    o1 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 35; continue; }
                case 32:
                    o1 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    i1 = ((api.java.lang.Class) o1).isInstance(arg1);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    return i3;
                case 34:
                    i0 = i0 + 1;
                    block = 31; continue;
                case 35:
                    return i2;
                case 36:
                    return i3;
            }
        }
    }

    /** pause(Landroid/view/View;)V */
    public static void pause(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.transition.Transition) self).mEnded;
                    if (iA1 != 0) { block = 10; continue; }
                case 1:
                    arg1 = ((api.androidx.transition.Transition) self).mCurrentAnimators;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    i0 = 1;
                    iA1 = iA1 - i0;
                case 2:
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.transition.Transition) self).mCurrentAnimators;
                    o1 = ((api.java.util.ArrayList) o1).get(iA1);
                    o1 = bridge.Runtime.cast(o1, api.android.animation.Animator.class);
                    api.androidx.transition.AnimatorUtils.pause(o1);
                    iA1 = iA1 + -1;
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.transition.Transition) self).mListeners;
                    if (arg1 == null) { block = 9; continue; }
                case 5:
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    if (iA1 <= 0) { block = 9; continue; }
                case 6:
                    arg1 = ((api.androidx.transition.Transition) self).mListeners;
                    arg1 = ((api.java.util.ArrayList) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.ArrayList.class);
                    i1 = ((api.java.util.ArrayList) arg1).size();
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (i2 >= i1) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.ArrayList) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.transition.Transition$TransitionListener.class);
                    ((api.androidx.transition.Transition$TransitionListener) o3).onTransitionPause(self);
                    i2 = i2 + 1;
                    block = 7; continue;
                case 9:
                    ((api.androidx.transition.Transition) self).mPaused = i0;
                case 10:
                    return;
            }
        }
    }

    /** playTransition(Landroid/view/ViewGroup;)V */
    public static void playTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.transition.Transition) self).mStartValuesList = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.transition.Transition) self).mEndValuesList = o0;
                    o0 = ((api.androidx.transition.Transition) self).mStartValues;
                    o1 = ((api.androidx.transition.Transition) self).mEndValues;
                    ((api.androidx.transition.Transition) self).matchStartAndEnd(o0, o1);
                    o0 = api.androidx.transition.Transition.getRunningAnimators();
                    i1 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    o2 = api.androidx.transition.ViewUtils.getWindowId(arg1);
                    i3 = 1;
                    i1 = i1 - i3;
                case 1:
                    if (i1 < 0) { block = 18; continue; }
                case 2:
                    o4 = ((api.androidx.collection.SimpleArrayMap) o0).keyAt(i1);
                    o4 = bridge.Runtime.cast(o4, api.android.animation.Animator.class);
                    if (o4 == null) { block = 17; continue; }
                case 3:
                    o5 = ((api.androidx.collection.SimpleArrayMap) o0).get(o4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.transition.Transition$AnimationInfo.class);
                    if (o5 == null) { block = 17; continue; }
                case 4:
                    o6 = ((api.androidx.transition.Transition$AnimationInfo) o5).mView;
                    if (o6 == null) { block = 17; continue; }
                case 5:
                    o6 = ((api.androidx.transition.Transition$AnimationInfo) o5).mWindowId;
                    i6 = ((api.java.lang.Object) o2).$equals(o6);
                    if (i6 == 0) { block = 17; continue; }
                case 6:
                    o6 = ((api.androidx.transition.Transition$AnimationInfo) o5).mValues;
                    o7 = ((api.androidx.transition.Transition$AnimationInfo) o5).mView;
                    o8 = ((api.androidx.transition.Transition) self).getTransitionValues(o7, i3);
                    o9 = ((api.androidx.transition.Transition) self).getMatchedTransitionValues(o7, i3);
                    if (o8 != null) { block = 9; continue; }
                case 7:
                    if (o9 != null) { block = 9; continue; }
                case 8:
                    o9 = ((api.androidx.transition.Transition) self).mEndValues;
                    o9 = ((api.androidx.transition.TransitionValuesMaps) o9).mViewValues;
                    o7 = ((api.androidx.collection.SimpleArrayMap) o9).get(o7);
                    o9 = o7;
                    o9 = bridge.Runtime.cast(o9, api.androidx.transition.TransitionValues.class);
                case 9:
                    if (o8 != null) { block = 11; continue; }
                case 10:
                    if (o9 == null) { block = 17; continue; }
                case 11:
                    o5 = ((api.androidx.transition.Transition$AnimationInfo) o5).mTransition;
                    i5 = ((api.androidx.transition.Transition) o5).isTransitionRequired(o6, o9);
                    if (i5 == 0) { block = 17; continue; }
                case 12:
                    i5 = ((api.android.animation.Animator) o4).isRunning();
                    if (i5 != 0) { block = 16; continue; }
                case 13:
                    i5 = ((api.android.animation.Animator) o4).isStarted();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    ((api.androidx.collection.SimpleArrayMap) o0).remove(o4);
                    block = 17; continue;
                case 16:
                    ((api.android.animation.Animator) o4).cancel();
                case 17:
                    i1 = i1 + -1;
                    block = 1; continue;
                case 18:
                    o6 = ((api.androidx.transition.Transition) self).mStartValues;
                    o7 = ((api.androidx.transition.Transition) self).mEndValues;
                    o8 = ((api.androidx.transition.Transition) self).mStartValuesList;
                    o9 = ((api.androidx.transition.Transition) self).mEndValuesList;
                    o4 = self;
                    o5 = arg1;
                    ((api.androidx.transition.Transition) o4).createAnimators(o5, o6, o7, o8, o9);
                    ((api.androidx.transition.Transition) self).runAnimators();
                    return;
            }
        }
    }

    /** removeListener(Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/Transition; */
    public static Object removeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    arg1 = ((api.androidx.transition.Transition) self).mListeners;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.transition.Transition) self).mListeners = arg1;
                case 4:
                    return self;
            }
        }
    }

    /** removeTarget(I)Landroidx/transition/Transition; */
    public static Object removeTarget(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.Transition) self).mTargetIds;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.java.util.ArrayList) o0).remove(oA1);
                case 2:
                    return self;
            }
        }
    }

    /** removeTarget(Landroid/view/View;)Landroidx/transition/Transition; */
    public static Object removeTarget$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition) self).mTargets;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return self;
    }

    /** removeTarget(Ljava/lang/Class;)Landroidx/transition/Transition; */
    public static Object removeTarget$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mTargetTypes;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** removeTarget(Ljava/lang/String;)Landroidx/transition/Transition; */
    public static Object removeTarget$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).mTargetNames;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** resume(Landroid/view/View;)V */
    public static void resume(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.transition.Transition) self).mPaused;
                    if (iA1 == 0) { block = 11; continue; }
                case 1:
                    iA1 = ((api.androidx.transition.Transition) self).mEnded;
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 10; continue; }
                case 2:
                    arg1 = ((api.androidx.transition.Transition) self).mCurrentAnimators;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    iA1 = iA1 + -1;
                case 3:
                    if (iA1 < 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.transition.Transition) self).mCurrentAnimators;
                    o1 = ((api.java.util.ArrayList) o1).get(iA1);
                    o1 = bridge.Runtime.cast(o1, api.android.animation.Animator.class);
                    api.androidx.transition.AnimatorUtils.resume(o1);
                    iA1 = iA1 + -1;
                    block = 3; continue;
                case 5:
                    arg1 = ((api.androidx.transition.Transition) self).mListeners;
                    if (arg1 == null) { block = 10; continue; }
                case 6:
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    if (iA1 <= 0) { block = 10; continue; }
                case 7:
                    arg1 = ((api.androidx.transition.Transition) self).mListeners;
                    arg1 = ((api.java.util.ArrayList) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.ArrayList.class);
                    i1 = ((api.java.util.ArrayList) arg1).size();
                    i2 = i0;
                case 8:
                    if (i2 >= i1) { block = 10; continue; }
                case 9:
                    o3 = ((api.java.util.ArrayList) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.transition.Transition$TransitionListener.class);
                    ((api.androidx.transition.Transition$TransitionListener) o3).onTransitionResume(self);
                    i2 = i2 + 1;
                    block = 8; continue;
                case 10:
                    ((api.androidx.transition.Transition) self).mPaused = i0;
                case 11:
                    return;
            }
        }
    }

    /** runAnimators()V */
    public static void runAnimators(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).start();
                    o0 = api.androidx.transition.Transition.getRunningAnimators();
                    o1 = ((api.androidx.transition.Transition) self).mAnimators;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.animation.Animator.class);
                    i3 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(o2);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.androidx.transition.Transition) self).start();
                    ((api.androidx.transition.Transition) self).runAnimator(o2, o0);
                    block = 1; continue;
                case 4:
                    o0 = ((api.androidx.transition.Transition) self).mAnimators;
                    ((api.java.util.ArrayList) o0).clear();
                    ((api.androidx.transition.Transition) self).end();
                    return;
            }
        }
    }

    /** setCanRemoveViews(Z)V */
    public static void setCanRemoveViews(Object self, int arg1) throws Throwable {
        ((api.androidx.transition.Transition) self).mCanRemoveViews = arg1;
        return;
    }

    /** setDuration(J)Landroidx/transition/Transition; */
    public static Object setDuration(Object self, long arg1) throws Throwable {
        ((api.androidx.transition.Transition) self).mDuration = arg1;
        return self;
    }

    /** setEpicenterCallback(Landroidx/transition/Transition$EpicenterCallback;)V */
    public static void setEpicenterCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.Transition) self).mEpicenterCallback = arg1;
        return;
    }

    /** setInterpolator(Landroid/animation/TimeInterpolator;)Landroidx/transition/Transition; */
    public static Object setInterpolator(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.Transition) self).mInterpolator = arg1;
        return self;
    }

    /** setMatchOrder([I)V */
    public static void setMatchOrder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 10; continue; }
                case 5:
                    i1 = ((int[]) arg1)[i0];
                    i1 = api.androidx.transition.Transition.isValidMatch(i1);
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    i1 = api.androidx.transition.Transition.alreadyContains(arg1, i0);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + 1;
                    block = 4; continue;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "matches contains a duplicate value";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "matches contains invalid value";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = ((api.arrays.int$1) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, int[].class);
                    ((api.androidx.transition.Transition) self).mMatchOrder = arg1;
                    block = 12; continue;
                case 11:
                    arg1 = api.androidx.transition.Transition.DEFAULT_MATCH_ORDER;
                    ((api.androidx.transition.Transition) self).mMatchOrder = arg1;
                case 12:
                    return;
            }
        }
    }

    /** setPathMotion(Landroidx/transition/PathMotion;)V */
    public static void setPathMotion(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.transition.Transition.STRAIGHT_PATH_MOTION;
                    ((api.androidx.transition.Transition) self).mPathMotion = arg1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.transition.Transition) self).mPathMotion = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setPropagation(Landroidx/transition/TransitionPropagation;)V */
    public static void setPropagation(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.Transition) self).mPropagation = arg1;
        return;
    }

    /** setStartDelay(J)Landroidx/transition/Transition; */
    public static Object setStartDelay(Object self, long arg1) throws Throwable {
        ((api.androidx.transition.Transition) self).mStartDelay = arg1;
        return self;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.Transition) self).mNumInstances;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.transition.Transition) self).mListeners;
                    o0 = ((api.java.util.ArrayList) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    i2 = ((api.java.util.ArrayList) o0).size();
                    i3 = i1;
                case 4:
                    if (i3 >= i2) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.ArrayList) o0).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.transition.Transition$TransitionListener.class);
                    ((api.androidx.transition.Transition$TransitionListener) o4).onTransitionStart(self);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    ((api.androidx.transition.Transition) self).mEnded = i1;
                case 7:
                    i0 = ((api.androidx.transition.Transition) self).mNumInstances;
                    i0 = i0 + 1;
                    ((api.androidx.transition.Transition) self).mNumInstances = i0;
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        o0 = ((api.androidx.transition.Transition) self).$toString(o0);
        return o0;
    }

    /** toString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object $toString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.Object) self).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "@";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    iA1 = ((api.java.lang.Object) self).$hashCode();
                    arg1 = api.java.lang.Integer.toHexString(iA1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    l0 = ((api.androidx.transition.Transition) self).mDuration;
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    o1 = ") ";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "dur(";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    l4 = ((api.androidx.transition.Transition) self).mDuration;
                    ((api.java.lang.StringBuilder) o0).append(l4);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    l4 = ((api.androidx.transition.Transition) self).mStartDelay;
                    i0 = Long.compare(l4, l2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "dly(";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    l2 = ((api.androidx.transition.Transition) self).mStartDelay;
                    ((api.java.lang.StringBuilder) o0).append(l2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 4:
                    o0 = ((api.androidx.transition.Transition) self).mInterpolator;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "interp(";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.androidx.transition.Transition) self).mInterpolator;
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 6:
                    o0 = ((api.androidx.transition.Transition) self).mTargetIds;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.transition.Transition) self).mTargets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 20; continue; }
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "tgts(";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.androidx.transition.Transition) self).mTargetIds;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o1 = ", ";
                    i2 = 0;
                    o2 = null;
                    if (i0 <= 0) { block = 14; continue; }
                case 9:
                    i0 = i2;
                case 10:
                    o3 = ((api.androidx.transition.Transition) self).mTargetIds;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    if (i0 >= i3) { block = 14; continue; }
                case 11:
                    if (i0 <= 0) { block = 13; continue; }
                case 12:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                case 13:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.androidx.transition.Transition) self).mTargetIds;
                    arg1 = ((api.java.util.ArrayList) arg1).get(i0);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    i0 = i0 + 1;
                    block = 10; continue;
                case 14:
                    o0 = ((api.androidx.transition.Transition) self).mTargets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 19; continue; }
                case 15:
                    o0 = ((api.androidx.transition.Transition) self).mTargets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i2 >= i0) { block = 19; continue; }
                case 16:
                    if (i2 <= 0) { block = 18; continue; }
                case 17:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 18:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.androidx.transition.Transition) self).mTargets;
                    arg1 = ((api.java.util.ArrayList) arg1).get(i2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    i2 = i2 + 1;
                    block = 15; continue;
                case 19:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 20:
                    return arg1;
            }
        }
    }
}
