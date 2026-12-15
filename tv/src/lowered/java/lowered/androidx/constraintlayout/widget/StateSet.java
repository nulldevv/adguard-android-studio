package lowered.androidx.constraintlayout.widget;

/** StateSet.java (androidx.constraintlayout.widget.StateSet) */
public final class StateSet {
    public static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    /** Landroid/util/SparseArray; */
    public Object mConstraintSetMap;
    /** Landroidx/constraintlayout/widget/ConstraintsChangedListener; */
    public Object mConstraintsChangedListener;
    public int mCurrentConstraintNumber;
    public int mCurrentStateId;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object mDefaultConstraintSet;
    public int mDefaultState;
    /** Landroid/util/SparseArray; */
    public Object mStateList;

    /** <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.widget.StateSet) self).mDefaultState = i0;
        ((api.androidx.constraintlayout.widget.StateSet) self).mCurrentStateId = i0;
        ((api.androidx.constraintlayout.widget.StateSet) self).mCurrentConstraintNumber = i0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.widget.StateSet) self).mStateList = o0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.widget.StateSet) self).mConstraintSetMap = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.StateSet) self).mConstraintsChangedListener = o0;
        ((api.androidx.constraintlayout.widget.StateSet) self).load(arg1, arg2);
        return;
    }

    /** load(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void load(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.Xml.asAttributeSet(arg2);
                    o1 = api.androidx.constraintlayout.widget.R$styleable.StateSet;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(o0, o1);
                    i1 = ((api.android.content.res.TypedArray) o0).getIndexCount();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    i4 = ((api.android.content.res.TypedArray) o0).getIndex(i3);
                    i5 = api.androidx.constraintlayout.widget.R$styleable.StateSet_defaultState;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    i5 = ((api.androidx.constraintlayout.widget.StateSet) self).mDefaultState;
                    i4 = ((api.android.content.res.TypedArray) o0).getResourceId(i4, i5);
                    ((api.androidx.constraintlayout.widget.StateSet) self).mDefaultState = i4;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    ((api.android.content.res.TypedArray) o0).recycle();
                case 6:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getEventType();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    i3 = 1;
                    if (i0 == i3) { block = 39; continue; }
                case 9:
                    if (i0 == 0) { block = 34; continue; }
                case 10:
                    o4 = "StateSet";
                    i5 = 3;
                    i6 = 2;
                    if (i0 == i6) { block = 17; continue; }
                case 11:
                    if (i0 == i5) { block = 13; continue; }
                case 12:
                    block = 35; continue;
                case 13:
                    try {
                        o0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                        i0 = ((api.java.lang.String) o4).$equals(o0);
                        if (i0 == 0) { block = 35; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        return;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        arg1 = caughtError;
                        block = 37; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        arg1 = caughtError;
                        block = 38; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        o0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                        i7 = ((api.java.lang.String) o0).$hashCode();
                        switch (i7) {
                            case 80204913: block = 25; continue;
                            case 1301459538: block = 23; continue;
                            case 1382829617: block = 21; continue;
                            case 1901439077: block = 19; continue;
                        }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    try {
                        block = 27; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 19:
                    try {
                        o3 = "Variant";
                        i0 = ((api.java.lang.String) o0).$equals(o3);
                        if (i0 == 0) { block = 27; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 20:
                    try {
                        i3 = i5;
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 21:
                    try {
                        i0 = ((api.java.lang.String) o0).$equals(o4);
                        if (i0 == 0) { block = 27; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 22:
                    try {
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 23:
                    try {
                        o3 = "LayoutDescription";
                        i0 = ((api.java.lang.String) o0).$equals(o3);
                        if (i0 == 0) { block = 27; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 24:
                    try {
                        i3 = i2;
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 25:
                    try {
                        o3 = "State";
                        i0 = ((api.java.lang.String) o0).$equals(o3);
                        if (i0 == 0) { block = 27; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 26:
                    try {
                        i3 = i6;
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 27:
                    try {
                        i3 = -1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 28:
                    try {
                        if (i3 == i6) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 29:
                    try {
                        if (i3 == i5) { block = 31; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 30:
                    try {
                        block = 35; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 31:
                    try {
                        o0 = api.androidx.constraintlayout.widget.StateSet$Variant.$allocate();
                        ((api.androidx.constraintlayout.widget.StateSet$Variant) o0).$init(arg1, arg2);
                        if (o1 == null) { block = 35; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 32:
                    try {
                        ((api.androidx.constraintlayout.widget.StateSet$State) o1).add(o0);
                        block = 35; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 33:
                    try {
                        o1 = api.androidx.constraintlayout.widget.StateSet$State.$allocate();
                        ((api.androidx.constraintlayout.widget.StateSet$State) o1).$init(arg1, arg2);
                        o0 = ((api.androidx.constraintlayout.widget.StateSet) self).mStateList;
                        i3 = ((api.androidx.constraintlayout.widget.StateSet$State) o1).mId;
                        ((api.android.util.SparseArray) o0).put(i3, o1);
                        block = 35; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 34:
                    try {
                        ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 35:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 36:
                    block = 8; continue;
                case 37:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 39; continue;
                case 38:
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).printStackTrace();
                case 39:
                    return;
            }
        }
    }

    /** convertToConstraintSet(IIFF)I */
    public static int convertToConstraintSet(Object self, int arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, oA2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.StateSet) self).mStateList;
                    o0 = ((api.android.util.SparseArray) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.StateSet$State.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg2 = -1082130432;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(arg2));
                    if (i1 == 0) { block = 14; continue; }
                case 3:
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg2));
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    oA2 = ((api.androidx.constraintlayout.widget.StateSet$State) o0).mVariants;
                    oA2 = ((api.java.util.ArrayList) oA2).iterator();
                    i1 = 0;
                    o1 = null;
                case 6:
                    i2 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) oA2).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.StateSet$Variant.class);
                    i3 = ((api.androidx.constraintlayout.widget.StateSet$Variant) o2).match(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    i1 = ((api.androidx.constraintlayout.widget.StateSet$Variant) o2).mConstraintID;
                    if (arg1 != i1) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    o1 = o2;
                    block = 6; continue;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$Variant) o1).mConstraintID;
                    return arg1;
                case 13:
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$State) o0).mConstraintID;
                    return arg1;
                case 14:
                    arg2 = ((api.androidx.constraintlayout.widget.StateSet$State) o0).mConstraintID;
                    if (arg2 != arg1) { block = 16; continue; }
                case 15:
                    return arg1;
                case 16:
                    oA2 = ((api.androidx.constraintlayout.widget.StateSet$State) o0).mVariants;
                    oA2 = ((api.java.util.ArrayList) oA2).iterator();
                case 17:
                    bits3 = ((api.java.util.Iterator) oA2).hasNext();
                    if (bits3 == 0) { block = 20; continue; }
                case 18:
                    oA3 = ((api.java.util.Iterator) oA2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.constraintlayout.widget.StateSet$Variant.class);
                    bits3 = ((api.androidx.constraintlayout.widget.StateSet$Variant) oA3).mConstraintID;
                    if (arg1 != bits3) { block = 17; continue; }
                case 19:
                    return arg1;
                case 20:
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$State) o0).mConstraintID;
                    return arg1;
            }
        }
    }

    /** needsToChange(IFF)Z */
    public static int needsToChange(Object self, int arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.StateSet) self).mCurrentStateId;
                    i1 = 1;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (arg1 != i2) { block = 5; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.widget.StateSet) self).mStateList;
                    oA1 = ((api.android.util.SparseArray) oA1).valueAt(i3);
                case 4:
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.StateSet$State.class);
                    block = 6; continue;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.widget.StateSet) self).mStateList;
                    oA1 = ((api.android.util.SparseArray) oA1).get(i0);
                    block = 4; continue;
                case 6:
                    i0 = ((api.androidx.constraintlayout.widget.StateSet) self).mCurrentConstraintNumber;
                    if (i0 == i2) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.widget.StateSet$State) oA1).mVariants;
                    o0 = ((api.java.util.ArrayList) o2).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.StateSet$Variant.class);
                    i0 = ((api.androidx.constraintlayout.widget.StateSet$Variant) o0).match(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i3;
                case 9:
                    i0 = ((api.androidx.constraintlayout.widget.StateSet) self).mCurrentConstraintNumber;
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$State) oA1).findMatch(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (i0 != arg1) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    return i1;
            }
        }
    }

    /** setOnConstraintsChanged(Landroidx/constraintlayout/widget/ConstraintsChangedListener;)V */
    public static void setOnConstraintsChanged(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.StateSet) self).mConstraintsChangedListener = arg1;
        return;
    }

    /** stateGetConstraintID(III)I */
    public static int stateGetConstraintID(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg3 = Float.floatToRawIntBits((float) arg3);
        i0 = -1;
        arg1 = ((api.androidx.constraintlayout.widget.StateSet) self).updateConstraints(i0, arg1, Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
        return arg1;
    }

    /** updateConstraints(IIFF)I */
    public static int updateConstraints(Object self, int arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != arg2) { block = 15; continue; }
                case 1:
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    oA2 = ((api.androidx.constraintlayout.widget.StateSet) self).mStateList;
                    i1 = 0;
                    o1 = null;
                    oA2 = ((api.android.util.SparseArray) oA2).valueAt(i1);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.constraintlayout.widget.StateSet$State.class);
                    block = 4; continue;
                case 3:
                    oA2 = ((api.androidx.constraintlayout.widget.StateSet) self).mStateList;
                    i1 = ((api.androidx.constraintlayout.widget.StateSet) self).mCurrentStateId;
                    oA2 = ((api.android.util.SparseArray) oA2).get(i1);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.constraintlayout.widget.StateSet$State.class);
                case 4:
                    if (oA2 != null) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i1 = ((api.androidx.constraintlayout.widget.StateSet) self).mCurrentConstraintNumber;
                    if (i1 == i0) { block = 9; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.widget.StateSet$State) oA2).mVariants;
                    o1 = ((api.java.util.ArrayList) o1).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.widget.StateSet$Variant.class);
                    i1 = ((api.androidx.constraintlayout.widget.StateSet$Variant) o1).match(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    bits3 = ((api.androidx.constraintlayout.widget.StateSet$State) oA2).findMatch(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (arg1 != bits3) { block = 11; continue; }
                case 10:
                    return arg1;
                case 11:
                    if (bits3 != i0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$State) oA2).mConstraintID;
                    block = 14; continue;
                case 13:
                    oA1 = ((api.androidx.constraintlayout.widget.StateSet$State) oA2).mVariants;
                    oA1 = ((api.java.util.ArrayList) oA1).get(bits3);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.StateSet$Variant.class);
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$Variant) oA1).mConstraintID;
                case 14:
                    return arg1;
                case 15:
                    oA1 = ((api.androidx.constraintlayout.widget.StateSet) self).mStateList;
                    oA1 = ((api.android.util.SparseArray) oA1).get(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.StateSet$State.class);
                    if (oA1 != null) { block = 17; continue; }
                case 16:
                    return i0;
                case 17:
                    arg2 = ((api.androidx.constraintlayout.widget.StateSet$State) oA1).findMatch(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (arg2 != i0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$State) oA1).mConstraintID;
                    block = 20; continue;
                case 19:
                    oA1 = ((api.androidx.constraintlayout.widget.StateSet$State) oA1).mVariants;
                    oA1 = ((api.java.util.ArrayList) oA1).get(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.StateSet$Variant.class);
                    arg1 = ((api.androidx.constraintlayout.widget.StateSet$Variant) oA1).mConstraintID;
                case 20:
                    return arg1;
            }
        }
    }
}
