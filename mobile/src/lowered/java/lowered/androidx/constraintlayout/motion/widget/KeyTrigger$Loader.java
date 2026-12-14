package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.KeyTrigger$Loader */
public final class KeyTrigger$Loader {
    public static final int COLLISION = 9;
    public static final int CROSS = 4;
    public static final int FRAME_POS = 8;
    public static final int NEGATIVE_CROSS = 1;
    public static final int POSITIVE_CROSS = 2;
    public static final int POST_LAYOUT = 10;
    public static final int TARGET_ID = 7;
    public static final int TRIGGER_ID = 6;
    public static final int TRIGGER_RECEIVER = 11;
    public static final int TRIGGER_SLACK = 5;
    public static final int VT_CROSS = 12;
    public static final int VT_NEGATIVE_CROSS = 13;
    public static final int VT_POSITIVE_CROSS = 14;
    /** Landroid/util/SparseIntArray; */
    public static Object mAttrMap;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap = o0;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_framePosition;
        i2 = 8;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_onCross;
        i2 = 4;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_onNegativeCross;
        i2 = 1;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_onPositiveCross;
        i2 = 2;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_motionTarget;
        i2 = 7;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_triggerId;
        i2 = 6;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_triggerSlack;
        i2 = 5;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_motion_triggerOnCollision;
        i2 = 9;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_motion_postLayoutCollision;
        i2 = 10;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_triggerReceiver;
        i2 = 11;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_viewTransitionOnCross;
        i2 = 12;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_viewTransitionOnNegativeCross;
        i2 = 13;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger_viewTransitionOnPositiveCross;
        i2 = 14;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** read(Landroidx/constraintlayout/motion/widget/KeyTrigger;Landroid/content/res/TypedArray;Landroid/content/Context;)V */
    public static void read(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA2) { block = 23; continue; }
                case 2:
                    i1 = ((api.android.content.res.TypedArray) arg2).getIndex(i0);
                    o2 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
                    i2 = ((api.android.util.SparseIntArray) o2).get(i1);
                    switch (i2) {
                        case 1: block = 21; continue;
                        case 2: block = 20; continue;
                        case 3: block = 3; continue;
                        case 4: block = 19; continue;
                        case 5: block = 18; continue;
                        case 6: block = 17; continue;
                        case 7: block = 11; continue;
                        case 8: block = 10; continue;
                        case 9: block = 9; continue;
                        case 10: block = 8; continue;
                        case 11: block = 7; continue;
                        case 12: block = 6; continue;
                        case 13: block = 5; continue;
                        case 14: block = 4; continue;
                    }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "unused attribute 0x";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "   ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.mAttrMap;
                    i1 = ((api.android.util.SparseIntArray) o3).get(i1);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "KeyTrigger";
                    api.io.sentry.android.core.w0.d(o2, o1);
                    block = 22; continue;
                case 4:
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mViewTransitionOnPositiveCross;
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mViewTransitionOnPositiveCross = i1;
                    block = 22; continue;
                case 5:
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mViewTransitionOnNegativeCross;
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mViewTransitionOnNegativeCross = i1;
                    block = 22; continue;
                case 6:
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mViewTransitionOnCross;
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mViewTransitionOnCross = i1;
                    block = 22; continue;
                case 7:
                    i2 = api.androidx.constraintlayout.motion.widget.KeyTrigger.access$700(arg1);
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$702(arg1, i1);
                    block = 22; continue;
                case 8:
                    i2 = api.androidx.constraintlayout.motion.widget.KeyTrigger.access$600(arg1);
                    i1 = ((api.android.content.res.TypedArray) arg2).getBoolean(i1, i2);
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$602(arg1, i1);
                    block = 22; continue;
                case 9:
                    i2 = api.androidx.constraintlayout.motion.widget.KeyTrigger.access$500(arg1);
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$502(arg1, i1);
                    block = 22; continue;
                case 10:
                    i2 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mFramePosition;
                    i1 = ((api.android.content.res.TypedArray) arg2).getInteger(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mFramePosition = i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x3f000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$002(arg1, Float.intBitsToFloat(i1));
                    block = 22; continue;
                case 11:
                    i2 = api.androidx.constraintlayout.motion.widget.MotionLayout.IS_IN_EDIT_MODE;
                    if (i2 == 0) { block = 14; continue; }
                case 12:
                    i2 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
                    i2 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId = i2;
                    i3 = -1;
                    if (i2 != i3) { block = 22; continue; }
                case 13:
                    o1 = ((api.android.content.res.TypedArray) arg2).getString(i1);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetString = o1;
                    block = 22; continue;
                case 14:
                    o2 = ((api.android.content.res.TypedArray) arg2).peekValue(i1);
                    i2 = ((api.android.util.TypedValue) o2).type;
                    i3 = 3;
                    if (i2 != i3) { block = 16; continue; }
                case 15:
                    o1 = ((api.android.content.res.TypedArray) arg2).getString(i1);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetString = o1;
                    block = 22; continue;
                case 16:
                    i2 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId = i1;
                    block = 22; continue;
                case 17:
                    i2 = api.androidx.constraintlayout.motion.widget.KeyTrigger.access$400(arg1);
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i2);
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$402(arg1, i1);
                    block = 22; continue;
                case 18:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerSlack);
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i1, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerSlack = Float.intBitsToFloat(i1);
                    block = 22; continue;
                case 19:
                    o1 = ((api.android.content.res.TypedArray) arg2).getString(i1);
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$302(arg1, o1);
                    block = 22; continue;
                case 20:
                    o1 = ((api.android.content.res.TypedArray) arg2).getString(i1);
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$202(arg1, o1);
                    block = 22; continue;
                case 21:
                    o1 = ((api.android.content.res.TypedArray) arg2).getString(i1);
                    api.androidx.constraintlayout.motion.widget.KeyTrigger.access$102(arg1, o1);
                case 22:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 23:
                    return;
            }
        }
    }
}
