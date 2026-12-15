package lowered.androidx.constraintlayout.helper.widget;

/** CircularFlow.java (androidx.constraintlayout.helper.widget.CircularFlow) */
public final class CircularFlow {
    public static float DEFAULT_ANGLE;
    public static int DEFAULT_RADIUS;
    public static final String TAG = "CircularFlow";
    /** [F */
    public float[] mAngles;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object mContainer;
    public int mCountAngle;
    public int mCountRadius;
    /** [I */
    public int[] mRadius;
    public String mReferenceAngles;
    /** Ljava/lang/Float; */
    public Object mReferenceDefaultAngle;
    /** Ljava/lang/Integer; */
    public Object mReferenceDefaultRadius;
    public String mReferenceRadius;
    public int mViewCenter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.VirtualLayout) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.widget.VirtualLayout) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.constraintlayout.widget.VirtualLayout) self).$init(arg1, arg2, arg3);
        return;
    }

    /** addAngle(Ljava/lang/String;)V */
    public static void addAngle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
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
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    i1 = i1 + 1;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i2) { block = 9; continue; }
                case 8:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + 1;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = o0;
                case 9:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles;
                    i1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    iA1 = api.java.lang.Integer.parseInt(arg1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((float[]) o0)[i1] = Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle = iA1;
                case 10:
                    return;
            }
        }
    }

    /** addRadius(Ljava/lang/String;)V */
    public static void addRadius(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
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
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    i1 = i1 + 1;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i2) { block = 9; continue; }
                case 8:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + 1;
                    o0 = api.java.util.Arrays.copyOf$3(o0, i1);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = o0;
                case 9:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius;
                    i1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    iA1 = api.java.lang.Integer.parseInt(arg1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    o2 = ((api.android.content.Context) o2).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getDisplayMetrics();
                    i2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o2).density);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((int[]) o0)[i1] = iA1;
                    iA1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius = iA1;
                case 10:
                    return;
            }
        }
    }

    /** anchorReferences()V */
    public static void anchorReferences(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mContainer = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i0 >= i1) { block = 24; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mContainer;
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i2 = ((int[]) o2)[i0];
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o1).getViewById(i2);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 23; continue;
                case 4:
                    i2 = api.androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_RADIUS;
                    i3 = Float.floatToRawIntBits(api.androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_ANGLE);
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius;
                    o5 = "CircularFlow";
                    i6 = 1;
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i7 = java.lang.reflect.Array.getLength(o4);
                    if (i0 >= i7) { block = 7; continue; }
                case 6:
                    i2 = ((int[]) o4)[i0];
                    block = 13; continue;
                case 7:
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceDefaultRadius;
                    if (o4 == null) { block = 12; continue; }
                case 8:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    i7 = -1;
                    if (i4 == i7) { block = 12; continue; }
                case 9:
                    i4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    i4 = i4 + i6;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius = i4;
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    o4 = new int[i6];
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = o4;
                case 11:
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getRadius();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = o4;
                    i7 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    i7 = i7 - i6;
                    ((int[]) o4)[i7] = i2;
                    block = 13; continue;
                case 12:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o7 = "Added radius to view with id: ";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    o7 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap;
                    i8 = ((api.android.view.View) o1).getId();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o7 = ((api.java.util.HashMap) o7).get(o8);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o5, o4);
                case 13:
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles;
                    if (o4 == null) { block = 16; continue; }
                case 14:
                    i7 = java.lang.reflect.Array.getLength(o4);
                    if (i0 >= i7) { block = 16; continue; }
                case 15:
                    i3 = Float.floatToRawIntBits(((float[]) o4)[i0]);
                    block = 22; continue;
                case 16:
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceDefaultAngle;
                    if (o4 == null) { block = 21; continue; }
                case 17:
                    i4 = Float.floatToRawIntBits(((api.java.lang.Float) o4).floatValue());
                    i7 = -1082130432;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i7));
                    if (i4 == 0) { block = 21; continue; }
                case 18:
                    i4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    i4 = i4 + i6;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle = i4;
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles;
                    if (o4 != null) { block = 20; continue; }
                case 19:
                    o4 = new float[i6];
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = o4;
                case 20:
                    o4 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getAngles();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = o4;
                    i5 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    i5 = i5 - i6;
                    ((float[]) o4)[i5] = Float.intBitsToFloat(i3);
                    block = 22; continue;
                case 21:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o6 = "Added angle to view with id: ";
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    o6 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mMap;
                    i7 = ((api.android.view.View) o1).getId();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o6 = ((api.java.util.HashMap) o6).get(o7);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o5, o4);
                case 22:
                    o4 = ((api.android.view.View) o1).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o4).circleAngle = Float.intBitsToFloat(i3);
                    i3 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mViewCenter;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o4).circleConstraint = i3;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o4).circleRadius = i2;
                    ((api.android.view.View) o1).setLayoutParams(o4);
                case 23:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 24:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures();
                    return;
            }
        }
    }

    /** removeAngle([FI)[F */
    public static Object removeAngle(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    if (arg2 < 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    if (arg2 < i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.androidx.constraintlayout.helper.widget.CircularFlow.removeElementFromArray(arg1, arg2);
                case 5:
                    return arg1;
            }
        }
    }

    /** removeElementFromArray([FI)[F */
    public static Object removeElementFromArray(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + -1;
                    o0 = new float[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i3) { block = 6; continue; }
                case 2:
                    if (i1 != arg2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = i2 + 1;
                    i4 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    ((float[]) o0)[i2] = Float.intBitsToFloat(i4);
                    i2 = i3;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** removeElementFromArray([II)[I */
    public static Object removeElementFromArray$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + -1;
                    o0 = new int[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i3) { block = 6; continue; }
                case 2:
                    if (i1 != arg2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = i2 + 1;
                    i4 = ((int[]) arg1)[i1];
                    ((int[]) o0)[i2] = i4;
                    i2 = i3;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** removeRadius([II)[I */
    public static Object removeRadius(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    if (arg2 < 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    if (arg2 < i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.androidx.constraintlayout.helper.widget.CircularFlow.removeElementFromArray$2(arg1, arg2);
                case 5:
                    return arg1;
            }
        }
    }

    /** setAngles(Ljava/lang/String;)V */
    public static void setAngles(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle = i0;
                case 3:
                    i1 = 44;
                    i1 = ((api.java.lang.String) arg1).indexOf(i1, i0);
                    i2 = -1;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    arg1 = ((api.java.lang.String) arg1).trim();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).addAngle(arg1);
                    return;
                case 5:
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    o0 = ((api.java.lang.String) o0).trim();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).addAngle(o0);
                    i0 = i1 + 1;
                    block = 3; continue;
            }
        }
    }

    /** setRadius(Ljava/lang/String;)V */
    public static void setRadius(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius = i0;
                case 3:
                    i1 = 44;
                    i1 = ((api.java.lang.String) arg1).indexOf(i1, i0);
                    i2 = -1;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    arg1 = ((api.java.lang.String) arg1).trim();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).addRadius(arg1);
                    return;
                case 5:
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    o0 = ((api.java.lang.String) o0).trim();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).addRadius(o0);
                    i0 = i1 + 1;
                    block = 3; continue;
            }
        }
    }

    /** addViewToCircularFlow(Landroid/view/View;IF)V */
    public static void addViewToCircularFlow(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getId();
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).containsId(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).addView(arg1);
                    iA1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle = iA1;
                    arg1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getAngles();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = arg1;
                    i0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    i0 = i0 + -1;
                    ((float[]) arg1)[i0] = Float.intBitsToFloat(bits3);
                    iA1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius = iA1;
                    arg1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getRadius();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = arg1;
                    bits3 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    bits3 = bits3 + -1;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i0));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    ((int[]) arg1)[bits3] = arg2;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).anchorReferences();
                    return;
            }
        }
    }

    /** getAngles()[F */
    public static Object getAngles(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles;
        i1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        return o0;
    }

    /** getRadius()[I */
    public static Object getRadius(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius;
        i1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
        o0 = api.java.util.Arrays.copyOf$3(o0, i1);
        return o0;
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.VirtualLayout) self).$parent$init(arg1);
                    if (arg1 == null) { block = 15; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 14; continue; }
                case 3:
                    i3 = ((api.android.content.res.TypedArray) arg1).getIndex(i2);
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_circularflow_viewCenter;
                    if (i3 != i4) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i1);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mViewCenter = i3;
                    block = 13; continue;
                case 5:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_circularflow_angles;
                    if (i3 != i4) { block = 7; continue; }
                case 6:
                    o3 = ((api.android.content.res.TypedArray) arg1).getString(i3);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceAngles = o3;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setAngles(o3);
                    block = 13; continue;
                case 7:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_circularflow_radiusInDP;
                    if (i3 != i4) { block = 9; continue; }
                case 8:
                    o3 = ((api.android.content.res.TypedArray) arg1).getString(i3);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceRadius = o3;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setRadius(o3);
                    block = 13; continue;
                case 9:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_circularflow_defaultAngle;
                    if (i3 != i4) { block = 11; continue; }
                case 10:
                    i4 = Float.floatToRawIntBits(api.androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_ANGLE);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceDefaultAngle = o3;
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setDefaultAngle(Float.intBitsToFloat(i3));
                    block = 13; continue;
                case 11:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_circularflow_defaultRadius;
                    if (i3 != i4) { block = 13; continue; }
                case 12:
                    i4 = api.androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_RADIUS;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceDefaultRadius = o3;
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setDefaultRadius(i3);
                case 13:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 14:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 15:
                    return;
            }
        }
    }

    /** isUpdatable(Landroid/view/View;)Z */
    public static int isUpdatable(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getId();
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).containsId(i0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA1 = ((api.android.view.View) arg1).getId();
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).indexFromId(iA1);
                    i0 = -1;
                    if (iA1 == i0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.VirtualLayout) self).$parent$onAttachedToWindow();
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceAngles;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = new float[i1];
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = o2;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setAngles(o0);
                case 2:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceRadius;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = new int[i1];
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = o1;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setRadius(o0);
                case 4:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceDefaultAngle;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setDefaultAngle(Float.intBitsToFloat(i0));
                case 6:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mReferenceDefaultRadius;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).setDefaultRadius(i0);
                case 8:
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).anchorReferences();
                    return;
            }
        }
    }

    /** removeView(Landroid/view/View;)I */
    public static int removeView(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$removeView(arg1);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o1).$init();
                    o2 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mContainer;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o1).$clone(o2);
                    iA1 = ((api.android.view.View) arg1).getId();
                    i2 = 8;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o1).clear(iA1, i2);
                    arg1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mContainer;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o1).applyTo(arg1);
                    arg1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).removeAngle(arg1, i0);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = arg1;
                    iA1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle;
                    iA1 = iA1 + -1;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountAngle = iA1;
                case 4:
                    arg1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).removeRadius(arg1, i0);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = arg1;
                    iA1 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius;
                    iA1 = iA1 + -1;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mCountRadius = iA1;
                case 6:
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).anchorReferences();
                    return i0;
            }
        }
    }

    /** setDefaultAngle(F)V */
    public static void setDefaultAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        api.androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_ANGLE = Float.intBitsToFloat(bits1);
        return;
    }

    /** setDefaultRadius(I)V */
    public static void setDefaultRadius(Object self, int arg1) throws Throwable {
        api.androidx.constraintlayout.helper.widget.CircularFlow.DEFAULT_RADIUS = arg1;
        return;
    }

    /** updateAngle(Landroid/view/View;F)V */
    public static void updateAngle(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).isUpdatable(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "It was not possible to update angle to view with id: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    iA1 = ((api.android.view.View) arg1).getId();
                    ((api.java.lang.StringBuilder) oA2).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "CircularFlow";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA2, arg1);
                    return;
                case 2:
                    iA1 = ((api.android.view.View) arg1).getId();
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).indexFromId(iA1);
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (iA1 <= i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getAngles();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = o0;
                    ((float[]) o0)[iA1] = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).anchorReferences();
                    return;
            }
        }
    }

    /** updateRadius(Landroid/view/View;I)V */
    public static void updateRadius(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).isUpdatable(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "It was not possible to update radius to view with id: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    iA1 = ((api.android.view.View) arg1).getId();
                    ((api.java.lang.StringBuilder) oA2).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "CircularFlow";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA2, arg1);
                    return;
                case 2:
                    iA1 = ((api.android.view.View) arg1).getId();
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).indexFromId(iA1);
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (iA1 <= i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getRadius();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = o0;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    o1 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getDisplayMetrics();
                    i1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o1).density);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i1));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    ((int[]) o0)[iA1] = arg2;
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).anchorReferences();
                    return;
            }
        }
    }

    /** updateReference(Landroid/view/View;IF)V */
    public static void updateReference(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).isUpdatable(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "It was not possible to update radius and angle to view with id: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    iA1 = ((api.android.view.View) arg1).getId();
                    ((api.java.lang.StringBuilder) oA2).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "CircularFlow";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA2, arg1);
                    return;
                case 2:
                    iA1 = ((api.android.view.View) arg1).getId();
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).indexFromId(iA1);
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getAngles();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 <= iA1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getAngles();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mAngles = o0;
                    ((float[]) o0)[iA1] = Float.intBitsToFloat(bits3);
                case 4:
                    oA3 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getRadius();
                    bits3 = java.lang.reflect.Array.getLength(oA3);
                    if (bits3 <= iA1) { block = 6; continue; }
                case 5:
                    oA3 = ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).getRadius();
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).mRadius = oA3;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).myContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i0));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    ((int[]) oA3)[iA1] = arg2;
                case 6:
                    ((api.androidx.constraintlayout.helper.widget.CircularFlow) self).anchorReferences();
                    return;
            }
        }
    }
}
