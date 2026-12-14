package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintLayoutStates$Variant */
public final class ConstraintLayoutStates$Variant {
    public int mConstraintID;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object mConstraintSet;
    public int mId;
    public float mMaxHeight;
    public float mMaxWidth;
    public float mMinHeight;
    public float mMinWidth;

    /** <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0x7fc00000;
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinWidth = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinHeight = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxWidth = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxHeight = Float.intBitsToFloat(i0);
                    i0 = -1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mConstraintID = i0;
                    arg2 = api.android.util.Xml.asAttributeSet(arg2);
                    o0 = api.androidx.constraintlayout.widget.R$styleable.Variant;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    i0 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 15; continue; }
                case 2:
                    i2 = ((api.android.content.res.TypedArray) arg2).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Variant_constraints;
                    if (i2 != i3) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mConstraintID;
                    i2 = ((api.android.content.res.TypedArray) arg2).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mConstraintID = i2;
                    o2 = ((api.android.content.Context) arg1).getResources();
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mConstraintID;
                    o2 = ((api.android.content.res.Resources) o2).getResourceTypeName(i3);
                    o3 = ((api.android.content.Context) arg1).getResources();
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mConstraintID;
                    ((api.android.content.res.Resources) o3).getResourceName(i4);
                    o3 = "layout";
                    i2 = ((api.java.lang.String) o3).$equals(o2);
                    if (i2 == 0) { block = 14; continue; }
                case 4:
                    o2 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o2).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mConstraintSet = o2;
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mConstraintID;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o2).$clone(arg1, i3);
                    block = 14; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Variant_region_heightLessThan;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxHeight);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxHeight = Float.intBitsToFloat(i2);
                    block = 14; continue;
                case 7:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Variant_region_heightMoreThan;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinHeight);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinHeight = Float.intBitsToFloat(i2);
                    block = 14; continue;
                case 9:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Variant_region_widthLessThan;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxWidth);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxWidth = Float.intBitsToFloat(i2);
                    block = 14; continue;
                case 11:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Variant_region_widthMoreThan;
                    if (i2 != i3) { block = 13; continue; }
                case 12:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinWidth);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinWidth = Float.intBitsToFloat(i2);
                    block = 14; continue;
                case 13:
                    o2 = "ConstraintLayoutStates";
                    o3 = "Unknown tag";
                    api.android.util.Log.v(o2, o3);
                case 14:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 15:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** match(FF)Z */
    public static int match(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinWidth);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinWidth);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinHeight);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMinHeight);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxWidth);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxWidth);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 <= 0) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxHeight);
                    bits1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (bits1 != 0) { block = 12; continue; }
                case 10:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) self).mMaxHeight);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1));
                    if (bits1 <= 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    bits1 = 1;
                    return bits1;
            }
        }
    }
}
