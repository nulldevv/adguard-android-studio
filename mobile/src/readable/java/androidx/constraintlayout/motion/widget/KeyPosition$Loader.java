package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.R.styleable;
import io.sentry.android.core.w0;

/** KeyPosition.java */
class KeyPosition$Loader {
    private static final int CURVE_FIT = 4;
    private static final int DRAW_PATH = 5;
    private static final int FRAME_POSITION = 2;
    private static final int PATH_MOTION_ARC = 10;
    private static final int PERCENT_HEIGHT = 12;
    private static final int PERCENT_WIDTH = 11;
    private static final int PERCENT_X = 6;
    private static final int PERCENT_Y = 7;
    private static final int SIZE_PERCENT = 8;
    private static final int TARGET_ID = 1;
    private static final int TRANSITION_EASING = 3;
    private static final int TYPE = 9;
    private static SparseIntArray mAttrMap;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        mAttrMap = sparseIntArray;
        sparseIntArray.append(styleable.KeyPosition_motionTarget, 1);
        mAttrMap.append(styleable.KeyPosition_framePosition, 2);
        mAttrMap.append(styleable.KeyPosition_transitionEasing, 3);
        mAttrMap.append(styleable.KeyPosition_curveFit, 4);
        mAttrMap.append(styleable.KeyPosition_drawPath, 5);
        mAttrMap.append(styleable.KeyPosition_percentX, 6);
        mAttrMap.append(styleable.KeyPosition_percentY, 7);
        mAttrMap.append(styleable.KeyPosition_keyPositionType, 9);
        mAttrMap.append(styleable.KeyPosition_sizePercent, 8);
        mAttrMap.append(styleable.KeyPosition_percentWidth, 11);
        mAttrMap.append(styleable.KeyPosition_percentHeight, 12);
        mAttrMap.append(styleable.KeyPosition_pathMotionArc, 10);
    }

    private KeyPosition$Loader() {
    }

    public static void access$000(KeyPosition keyPosition, TypedArray typedArray) {
        read(keyPosition, typedArray);
    }

    private static void read(KeyPosition keyPosition, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            switch (mAttrMap.get(index2)) {
                case 1:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId = typedArray.getResourceId(index2, keyPosition.mTargetId);
                        keyPosition.mTargetId = resourceId;
                        if (resourceId == -1) {
                            keyPosition.mTargetString = typedArray.getString(index2);
                        }
                    } else if (typedArray.peekValue(index2).type == 3) {
                        keyPosition.mTargetString = typedArray.getString(index2);
                    } else {
                        keyPosition.mTargetId = typedArray.getResourceId(index2, keyPosition.mTargetId);
                    }
                    break;
                case 2:
                    keyPosition.mFramePosition = typedArray.getInt(index2, keyPosition.mFramePosition);
                    break;
                case 3:
                    if (typedArray.peekValue(index2).type == 3) {
                        keyPosition.mTransitionEasing = typedArray.getString(index2);
                    } else {
                        keyPosition.mTransitionEasing = Easing.NAMED_EASING[typedArray.getInteger(index2, 0)];
                    }
                    break;
                case 4:
                    keyPosition.mCurveFit = typedArray.getInteger(index2, keyPosition.mCurveFit);
                    break;
                case 5:
                    keyPosition.mDrawPath = typedArray.getInt(index2, keyPosition.mDrawPath);
                    break;
                case 6:
                    keyPosition.mPercentX = typedArray.getFloat(index2, keyPosition.mPercentX);
                    break;
                case 7:
                    keyPosition.mPercentY = typedArray.getFloat(index2, keyPosition.mPercentY);
                    break;
                case 8:
                    float amount = typedArray.getFloat(index2, keyPosition.mPercentHeight);
                    keyPosition.mPercentWidth = amount;
                    keyPosition.mPercentHeight = amount;
                    break;
                case 9:
                    keyPosition.mPositionType = typedArray.getInt(index2, keyPosition.mPositionType);
                    break;
                case 10:
                    keyPosition.mPathMotionArc = typedArray.getInt(index2, keyPosition.mPathMotionArc);
                    break;
                case 11:
                    keyPosition.mPercentWidth = typedArray.getFloat(index2, keyPosition.mPercentWidth);
                    break;
                case 12:
                    keyPosition.mPercentHeight = typedArray.getFloat(index2, keyPosition.mPercentHeight);
                    break;
                default:
                    StringBuilder builder = new StringBuilder();
                    builder.append("unused attribute 0x");
                    builder.append(Integer.toHexString(index2));
                    builder.append("   ");
                    builder.append(mAttrMap.get(index2));
                    w0.d("KeyPosition", builder.toString());
            }
        }

        if (keyPosition.mFramePosition == -1) {
            w0.d("KeyPosition", "no frame position");
        }
    }
}
