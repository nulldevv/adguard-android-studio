package lowered.androidx.appcompat.graphics.drawable;

/** AnimatedStateListDrawableCompat.java (androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) */
public final class AnimatedStateListDrawableCompat {
    public static final String ELEMENT_ITEM = "item";
    public static final String ELEMENT_TRANSITION = "transition";
    public static final String ITEM_MISSING_DRAWABLE_ERROR = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";
    public static final String LOGTAG = "AnimatedStateListDrawableCompat";
    public static final String TRANSITION_MISSING_DRAWABLE_ERROR = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
    public static final String TRANSITION_MISSING_FROM_TO_ID = ": <transition> tag requires 'fromId' & 'toId' attributes";
    public boolean mMutated;
    /** Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat$AnimatedStateListState; */
    public Object mState;
    /** Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat$Transition; */
    public Object mTransition;
    public int mTransitionFromIndex;
    public int mTransitionToIndex;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).$init(o0, o0);
        return;
    }

    /** <init>(Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat$AnimatedStateListState;Landroid/content/res/Resources;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).$init(o0);
        i0 = -1;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex = i0;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionFromIndex = i0;
        o0 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.$allocate();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).$init(arg1, self, arg2);
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).setConstantState(o0);
        arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).onStateChange(arg1);
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).jumpToCurrentState();
        return;
    }

    /** create(Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat; */
    public static Object create(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parser error";
                case 1:
                    try {
                        o1 = ((api.android.content.Context) arg1).getResources();
                        oA1 = ((api.android.content.res.Resources) o1).getXml(arg2);
                        o2 = api.android.util.Xml.asAttributeSet(oA1);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.org.xmlpull.v1.XmlPullParser) oA1).next();
                        i4 = 2;
                        if (i3 == i4) { block = 5; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i5 = 1;
                        if (i3 == i5) { block = 5; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 2; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        if (i3 != i4) { block = 9; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.createFromXmlInner(arg1, o1, oA1, o2, arg3);
                        return arg1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                        oA1 = "No start tag found";
                        ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(oA1);
                        throw (Throwable) arg1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    oA1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.LOGTAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA1, o0, arg1);
                    block = 12; continue;
                case 11:
                    oA1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.LOGTAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA1, o0, arg1);
                case 12:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** createFromXmlInner(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat; */
    public static Object createFromXmlInner(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getName();
                    o1 = "animated-selector";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.$allocate();
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) o0).$init();
                    o2 = o0;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) o2).inflate(o3, o4, o5, o6, o7);
                    return o0;
                case 2:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ": invalid animated-selector tag ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** inflateChildElements(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflateChildElements(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getDepth();
                    i1 = 1;
                    i0 = i0 + i1;
                case 1:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg3).next();
                    if (i2 == i1) { block = 12; continue; }
                case 2:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getDepth();
                    if (i3 >= i0) { block = 4; continue; }
                case 3:
                    i4 = 3;
                    if (i2 == i4) { block = 12; continue; }
                case 4:
                    i4 = 2;
                    if (i2 == i4) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (i3 <= i0) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getName();
                    o3 = "item";
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).parseItem(arg1, arg2, arg3, arg4, arg5);
                    block = 1; continue;
                case 10:
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getName();
                    o3 = "transition";
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 1; continue; }
                case 11:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).parseTransition(arg1, arg2, arg3, arg4, arg5);
                    block = 1; continue;
                case 12:
                    return;
            }
        }
    }

    /** init()V */
    public static void init(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.graphics.drawable.Drawable) self).getState();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).onStateChange(o0);
        return;
    }

    /** parseItem(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)I */
    public static int parseItem(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableItem;
                    o0 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg5, arg4, o0);
                    i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableItem_android_id;
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
                    i2 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableItem_android_drawable;
                    i3 = -1;
                    i2 = ((api.android.content.res.TypedArray) o0).getResourceId(i2, i3);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    o3 = api.androidx.appcompat.widget.ResourceManagerInternal.get();
                    arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o3).getDrawable(arg1, i2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).extractStateSet(arg4);
                    o2 = ": <item> tag requires a \'drawable\' attribute or child tag defining a drawable";
                    if (arg1 != null) { block = 11; continue; }
                case 4:
                    iA1 = ((api.org.xmlpull.v1.XmlPullParser) arg3).next();
                    i3 = 4;
                    if (iA1 != i3) { block = 6; continue; }
                case 5:
                    block = 4; continue;
                case 6:
                    i3 = 2;
                    if (iA1 != i3) { block = 10; continue; }
                case 7:
                    arg1 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getName();
                    o3 = "vector";
                    iA1 = ((api.java.lang.String) arg1).$equals(o3);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.createFromXmlInner(arg2, arg3, arg4, arg5);
                    block = 11; continue;
                case 9:
                    arg1 = api.androidx.appcompat.resources.Compatibility$Api21Impl.createFromXmlInner(arg2, arg3, arg4, arg5);
                    block = 11; continue;
                case 10:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    arg2 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
                    iA1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) arg2).addStateSet(o0, arg1, i1);
                    return iA1;
                case 13:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseTransition(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)I */
    public static int parseTransition(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableTransition;
                    o0 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg5, arg4, o0);
                    i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableTransition_android_fromId;
                    i2 = -1;
                    i1 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
                    i3 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableTransition_android_toId;
                    i3 = ((api.android.content.res.TypedArray) o0).getResourceId(i3, i2);
                    i4 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableTransition_android_drawable;
                    i4 = ((api.android.content.res.TypedArray) o0).getResourceId(i4, i2);
                    if (i4 <= 0) { block = 2; continue; }
                case 1:
                    o5 = api.androidx.appcompat.widget.ResourceManagerInternal.get();
                    o4 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o5).getDrawable(arg1, i4);
                    block = 3; continue;
                case 2:
                    i4 = 0;
                    o4 = null;
                case 3:
                    i5 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableTransition_android_reversible;
                    i6 = 0;
                    o6 = null;
                    i5 = ((api.android.content.res.TypedArray) o0).getBoolean(i5, i6);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = ": <transition> tag requires a \'drawable\' attribute or child tag defining a drawable";
                    if (o4 != null) { block = 11; continue; }
                case 4:
                    i4 = ((api.org.xmlpull.v1.XmlPullParser) arg3).next();
                    i6 = 4;
                    if (i4 != i6) { block = 6; continue; }
                case 5:
                    block = 4; continue;
                case 6:
                    i6 = 2;
                    if (i4 != i6) { block = 10; continue; }
                case 7:
                    o4 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getName();
                    o6 = "animated-vector";
                    i4 = ((api.java.lang.String) o4).$equals(o6);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.createFromXmlInner(arg1, arg2, arg3, arg4, arg5);
                    block = 11; continue;
                case 9:
                    o4 = api.androidx.appcompat.resources.Compatibility$Api21Impl.createFromXmlInner(arg2, arg3, arg4, arg5);
                    block = 11; continue;
                case 10:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    if (o4 == null) { block = 16; continue; }
                case 12:
                    if (i1 == i2) { block = 15; continue; }
                case 13:
                    if (i3 == i2) { block = 15; continue; }
                case 14:
                    arg1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
                    iA1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) arg1).addTransition(i1, i3, o4, i5);
                    return iA1;
                case 15:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ": <transition> tag requires \'fromId\' & \'toId\' attributes";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** selectTransition(I)Z */
    public static int selectTransition(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransition;
                    i1 = 1;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i2 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex;
                    if (arg1 != i2) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i2 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionFromIndex;
                    if (arg1 != i2) { block = 6; continue; }
                case 4:
                    i2 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition) o0).canReverse();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition) o0).reverse();
                    i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionFromIndex;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex = i0;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionFromIndex = arg1;
                    return i1;
                case 6:
                    i2 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition) o0).stop();
                    block = 8; continue;
                case 7:
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).getCurrentIndex();
                case 8:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransition = o0;
                    i0 = -1;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionFromIndex = i0;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex = i0;
                    o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
                    i3 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).getKeyframeIdAt(i2);
                    i4 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).getKeyframeIdAt(arg1);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 20; continue; }
                case 9:
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    block = 20; continue;
                case 11:
                    i6 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).indexOfTransition(i3, i4);
                    if (i6 >= 0) { block = 13; continue; }
                case 12:
                    return i5;
                case 13:
                    i7 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).transitionHasReversibleFlag(i3, i4);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).selectDrawable(i6);
                    o6 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).getCurrent();
                    i8 = (o6 instanceof api.android.graphics.drawable.AnimationDrawable ? 1 : 0);
                    if (i8 == 0) { block = 15; continue; }
                case 14:
                    i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).isTransitionReversed(i3, i4);
                    o3 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimationDrawableTransition.$allocate();
                    o6 = bridge.Runtime.cast(o6, api.android.graphics.drawable.AnimationDrawable.class);
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimationDrawableTransition) o3).$init(o6, i0, i7);
                    block = 19; continue;
                case 15:
                    i0 = (o6 instanceof api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o3 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedVectorDrawableTransition.$allocate();
                    o6 = bridge.Runtime.cast(o6, api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.class);
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedVectorDrawableTransition) o3).$init(o6);
                    block = 19; continue;
                case 17:
                    i0 = (o6 instanceof api.android.graphics.drawable.Animatable ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    o3 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatableTransition.$allocate();
                    o6 = bridge.Runtime.cast(o6, api.android.graphics.drawable.Animatable.class);
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatableTransition) o3).$init(o6);
                case 19:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition) o3).start();
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransition = o3;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionFromIndex = i2;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex = arg1;
                    return i1;
                case 20:
                    return i5;
            }
        }
    }

    /** updateStateFromTypedArray(Landroid/content/res/TypedArray;)V */
    public static void updateStateFromTypedArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mChangingConfigurations;
        i2 = api.androidx.appcompat.resources.Compatibility$Api21Impl.getChangingConfigurations(arg1);
        i1 = i1 | i2;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mChangingConfigurations = i1;
        i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableCompat_android_variablePadding;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mVariablePadding;
        i1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).setVariablePadding(i1);
        i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableCompat_android_constantSize;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mConstantSize;
        i1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).setConstantSize(i1);
        i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mEnterFadeDuration;
        i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).setEnterFadeDuration(i1);
        i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mExitFadeDuration;
        i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).setExitFadeDuration(i1);
        i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableCompat_android_dither;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mDither;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i0);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).setDither(iA1);
        return;
    }

    /** addState([ILandroid/graphics/drawable/Drawable;I)V */
    public static void addState(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg2);
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).addStateSet(arg1, arg2, arg3);
        arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).onStateChange(arg1);
        return;
    }

    /** addTransition(IILandroid/graphics/drawable/Drawable;Z)V */
    public static void addTransition(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg3);
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).addTransition(arg1, arg2, arg3, arg4);
        return;
    }

    /** clearMutated()V */
    public static void clearMutated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).$parent$clearMutated();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mMutated = i0;
        return;
    }

    /** cloneConstantState()Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat$AnimatedStateListState; */
    public static Object cloneConstantState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.$allocate();
        o1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
        i2 = 0;
        o2 = null;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).$init(o1, self, o2);
        return o0;
    }

    /** cloneConstantState()Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$DrawableContainerState; */
    public static Object cloneConstantState$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).cloneConstantState();
        return o0;
    }

    /** cloneConstantState()Landroidx/appcompat/graphics/drawable/StateListDrawableCompat$StateListState; */
    public static Object cloneConstantState$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).cloneConstantState();
        return o0;
    }

    /** inflate(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflate(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableCompat;
        o0 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg5, arg4, o0);
        i1 = api.androidx.appcompat.resources.R$styleable.AnimatedStateListDrawableCompat_android_visible;
        i2 = 1;
        i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).setVisible(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).updateStateFromTypedArray(o0);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).updateDensity(arg2);
        ((api.android.content.res.TypedArray) o0).recycle();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).inflateChildElements(arg1, arg2, arg3, arg4, arg5);
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).init();
        return;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** jumpToCurrentState()V */
    public static void jumpToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$parent$jumpToCurrentState();
                    o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransition;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition) o0).stop();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransition = o0;
                    i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).selectDrawable(i0);
                    i0 = -1;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionToIndex = i0;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransitionFromIndex = i0;
                case 2:
                    return;
            }
        }
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mMutated;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).$parent$mutate();
                    if (o0 != self) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).mutate();
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mMutated = i0;
                case 3:
                    return self;
            }
        }
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) o0).indexOfKeyframe(arg1);
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).getCurrentIndex();
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).selectTransition(i0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).selectDrawable(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).getCurrent();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.android.graphics.drawable.Drawable) o1).setState(arg1);
                    i0 = i0 | iA1;
                case 7:
                    return i0;
            }
        }
    }

    /** setConstantState(Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$DrawableContainerState;)V */
    public static void setConstantState(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).$parent$setConstantState(arg1);
                    i0 = (arg1 instanceof api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.class);
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mState = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$parent$setVisible(arg1, arg2);
                    o1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).mTransition;
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    if (arg2 == 0) { block = 6; continue; }
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition) o1).start();
                    block = 6; continue;
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) self).jumpToCurrentState();
                case 6:
                    return i0;
            }
        }
    }
}
