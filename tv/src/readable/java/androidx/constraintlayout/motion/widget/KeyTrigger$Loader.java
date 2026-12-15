package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R.styleable;
import io.sentry.android.core.w0;

/** KeyTrigger.java */
class KeyTrigger$Loader {
    private static final int COLLISION = 9;
    private static final int CROSS = 4;
    private static final int FRAME_POS = 8;
    private static final int NEGATIVE_CROSS = 1;
    private static final int POSITIVE_CROSS = 2;
    private static final int POST_LAYOUT = 10;
    private static final int TARGET_ID = 7;
    private static final int TRIGGER_ID = 6;
    private static final int TRIGGER_RECEIVER = 11;
    private static final int TRIGGER_SLACK = 5;
    private static final int VT_CROSS = 12;
    private static final int VT_NEGATIVE_CROSS = 13;
    private static final int VT_POSITIVE_CROSS = 14;
    private static SparseIntArray mAttrMap;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        mAttrMap = sparseIntArray;
        sparseIntArray.append(styleable.KeyTrigger_framePosition, 8);
        mAttrMap.append(styleable.KeyTrigger_onCross, 4);
        mAttrMap.append(styleable.KeyTrigger_onNegativeCross, 1);
        mAttrMap.append(styleable.KeyTrigger_onPositiveCross, 2);
        mAttrMap.append(styleable.KeyTrigger_motionTarget, 7);
        mAttrMap.append(styleable.KeyTrigger_triggerId, 6);
        mAttrMap.append(styleable.KeyTrigger_triggerSlack, 5);
        mAttrMap.append(styleable.KeyTrigger_motion_triggerOnCollision, 9);
        mAttrMap.append(styleable.KeyTrigger_motion_postLayoutCollision, 10);
        mAttrMap.append(styleable.KeyTrigger_triggerReceiver, 11);
        mAttrMap.append(styleable.KeyTrigger_viewTransitionOnCross, 12);
        mAttrMap.append(styleable.KeyTrigger_viewTransitionOnNegativeCross, 13);
        mAttrMap.append(styleable.KeyTrigger_viewTransitionOnPositiveCross, 14);
    }

    private KeyTrigger$Loader() {
    }

    public static void read(KeyTrigger keyTrigger, TypedArray typedArray, Context context) {
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            switch (mAttrMap.get(index2)) {
                case 1:
                    KeyTrigger.access$102(keyTrigger, typedArray.getString(index2));
                    break;
                case 2:
                    KeyTrigger.access$202(keyTrigger, typedArray.getString(index2));
                    break;
                case 3:
                default:
                    StringBuilder builder = new StringBuilder();
                    builder.append("unused attribute 0x");
                    builder.append(Integer.toHexString(index2));
                    builder.append("   ");
                    builder.append(mAttrMap.get(index2));
                    w0.d("KeyTrigger", builder.toString());
                    break;
                case 4:
                    KeyTrigger.access$302(keyTrigger, typedArray.getString(index2));
                    break;
                case 5:
                    keyTrigger.mTriggerSlack = typedArray.getFloat(index2, keyTrigger.mTriggerSlack);
                    break;
                case 6:
                    KeyTrigger.access$402(keyTrigger, typedArray.getResourceId(index2, KeyTrigger.access$400(keyTrigger)));
                    break;
                case 7:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId = typedArray.getResourceId(index2, keyTrigger.mTargetId);
                        keyTrigger.mTargetId = resourceId;
                        if (resourceId == -1) {
                            keyTrigger.mTargetString = typedArray.getString(index2);
                        }
                    } else if (typedArray.peekValue(index2).type == 3) {
                        keyTrigger.mTargetString = typedArray.getString(index2);
                    } else {
                        keyTrigger.mTargetId = typedArray.getResourceId(index2, keyTrigger.mTargetId);
                    }
                    break;
                case 8:
                    int integer = typedArray.getInteger(index2, keyTrigger.mFramePosition);
                    keyTrigger.mFramePosition = integer;
                    KeyTrigger.access$002(keyTrigger, (integer + 0.5F) / 100.0F);
                    break;
                case 9:
                    KeyTrigger.access$502(keyTrigger, typedArray.getResourceId(index2, KeyTrigger.access$500(keyTrigger)));
                    break;
                case 10:
                    KeyTrigger.access$602(keyTrigger, typedArray.getBoolean(index2, KeyTrigger.access$600(keyTrigger)));
                    break;
                case 11:
                    KeyTrigger.access$702(keyTrigger, typedArray.getResourceId(index2, KeyTrigger.access$700(keyTrigger)));
                    break;
                case 12:
                    keyTrigger.mViewTransitionOnCross = typedArray.getResourceId(index2, keyTrigger.mViewTransitionOnCross);
                    break;
                case 13:
                    keyTrigger.mViewTransitionOnNegativeCross = typedArray.getResourceId(index2, keyTrigger.mViewTransitionOnNegativeCross);
                    break;
                case 14:
                    keyTrigger.mViewTransitionOnPositiveCross = typedArray.getResourceId(index2, keyTrigger.mViewTransitionOnPositiveCross);
            }
        }
    }
}
