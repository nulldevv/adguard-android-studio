package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionPaths implements Comparable<MotionPaths> {
    static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    static final int PERPENDICULAR = 1;
    static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    static String[] names = {"position", "x", "y", "width", "height", "pathRotate"};
    LinkedHashMap<String, ConstraintAttribute> attributes;
    float height;
    int mAnimateCircleAngleTo;
    int mAnimateRelativeTo;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mRelativeAngle;
    MotionController mRelativeToController;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;

    /* JADX INFO: renamed from: x */
    float f7411x;

    /* JADX INFO: renamed from: y */
    float f7412y;
    int mDrawPath = 0;
    float mPathRotate = Float.NaN;
    float mProgress = Float.NaN;

    public MotionPaths() {
        int i9 = Key.UNSET;
        this.mPathMotionArc = i9;
        this.mAnimateRelativeTo = i9;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.attributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private boolean diff(float f9, float f10) {
        if (Float.isNaN(f9) || Float.isNaN(f10)) {
            return Float.isNaN(f9) != Float.isNaN(f10);
        }
        return Math.abs(f9 - f10) > 1.0E-6f;
    }

    private static final float xRotate(float f9, float f10, float f11, float f12, float f13, float f14) {
        return (((f13 - f11) * f10) - ((f14 - f12) * f9)) + f11;
    }

    private static final float yRotate(float f9, float f10, float f11, float f12, float f13, float f14) {
        return ((f13 - f11) * f9) + ((f14 - f12) * f10) + f12;
    }

    public void applyParameters(ConstraintSet.Constraint constraint) {
        this.mKeyFrameEasing = Easing.getInterpolator(constraint.motion.mTransitionEasing);
        ConstraintSet.Motion motion = constraint.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mAnimateCircleAngleTo = motion.mAnimateCircleAngleTo;
        this.mProgress = constraint.propertySet.mProgress;
        this.mRelativeAngle = constraint.layout.circleAngle;
        for (String str : constraint.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = constraint.mCustomConstraints.get(str);
            if (constraintAttribute != null && constraintAttribute.isContinuous()) {
                this.attributes.put(str, constraintAttribute);
            }
        }
    }

    public void configureRelativeTo(MotionController motionController) {
        motionController.getPos(this.mProgress);
    }

    public void different(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z9) {
        boolean zDiff = diff(this.f7411x, motionPaths.f7411x);
        boolean zDiff2 = diff(this.f7412y, motionPaths.f7412y);
        zArr[0] = zArr[0] | diff(this.position, motionPaths.position);
        boolean z10 = zDiff | zDiff2 | z9;
        zArr[1] = zArr[1] | z10;
        zArr[2] = z10 | zArr[2];
        zArr[3] = zArr[3] | diff(this.width, motionPaths.width);
        zArr[4] = diff(this.height, motionPaths.height) | zArr[4];
    }

    public void fillStandard(double[] dArr, int[] iArr) {
        float[] fArr = {this.position, this.f7411x, this.f7412y, this.width, this.height, this.mPathRotate};
        int i9 = 0;
        for (int i10 : iArr) {
            if (i10 < 6) {
                dArr[i9] = fArr[i10];
                i9++;
            }
        }
    }

    public void getBounds(int[] iArr, double[] dArr, float[] fArr, int i9) {
        float f9 = this.width;
        float f10 = this.height;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f11 = (float) dArr[i10];
            int i11 = iArr[i10];
            if (i11 == 3) {
                f9 = f11;
            } else if (i11 == 4) {
                f10 = f11;
            }
        }
        fArr[i9] = f9;
        fArr[i9 + 1] = f10;
    }

    public void getCenter(double d9, int[] iArr, double[] dArr, float[] fArr, int i9) {
        float fSin = this.f7411x;
        float fCos = this.f7412y;
        float f9 = this.width;
        float f10 = this.height;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f11 = (float) dArr[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f11;
            } else if (i11 == 2) {
                fCos = f11;
            } else if (i11 == 3) {
                f9 = f11;
            } else if (i11 == 4) {
                f10 = f11;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr2 = new float[2];
            motionController.getCenter(d9, fArr2, new float[2]);
            float f12 = fArr2[0];
            float f13 = fArr2[1];
            double d10 = f12;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) ((d10 + (Math.sin(d12) * d11)) - ((double) (f9 / 2.0f)));
            fCos = (float) ((((double) f13) - (d11 * Math.cos(d12))) - ((double) (f10 / 2.0f)));
        }
        fArr[i9] = fSin + (f9 / 2.0f) + 0.0f;
        fArr[i9 + 1] = fCos + (f10 / 2.0f) + 0.0f;
    }

    public void getCenterVelocity(double d9, int[] iArr, double[] dArr, float[] fArr, int i9) {
        float fSin = this.f7411x;
        float fCos = this.f7412y;
        float f9 = this.width;
        float f10 = this.height;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f11 = (float) dArr[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f11;
            } else if (i11 == 2) {
                fCos = f11;
            } else if (i11 == 3) {
                f9 = f11;
            } else if (i11 == 4) {
                f10 = f11;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr2 = new float[2];
            motionController.getCenter(d9, fArr2, new float[2]);
            float f12 = fArr2[0];
            float f13 = fArr2[1];
            double d10 = f12;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) ((d10 + (Math.sin(d12) * d11)) - ((double) (f9 / 2.0f)));
            fCos = (float) ((((double) f13) - (d11 * Math.cos(d12))) - ((double) (f10 / 2.0f)));
        }
        fArr[i9] = fSin + (f9 / 2.0f) + 0.0f;
        fArr[i9 + 1] = fCos + (f10 / 2.0f) + 0.0f;
    }

    public int getCustomData(String str, double[] dArr, int i9) {
        ConstraintAttribute constraintAttribute = this.attributes.get(str);
        int i10 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.numberOfInterpolatedValues() == 1) {
            dArr[i9] = constraintAttribute.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = constraintAttribute.numberOfInterpolatedValues();
        float[] fArr = new float[iNumberOfInterpolatedValues];
        constraintAttribute.getValuesToInterpolate(fArr);
        while (i10 < iNumberOfInterpolatedValues) {
            dArr[i9] = fArr[i10];
            i10++;
            i9++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int getCustomDataCount(String str) {
        ConstraintAttribute constraintAttribute = this.attributes.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.numberOfInterpolatedValues();
    }

    public void getRect(int[] iArr, double[] dArr, float[] fArr, int i9) {
        float f9 = this.f7411x;
        float fCos = this.f7412y;
        float f10 = this.width;
        float f11 = this.height;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f12 = (float) dArr[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f9 = f12;
            } else if (i11 == 2) {
                fCos = f12;
            } else if (i11 == 3) {
                f10 = f12;
            } else if (i11 == 4) {
                f11 = f12;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float centerX = motionController.getCenterX();
            float centerY = this.mRelativeToController.getCenterY();
            double d9 = f9;
            double d10 = fCos;
            float fSin = (float) ((((double) centerX) + (Math.sin(d10) * d9)) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) centerY) - (d9 * Math.cos(d10))) - ((double) (f11 / 2.0f)));
            f9 = fSin;
        }
        float f13 = f10 + f9;
        float f14 = f11 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i9] = f9 + 0.0f;
        fArr[i9 + 1] = fCos + 0.0f;
        fArr[i9 + 2] = f13 + 0.0f;
        fArr[i9 + 3] = fCos + 0.0f;
        fArr[i9 + 4] = f13 + 0.0f;
        fArr[i9 + 5] = f14 + 0.0f;
        fArr[i9 + 6] = f9 + 0.0f;
        fArr[i9 + 7] = f14 + 0.0f;
    }

    public boolean hasCustomData(String str) {
        return this.attributes.containsKey(str);
    }

    public void initCartesian(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f9 = keyPosition.mFramePosition / 100.0f;
        this.time = f9;
        this.mDrawPath = keyPosition.mDrawPath;
        float f10 = Float.isNaN(keyPosition.mPercentWidth) ? f9 : keyPosition.mPercentWidth;
        float f11 = Float.isNaN(keyPosition.mPercentHeight) ? f9 : keyPosition.mPercentHeight;
        float f12 = motionPaths2.width;
        float f13 = motionPaths.width;
        float f14 = motionPaths2.height;
        float f15 = motionPaths.height;
        this.position = this.time;
        float f16 = motionPaths.f7411x;
        float f17 = motionPaths.f7412y;
        float f18 = (motionPaths2.f7411x + (f12 / 2.0f)) - ((f13 / 2.0f) + f16);
        float f19 = (motionPaths2.f7412y + (f14 / 2.0f)) - (f17 + (f15 / 2.0f));
        float f20 = (f12 - f13) * f10;
        float f21 = f20 / 2.0f;
        this.f7411x = (int) ((f16 + (f18 * f9)) - f21);
        float f22 = (f14 - f15) * f11;
        float f23 = f22 / 2.0f;
        this.f7412y = (int) ((f17 + (f19 * f9)) - f23);
        this.width = (int) (f13 + f20);
        this.height = (int) (f15 + f22);
        float f24 = Float.isNaN(keyPosition.mPercentX) ? f9 : keyPosition.mPercentX;
        float f25 = Float.isNaN(keyPosition.mAltPercentY) ? 0.0f : keyPosition.mAltPercentY;
        if (!Float.isNaN(keyPosition.mPercentY)) {
            f9 = keyPosition.mPercentY;
        }
        float f26 = Float.isNaN(keyPosition.mAltPercentX) ? 0.0f : keyPosition.mAltPercentX;
        this.mMode = 0;
        this.f7411x = (int) (((motionPaths.f7411x + (f24 * f18)) + (f26 * f19)) - f21);
        this.f7412y = (int) (((motionPaths.f7412y + (f18 * f25)) + (f19 * f9)) - f23);
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void initPath(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f9 = keyPosition.mFramePosition / 100.0f;
        this.time = f9;
        this.mDrawPath = keyPosition.mDrawPath;
        float f10 = Float.isNaN(keyPosition.mPercentWidth) ? f9 : keyPosition.mPercentWidth;
        float f11 = Float.isNaN(keyPosition.mPercentHeight) ? f9 : keyPosition.mPercentHeight;
        float f12 = motionPaths2.width - motionPaths.width;
        float f13 = motionPaths2.height - motionPaths.height;
        this.position = this.time;
        if (!Float.isNaN(keyPosition.mPercentX)) {
            f9 = keyPosition.mPercentX;
        }
        float f14 = motionPaths.f7411x;
        float f15 = motionPaths.width;
        float f16 = motionPaths.f7412y;
        float f17 = motionPaths.height;
        float f18 = (motionPaths2.f7411x + (motionPaths2.width / 2.0f)) - ((f15 / 2.0f) + f14);
        float f19 = (motionPaths2.f7412y + (motionPaths2.height / 2.0f)) - ((f17 / 2.0f) + f16);
        float f20 = f18 * f9;
        float f21 = f12 * f10;
        float f22 = f21 / 2.0f;
        this.f7411x = (int) ((f14 + f20) - f22);
        float f23 = f9 * f19;
        float f24 = f13 * f11;
        float f25 = f24 / 2.0f;
        this.f7412y = (int) ((f16 + f23) - f25);
        this.width = (int) (f15 + f21);
        this.height = (int) (f17 + f24);
        float f26 = Float.isNaN(keyPosition.mPercentY) ? 0.0f : keyPosition.mPercentY;
        this.mMode = 1;
        float f27 = (int) ((motionPaths.f7411x + f20) - f22);
        float f28 = (int) ((motionPaths.f7412y + f23) - f25);
        this.f7411x = f27 + ((-f19) * f26);
        this.f7412y = f28 + (f18 * f26);
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void initPolar(int i9, int i10, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float fMin;
        float f9;
        float f10 = keyPosition.mFramePosition / 100.0f;
        this.time = f10;
        this.mDrawPath = keyPosition.mDrawPath;
        this.mMode = keyPosition.mPositionType;
        float f11 = Float.isNaN(keyPosition.mPercentWidth) ? f10 : keyPosition.mPercentWidth;
        float f12 = Float.isNaN(keyPosition.mPercentHeight) ? f10 : keyPosition.mPercentHeight;
        float f13 = motionPaths2.width;
        float f14 = motionPaths.width;
        float f15 = motionPaths2.height;
        float f16 = motionPaths.height;
        this.position = this.time;
        this.width = (int) (f14 + ((f13 - f14) * f11));
        this.height = (int) (f16 + ((f15 - f16) * f12));
        int i11 = keyPosition.mPositionType;
        if (i11 == 1) {
            float f17 = Float.isNaN(keyPosition.mPercentX) ? f10 : keyPosition.mPercentX;
            float f18 = motionPaths2.f7411x;
            float f19 = motionPaths.f7411x;
            this.f7411x = (f17 * (f18 - f19)) + f19;
            if (!Float.isNaN(keyPosition.mPercentY)) {
                f10 = keyPosition.mPercentY;
            }
            float f20 = motionPaths2.f7412y;
            float f21 = motionPaths.f7412y;
            this.f7412y = (f10 * (f20 - f21)) + f21;
        } else if (i11 != 2) {
            float f22 = Float.isNaN(keyPosition.mPercentX) ? f10 : keyPosition.mPercentX;
            float f23 = motionPaths2.f7411x;
            float f24 = motionPaths.f7411x;
            this.f7411x = (f22 * (f23 - f24)) + f24;
            if (!Float.isNaN(keyPosition.mPercentY)) {
                f10 = keyPosition.mPercentY;
            }
            float f25 = motionPaths2.f7412y;
            float f26 = motionPaths.f7412y;
            this.f7412y = (f10 * (f25 - f26)) + f26;
        } else {
            if (Float.isNaN(keyPosition.mPercentX)) {
                float f27 = motionPaths2.f7411x;
                float f28 = motionPaths.f7411x;
                fMin = ((f27 - f28) * f10) + f28;
            } else {
                fMin = Math.min(f12, f11) * keyPosition.mPercentX;
            }
            this.f7411x = fMin;
            if (Float.isNaN(keyPosition.mPercentY)) {
                float f29 = motionPaths2.f7412y;
                float f30 = motionPaths.f7412y;
                f9 = (f10 * (f29 - f30)) + f30;
            } else {
                f9 = keyPosition.mPercentY;
            }
            this.f7412y = f9;
        }
        this.mAnimateRelativeTo = motionPaths.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void initScreen(int i9, int i10, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f9 = keyPosition.mFramePosition / 100.0f;
        this.time = f9;
        this.mDrawPath = keyPosition.mDrawPath;
        float f10 = Float.isNaN(keyPosition.mPercentWidth) ? f9 : keyPosition.mPercentWidth;
        float f11 = Float.isNaN(keyPosition.mPercentHeight) ? f9 : keyPosition.mPercentHeight;
        float f12 = motionPaths2.width;
        float f13 = motionPaths.width;
        float f14 = motionPaths2.height;
        float f15 = motionPaths.height;
        this.position = this.time;
        float f16 = motionPaths.f7411x;
        float f17 = motionPaths.f7412y;
        float f18 = motionPaths2.f7411x + (f12 / 2.0f);
        float f19 = motionPaths2.f7412y + (f14 / 2.0f);
        float f20 = (f12 - f13) * f10;
        this.f7411x = (int) ((f16 + ((f18 - ((f13 / 2.0f) + f16)) * f9)) - (f20 / 2.0f));
        float f21 = (f14 - f15) * f11;
        this.f7412y = (int) ((f17 + ((f19 - (f17 + (f15 / 2.0f))) * f9)) - (f21 / 2.0f));
        this.width = (int) (f13 + f20);
        this.height = (int) (f15 + f21);
        this.mMode = 2;
        if (!Float.isNaN(keyPosition.mPercentX)) {
            this.f7411x = (int) (keyPosition.mPercentX * ((int) (i9 - this.width)));
        }
        if (!Float.isNaN(keyPosition.mPercentY)) {
            this.f7412y = (int) (keyPosition.mPercentY * ((int) (i10 - this.height)));
        }
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void setBounds(float f9, float f10, float f11, float f12) {
        this.f7411x = f9;
        this.f7412y = f10;
        this.width = f11;
        this.height = f12;
    }

    public void setDpDt(float f9, float f10, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            float f15 = (float) dArr[i9];
            double d9 = dArr2[i9];
            int i10 = iArr[i9];
            if (i10 == 1) {
                f11 = f15;
            } else if (i10 == 2) {
                f13 = f15;
            } else if (i10 == 3) {
                f12 = f15;
            } else if (i10 == 4) {
                f14 = f15;
            }
        }
        float f16 = f11 - ((0.0f * f12) / 2.0f);
        float f17 = f13 - ((0.0f * f14) / 2.0f);
        fArr[0] = (f16 * (1.0f - f9)) + (((f12 * 1.0f) + f16) * f9) + 0.0f;
        fArr[1] = (f17 * (1.0f - f10)) + (((f14 * 1.0f) + f17) * f10) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setView(float f9, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f10;
        float f11;
        float f12;
        float f13 = this.f7411x;
        float f14 = this.f7412y;
        float f15 = this.width;
        float f16 = this.height;
        if (iArr.length != 0 && this.mTempValue.length <= iArr[iArr.length - 1]) {
            int i9 = iArr[iArr.length - 1] + 1;
            this.mTempValue = new double[i9];
            this.mTempDelta = new double[i9];
        }
        Arrays.fill(this.mTempValue, Double.NaN);
        for (int i10 = 0; i10 < iArr.length; i10++) {
            double[] dArr4 = this.mTempValue;
            int i11 = iArr[i10];
            dArr4[i11] = dArr[i10];
            this.mTempDelta[i11] = dArr2[i10];
        }
        float f17 = Float.NaN;
        int i12 = 0;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        while (true) {
            double[] dArr5 = this.mTempValue;
            if (i12 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i12]) && (dArr3 == null || dArr3[i12] == 0.0d)) {
                f12 = f17;
            } else {
                double d9 = dArr3 != null ? dArr3[i12] : 0.0d;
                if (!Double.isNaN(this.mTempValue[i12])) {
                    d9 = this.mTempValue[i12] + d9;
                }
                f12 = f17;
                float f22 = (float) d9;
                float f23 = (float) this.mTempDelta[i12];
                if (i12 == 1) {
                    f17 = f12;
                    f13 = f22;
                    f18 = f23;
                } else if (i12 == 2) {
                    f17 = f12;
                    f14 = f22;
                    f19 = f23;
                } else if (i12 == 3) {
                    f17 = f12;
                    f15 = f22;
                    f20 = f23;
                } else if (i12 == 4) {
                    f17 = f12;
                    f16 = f22;
                    f21 = f23;
                } else if (i12 == 5) {
                    f17 = f22;
                }
                i12++;
            }
            f17 = f12;
            i12++;
        }
        float f24 = f17;
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motionController.getCenter(f9, fArr, fArr2);
            float f25 = fArr[0];
            float f26 = fArr[1];
            float f27 = fArr2[0];
            float f28 = fArr2[1];
            double d10 = f13;
            double d11 = f14;
            float fSin = (float) ((((double) f25) + (Math.sin(d11) * d10)) - ((double) (f15 / 2.0f)));
            float fCos = (float) ((((double) f26) - (Math.cos(d11) * d10)) - ((double) (f16 / 2.0f)));
            double d12 = f18;
            f10 = f15;
            f11 = f16;
            double d13 = f19;
            float fSin2 = (float) (((double) f27) + (Math.sin(d11) * d12) + (Math.cos(d11) * d10 * d13));
            float fCos2 = (float) ((((double) f28) - (d12 * Math.cos(d11))) + (d10 * Math.sin(d11) * d13));
            if (dArr2.length >= 2) {
                dArr2[0] = fSin2;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f24)) {
                view.setRotation((float) (((double) f24) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f13 = fSin;
            f14 = fCos;
        } else {
            f10 = f15;
            f11 = f16;
            if (!Float.isNaN(f24)) {
                view.setRotation((float) (((double) 0.0f) + ((double) f24) + Math.toDegrees(Math.atan2(f19 + (f21 / 2.0f), f18 + (f20 / 2.0f)))));
            }
        }
        if (view instanceof FloatLayout) {
            ((FloatLayout) view).layout(f13, f14, f13 + f10, f14 + f11);
            return;
        }
        float f29 = f13 + 0.5f;
        int i13 = (int) f29;
        float f30 = f14 + 0.5f;
        int i14 = (int) f30;
        int i15 = (int) (f29 + f10);
        int i16 = (int) (f30 + f11);
        int i17 = i15 - i13;
        int i18 = i16 - i14;
        if (i17 != view.getMeasuredWidth() || i18 != view.getMeasuredHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i17, BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(i18, BasicMeasure.EXACTLY));
        }
        view.layout(i13, i14, i15, i16);
    }

    public void setupRelative(MotionController motionController, MotionPaths motionPaths) {
        double d9 = ((this.f7411x + (this.width / 2.0f)) - motionPaths.f7411x) - (motionPaths.width / 2.0f);
        double d10 = ((this.f7412y + (this.height / 2.0f)) - motionPaths.f7412y) - (motionPaths.height / 2.0f);
        this.mRelativeToController = motionController;
        this.f7411x = (float) Math.hypot(d10, d9);
        if (Float.isNaN(this.mRelativeAngle)) {
            this.f7412y = (float) (Math.atan2(d10, d9) + 1.5707963267948966d);
        } else {
            this.f7412y = (float) Math.toRadians(this.mRelativeAngle);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull MotionPaths motionPaths) {
        return Float.compare(this.position, motionPaths.position);
    }

    public MotionPaths(int i9, int i10, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        int i11 = Key.UNSET;
        this.mPathMotionArc = i11;
        this.mAnimateRelativeTo = i11;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.attributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        if (motionPaths.mAnimateRelativeTo != Key.UNSET) {
            initPolar(i9, i10, keyPosition, motionPaths, motionPaths2);
            return;
        }
        int i12 = keyPosition.mPositionType;
        if (i12 == 1) {
            initPath(keyPosition, motionPaths, motionPaths2);
        } else if (i12 != 2) {
            initCartesian(keyPosition, motionPaths, motionPaths2);
        } else {
            initScreen(i9, i10, keyPosition, motionPaths, motionPaths2);
        }
    }

    public void getCenter(double d9, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f9 = this.f7411x;
        float f10 = this.f7412y;
        float f11 = this.width;
        float f12 = this.height;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            float f17 = (float) dArr[i9];
            float f18 = (float) dArr2[i9];
            int i10 = iArr[i9];
            if (i10 == 1) {
                f9 = f17;
                f13 = f18;
            } else if (i10 == 2) {
                f10 = f17;
                f15 = f18;
            } else if (i10 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i10 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = 2.0f;
        float f20 = (f14 / 2.0f) + f13;
        float fCos = (f16 / 2.0f) + f15;
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motionController.getCenter(d9, fArr3, fArr4);
            float f21 = fArr3[0];
            float f22 = fArr3[1];
            float f23 = fArr4[0];
            float f24 = fArr4[1];
            double d10 = f9;
            double d11 = f10;
            float fSin = (float) ((((double) f21) + (Math.sin(d11) * d10)) - ((double) (f11 / 2.0f)));
            float fCos2 = (float) ((((double) f22) - (d10 * Math.cos(d11))) - ((double) (f12 / 2.0f)));
            double d12 = f13;
            double d13 = f15;
            float fSin2 = (float) (((double) f23) + (Math.sin(d11) * d12) + (Math.cos(d11) * d13));
            fCos = (float) ((((double) f24) - (d12 * Math.cos(d11))) + (Math.sin(d11) * d13));
            f20 = fSin2;
            f9 = fSin;
            f10 = fCos2;
            f19 = 2.0f;
        }
        fArr[0] = f9 + (f11 / f19) + 0.0f;
        fArr[1] = f10 + (f12 / f19) + 0.0f;
        fArr2[0] = f20;
        fArr2[1] = fCos;
    }
}
