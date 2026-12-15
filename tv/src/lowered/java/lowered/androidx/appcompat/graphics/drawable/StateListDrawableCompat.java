package lowered.androidx.appcompat.graphics.drawable;

/** StateListDrawableCompat.java (androidx.appcompat.graphics.drawable.StateListDrawableCompat) */
public final class StateListDrawableCompat {
    public static final boolean DEBUG = false;
    public static final String TAG = "StateListDrawableCompat";
    public boolean mMutated;
    /** Landroidx/appcompat/graphics/drawable/StateListDrawableCompat$StateListState; */
    public Object mStateListState;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).$init(o0, o0);
        return;
    }

    /** <init>(Landroidx/appcompat/graphics/drawable/StateListDrawableCompat$StateListState;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).setConstantState(arg1);
                case 2:
                    return;
            }
        }
    }

    /** <init>(Landroidx/appcompat/graphics/drawable/StateListDrawableCompat$StateListState;Landroid/content/res/Resources;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$init();
        o0 = api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState.$allocate();
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o0).$init(arg1, self, arg2);
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).setConstantState(o0);
        arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).onStateChange(arg1);
        return;
    }

    /** inflateChildElements(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflateChildElements(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getDepth();
                    i2 = 1;
                    i1 = i1 + i2;
                case 1:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).next();
                    if (i3 == i2) { block = 19; continue; }
                case 2:
                    i4 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getDepth();
                    if (i4 >= i1) { block = 4; continue; }
                case 3:
                    i5 = 3;
                    if (i3 == i5) { block = 19; continue; }
                case 4:
                    i5 = 2;
                    if (i3 == i5) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (i4 > i1) { block = 1; continue; }
                case 7:
                    o3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getName();
                    o4 = "item";
                    i3 = ((api.java.lang.String) o3).$equals(o4);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    o3 = api.androidx.appcompat.resources.R$styleable.StateListDrawableItem;
                    o3 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg5, arg4, o3);
                    i4 = api.androidx.appcompat.resources.R$styleable.StateListDrawableItem_android_drawable;
                    i6 = -1;
                    i4 = ((api.android.content.res.TypedArray) o3).getResourceId(i4, i6);
                    if (i4 <= 0) { block = 11; continue; }
                case 10:
                    o6 = api.androidx.appcompat.widget.ResourceManagerInternal.get();
                    o4 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o6).getDrawable(arg1, i4);
                    block = 12; continue;
                case 11:
                    i4 = 0;
                    o4 = null;
                case 12:
                    ((api.android.content.res.TypedArray) o3).recycle();
                    o3 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).extractStateSet(arg4);
                    if (o4 != null) { block = 18; continue; }
                case 13:
                    i4 = ((api.org.xmlpull.v1.XmlPullParser) arg3).next();
                    i6 = 4;
                    if (i4 != i6) { block = 15; continue; }
                case 14:
                    block = 13; continue;
                case 15:
                    if (i4 != i5) { block = 17; continue; }
                case 16:
                    o4 = api.androidx.appcompat.resources.Compatibility$Api21Impl.createFromXmlInner(arg2, arg3, arg4, arg5);
                    block = 18; continue;
                case 17:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ": <item> tag requires a \'drawable\' attribute or child tag defining a drawable";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 18:
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o0).addStateSet(o3, o4);
                    block = 1; continue;
                case 19:
                    return;
            }
        }
    }

    /** updateStateFromTypedArray(Landroid/content/res/TypedArray;)V */
    public static void updateStateFromTypedArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mChangingConfigurations;
        i2 = api.androidx.appcompat.resources.Compatibility$Api21Impl.getChangingConfigurations(arg1);
        i1 = i1 | i2;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mChangingConfigurations = i1;
        i1 = api.androidx.appcompat.resources.R$styleable.StateListDrawable_android_variablePadding;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mVariablePadding;
        i1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mVariablePadding = i1;
        i1 = api.androidx.appcompat.resources.R$styleable.StateListDrawable_android_constantSize;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mConstantSize;
        i1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mConstantSize = i1;
        i1 = api.androidx.appcompat.resources.R$styleable.StateListDrawable_android_enterFadeDuration;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mEnterFadeDuration;
        i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mEnterFadeDuration = i1;
        i1 = api.androidx.appcompat.resources.R$styleable.StateListDrawable_android_exitFadeDuration;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mExitFadeDuration;
        i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mExitFadeDuration = i1;
        i1 = api.androidx.appcompat.resources.R$styleable.StateListDrawable_android_dither;
        i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mDither;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mDither = iA1;
        return;
    }

    /** addState([ILandroid/graphics/drawable/Drawable;)V */
    public static void addState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o0).addStateSet(arg1, arg2);
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).onStateChange(arg1);
                case 2:
                    return;
            }
        }
    }

    /** applyTheme(Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$parent$applyTheme(arg1);
        arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).onStateChange(arg1);
        return;
    }

    /** clearMutated()V */
    public static void clearMutated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$parent$clearMutated();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mMutated = i0;
        return;
    }

    /** cloneConstantState()Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$DrawableContainerState; */
    public static Object cloneConstantState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).cloneConstantState();
        return o0;
    }

    /** cloneConstantState()Landroidx/appcompat/graphics/drawable/StateListDrawableCompat$StateListState; */
    public static Object cloneConstantState$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState.$allocate();
        o1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
        i2 = 0;
        o2 = null;
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o0).$init(o1, self, o2);
        return o0;
    }

    /** extractStateSet(Landroid/util/AttributeSet;)[I */
    public static Object extractStateSet(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.AttributeSet) arg1).getAttributeCount();
                    o1 = new int[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    if (i3 >= i0) { block = 10; continue; }
                case 2:
                    i5 = ((api.android.util.AttributeSet) arg1).getAttributeNameResource(i3);
                    if (i5 == 0) { block = 9; continue; }
                case 3:
                    i6 = 0x10100d0;
                    if (i5 == i6) { block = 9; continue; }
                case 4:
                    i6 = 0x1010199;
                    if (i5 == i6) { block = 9; continue; }
                case 5:
                    i6 = i4 + 1;
                    i7 = ((api.android.util.AttributeSet) arg1).getAttributeBooleanValue(i3, i2);
                    if (i7 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i5 = -i5;
                case 8:
                    ((int[]) o1)[i4] = i5;
                    i4 = i6;
                case 9:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 10:
                    arg1 = api.android.util.StateSet.trimStateSet(o1, i4);
                    return arg1;
            }
        }
    }

    /** getStateCount()I */
    public static int getStateCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getChildCount();
        return i0;
    }

    /** getStateDrawable(I)Landroid/graphics/drawable/Drawable; */
    public static Object getStateDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
        oA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getChild(arg1);
        return oA1;
    }

    /** getStateDrawableIndex([I)I */
    public static int getStateDrawableIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
        iA1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o0).indexOfStateSet(arg1);
        return iA1;
    }

    /** getStateListState()Landroidx/appcompat/graphics/drawable/StateListDrawableCompat$StateListState; */
    public static Object getStateListState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
        return o0;
    }

    /** getStateSet(I)[I */
    public static Object getStateSet(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o0).mStateSets;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** inflate(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflate(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.appcompat.resources.R$styleable.StateListDrawable;
        o0 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg2, arg5, arg4, o0);
        i1 = api.androidx.appcompat.resources.R$styleable.StateListDrawable_android_visible;
        i2 = 1;
        i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).setVisible(i1, i2);
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).updateStateFromTypedArray(o0);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).updateDensity(arg2);
        ((api.android.content.res.TypedArray) o0).recycle();
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).inflateChildElements(arg1, arg2, arg3, arg4, arg5);
        arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).onStateChange(arg1);
        return;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mMutated;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$parent$mutate();
                    if (o0 != self) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o0).mutate();
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mMutated = i0;
                case 3:
                    return self;
            }
        }
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$parent$onStateChange(arg1);
                    o1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
                    iA1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) o1).indexOfStateSet(arg1);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState;
                    o1 = api.android.util.StateSet.WILD_CARD;
                    iA1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) arg1).indexOfStateSet(o1);
                case 2:
                    iA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).selectDrawable(iA1);
                    if (iA1 != 0) { block = 6; continue; }
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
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
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).$parent$setConstantState(arg1);
                    i0 = (arg1 instanceof api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState.class);
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) self).mStateListState = arg1;
                case 2:
                    return;
            }
        }
    }
}
