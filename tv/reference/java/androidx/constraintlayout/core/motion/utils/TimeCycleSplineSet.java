package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public abstract class TimeCycleSplineSet {
    protected static final int CURVE_OFFSET = 2;
    protected static final int CURVE_PERIOD = 1;
    protected static final int CURVE_VALUE = 0;
    private static final String TAG = "SplineSet";
    protected static float VAL_2PI = 6.2831855f;
    protected int count;
    protected long last_time;
    protected CurveFit mCurveFit;
    protected String mType;
    protected int mWaveShape = 0;
    protected int[] mTimePoints = new int[10];
    protected float[][] mValues = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    protected float[] mCache = new float[3];
    protected boolean mContinue = false;
    protected float last_cycle = Float.NaN;

    public static class CustomSet extends TimeCycleSplineSet {
        String mAttributeName;
        float[] mCache;
        KeyFrameArray.CustomArray mConstraintAttributeList;
        float[] mTempValues;
        KeyFrameArray.FloatArray mWaveProperties = new KeyFrameArray.FloatArray();

        public CustomSet(String str, KeyFrameArray.CustomArray customArray) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = customArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setPoint(int i9, float f9, float f10, int i10, float f11) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(MotionWidget motionWidget, float f9, long j9, KeyCache keyCache) {
            this.mCurveFit.getPos(f9, this.mTempValues);
            float[] fArr = this.mTempValues;
            float f10 = fArr[fArr.length - 2];
            float f11 = fArr[fArr.length - 1];
            long j10 = j9 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                float floatValue = keyCache.getFloatValue(motionWidget, this.mAttributeName, 0);
                this.last_cycle = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.last_cycle = 0.0f;
                }
            }
            float f12 = (float) ((((double) this.last_cycle) + ((j10 * 1.0E-9d) * ((double) f10))) % 1.0d);
            this.last_cycle = f12;
            this.last_time = j9;
            float fCalcWave = calcWave(f12);
            this.mContinue = false;
            int i9 = 0;
            while (true) {
                float[] fArr2 = this.mCache;
                if (i9 >= fArr2.length) {
                    break;
                }
                boolean z9 = this.mContinue;
                float f13 = this.mTempValues[i9];
                this.mContinue = z9 | (((double) f13) != 0.0d);
                fArr2[i9] = (f13 * fCalcWave) + f11;
                i9++;
            }
            this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(motionWidget, this.mCache);
            if (f10 != 0.0f) {
                this.mContinue = true;
            }
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setup(int i9) {
            int size = this.mConstraintAttributeList.size();
            int iNumberOfInterpolatedValues = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i10 = iNumberOfInterpolatedValues + 2;
            this.mTempValues = new float[i10];
            this.mCache = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i10);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.mConstraintAttributeList.keyAt(i11);
                CustomAttribute customAttributeValueAt = this.mConstraintAttributeList.valueAt(i11);
                float[] fArrValueAt = this.mWaveProperties.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                customAttributeValueAt.getValuesToInterpolate(this.mTempValues);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.mTempValues;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
                double[] dArr3 = dArr2[i11];
                dArr3[iNumberOfInterpolatedValues] = fArrValueAt[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArrValueAt[1];
            }
            this.mCurveFit = CurveFit.get(i9, dArr, dArr2);
        }

        public void setPoint(int i9, CustomAttribute customAttribute, float f9, int i10, float f10) {
            this.mConstraintAttributeList.append(i9, customAttribute);
            this.mWaveProperties.append(i9, new float[]{f9, f10});
            this.mWaveShape = Math.max(this.mWaveShape, i10);
        }
    }

    public static class CustomVarSet extends TimeCycleSplineSet {
        String mAttributeName;
        float[] mCache;
        KeyFrameArray.CustomVar mConstraintAttributeList;
        float[] mTempValues;
        KeyFrameArray.FloatArray mWaveProperties = new KeyFrameArray.FloatArray();

        public CustomVarSet(String str, KeyFrameArray.CustomVar customVar) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = customVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setPoint(int i9, float f9, float f10, int i10, float f11) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(MotionWidget motionWidget, float f9, long j9, KeyCache keyCache) {
            this.mCurveFit.getPos(f9, this.mTempValues);
            float[] fArr = this.mTempValues;
            float f10 = fArr[fArr.length - 2];
            float f11 = fArr[fArr.length - 1];
            long j10 = j9 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                float floatValue = keyCache.getFloatValue(motionWidget, this.mAttributeName, 0);
                this.last_cycle = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.last_cycle = 0.0f;
                }
            }
            float f12 = (float) ((((double) this.last_cycle) + ((j10 * 1.0E-9d) * ((double) f10))) % 1.0d);
            this.last_cycle = f12;
            this.last_time = j9;
            float fCalcWave = calcWave(f12);
            this.mContinue = false;
            int i9 = 0;
            while (true) {
                float[] fArr2 = this.mCache;
                if (i9 >= fArr2.length) {
                    break;
                }
                boolean z9 = this.mContinue;
                float f13 = this.mTempValues[i9];
                this.mContinue = z9 | (((double) f13) != 0.0d);
                fArr2[i9] = (f13 * fCalcWave) + f11;
                i9++;
            }
            this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(motionWidget, this.mCache);
            if (f10 != 0.0f) {
                this.mContinue = true;
            }
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setup(int i9) {
            int size = this.mConstraintAttributeList.size();
            int iNumberOfInterpolatedValues = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i10 = iNumberOfInterpolatedValues + 2;
            this.mTempValues = new float[i10];
            this.mCache = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i10);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.mConstraintAttributeList.keyAt(i11);
                CustomVariable customVariableValueAt = this.mConstraintAttributeList.valueAt(i11);
                float[] fArrValueAt = this.mWaveProperties.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                customVariableValueAt.getValuesToInterpolate(this.mTempValues);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.mTempValues;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
                double[] dArr3 = dArr2[i11];
                dArr3[iNumberOfInterpolatedValues] = fArrValueAt[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArrValueAt[1];
            }
            this.mCurveFit = CurveFit.get(i9, dArr, dArr2);
        }

        public void setPoint(int i9, CustomVariable customVariable, float f9, int i10, float f10) {
            this.mConstraintAttributeList.append(i9, customVariable);
            this.mWaveProperties.append(i9, new float[]{f9, f10});
            this.mWaveShape = Math.max(this.mWaveShape, i10);
        }
    }

    public static class Sort {
        public static void doubleQuickSort(int[] iArr, float[][] fArr, int i9, int i10) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i10;
            iArr2[1] = i9;
            int i11 = 2;
            while (i11 > 0) {
                int i12 = iArr2[i11 - 1];
                int i13 = i11 - 2;
                int i14 = iArr2[i13];
                if (i12 < i14) {
                    int iPartition = partition(iArr, fArr, i12, i14);
                    iArr2[i13] = iPartition - 1;
                    iArr2[i11 - 1] = i12;
                    int i15 = i11 + 1;
                    iArr2[i11] = i14;
                    i11 += 2;
                    iArr2[i15] = iPartition + 1;
                } else {
                    i11 = i13;
                }
            }
        }

        private static int partition(int[] iArr, float[][] fArr, int i9, int i10) {
            int i11 = iArr[i10];
            int i12 = i9;
            while (i9 < i10) {
                if (iArr[i9] <= i11) {
                    swap(iArr, fArr, i12, i9);
                    i12++;
                }
                i9++;
            }
            swap(iArr, fArr, i12, i10);
            return i12;
        }

        private static void swap(int[] iArr, float[][] fArr, int i9, int i10) {
            int i11 = iArr[i9];
            iArr[i9] = iArr[i10];
            iArr[i10] = i11;
            float[] fArr2 = fArr[i9];
            fArr[i9] = fArr[i10];
            fArr[i10] = fArr2;
        }
    }

    public float calcWave(float f9) {
        float fAbs;
        switch (this.mWaveShape) {
            case 1:
                return Math.signum(f9 * VAL_2PI);
            case 2:
                fAbs = Math.abs(f9);
                break;
            case 3:
                return (((f9 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f9 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f9 * VAL_2PI);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f9 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f9 * VAL_2PI);
        }
        return 1.0f - fAbs;
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public void setPoint(int i9, float f9, float f10, int i10, float f11) {
        int[] iArr = this.mTimePoints;
        int i11 = this.count;
        iArr[i11] = i9;
        float[] fArr = this.mValues[i11];
        fArr[0] = f9;
        fArr[1] = f10;
        fArr[2] = f11;
        this.mWaveShape = Math.max(this.mWaveShape, i10);
        this.count++;
    }

    public void setStartTime(long j9) {
        this.last_time = j9;
    }

    public void setType(String str) {
        this.mType = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    public void setup(int i9) {
        int i10 = this.count;
        if (i10 == 0) {
            System.err.println("Error no points added to " + this.mType);
            return;
        }
        Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, i10 - 1);
        int i11 = 1;
        int i12 = 0;
        while (true) {
            int[] iArr = this.mTimePoints;
            if (i11 >= iArr.length) {
                break;
            }
            if (iArr[i11] != iArr[i11 - 1]) {
                i12++;
            }
            i11++;
        }
        if (i12 == 0) {
            i12 = 1;
        }
        double[] dArr = new double[i12];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i12, 3);
        int i13 = 0;
        for (int i14 = 0; i14 < this.count; i14++) {
            if (i14 > 0) {
                int[] iArr2 = this.mTimePoints;
                if (iArr2[i14] != iArr2[i14 - 1]) {
                    dArr[i13] = ((double) this.mTimePoints[i14]) * 0.01d;
                    double[] dArr3 = dArr2[i13];
                    float[] fArr = this.mValues[i14];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i13++;
                }
            } else {
                dArr[i13] = ((double) this.mTimePoints[i14]) * 0.01d;
                double[] dArr4 = dArr2[i13];
                float[] fArr2 = this.mValues[i14];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i13++;
            }
        }
        this.mCurveFit = CurveFit.get(i9, dArr, dArr2);
    }

    public String toString() {
        String str = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i9 = 0; i9 < this.count; i9++) {
            str = str + "[" + this.mTimePoints[i9] + " , " + decimalFormat.format(this.mValues[i9]) + "] ";
        }
        return str;
    }
}
