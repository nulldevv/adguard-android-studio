package lowered.androidx.constraintlayout.widget;

/** ConstraintLayoutStates.java (androidx.constraintlayout.widget.ConstraintLayoutStates) */
public final class ConstraintLayoutStates {
    public static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object mConstraintLayout;
    /** Landroid/util/SparseArray; */
    public Object mConstraintSetMap;
    /** Landroidx/constraintlayout/widget/ConstraintsChangedListener; */
    public Object mConstraintsChangedListener;
    public int mCurrentConstraintNumber;
    public int mCurrentStateId;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object mDefaultConstraintSet;
    /** Landroid/util/SparseArray; */
    public Object mStateList;

    /** <init>(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentStateId = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentConstraintNumber = i0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mStateList = o0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintSetMap = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintsChangedListener = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintLayout = arg2;
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).load(arg1, arg3);
        return;
    }

    /** load(Landroid/content/Context;I)V */
    public static void load(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    oA2 = ((api.android.content.res.Resources) o0).getXml(arg2);
                case 1:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getEventType();
                        i1 = 0;
                        o1 = null;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        i2 = 1;
                        if (i0 == i2) { block = 34; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        if (i0 == 0) { block = 29; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i3 = 2;
                        if (i0 == i3) { block = 6; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        block = 30; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getName();
                        i4 = ((api.java.lang.String) o0).$hashCode();
                        i5 = 4;
                        i6 = 3;
                        switch (i4) {
                            case -1349929691: block = 18; continue;
                            case 80204913: block = 16; continue;
                            case 1382829617: block = 14; continue;
                            case 1657696882: block = 12; continue;
                            case 1901439077: block = 8; continue;
                        }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        block = 20; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o2 = "Variant";
                        i0 = ((api.java.lang.String) o0).$equals(o2);
                        if (i0 == 0) { block = 20; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        i2 = i6;
                        block = 21; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 32; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 33; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        o2 = "layoutDescription";
                        i0 = ((api.java.lang.String) o0).$equals(o2);
                        if (i0 == 0) { block = 20; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        i2 = 0;
                        o2 = null;
                        block = 21; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        o4 = "StateSet";
                        i0 = ((api.java.lang.String) o0).$equals(o4);
                        if (i0 == 0) { block = 20; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        block = 21; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        o2 = "State";
                        i0 = ((api.java.lang.String) o0).$equals(o2);
                        if (i0 == 0) { block = 20; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        i2 = i3;
                        block = 21; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        o2 = "ConstraintSet";
                        i0 = ((api.java.lang.String) o0).$equals(o2);
                        if (i0 == 0) { block = 20; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        i2 = i5;
                        block = 21; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        i2 = -1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        if (i2 == i3) { block = 28; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    try {
                        if (i2 == i6) { block = 26; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    try {
                        if (i2 == i5) { block = 25; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 24:
                    try {
                        block = 30; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 25:
                    try {
                        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).parseConstraintSet(arg1, oA2);
                        block = 30; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 26:
                    try {
                        o0 = api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.$allocate();
                        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) o0).$init(arg1, oA2);
                        if (o1 == null) { block = 30; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 27:
                    try {
                        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o1).add(o0);
                        block = 30; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 28:
                    try {
                        o1 = api.androidx.constraintlayout.widget.ConstraintLayoutStates$State.$allocate();
                        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o1).$init(arg1, oA2);
                        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mStateList;
                        i2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o1).mId;
                        ((api.android.util.SparseArray) o0).put(i2, o1);
                        block = 30; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 29:
                    try {
                        ((api.org.xmlpull.v1.XmlPullParser) oA2).getName();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 30:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) oA2).next();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 31:
                    block = 2; continue;
                case 32:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 34; continue;
                case 33:
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).printStackTrace();
                case 34:
                    return;
            }
        }
    }

    /** parseConstraintSet(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void parseConstraintSet(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$init();
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeCount();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 15; continue; }
                case 2:
                    o3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeName(i2);
                    o4 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeValue(i2);
                    if (o3 == null) { block = 14; continue; }
                case 3:
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    o5 = "id";
                    i3 = ((api.java.lang.String) o5).$equals(o3);
                    if (i3 == 0) { block = 14; continue; }
                case 6:
                    o1 = "/";
                    i1 = ((api.java.lang.String) o4).contains(o1);
                    i2 = -1;
                    i3 = 1;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = 47;
                    i1 = ((api.java.lang.String) o4).indexOf(i1);
                    i1 = i1 + i3;
                    o1 = ((api.java.lang.String) o4).substring(i1);
                    o6 = ((api.android.content.Context) arg1).getResources();
                    o7 = ((api.android.content.Context) arg1).getPackageName();
                    i1 = ((api.android.content.res.Resources) o6).getIdentifier(o1, o5, o7);
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    if (i1 != i2) { block = 13; continue; }
                case 10:
                    i2 = ((api.java.lang.String) o4).length();
                    if (i2 <= i3) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.lang.String) o4).substring(i3);
                    i1 = api.java.lang.Integer.parseInt(o1);
                    block = 13; continue;
                case 12:
                    o2 = "ConstraintLayoutStates";
                    o3 = "error in parsing id";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o3);
                case 13:
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).load(arg1, arg2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintSetMap;
                    ((api.android.util.SparseArray) arg1).put(i1, o0);
                    block = 15; continue;
                case 14:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 15:
                    return;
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
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentStateId;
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
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mStateList;
                    oA1 = ((api.android.util.SparseArray) oA1).valueAt(i3);
                case 4:
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.ConstraintLayoutStates$State.class);
                    block = 6; continue;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mStateList;
                    oA1 = ((api.android.util.SparseArray) oA1).get(i0);
                    block = 4; continue;
                case 6:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentConstraintNumber;
                    if (i0 == i2) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) oA1).mVariants;
                    o0 = ((api.java.util.ArrayList) o2).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.class);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) o0).match(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i3;
                case 9:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentConstraintNumber;
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) oA1).findMatch(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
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
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintsChangedListener = arg1;
        return;
    }

    /** updateConstraints(IFF)V */
    public static void updateConstraints(Object self, int arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentStateId;
                    i1 = -1;
                    if (i0 != arg1) { block = 21; continue; }
                case 1:
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mStateList;
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.android.util.SparseArray) oA1).valueAt(i0);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.ConstraintLayoutStates$State.class);
                    block = 4; continue;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mStateList;
                    oA1 = ((api.android.util.SparseArray) oA1).get(i0);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.ConstraintLayoutStates$State.class);
                case 4:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentConstraintNumber;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) oA1).mVariants;
                    o0 = ((api.java.util.ArrayList) o2).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.class);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) o0).match(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    bits2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) oA1).findMatch(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    bits3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentConstraintNumber;
                    if (bits3 != bits2) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    if (bits2 != i1) { block = 11; continue; }
                case 10:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mDefaultConstraintSet;
                    block = 12; continue;
                case 11:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) oA1).mVariants;
                    oA3 = ((api.java.util.ArrayList) oA3).get(bits2);
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.class);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) oA3).mConstraintSet;
                case 12:
                    if (bits2 != i1) { block = 14; continue; }
                case 13:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) oA1).mConstraintID;
                    block = 15; continue;
                case 14:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) oA1).mVariants;
                    oA1 = ((api.java.util.ArrayList) oA1).get(bits2);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.class);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) oA1).mConstraintID;
                case 15:
                    if (oA3 != null) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentConstraintNumber = bits2;
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintsChangedListener;
                    if (oA2 == null) { block = 19; continue; }
                case 18:
                    ((api.androidx.constraintlayout.widget.ConstraintsChangedListener) oA2).preLayoutChange(i1, arg1);
                case 19:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintLayout;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) oA3).applyTo(oA2);
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintsChangedListener;
                    if (oA2 == null) { block = 33; continue; }
                case 20:
                    ((api.androidx.constraintlayout.widget.ConstraintsChangedListener) oA2).postLayoutChange(i1, arg1);
                    block = 33; continue;
                case 21:
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentStateId = arg1;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mStateList;
                    o0 = ((api.android.util.SparseArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayoutStates$State.class);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o0).findMatch(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (i2 != i1) { block = 23; continue; }
                case 22:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o0).mConstraintSet;
                    block = 24; continue;
                case 23:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o0).mVariants;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.class);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) o3).mConstraintSet;
                case 24:
                    if (i2 != i1) { block = 26; continue; }
                case 25:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o0).mConstraintID;
                    block = 27; continue;
                case 26:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$State) o0).mVariants;
                    o0 = ((api.java.util.ArrayList) o0).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant.class);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates$Variant) o0).mConstraintID;
                case 27:
                    if (o3 != null) { block = 29; continue; }
                case 28:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "NO Constraint set found ! id=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", dim =";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits2));
                    oA1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits3));
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = "ConstraintLayoutStates";
                    api.android.util.Log.v(oA2, oA1);
                    return;
                case 29:
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mCurrentConstraintNumber = i2;
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintsChangedListener;
                    if (oA2 == null) { block = 31; continue; }
                case 30:
                    ((api.androidx.constraintlayout.widget.ConstraintsChangedListener) oA2).preLayoutChange(arg1, i0);
                case 31:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintLayout;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o3).applyTo(oA2);
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) self).mConstraintsChangedListener;
                    if (oA2 == null) { block = 33; continue; }
                case 32:
                    ((api.androidx.constraintlayout.widget.ConstraintsChangedListener) oA2).postLayoutChange(arg1, i0);
                case 33:
                    return;
            }
        }
    }
}
