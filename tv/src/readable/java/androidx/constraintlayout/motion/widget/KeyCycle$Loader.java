package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R.styleable;
import io.sentry.android.core.w0;

/** KeyCycle.java */
class KeyCycle$Loader {
    private static final int ANDROID_ALPHA = 9;
    private static final int ANDROID_ELEVATION = 10;
    private static final int ANDROID_ROTATION = 11;
    private static final int ANDROID_ROTATION_X = 12;
    private static final int ANDROID_ROTATION_Y = 13;
    private static final int ANDROID_SCALE_X = 15;
    private static final int ANDROID_SCALE_Y = 16;
    private static final int ANDROID_TRANSLATION_X = 17;
    private static final int ANDROID_TRANSLATION_Y = 18;
    private static final int ANDROID_TRANSLATION_Z = 19;
    private static final int CURVE_FIT = 4;
    private static final int FRAME_POSITION = 2;
    private static final int PROGRESS = 20;
    private static final int TARGET_ID = 1;
    private static final int TRANSITION_EASING = 3;
    private static final int TRANSITION_PATH_ROTATE = 14;
    private static final int WAVE_OFFSET = 7;
    private static final int WAVE_PERIOD = 6;
    private static final int WAVE_PHASE = 21;
    private static final int WAVE_SHAPE = 5;
    private static final int WAVE_VARIES_BY = 8;
    private static SparseIntArray mAttrMap;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        mAttrMap = sparseIntArray;
        sparseIntArray.append(styleable.KeyCycle_motionTarget, 1);
        mAttrMap.append(styleable.KeyCycle_framePosition, 2);
        mAttrMap.append(styleable.KeyCycle_transitionEasing, 3);
        mAttrMap.append(styleable.KeyCycle_curveFit, 4);
        mAttrMap.append(styleable.KeyCycle_waveShape, 5);
        mAttrMap.append(styleable.KeyCycle_wavePeriod, 6);
        mAttrMap.append(styleable.KeyCycle_waveOffset, 7);
        mAttrMap.append(styleable.KeyCycle_waveVariesBy, 8);
        mAttrMap.append(styleable.KeyCycle_android_alpha, 9);
        mAttrMap.append(styleable.KeyCycle_android_elevation, 10);
        mAttrMap.append(styleable.KeyCycle_android_rotation, 11);
        mAttrMap.append(styleable.KeyCycle_android_rotationX, 12);
        mAttrMap.append(styleable.KeyCycle_android_rotationY, 13);
        mAttrMap.append(styleable.KeyCycle_transitionPathRotate, 14);
        mAttrMap.append(styleable.KeyCycle_android_scaleX, 15);
        mAttrMap.append(styleable.KeyCycle_android_scaleY, 16);
        mAttrMap.append(styleable.KeyCycle_android_translationX, 17);
        mAttrMap.append(styleable.KeyCycle_android_translationY, 18);
        mAttrMap.append(styleable.KeyCycle_android_translationZ, 19);
        mAttrMap.append(styleable.KeyCycle_motionProgress, 20);
        mAttrMap.append(styleable.KeyCycle_wavePhase, 21);
    }

    private KeyCycle$Loader() {
    }

    public static void access$000(KeyCycle keyCycle, TypedArray typedArray) {
        read(keyCycle, typedArray);
    }

    private static void read(KeyCycle keyCycle, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            switch (mAttrMap.get(index2)) {
                case 1:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId = typedArray.getResourceId(index2, keyCycle.mTargetId);
                        keyCycle.mTargetId = resourceId;
                        if (resourceId == -1) {
                            keyCycle.mTargetString = typedArray.getString(index2);
                        }
                    } else if (typedArray.peekValue(index2).type == 3) {
                        keyCycle.mTargetString = typedArray.getString(index2);
                    } else {
                        keyCycle.mTargetId = typedArray.getResourceId(index2, keyCycle.mTargetId);
                    }
                    break;
                case 2:
                    keyCycle.mFramePosition = typedArray.getInt(index2, keyCycle.mFramePosition);
                    break;
                case 3:
                    KeyCycle.access$102(keyCycle, typedArray.getString(index2));
                    break;
                case 4:
                    KeyCycle.access$202(keyCycle, typedArray.getInteger(index2, KeyCycle.access$200(keyCycle)));
                    break;
                case 5:
                    if (typedArray.peekValue(index2).type == 3) {
                        KeyCycle.access$302(keyCycle, typedArray.getString(index2));
                        KeyCycle.access$402(keyCycle, 7);
                    } else {
                        KeyCycle.access$402(keyCycle, typedArray.getInt(index2, KeyCycle.access$400(keyCycle)));
                    }
                    break;
                case 6:
                    KeyCycle.access$502(keyCycle, typedArray.getFloat(index2, KeyCycle.access$500(keyCycle)));
                    break;
                case 7:
                    if (typedArray.peekValue(index2).type == 5) {
                        KeyCycle.access$602(keyCycle, typedArray.getDimension(index2, KeyCycle.access$600(keyCycle)));
                    } else {
                        KeyCycle.access$602(keyCycle, typedArray.getFloat(index2, KeyCycle.access$600(keyCycle)));
                    }
                    break;
                case 8:
                    KeyCycle.access$702(keyCycle, typedArray.getInt(index2, KeyCycle.access$700(keyCycle)));
                    break;
                case 9:
                    KeyCycle.access$802(keyCycle, typedArray.getFloat(index2, KeyCycle.access$800(keyCycle)));
                    break;
                case 10:
                    KeyCycle.access$902(keyCycle, typedArray.getDimension(index2, KeyCycle.access$900(keyCycle)));
                    break;
                case 11:
                    KeyCycle.access$1002(keyCycle, typedArray.getFloat(index2, KeyCycle.access$1000(keyCycle)));
                    break;
                case 12:
                    KeyCycle.access$1102(keyCycle, typedArray.getFloat(index2, KeyCycle.access$1100(keyCycle)));
                    break;
                case 13:
                    KeyCycle.access$1202(keyCycle, typedArray.getFloat(index2, KeyCycle.access$1200(keyCycle)));
                    break;
                case 14:
                    KeyCycle.access$1302(keyCycle, typedArray.getFloat(index2, KeyCycle.access$1300(keyCycle)));
                    break;
                case 15:
                    KeyCycle.access$1402(keyCycle, typedArray.getFloat(index2, KeyCycle.access$1400(keyCycle)));
                    break;
                case 16:
                    KeyCycle.access$1502(keyCycle, typedArray.getFloat(index2, KeyCycle.access$1500(keyCycle)));
                    break;
                case 17:
                    KeyCycle.access$1602(keyCycle, typedArray.getDimension(index2, KeyCycle.access$1600(keyCycle)));
                    break;
                case 18:
                    KeyCycle.access$1702(keyCycle, typedArray.getDimension(index2, KeyCycle.access$1700(keyCycle)));
                    break;
                case 19:
                    KeyCycle.access$1802(keyCycle, typedArray.getDimension(index2, KeyCycle.access$1800(keyCycle)));
                    break;
                case 20:
                    KeyCycle.access$1902(keyCycle, typedArray.getFloat(index2, KeyCycle.access$1900(keyCycle)));
                    break;
                case 21:
                    KeyCycle.access$2002(keyCycle, typedArray.getFloat(index2, KeyCycle.access$2000(keyCycle)) / 360.0F);
                    break;
                default:
                    StringBuilder builder = new StringBuilder();
                    builder.append("unused attribute 0x");
                    builder.append(Integer.toHexString(index2));
                    builder.append("   ");
                    builder.append(mAttrMap.get(index2));
                    w0.d("KeyCycle", builder.toString());
            }
        }
    }
}
