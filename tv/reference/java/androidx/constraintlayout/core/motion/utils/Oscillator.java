package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Oscillator {
    public static final int BOUNCE = 6;
    public static final int COS_WAVE = 5;
    public static final int CUSTOM = 7;
    public static final int REVERSE_SAW_WAVE = 4;
    public static final int SAW_WAVE = 3;
    public static final int SIN_WAVE = 0;
    public static final int SQUARE_WAVE = 1;
    public static String TAG = "Oscillator";
    public static final int TRIANGLE_WAVE = 2;
    double[] mArea;
    MonotonicCurveFit mCustomCurve;
    String mCustomType;
    int mType;
    float[] mPeriod = new float[0];
    double[] mPosition = new double[0];
    double PI2 = 6.283185307179586d;
    private boolean mNormalized = false;

    public void addPoint(double d9, float f9) {
        int length = this.mPeriod.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d9);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.mPosition = Arrays.copyOf(this.mPosition, length);
        this.mPeriod = Arrays.copyOf(this.mPeriod, length);
        this.mArea = new double[length];
        double[] dArr = this.mPosition;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.mPosition[iBinarySearch] = d9;
        this.mPeriod[iBinarySearch] = f9;
        this.mNormalized = false;
    }

    public double getDP(double d9) {
        if (d9 <= 0.0d) {
            d9 = 1.0E-5d;
        } else if (d9 >= 1.0d) {
            d9 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d9);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i9 = -iBinarySearch;
        int i10 = i9 - 1;
        float[] fArr = this.mPeriod;
        float f9 = fArr[i10];
        int i11 = i9 - 2;
        float f10 = fArr[i11];
        double[] dArr = this.mPosition;
        double d10 = dArr[i10];
        double d11 = dArr[i11];
        double d12 = ((double) (f9 - f10)) / (d10 - d11);
        return (d9 * d12) + (((double) f10) - (d12 * d11));
    }

    public double getP(double d9) {
        if (d9 < 0.0d) {
            d9 = 0.0d;
        } else if (d9 > 1.0d) {
            d9 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d9);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i9 = -iBinarySearch;
        int i10 = i9 - 1;
        float[] fArr = this.mPeriod;
        float f9 = fArr[i10];
        int i11 = i9 - 2;
        float f10 = fArr[i11];
        double[] dArr = this.mPosition;
        double d10 = dArr[i10];
        double d11 = dArr[i11];
        double d12 = ((double) (f9 - f10)) / (d10 - d11);
        return this.mArea[i11] + ((((double) f10) - (d12 * d11)) * (d9 - d11)) + ((d12 * ((d9 * d9) - (d11 * d11))) / 2.0d);
    }

    public double getSlope(double d9, double d10, double d11) {
        double p9 = d10 + getP(d9);
        double dp = getDP(d9) + d11;
        switch (this.mType) {
            case 1:
                return 0.0d;
            case 2:
                return dp * 4.0d * Math.signum((((p9 * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dp * 2.0d;
            case 4:
                return (-dp) * 2.0d;
            case 5:
                double d12 = this.PI2;
                return (-d12) * dp * Math.sin(d12 * p9);
            case 6:
                return dp * 4.0d * ((((p9 * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.mCustomCurve.getSlope(p9 % 1.0d, 0);
            default:
                double d13 = this.PI2;
                return dp * d13 * Math.cos(d13 * p9);
        }
    }

    public double getValue(double d9, double d10) {
        double dAbs;
        double p9 = getP(d9) + d10;
        switch (this.mType) {
            case 1:
                return Math.signum(0.5d - (p9 % 1.0d));
            case 2:
                dAbs = Math.abs((((p9 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((p9 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((p9 * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.PI2 * (d10 + p9));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((p9 * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.mCustomCurve.getPos(p9 % 1.0d, 0);
            default:
                return Math.sin(this.PI2 * p9);
        }
        return 1.0d - dAbs;
    }

    public void normalize() {
        double d9 = 0.0d;
        int i9 = 0;
        while (true) {
            float[] fArr = this.mPeriod;
            if (i9 >= fArr.length) {
                break;
            }
            d9 += (double) fArr[i9];
            i9++;
        }
        double d10 = 0.0d;
        int i10 = 1;
        while (true) {
            float[] fArr2 = this.mPeriod;
            if (i10 >= fArr2.length) {
                break;
            }
            int i11 = i10 - 1;
            float f9 = (fArr2[i11] + fArr2[i10]) / 2.0f;
            double[] dArr = this.mPosition;
            d10 += (dArr[i10] - dArr[i11]) * ((double) f9);
            i10++;
        }
        int i12 = 0;
        while (true) {
            float[] fArr3 = this.mPeriod;
            if (i12 >= fArr3.length) {
                break;
            }
            fArr3[i12] = (float) (((double) fArr3[i12]) * (d9 / d10));
            i12++;
        }
        this.mArea[0] = 0.0d;
        int i13 = 1;
        while (true) {
            float[] fArr4 = this.mPeriod;
            if (i13 >= fArr4.length) {
                this.mNormalized = true;
                return;
            }
            int i14 = i13 - 1;
            float f10 = (fArr4[i14] + fArr4[i13]) / 2.0f;
            double[] dArr2 = this.mPosition;
            double d11 = dArr2[i13] - dArr2[i14];
            double[] dArr3 = this.mArea;
            dArr3[i13] = dArr3[i14] + (d11 * ((double) f10));
            i13++;
        }
    }

    public void setType(int i9, String str) {
        this.mType = i9;
        this.mCustomType = str;
        if (str != null) {
            this.mCustomCurve = MonotonicCurveFit.buildWave(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.mPosition) + " period=" + Arrays.toString(this.mPeriod);
    }
}
