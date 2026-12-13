package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class MonotonicCurveFit extends CurveFit {
    private static final String TAG = "MonotonicCurveFit";
    private boolean mExtrapolate = true;
    double[] mSlopeTemp;

    /* JADX INFO: renamed from: mT */
    private double[] f7387mT;
    private double[][] mTangent;

    /* JADX INFO: renamed from: mY */
    private double[][] f7388mY;

    public MonotonicCurveFit(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.mSlopeTemp = new double[length2];
        int i9 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i9, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i10 = 0; i10 < length2; i10++) {
            int i11 = 0;
            while (i11 < i9) {
                int i12 = i11 + 1;
                double d9 = dArr[i12] - dArr[i11];
                double[] dArr5 = dArr3[i11];
                double d10 = (dArr2[i12][i10] - dArr2[i11][i10]) / d9;
                dArr5[i10] = d10;
                if (i11 == 0) {
                    dArr4[i11][i10] = d10;
                } else {
                    dArr4[i11][i10] = (dArr3[i11 - 1][i10] + d10) * 0.5d;
                }
                i11 = i12;
            }
            dArr4[i9][i10] = dArr3[length - 2][i10];
        }
        for (int i13 = 0; i13 < i9; i13++) {
            for (int i14 = 0; i14 < length2; i14++) {
                double d11 = dArr3[i13][i14];
                if (d11 == 0.0d) {
                    dArr4[i13][i14] = 0.0d;
                    dArr4[i13 + 1][i14] = 0.0d;
                } else {
                    double d12 = dArr4[i13][i14] / d11;
                    int i15 = i13 + 1;
                    double d13 = dArr4[i15][i14] / d11;
                    double dHypot = Math.hypot(d12, d13);
                    if (dHypot > 9.0d) {
                        double d14 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i13];
                        double[] dArr7 = dArr3[i13];
                        dArr6[i14] = d12 * d14 * dArr7[i14];
                        dArr4[i15][i14] = d14 * d13 * dArr7[i14];
                    }
                }
            }
        }
        this.f7387mT = dArr;
        this.f7388mY = dArr2;
        this.mTangent = dArr4;
    }

    public static MonotonicCurveFit buildWave(String str) {
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i9 = 0;
        while (iIndexOf2 != -1) {
            dArr[i9] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i9++;
        }
        dArr[i9] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        return buildWave(Arrays.copyOf(dArr, i9 + 1));
    }

    private static double diff(double d9, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d10 * d10;
        double d16 = d10 * 6.0d;
        double d17 = 3.0d * d9;
        return ((((((((((-6.0d) * d15) * d12) + (d16 * d12)) + ((6.0d * d15) * d11)) - (d16 * d11)) + ((d17 * d14) * d15)) + ((d17 * d13) * d15)) - (((2.0d * d9) * d14) * d10)) - (((4.0d * d9) * d13) * d10)) + (d9 * d13);
    }

    private static double interpolate(double d9, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d10 * d10;
        double d16 = d15 * d10;
        double d17 = 3.0d * d15;
        double d18 = ((((((-2.0d) * d16) * d12) + (d17 * d12)) + ((d16 * 2.0d) * d11)) - (d17 * d11)) + d11;
        double d19 = d9 * d14;
        double d20 = d9 * d13;
        return ((((d18 + (d19 * d16)) + (d16 * d20)) - (d19 * d15)) - (((d9 * 2.0d) * d13) * d15)) + (d20 * d10);
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d9, double[] dArr) {
        double[] dArr2 = this.f7387mT;
        int length = dArr2.length;
        int i9 = 0;
        int length2 = this.f7388mY[0].length;
        if (this.mExtrapolate) {
            double d10 = dArr2[0];
            if (d9 <= d10) {
                getSlope(d10, this.mSlopeTemp);
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = this.f7388mY[0][i10] + ((d9 - this.f7387mT[0]) * this.mSlopeTemp[i10]);
                }
                return;
            }
            int i11 = length - 1;
            double d11 = dArr2[i11];
            if (d9 >= d11) {
                getSlope(d11, this.mSlopeTemp);
                while (i9 < length2) {
                    dArr[i9] = this.f7388mY[i11][i9] + ((d9 - this.f7387mT[i11]) * this.mSlopeTemp[i9]);
                    i9++;
                }
                return;
            }
        } else {
            if (d9 <= dArr2[0]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = this.f7388mY[0][i12];
                }
                return;
            }
            int i13 = length - 1;
            if (d9 >= dArr2[i13]) {
                while (i9 < length2) {
                    dArr[i9] = this.f7388mY[i13][i9];
                    i9++;
                }
                return;
            }
        }
        int i14 = 0;
        while (i14 < length - 1) {
            if (d9 == this.f7387mT[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    dArr[i15] = this.f7388mY[i14][i15];
                }
            }
            double[] dArr3 = this.f7387mT;
            int i16 = i14 + 1;
            double d12 = dArr3[i16];
            if (d9 < d12) {
                double d13 = dArr3[i14];
                double d14 = d12 - d13;
                double d15 = (d9 - d13) / d14;
                while (i9 < length2) {
                    double[][] dArr4 = this.f7388mY;
                    double d16 = dArr4[i14][i9];
                    double d17 = dArr4[i16][i9];
                    double[][] dArr5 = this.mTangent;
                    dArr[i9] = interpolate(d14, d15, d16, d17, dArr5[i14][i9], dArr5[i16][i9]);
                    i9++;
                }
                return;
            }
            i14 = i16;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double d9, double[] dArr) {
        double[] dArr2 = this.f7387mT;
        int length = dArr2.length;
        int length2 = this.f7388mY[0].length;
        double d10 = dArr2[0];
        if (d9 > d10) {
            d10 = dArr2[length - 1];
            if (d9 < d10) {
                d10 = d9;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            double[] dArr3 = this.f7387mT;
            int i10 = i9 + 1;
            double d11 = dArr3[i10];
            if (d10 <= d11) {
                double d12 = dArr3[i9];
                double d13 = d11 - d12;
                double d14 = (d10 - d12) / d13;
                for (int i11 = 0; i11 < length2; i11++) {
                    double[][] dArr4 = this.f7388mY;
                    double d15 = dArr4[i9][i11];
                    double d16 = dArr4[i10][i11];
                    double[][] dArr5 = this.mTangent;
                    dArr[i11] = diff(d13, d14, d15, d16, dArr5[i9][i11], dArr5[i10][i11]) / d13;
                }
                return;
            }
            i9 = i10;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.f7387mT;
    }

    private static MonotonicCurveFit buildWave(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d9 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i9 = 0; i9 < dArr.length; i9++) {
            double d10 = dArr[i9];
            int i10 = i9 + length2;
            dArr2[i10][0] = d10;
            double d11 = ((double) i9) * d9;
            dArr3[i10] = d11;
            if (i9 > 0) {
                int i11 = (length2 * 2) + i9;
                dArr2[i11][0] = d10 + 1.0d;
                dArr3[i11] = d11 + 1.0d;
                int i12 = i9 - 1;
                dArr2[i12][0] = (d10 - 1.0d) - d9;
                dArr3[i12] = (d11 - 1.0d) - d9;
            }
        }
        return new MonotonicCurveFit(dArr3, dArr2);
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double d9, int i9) {
        double[] dArr = this.f7387mT;
        int length = dArr.length;
        int i10 = 0;
        double d10 = dArr[0];
        if (d9 >= d10) {
            d10 = dArr[length - 1];
            if (d9 < d10) {
                d10 = d9;
            }
        }
        while (i10 < length - 1) {
            double[] dArr2 = this.f7387mT;
            int i11 = i10 + 1;
            double d11 = dArr2[i11];
            if (d10 <= d11) {
                double d12 = dArr2[i10];
                double d13 = d11 - d12;
                double d14 = (d10 - d12) / d13;
                double[][] dArr3 = this.f7388mY;
                double d15 = dArr3[i10][i9];
                double d16 = dArr3[i11][i9];
                double[][] dArr4 = this.mTangent;
                return diff(d13, d14, d15, d16, dArr4[i10][i9], dArr4[i11][i9]) / d13;
            }
            i10 = i11;
        }
        return 0.0d;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d9, float[] fArr) {
        double[] dArr = this.f7387mT;
        int length = dArr.length;
        int i9 = 0;
        int length2 = this.f7388mY[0].length;
        if (this.mExtrapolate) {
            double d10 = dArr[0];
            if (d9 <= d10) {
                getSlope(d10, this.mSlopeTemp);
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) (this.f7388mY[0][i10] + ((d9 - this.f7387mT[0]) * this.mSlopeTemp[i10]));
                }
                return;
            }
            int i11 = length - 1;
            double d11 = dArr[i11];
            if (d9 >= d11) {
                getSlope(d11, this.mSlopeTemp);
                while (i9 < length2) {
                    fArr[i9] = (float) (this.f7388mY[i11][i9] + ((d9 - this.f7387mT[i11]) * this.mSlopeTemp[i9]));
                    i9++;
                }
                return;
            }
        } else {
            if (d9 <= dArr[0]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    fArr[i12] = (float) this.f7388mY[0][i12];
                }
                return;
            }
            int i13 = length - 1;
            if (d9 >= dArr[i13]) {
                while (i9 < length2) {
                    fArr[i9] = (float) this.f7388mY[i13][i9];
                    i9++;
                }
                return;
            }
        }
        int i14 = 0;
        while (i14 < length - 1) {
            if (d9 == this.f7387mT[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    fArr[i15] = (float) this.f7388mY[i14][i15];
                }
            }
            double[] dArr2 = this.f7387mT;
            int i16 = i14 + 1;
            double d12 = dArr2[i16];
            if (d9 < d12) {
                double d13 = dArr2[i14];
                double d14 = d12 - d13;
                double d15 = (d9 - d13) / d14;
                while (i9 < length2) {
                    double[][] dArr3 = this.f7388mY;
                    double d16 = dArr3[i14][i9];
                    double d17 = dArr3[i16][i9];
                    double[][] dArr4 = this.mTangent;
                    fArr[i9] = (float) interpolate(d14, d15, d16, d17, dArr4[i14][i9], dArr4[i16][i9]);
                    i9++;
                }
                return;
            }
            i14 = i16;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double d9, int i9) {
        double d10;
        double d11;
        double slope;
        double[] dArr = this.f7387mT;
        int length = dArr.length;
        int i10 = 0;
        if (this.mExtrapolate) {
            double d12 = dArr[0];
            if (d9 <= d12) {
                d10 = this.f7388mY[0][i9];
                d11 = d9 - d12;
                slope = getSlope(d12, i9);
            } else {
                int i11 = length - 1;
                double d13 = dArr[i11];
                if (d9 >= d13) {
                    d10 = this.f7388mY[i11][i9];
                    d11 = d9 - d13;
                    slope = getSlope(d13, i9);
                }
            }
            return d10 + (d11 * slope);
        }
        if (d9 <= dArr[0]) {
            return this.f7388mY[0][i9];
        }
        int i12 = length - 1;
        if (d9 >= dArr[i12]) {
            return this.f7388mY[i12][i9];
        }
        while (i10 < length - 1) {
            double[] dArr2 = this.f7387mT;
            double d14 = dArr2[i10];
            if (d9 == d14) {
                return this.f7388mY[i10][i9];
            }
            int i13 = i10 + 1;
            double d15 = dArr2[i13];
            if (d9 < d15) {
                double d16 = d15 - d14;
                double d17 = (d9 - d14) / d16;
                double[][] dArr3 = this.f7388mY;
                double d18 = dArr3[i10][i9];
                double d19 = dArr3[i13][i9];
                double[][] dArr4 = this.mTangent;
                return interpolate(d16, d17, d18, d19, dArr4[i10][i9], dArr4[i13][i9]);
            }
            i10 = i13;
        }
        return 0.0d;
    }
}
