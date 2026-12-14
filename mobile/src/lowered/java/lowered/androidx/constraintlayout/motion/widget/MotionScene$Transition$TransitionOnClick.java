package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick */
public final class MotionScene$Transition$TransitionOnClick {
    public static final int ANIM_TOGGLE = 17;
    public static final int ANIM_TO_END = 1;
    public static final int ANIM_TO_START = 16;
    public static final int JUMP_TO_END = 256;
    public static final int JUMP_TO_START = 4096;
    public int mMode;
    public int mTargetId;
    /** Landroidx/constraintlayout/motion/widget/MotionScene$Transition; */
    public Object mTransition;

    /** <init>(Landroid/content/Context;Landroidx/constraintlayout/motion/widget/MotionScene$Transition;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId = i0;
                    i0 = 17;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition = arg2;
                    arg2 = api.android.util.Xml.asAttributeSet(arg3);
                    arg3 = api.androidx.constraintlayout.widget.R$styleable.OnClick;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, arg3);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    iA3 = 0;
                    arg3 = null;
                case 1:
                    if (iA3 >= iA2) { block = 7; continue; }
                case 2:
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndex(iA3);
                    i1 = api.androidx.constraintlayout.widget.R$styleable.OnClick_targetId;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId;
                    i0 = ((api.android.content.res.TypedArray) arg1).getResourceId(i0, i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId = i0;
                    block = 6; continue;
                case 4:
                    i1 = api.androidx.constraintlayout.widget.R$styleable.OnClick_clickAction;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode;
                    i0 = ((api.android.content.res.TypedArray) arg1).getInt(i0, i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode = i0;
                case 6:
                    iA3 = iA3 + 1;
                    block = 1; continue;
                case 7:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;II)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId = arg2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode = arg3;
        return;
    }

    /** addOnClickListeners(Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/motion/widget/MotionScene$Transition;)V */
    public static void addOnClickListeners(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "OnClick could not find id ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = "MotionScene";
                    api.io.sentry.android.core.w0.d(oA2, arg1);
                    return;
                case 5:
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(arg3);
                    iA3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(arg3);
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) arg1).setOnClickListener(self);
                    return;
                case 7:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode;
                    i2 = i1 & 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    if (arg2 != i0) { block = 10; continue; }
                case 9:
                    i2 = i4;
                    block = 11; continue;
                case 10:
                    i2 = i3;
                case 11:
                    i5 = i1 & 256;
                    if (i5 == 0) { block = 14; continue; }
                case 12:
                    if (arg2 != i0) { block = 14; continue; }
                case 13:
                    i5 = i4;
                    block = 15; continue;
                case 14:
                    i5 = i3;
                case 15:
                    i2 = i2 | i5;
                    i5 = i1 & 1;
                    if (i5 == 0) { block = 18; continue; }
                case 16:
                    if (arg2 != i0) { block = 18; continue; }
                case 17:
                    i0 = i4;
                    block = 19; continue;
                case 18:
                    i0 = i3;
                case 19:
                    i0 = i0 | i2;
                    i2 = i1 & 16;
                    if (i2 == 0) { block = 22; continue; }
                case 20:
                    if (arg2 != iA3) { block = 22; continue; }
                case 21:
                    i2 = i4;
                    block = 23; continue;
                case 22:
                    i2 = i3;
                case 23:
                    i0 = i0 | i2;
                    i1 = i1 & 4096;
                    if (i1 == 0) { block = 26; continue; }
                case 24:
                    if (arg2 != iA3) { block = 26; continue; }
                case 25:
                    i3 = i4;
                case 26:
                    arg2 = i0 | i3;
                    if (arg2 == 0) { block = 28; continue; }
                case 27:
                    ((api.android.view.View) arg1).setOnClickListener(self);
                case 28:
                    return;
            }
        }
    }

    /** isTransitionViable(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;Landroidx/constraintlayout/motion/widget/MotionLayout;)Z */
    public static int isTransitionViable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    i1 = 1;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o0);
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i0 != i2) { block = 7; continue; }
                case 3:
                    iA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).mCurrentState;
                    if (iA2 == iA1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = i3;
                case 6:
                    return i1;
                case 7:
                    iA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).mCurrentState;
                    if (iA2 == i0) { block = 11; continue; }
                case 8:
                    if (iA2 != iA1) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i3;
                case 11:
                    return i1;
            }
        }
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$800(arg1);
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene.access$700(arg1);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).isInteractionEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o0);
                    i1 = -1;
                    if (i0 != i1) { block = 6; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).getCurrentState();
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).transitionToState(i0);
                    return;
                case 5:
                    o1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.$allocate();
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$800(o2);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o1).$init(o2, o3);
                    api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$102(o1, i0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o0);
                    api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$002(o1, i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).transitionToEnd();
                    return;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$800(o0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mCurrentTransition;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode;
                    i2 = i1 & 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 != 0) { block = 10; continue; }
                case 7:
                    i2 = i1 & 256;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = i3;
                    block = 11; continue;
                case 10:
                    i2 = i4;
                case 11:
                    i5 = i1 & 16;
                    if (i5 != 0) { block = 15; continue; }
                case 12:
                    i1 = i1 & 4096;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = i3;
                    block = 16; continue;
                case 15:
                    i1 = i4;
                case 16:
                    if (i2 == 0) { block = 24; continue; }
                case 17:
                    if (i1 == 0) { block = 24; continue; }
                case 18:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    o5 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$800(o5);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).mCurrentTransition;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    if (o5 == o6) { block = 20; continue; }
                case 19:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o6);
                case 20:
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).getCurrentState();
                    i6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).getEndState();
                    if (i5 == i6) { block = 25; continue; }
                case 21:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).getProgress());
                    i6 = 0x3f000000;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i5 <= 0) { block = 23; continue; }
                case 22:
                    block = 25; continue;
                case 23:
                    i1 = i3;
                case 24:
                    i3 = i2;
                case 25:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).isTransitionViable(o0, arg1);
                    if (i0 == 0) { block = 38; continue; }
                case 26:
                    if (i3 == 0) { block = 29; continue; }
                case 27:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode;
                    i0 = i0 & i4;
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).transitionToEnd();
                    block = 38; continue;
                case 29:
                    if (i1 == 0) { block = 32; continue; }
                case 30:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode;
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).transitionToStart();
                    block = 38; continue;
                case 32:
                    if (i3 == 0) { block = 35; continue; }
                case 33:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode;
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o0);
                    i0 = 0x3f800000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(i0));
                    block = 38; continue;
                case 35:
                    if (i1 == 0) { block = 38; continue; }
                case 36:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mMode;
                    i0 = i0 & 4096;
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(i0));
                case 38:
                    return;
            }
        }
    }

    /** removeOnClickListeners(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void removeOnClickListeners(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = " (*)  could not find id ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) self).mTargetId;
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "MotionScene";
                    api.io.sentry.android.core.w0.d(o0, arg1);
                    return;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    return;
            }
        }
    }
}
