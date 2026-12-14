package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintLayoutStates$State */
public final class ConstraintLayoutStates$State {
    public int mConstraintID;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object mConstraintSet;
    public int mId;
    /** Ljava/util/ArrayList; */
    public Object mVariants;

    /** <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mVariants = o0;
                    i0 = -1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mConstraintID = i0;
                    arg2 = api.android.util.Xml.asAttributeSet(arg2);
                    o0 = api.androidx.constraintlayout.widget.R$styleable.State;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    i0 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    i2 = ((api.android.content.res.TypedArray) arg2).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.State_android_id;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mId;
                    i2 = ((api.android.content.res.TypedArray) arg2).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mId = i2;
                    block = 7; continue;
                case 4:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.State_constraints;
                    if (i2 != i3) { block = 7; continue; }
                case 5:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mConstraintID;
                    i2 = ((api.android.content.res.TypedArray) arg2).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mConstraintID = i2;
                    o2 = ((api.android.content.Context) arg1).getResources();
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mConstraintID;
                    o2 = ((api.android.content.res.Resources) o2).getResourceTypeName(i3);
                    o3 = ((api.android.content.Context) arg1).getResources();
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mConstraintID;
                    ((api.android.content.res.Resources) o3).getResourceName(i4);
                    o3 = "layout";
                    i2 = ((api.java.lang.String) o3).$equals(o2);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o2).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mConstraintSet = o2;
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mConstraintID;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o2).$clone(arg1, i3);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** add(Landroidx/constraintlayout/widget/ConstraintLayoutStates$Variant;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mVariants;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** findMatch(FF)I */
    public static int findMatch(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mVariants;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) self).mVariants;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.class);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) o1).match(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    bits1 = -1;
                    return bits1;
            }
        }
    }
}
