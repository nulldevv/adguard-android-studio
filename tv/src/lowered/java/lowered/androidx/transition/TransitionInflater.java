package lowered.androidx.transition;

/** TransitionInflater.java (androidx.transition.TransitionInflater) */
public final class TransitionInflater {
    /** Landroidx/collection/ArrayMap; */
    public static Object CONSTRUCTORS;
    /** [Ljava/lang/Class; */
    public static Object[] CONSTRUCTOR_SIGNATURE;
    /** Landroid/content/Context; */
    public Object mContext;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Context.class;
        o1 = api.android.util.AttributeSet.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1};
        api.androidx.transition.TransitionInflater.CONSTRUCTOR_SIGNATURE = o0;
        o0 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o0).$init();
        api.androidx.transition.TransitionInflater.CONSTRUCTORS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.transition.TransitionInflater) self).mContext = arg1;
        return;
    }

    /** createCustom(Landroid/util/AttributeSet;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object createCustom(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "class";
                    o0 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o0, o1);
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    try {
                        arg3 = api.androidx.transition.TransitionInflater.CONSTRUCTORS;
                        bridge.Runtime.lock(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.collection.SimpleArrayMap) arg3).get(o0);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Constructor.class);
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.androidx.transition.TransitionInflater) self).mContext;
                        o2 = ((api.android.content.Context) o2).getClassLoader();
                        i3 = 0;
                        o3 = null;
                        o2 = api.java.lang.Class.forName(o0, i3, o2);
                        o2 = ((api.java.lang.Class) o2).asSubclass(arg2);
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.transition.TransitionInflater.CONSTRUCTOR_SIGNATURE;
                        o1 = ((api.java.lang.Class) o2).getConstructor(o1);
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        ((api.androidx.collection.SimpleArrayMap) arg3).put(o0, o1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.transition.TransitionInflater) self).mContext;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) arg1};
                        arg1 = ((api.java.lang.reflect.Constructor) o1).newInstance(arg1);
                        bridge.Runtime.unlock(arg3);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    arg1 = caughtError;
                    arg3 = api.android.view.InflateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not instantiate ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg2 = " class ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.android.view.InflateException) arg3).$init(arg2, arg1);
                    throw (Throwable) arg3;
                case 10:
                    arg1 = api.android.view.InflateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = " tag must have a \'class\' attribute";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.android.view.InflateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createTransitionFromXml(Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroidx/transition/Transition;)Landroidx/transition/Transition; */
    public static Object createTransitionFromXml(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    i1 = (arg3 instanceof api.androidx.transition.TransitionSet ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg3;
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.TransitionSet.class);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    o3 = o2;
                case 4:
                    i4 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i5 = 3;
                    if (i4 != i5) { block = 6; continue; }
                case 5:
                    i5 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    if (i5 <= i0) { block = 54; continue; }
                case 6:
                    i5 = 1;
                    if (i4 == i5) { block = 54; continue; }
                case 7:
                    i5 = 2;
                    if (i4 == i5) { block = 9; continue; }
                case 8:
                    block = 4; continue;
                case 9:
                    o4 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    o5 = "fade";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o3 = api.androidx.transition.Fade.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.Fade) o3).$init(o4, arg2);
                    block = 44; continue;
                case 11:
                    o5 = "changeBounds";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o3 = api.androidx.transition.ChangeBounds.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.ChangeBounds) o3).$init(o4, arg2);
                    block = 44; continue;
                case 13:
                    o5 = "slide";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o3 = api.androidx.transition.Slide.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.Slide) o3).$init(o4, arg2);
                    block = 44; continue;
                case 15:
                    o5 = "explode";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    o3 = api.androidx.transition.Explode.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.Explode) o3).$init(o4, arg2);
                    block = 44; continue;
                case 17:
                    o5 = "changeImageTransform";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    o3 = api.androidx.transition.ChangeImageTransform.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.ChangeImageTransform) o3).$init(o4, arg2);
                    block = 44; continue;
                case 19:
                    o5 = "changeTransform";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    o3 = api.androidx.transition.ChangeTransform.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.ChangeTransform) o3).$init(o4, arg2);
                    block = 44; continue;
                case 21:
                    o5 = "changeClipBounds";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o3 = api.androidx.transition.ChangeClipBounds.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.ChangeClipBounds) o3).$init(o4, arg2);
                    block = 44; continue;
                case 23:
                    o5 = "autoTransition";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 25; continue; }
                case 24:
                    o3 = api.androidx.transition.AutoTransition.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.AutoTransition) o3).$init(o4, arg2);
                    block = 44; continue;
                case 25:
                    o5 = "changeScroll";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 27; continue; }
                case 26:
                    o3 = api.androidx.transition.ChangeScroll.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.ChangeScroll) o3).$init(o4, arg2);
                    block = 44; continue;
                case 27:
                    o5 = "transitionSet";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 29; continue; }
                case 28:
                    o3 = api.androidx.transition.TransitionSet.$allocate();
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.TransitionSet) o3).$init(o4, arg2);
                    block = 44; continue;
                case 29:
                    o5 = "transition";
                    i6 = ((api.java.lang.String) o5).$equals(o4);
                    if (i6 == 0) { block = 31; continue; }
                case 30:
                    o3 = api.androidx.transition.Transition.class;
                    o3 = ((api.androidx.transition.TransitionInflater) self).createCustom(arg2, o3, o5);
                    o3 = bridge.Runtime.cast(o3, api.androidx.transition.Transition.class);
                    block = 44; continue;
                case 31:
                    o5 = "targets";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 33; continue; }
                case 32:
                    ((api.androidx.transition.TransitionInflater) self).getTargetIds(arg1, arg2, arg3);
                    block = 44; continue;
                case 33:
                    o5 = "arcMotion";
                    i5 = ((api.java.lang.String) o5).$equals(o4);
                    if (i5 == 0) { block = 37; continue; }
                case 34:
                    if (arg3 == null) { block = 36; continue; }
                case 35:
                    o4 = api.androidx.transition.ArcMotion.$allocate();
                    o5 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.ArcMotion) o4).$init(o5, arg2);
                    ((api.androidx.transition.Transition) arg3).setPathMotion(o4);
                    block = 44; continue;
                case 36:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "Invalid use of arcMotion element";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 37:
                    o5 = "pathMotion";
                    i6 = ((api.java.lang.String) o5).$equals(o4);
                    if (i6 == 0) { block = 41; continue; }
                case 38:
                    if (arg3 == null) { block = 40; continue; }
                case 39:
                    o4 = api.androidx.transition.PathMotion.class;
                    o4 = ((api.androidx.transition.TransitionInflater) self).createCustom(arg2, o4, o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.transition.PathMotion.class);
                    ((api.androidx.transition.Transition) arg3).setPathMotion(o4);
                    block = 44; continue;
                case 40:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "Invalid use of pathMotion element";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 41:
                    o5 = "patternPathMotion";
                    i4 = ((api.java.lang.String) o5).$equals(o4);
                    if (i4 == 0) { block = 53; continue; }
                case 42:
                    if (arg3 == null) { block = 52; continue; }
                case 43:
                    o4 = api.androidx.transition.PatternPathMotion.$allocate();
                    o5 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    ((api.androidx.transition.PatternPathMotion) o4).$init(o5, arg2);
                    ((api.androidx.transition.Transition) arg3).setPathMotion(o4);
                case 44:
                    if (o3 == null) { block = 4; continue; }
                case 45:
                    i4 = ((api.org.xmlpull.v1.XmlPullParser) arg1).isEmptyElementTag();
                    if (i4 != 0) { block = 47; continue; }
                case 46:
                    ((api.androidx.transition.TransitionInflater) self).createTransitionFromXml(arg1, arg2, o3);
                case 47:
                    if (o1 == null) { block = 49; continue; }
                case 48:
                    ((api.androidx.transition.TransitionSet) o1).addTransition(o3);
                    block = 3; continue;
                case 49:
                    if (arg3 != null) { block = 51; continue; }
                case 50:
                    block = 4; continue;
                case 51:
                    arg1 = api.android.view.InflateException.$allocate();
                    arg2 = "Could not add transition to another transition.";
                    ((api.android.view.InflateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 52:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "Invalid use of patternPathMotion element";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 53:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unknown scene name: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.RuntimeException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 54:
                    return o3;
            }
        }
    }

    /** createTransitionManagerFromXml(Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/view/ViewGroup;)Landroidx/transition/TransitionManager; */
    public static Object createTransitionManagerFromXml(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i3 = 3;
                    if (i2 != i3) { block = 3; continue; }
                case 2:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    if (i3 <= i0) { block = 12; continue; }
                case 3:
                    i3 = 1;
                    if (i2 == i3) { block = 12; continue; }
                case 4:
                    i3 = 2;
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    o3 = "transitionManager";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.androidx.transition.TransitionManager.$allocate();
                    ((api.androidx.transition.TransitionManager) o1).$init();
                    block = 1; continue;
                case 8:
                    o3 = "transition";
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.transition.TransitionInflater) self).loadTransition(arg2, arg1, arg3, o1);
                    block = 1; continue;
                case 11:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unknown scene name: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.RuntimeException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 12:
                    return o1;
            }
        }
    }

    /** from(Landroid/content/Context;)Landroidx/transition/TransitionInflater; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.TransitionInflater.$allocate();
        ((api.androidx.transition.TransitionInflater) o0).$init(arg1);
        return o0;
    }

    /** getTargetIds(Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroidx/transition/Transition;)V */
    public static void getTargetIds(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                case 1:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i2 = 3;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    if (i3 <= i0) { block = 23; continue; }
                case 3:
                    i3 = 1;
                    if (i1 == i3) { block = 23; continue; }
                case 4:
                    i4 = 2;
                    if (i1 == i4) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    o5 = "target";
                    i1 = ((api.java.lang.String) o1).$equals(o5);
                    if (i1 == 0) { block = 22; continue; }
                case 7:
                    o1 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    o5 = api.androidx.transition.Styleable.TRANSITION_TARGET;
                    o1 = ((api.android.content.Context) o1).obtainStyledAttributes(arg2, o5);
                    o5 = "targetId";
                    i6 = 0;
                    o6 = null;
                    i5 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(o1, arg1, o5, i3, i6);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.transition.Transition) arg3).addTarget(i5);
                    block = 20; continue;
                case 9:
                    o5 = "excludeId";
                    i4 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(o1, arg1, o5, i4, i6);
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.transition.Transition) arg3).excludeTarget(i4, i3);
                    block = 20; continue;
                case 11:
                    o4 = "targetName";
                    i5 = 4;
                    o4 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(o1, arg1, o4, i5);
                    if (o4 == null) { block = 13; continue; }
                case 12:
                    ((api.androidx.transition.Transition) arg3).addTarget$2(o4);
                    block = 20; continue;
                case 13:
                    o4 = "excludeName";
                    i5 = 5;
                    o4 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(o1, arg1, o4, i5);
                    if (o4 == null) { block = 15; continue; }
                case 14:
                    ((api.androidx.transition.Transition) arg3).excludeTarget(o4, i3);
                    block = 20; continue;
                case 15:
                    o4 = "excludeClass";
                    o2 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(o1, arg1, o4, i2);
                    if (o2 == null) { block = 18; continue; }
                case 16:
                    try {
                        o4 = api.java.lang.Class.forName(o2);
                        ((api.androidx.transition.Transition) arg3).excludeTarget$2(o4, i3);
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        arg1 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 18:
                    try {
                        o3 = "targetClass";
                        o2 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(o1, arg1, o3, i6);
                        if (o2 == null) { block = 20; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 19:
                    try {
                        o3 = api.java.lang.Class.forName(o2);
                        ((api.androidx.transition.Transition) arg3).addTarget$3(o3);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 20:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    block = 1; continue;
                case 21:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Could not create ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(o2);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
                case 22:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unknown scene name: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.RuntimeException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 23:
                    return;
            }
        }
    }

    /** loadTransition(Landroid/util/AttributeSet;Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;Landroidx/transition/TransitionManager;)V */
    public static void loadTransition(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    o1 = api.androidx.transition.Styleable.TRANSITION_MANAGER;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    o0 = "transition";
                    i1 = 2;
                    i2 = -1;
                    i0 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(arg1, arg2, o0, i1, i2);
                    o1 = "fromScene";
                    i3 = 0;
                    o3 = null;
                    i1 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(arg1, arg2, o1, i3, i2);
                    i3 = 0;
                    o3 = null;
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    o1 = o3;
                    block = 3; continue;
                case 2:
                    o4 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    o1 = api.androidx.transition.Scene.getSceneForLayout(arg3, i1, o4);
                case 3:
                    o4 = "toScene";
                    i5 = 1;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getNamedResourceId(arg1, arg2, o4, i5, i2);
                    if (iA2 >= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    o3 = api.androidx.transition.Scene.getSceneForLayout(arg3, iA2, o2);
                case 6:
                    if (i0 < 0) { block = 13; continue; }
                case 7:
                    arg2 = ((api.androidx.transition.TransitionInflater) self).inflateTransition(i0);
                    if (arg2 == null) { block = 13; continue; }
                case 8:
                    if (o3 == null) { block = 12; continue; }
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    ((api.androidx.transition.TransitionManager) arg4).setTransition(o3, arg2);
                    block = 13; continue;
                case 11:
                    ((api.androidx.transition.TransitionManager) arg4).setTransition(o1, o3, arg2);
                    block = 13; continue;
                case 12:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "No toScene for transition ID ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** inflateTransition(I)Landroidx/transition/Transition; */
    public static Object inflateTransition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    oA1 = ((api.android.content.res.Resources) o0).getXml(arg1);
                case 1:
                    try {
                        o0 = api.android.util.Xml.asAttributeSet(oA1);
                        i1 = 0;
                        o1 = null;
                        o0 = ((api.androidx.transition.TransitionInflater) self).createTransitionFromXml(oA1, o0, o1);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.content.res.XmlResourceParser) oA1).close();
                    return o0;
                case 3:
                    o0 = caughtError;
                    block = 8; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    try {
                        o1 = api.android.view.InflateException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = ((api.android.util.AttributeSet) oA1).getPositionDescription();
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ": ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.java.lang.Throwable) o0).getMessage();
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.android.view.InflateException) o1).$init(o2, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.android.view.InflateException.$allocate();
                        o2 = ((api.java.lang.Throwable) o0).getMessage();
                        ((api.android.view.InflateException) o1).$init(o2, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.content.res.XmlResourceParser) oA1).close();
                    throw (Throwable) o0;
            }
        }
    }

    /** inflateTransitionManager(ILandroid/view/ViewGroup;)Landroidx/transition/TransitionManager; */
    public static Object inflateTransitionManager(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionInflater) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    oA1 = ((api.android.content.res.Resources) o0).getXml(arg1);
                case 1:
                    try {
                        o0 = api.android.util.Xml.asAttributeSet(oA1);
                        arg2 = ((api.androidx.transition.TransitionInflater) self).createTransitionManagerFromXml(oA1, o0, arg2);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.content.res.XmlResourceParser) oA1).close();
                    return arg2;
                case 3:
                    arg2 = caughtError;
                    block = 8; continue;
                case 4:
                    arg2 = caughtError;
                    block = 6; continue;
                case 5:
                    arg2 = caughtError;
                    block = 7; continue;
                case 6:
                    try {
                        o0 = api.android.view.InflateException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = ((api.android.util.AttributeSet) oA1).getPositionDescription();
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ": ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ((api.java.lang.Throwable) arg2).getMessage();
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.android.view.InflateException) o0).$init(o1);
                        ((api.java.lang.Throwable) o0).initCause(arg2);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o0 = api.android.view.InflateException.$allocate();
                        o1 = ((api.java.lang.Throwable) arg2).getMessage();
                        ((api.android.view.InflateException) o0).$init(o1);
                        ((api.java.lang.Throwable) o0).initCause(arg2);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.content.res.XmlResourceParser) oA1).close();
                    throw (Throwable) arg2;
            }
        }
    }
}
