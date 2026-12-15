package lowered.androidx.constraintlayout.motion.widget;

/** KeyFrames.java (androidx.constraintlayout.motion.widget.KeyFrames) */
public final class KeyFrames {
    public static final String CUSTOM_ATTRIBUTE = "CustomAttribute";
    public static final String CUSTOM_METHOD = "CustomMethod";
    public static final String TAG = "KeyFrames";
    public static final int UNSET = -1;
    /** Ljava/util/HashMap; */
    public static Object sKeyMakers;
    /** Ljava/util/HashMap; */
    public Object mFramesMap;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers = o0;
                case 1:
                    try {
                        o1 = "KeyAttribute";
                        o2 = api.androidx.constraintlayout.motion.widget.KeyAttributes.class;
                        i3 = 0;
                        o3 = null;
                        o2 = ((api.java.lang.Class) o2).getConstructor(o3);
                        ((api.java.util.HashMap) o0).put(o1, o2);
                        o0 = api.androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers;
                        o1 = "KeyPosition";
                        o2 = api.androidx.constraintlayout.motion.widget.KeyPosition.class;
                        o2 = ((api.java.lang.Class) o2).getConstructor(o3);
                        ((api.java.util.HashMap) o0).put(o1, o2);
                        o0 = api.androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers;
                        o1 = "KeyCycle";
                        o2 = api.androidx.constraintlayout.motion.widget.KeyCycle.class;
                        o2 = ((api.java.lang.Class) o2).getConstructor(o3);
                        ((api.java.util.HashMap) o0).put(o1, o2);
                        o0 = api.androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers;
                        o1 = "KeyTimeCycle";
                        o2 = api.androidx.constraintlayout.motion.widget.KeyTimeCycle.class;
                        o2 = ((api.java.lang.Class) o2).getConstructor(o3);
                        ((api.java.util.HashMap) o0).put(o1, o2);
                        o0 = api.androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers;
                        o1 = "KeyTrigger";
                        o2 = api.androidx.constraintlayout.motion.widget.KeyTrigger.class;
                        o2 = ((api.java.lang.Class) o2).getConstructor(o3);
                        ((api.java.util.HashMap) o0).put(o1, o2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = "KeyFrames";
                    o2 = "unable to load";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                case 4:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap = o0;
                case 1:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getEventType();
                        i1 = 0;
                        o1 = null;
                        o2 = o1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        if (i0 == i3) { block = 32; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i3 = 2;
                        if (i0 == i3) { block = 10; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i3 = 3;
                        if (i0 == i3) { block = 6; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o0 = "KeyFrameSet";
                        o3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                        i0 = ((api.java.lang.String) o0).$equals(o3);
                        if (i0 == 0) { block = 28; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        return;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 30; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 31; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                        o3 = api.androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers;
                        i3 = ((api.java.util.HashMap) o3).containsKey(o0);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    if (i3 == 0) { block = 20; continue; }
                case 12:
                    try {
                        o3 = api.androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers;
                        o3 = ((api.java.util.HashMap) o3).get(o0);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.reflect.Constructor.class);
                        if (o3 == null) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 13:
                    try {
                        o0 = ((api.java.lang.reflect.Constructor) o3).newInstance(o1);
                        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.Key.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        o2 = api.android.util.Xml.asAttributeSet(arg2);
                        ((api.androidx.constraintlayout.motion.widget.Key) o0).load(arg1, o2);
                        ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).addKey(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    o2 = o0;
                    block = 28; continue;
                case 16:
                    o2 = caughtError;
                    block = 19; continue;
                case 17:
                    o0 = caughtError;
                    o6 = o2;
                    o2 = o0;
                    o0 = o6;
                    block = 19; continue;
                case 18:
                    try {
                        o3 = api.java.lang.NullPointerException.$allocate();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Keymaker for ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        o0 = " not found";
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.java.lang.NullPointerException) o3).$init(o0);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 19:
                    try {
                        o3 = "KeyFrames";
                        o4 = "unable to create ";
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o4, o2);
                        block = 15; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        o3 = "CustomAttribute";
                        i3 = ((api.java.lang.String) o0).equalsIgnoreCase(o3);
                        if (i3 == 0) { block = 24; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        if (o2 == null) { block = 28; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        o0 = ((api.androidx.constraintlayout.motion.widget.Key) o2).mCustomConstraints;
                        if (o0 == null) { block = 28; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        api.androidx.constraintlayout.widget.ConstraintAttribute.parse(arg1, arg2, o0);
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        o3 = "CustomMethod";
                        i0 = ((api.java.lang.String) o0).equalsIgnoreCase(o3);
                        if (i0 == 0) { block = 28; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        if (o2 == null) { block = 28; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        o0 = ((api.androidx.constraintlayout.motion.widget.Key) o2).mCustomConstraints;
                        if (o0 == null) { block = 28; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        api.androidx.constraintlayout.widget.ConstraintAttribute.parse(arg1, arg2, o0);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    block = 2; continue;
                case 30:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 32; continue;
                case 31:
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).printStackTrace();
                case 32:
                    return;
            }
        }
    }

    /** name(ILandroid/content/Context;)Ljava/lang/String; */
    public static Object name(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        arg2 = ((api.android.content.Context) arg2).getResources();
        oA0 = ((api.android.content.res.Resources) arg2).getResourceEntryName(arg1);
        return oA0;
    }

    /** addAllFrames(Landroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void addAllFrames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
                    i1 = -1;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).addKeys(o0);
                case 2:
                    return;
            }
        }
    }

    /** addFrames(Landroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void addFrames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).mId;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).addKeys(o0);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
                    i1 = -1;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.Key.class);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).mView;
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).constraintTag;
                    i2 = ((api.androidx.constraintlayout.motion.widget.Key) o1).matches(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).addKey(o1);
                    block = 4; continue;
                case 7:
                    return;
            }
        }
    }

    /** addKey(Landroidx/constraintlayout/motion/widget/Key;)V */
    public static void addKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i0 = ((api.java.util.HashMap) o0).containsKey(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.java.util.HashMap) o0).put(o1, o2);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 4:
                    return;
            }
        }
    }

    /** getKeyFramesForView(I)Ljava/util/ArrayList; */
    public static Object getKeyFramesForView(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        oA1 = ((api.java.util.HashMap) o0).get(oA1);
        oA1 = bridge.Runtime.cast(oA1, api.java.util.ArrayList.class);
        return oA1;
    }

    /** getKeys()Ljava/util/Set; */
    public static Object getKeys(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) self).mFramesMap;
        o0 = ((api.java.util.HashMap) o0).keySet();
        return o0;
    }
}
