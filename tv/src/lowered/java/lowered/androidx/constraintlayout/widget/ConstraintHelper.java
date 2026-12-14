package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintHelper */
public final class ConstraintHelper {
    public int mCount;
    /** Landroidx/constraintlayout/core/widgets/Helper; */
    public Object mHelperWidget;
    /** [I */
    public int[] mIds;
    /** Ljava/util/HashMap; */
    public Object mMap;
    public String mReferenceIds;
    public String mReferenceTags;
    public boolean mUseViewMeasure;
    /** [Landroid/view/View; */
    public Object[] mViews;
    /** Landroid/content/Context; */
    public Object myContext;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.android.view.View) self).$init(arg1);
        i0 = 32;
        o0 = new int[i0];
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mUseViewMeasure = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mViews = o0;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap = o1;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).init(o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$init(arg1, arg2);
        i0 = 32;
        o0 = new int[i0];
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mUseViewMeasure = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mViews = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap = o0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).init(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        arg3 = 32;
        oA3 = new int[arg3];
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds = oA3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mUseViewMeasure = arg3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mViews = oA3;
        oA3 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) oA3).$init();
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap = oA3;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).init(arg2);
        return;
    }

    /** addID(Ljava/lang/String;)V */
    public static void addID(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                case 7:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).findId(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.HashMap) o1).put(o2, arg1);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addRscID(i0);
                    block = 10; continue;
                case 9:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Could not find id of \"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "ConstraintHelper";
                    api.io.sentry.android.core.w0.f(o0, arg1);
                case 10:
                    return;
            }
        }
    }

    /** addRscID(I)V */
    public static void addRscID(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getId();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    i0 = i0 + 1;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 <= i2) { block = 4; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds = o0;
                case 4:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    ((int[]) o0)[i1] = arg1;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount = i1;
                    return;
            }
        }
    }

    /** addTag(Ljava/lang/String;)V */
    public static void addTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 18; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 18; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    o1 = "ConstraintHelper";
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    arg1 = "Parent not a ConstraintLayout";
                    api.io.sentry.android.core.w0.f(o1, arg1);
                    return;
                case 10:
                    i2 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i3 = 0;
                    o3 = null;
                case 11:
                    if (i3 >= i2) { block = 18; continue; }
                case 12:
                    o4 = ((api.android.view.ViewGroup) o0).getChildAt(i3);
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    i6 = (o5 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i6 == 0) { block = 17; continue; }
                case 13:
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).constraintTag;
                    i5 = ((api.java.lang.String) arg1).$equals(o5);
                    if (i5 == 0) { block = 17; continue; }
                case 14:
                    i5 = ((api.android.view.View) o4).getId();
                    i6 = -1;
                    if (i5 != i6) { block = 16; continue; }
                case 15:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "to use ConstraintTag view ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o4 = ((api.java.lang.Object) o4).$getClass();
                    o4 = ((api.java.lang.Class) o4).getSimpleName();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " must have an ID";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.io.sentry.android.core.w0.f(o1, o4);
                    block = 17; continue;
                case 16:
                    i4 = ((api.android.view.View) o4).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addRscID(i4);
                case 17:
                    i3 = i3 + 1;
                    block = 11; continue;
                case 18:
                    return;
            }
        }
    }

    /** convertReferenceString(Landroid/view/View;Ljava/lang/String;)[I */
    public static Object convertReferenceString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ",";
                    arg2 = ((api.java.lang.String) arg2).split(o0);
                    ((api.android.view.View) arg1).getContext();
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    arg1 = new int[iA1];
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i0];
                    o2 = ((api.java.lang.String) o2).trim();
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).findId(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i3 = i1 + 1;
                    ((int[]) arg1)[i1] = i2;
                    i1 = i3;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 == iA2) { block = 7; continue; }
                case 6:
                    arg1 = api.java.util.Arrays.copyOf$4(arg1, i1);
                case 7:
                    return arg1;
            }
        }
    }

    /** findId(Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/lang/String;)I */
    public static int findId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 14; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    o1 = ((api.android.content.Context) o1).getResources();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i3 = i0;
                case 6:
                    if (i3 >= i2) { block = 14; continue; }
                case 7:
                    o4 = ((api.android.view.ViewGroup) arg1).getChildAt(i3);
                    i5 = ((api.android.view.View) o4).getId();
                    i6 = -1;
                    if (i5 == i6) { block = 13; continue; }
                case 8:
                    try {
                        i5 = ((api.android.view.View) o4).getId();
                        o5 = ((api.android.content.res.Resources) o1).getResourceEntryName(i5);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    i5 = 0;
                    o5 = null;
                case 11:
                    i5 = ((api.java.lang.String) arg2).$equals(o5);
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    iA1 = ((api.android.view.View) o4).getId();
                    return iA1;
                case 13:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 14:
                    return i0;
            }
        }
    }

    /** findId(Ljava/lang/String;)I */
    public static int findId$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = ((api.android.view.View) self).isInEditMode();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).getDesignInformation(i3, arg1);
                    i4 = (o2 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o2).intValue();
                case 7:
                    if (i3 != 0) { block = 10; continue; }
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).findId(o0, arg1);
                case 10:
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    try {
                        o0 = api.androidx.constraintlayout.widget.R$id.class;
                        o0 = ((api.java.lang.Class) o0).getField(arg1);
                        i3 = ((api.java.lang.reflect.Field) o0).getInt(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    o1 = ((api.android.content.Context) o1).getPackageName();
                    o2 = "id";
                    i3 = ((api.android.content.res.Resources) o0).getIdentifier(arg1, o2, o1);
                case 14:
                    return i3;
            }
        }
    }

    /** addView(Landroid/view/View;)V */
    public static void addView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.View) arg1).getId();
                    i1 = -1;
                    o2 = "ConstraintHelper";
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg1 = "Views added to a ConstraintHelper need to have an id";
                    api.io.sentry.android.core.w0.d(o2, arg1);
                    return;
                case 4:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg1 = "Views added to a ConstraintHelper need to have a parent";
                    api.io.sentry.android.core.w0.d(o2, arg1);
                    return;
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds = o0;
                    iA1 = ((api.android.view.View) arg1).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addRscID(iA1);
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** applyLayoutFeatures()V */
    public static void applyLayoutFeatures(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures(o0);
                case 3:
                    return;
            }
        }
    }

    /** applyLayoutFeatures(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void applyLayoutFeatures$2(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getVisibility();
                    i1 = Float.floatToRawIntBits(((api.android.view.View) self).getElevation());
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i2 >= i3) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i3 = ((int[]) o3)[i2];
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).getViewById(i3);
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    ((api.android.view.View) o3).setVisibility(i0);
                    i4 = 0;
                    o4 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i4 <= 0) { block = 5; continue; }
                case 4:
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o3).getTranslationZ());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
                    ((api.android.view.View) o3).setTranslationZ(Float.intBitsToFloat(i4));
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** applyLayoutFeaturesInConstraintSet(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void applyLayoutFeaturesInConstraintSet(Object self, Object arg1) throws Throwable {
        return;
    }

    /** containsId(I)Z */
    public static int containsId(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    i4 = ((int[]) o0)[i3];
                    if (i4 != arg1) { block = 4; continue; }
                case 3:
                    i2 = 1;
                    block = 5; continue;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** getReferencedIds()[I */
    public static Object getReferencedIds(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
        i1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
        o0 = api.java.util.Arrays.copyOf$4(o0, i1);
        return o0;
    }

    /** getViews(Landroidx/constraintlayout/widget/ConstraintLayout;)[Landroid/view/View; */
    public static Object getViews(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mViews;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    o0 = new api.android.view.View[i0];
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mViews = o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i1 = ((int[]) o1)[i0];
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mViews;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).getViewById(i1);
                    ((Object[]) o2)[i0] = o1;
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mViews;
                    return arg1;
            }
        }
    }

    /** indexFromId(I)I */
    public static int indexFromId(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    i4 = ((int[]) o0)[i3];
                    i2 = i2 + 1;
                    if (i4 != arg1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 8; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_constraint_referenced_ids;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.android.content.res.TypedArray) arg1).getString(i2);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds = o2;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).setIds(o2);
                    block = 7; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_constraint_referenced_tags;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    o2 = ((api.android.content.res.TypedArray) arg1).getString(i2);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceTags = o2;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).setReferenceTags(o2);
                case 7:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 8:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 9:
                    return;
            }
        }
    }

    /** loadParameters(Landroidx/constraintlayout/widget/ConstraintSet$Constraint;Landroidx/constraintlayout/core/widgets/HelperWidget;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;Landroid/util/SparseArray;)V */
    public static void loadParameters(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg3).mReferenceIds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).setReferencedIds(o0);
                    block = 5; continue;
                case 2:
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg3).mReferenceIdString;
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    iA3 = ((api.java.lang.String) arg3).length();
                    if (iA3 <= 0) { block = 5; continue; }
                case 4:
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg3).mReferenceIdString;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).convertReferenceString(self, o0);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg3).mReferenceIds = o0;
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) arg2).removeAllIds();
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg3).mReferenceIds;
                    if (arg3 == null) { block = 11; continue; }
                case 6:
                    iA3 = 0;
                    arg3 = null;
                case 7:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o0).mReferenceIds;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (iA3 >= i1) { block = 11; continue; }
                case 8:
                    i0 = ((int[]) o0)[iA3];
                    o0 = ((api.android.util.SparseArray) arg4).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) arg2).add(o0);
                case 10:
                    iA3 = iA3 + 1;
                    block = 7; continue;
                case 11:
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).setIds(o0);
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceTags;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).setReferenceTags(o0);
                case 4:
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mUseViewMeasure;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** removeView(Landroid/view/View;)I */
    public static int removeView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg1).getId();
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds = o1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i2 >= i3) { block = 10; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i3 = ((int[]) o3)[i2];
                    if (i3 != iA1) { block = 9; continue; }
                case 5:
                    iA1 = i2;
                case 6:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    i3 = i0 + -1;
                    if (iA1 >= i3) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i3 = iA1 + 1;
                    i4 = ((int[]) o0)[i3];
                    ((int[]) o0)[iA1] = i4;
                    iA1 = i3;
                    block = 6; continue;
                case 8:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i3 = i0 + -1;
                    ((int[]) arg1)[i3] = i1;
                    i0 = i0 + -1;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount = i0;
                    i0 = i2;
                    block = 10; continue;
                case 9:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 10:
                    ((api.android.view.View) self).requestLayout();
                    return i0;
            }
        }
    }

    /** resolveRtl(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Z)V */
    public static void resolveRtl(Object self, Object arg1, int arg2) throws Throwable {
        return;
    }

    /** setIds(Ljava/lang/String;)V */
    public static void setIds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds = arg1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount = i0;
                case 3:
                    i1 = 44;
                    i1 = ((api.java.lang.String) arg1).indexOf(i1, i0);
                    i2 = -1;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addID(arg1);
                    return;
                case 5:
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addID(o0);
                    i0 = i1 + 1;
                    block = 3; continue;
            }
        }
    }

    /** setReferenceTags(Ljava/lang/String;)V */
    public static void setReferenceTags(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceTags = arg1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount = i0;
                case 3:
                    i1 = 44;
                    i1 = ((api.java.lang.String) arg1).indexOf(i1, i0);
                    i2 = -1;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addTag(arg1);
                    return;
                case 5:
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addTag(o0);
                    i0 = i1 + 1;
                    block = 3; continue;
            }
        }
    }

    /** setReferencedIds([I)V */
    public static void setReferencedIds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount = i0;
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    i1 = ((int[]) arg1)[i0];
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addRscID(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setTag(ILjava/lang/Object;)V */
    public static void setTag(Object self, int arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setTag(arg1, arg2);
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds;
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addRscID(arg1);
                case 3:
                    return;
            }
        }
    }

    /** updatePostConstraints(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePostConstraints(Object self, Object arg1) throws Throwable {
        return;
    }

    /** updatePostLayout(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePostLayout(Object self, Object arg1) throws Throwable {
        return;
    }

    /** updatePostMeasure(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePostMeasure(Object self, Object arg1) throws Throwable {
        return;
    }

    /** updatePreDraw(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePreDraw(Object self, Object arg1) throws Throwable {
        return;
    }

    /** updatePreLayout(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/widgets/Helper;Landroid/util/SparseArray;)V */
    public static void updatePreLayout(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.Helper) arg2).removeAllIds();
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (iA1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i0 = ((int[]) o0)[iA1];
                    o0 = ((api.android.util.SparseArray) arg3).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.Helper) arg2).add(o0);
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** updatePreLayout(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePreLayout$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mReferenceIds;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).setIds(o0);
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mHelperWidget;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.Helper) o0).removeAllIds();
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i0 >= i1) { block = 12; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i1 = ((int[]) o1)[i0];
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).getViewById(i1);
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = ((api.java.util.HashMap) o3).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).findId(arg1, o1);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    ((int[]) o2)[i0] = i3;
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap;
                    o4 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.HashMap) o2).put(o4, o1);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).getViewById(i3);
                case 9:
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mHelperWidget;
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).getViewWidget(o2);
                    ((api.androidx.constraintlayout.core.widgets.Helper) o1).add(o2);
                case 11:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 12:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mHelperWidget;
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).mLayoutWidget;
                    ((api.androidx.constraintlayout.core.widgets.Helper) o0).updateConstraints(arg1);
                    return;
            }
        }
    }

    /** validateParams()V */
    public static void validateParams(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mHelperWidget;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.view.View) self).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mHelperWidget;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget = o1;
                case 4:
                    return;
            }
        }
    }
}
