package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class LinearCurveFit extends CurveFit {
    private static final String TAG = "LinearCurveFit";
    private boolean mExtrapolate = true;
    double[] mSlopeTemp;

    /* JADX INFO: renamed from: mT */
    private double[] f7385mT;
    private double mTotalLength;

    /* JADX INFO: renamed from: mY */
    private double[][] f7386mY;

    public LinearCurveFit(double[] dArr, double[][] dArr2) {
        this.mTotalLength = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.mSlopeTemp = new double[length2];
        this.f7385mT = dArr;
        this.f7386mY = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i9 = 0;
        double d9 = 0.0d;
        while (true) {
            double d10 = d9;
            if (i9 >= dArr.length) {
                this.mTotalLength = 0.0d;
                return;
            }
            double d11 = dArr2[i9][0];
            if (i9 > 0) {
                Math.hypot(d11 - d9, d11 - d10);
            }
            i9++;
            d9 = d11;
        }
    }

    private double getLength2D(double d9) {
        if (Double.isNaN(this.mTotalLength)) {
            return 0.0d;
        }
        double[] dArr = this.f7385mT;
        int length = dArr.length;
        if (d9 <= dArr[0]) {
            return 0.0d;
        }
        int i9 = length - 1;
        if (d9 >= dArr[i9]) {
            return this.mTotalLength;
        }
        double dHypot = 0.0d;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        while (i10 < i9) {
            double[] dArr2 = this.f7386mY[i10];
            double d12 = dArr2[0];
            double d13 = dArr2[1];
            if (i10 > 0) {
                dHypot += Math.hypot(d12 - d10, d13 - d11);
            }
            double[] dArr3 = this.f7385mT;
            double d14 = dArr3[i10];
            if (d9 == d14) {
                return dHypot;
            }
            int i11 = i10 + 1;
            double d15 = dArr3[i11];
            if (d9 < d15) {
                double d16 = (d9 - d14) / (d15 - d14);
                double[][] dArr4 = this.f7386mY;
                double[] dArr5 = dArr4[i10];
                double d17 = dArr5[0];
                double[] dArr6 = dArr4[i11];
                double d18 = 1.0d - d16;
                return dHypot + Math.hypot(d13 - ((dArr5[1] * d18) + (dArr6[1] * d16)), d12 - ((d17 * d18) + (dArr6[0] * d16)));
            }
            i10 = i11;
            d10 = d12;
            d11 = d13;
        }
        return 0.0d;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d9, double[] dArr) {
        double[] dArr2 = this.f7385mT;
        int length = dArr2.length;
        int i9 = 0;
        int length2 = this.f7386mY[0].length;
        if (this.mExtrapolate) {
            double d10 = dArr2[0];
            if (d9 <= d10) {
                getSlope(d10, this.mSlopeTemp);
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = this.f7386mY[0][i10] + ((d9 - this.f7385mT[0]) * this.mSlopeTemp[i10]);
                }
                return;
            }
            int i11 = length - 1;
            double d11 = dArr2[i11];
            if (d9 >= d11) {
                getSlope(d11, this.mSlopeTemp);
                while (i9 < length2) {
                    dArr[i9] = this.f7386mY[i11][i9] + ((d9 - this.f7385mT[i11]) * this.mSlopeTemp[i9]);
                    i9++;
                }
                return;
            }
        } else {
            if (d9 <= dArr2[0]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = this.f7386mY[0][i12];
                }
                return;
            }
            int i13 = length - 1;
            if (d9 >= dArr2[i13]) {
                while (i9 < length2) {
                    dArr[i9] = this.f7386mY[i13][i9];
                    i9++;
                }
                return;
            }
        }
        int i14 = 0;
        while (i14 < length - 1) {
            if (d9 == this.f7385mT[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    dArr[i15] = this.f7386mY[i14][i15];
                }
            }
            double[] dArr3 = this.f7385mT;
            int i16 = i14 + 1;
            double d12 = dArr3[i16];
            if (d9 < d12) {
                double d13 = dArr3[i14];
                double d14 = (d9 - d13) / (d12 - d13);
                while (i9 < length2) {
                    double[][] dArr4 = this.f7386mY;
                    dArr[i9] = (dArr4[i14][i9] * (1.0d - d14)) + (dArr4[i16][i9] * d14);
                    i9++;
                }
                return;
            }
            i14 = i16;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double d9, double[] dArr) {
        double[] dArr2 = this.f7385mT;
        int length = dArr2.length;
        int length2 = this.f7386mY[0].length;
        double d10 = dArr2[0];
        if (d9 <= d10) {
            d9 = d10;
        } else {
            d10 = dArr2[length - 1];
            if (d9 >= d10) {
                d9 = d10;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            double[] dArr3 = this.f7385mT;
            int i10 = i9 + 1;
            double d11 = dArr3[i10];
            if (d9 <= d11) {
                double d12 = d11 - dArr3[i9];
                for (int i11 = 0; i11 < length2; i11++) {
                    double[][] dArr4 = this.f7386mY;
                    dArr[i11] = (dArr4[i10][i11] - dArr4[i9][i11]) / d12;
                }
                return;
            }
            i9 = i10;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.f7385mT;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double d9, int i9) {
        double[] dArr = this.f7385mT;
        int length = dArr.length;
        int i10 = 0;
        double d10 = dArr[0];
        if (d9 < d10) {
            d9 = d10;
        } else {
            d10 = dArr[length - 1];
            if (d9 >= d10) {
                d9 = d10;
            }
        }
        while (i10 < length - 1) {
            double[] dArr2 = this.f7385mT;
            int i11 = i10 + 1;
            double d11 = dArr2[i11];
            if (d9 <= d11) {
                double d12 = d11 - dArr2[i10];
                double[][] dArr3 = this.f7386mY;
                return (dArr3[i11][i9] - dArr3[i10][i9]) / d12;
            }
            i10 = i11;
        }
        return 0.0d;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d9, float[] fArr) {
        double[] dArr = this.f7385mT;
        int length = dArr.length;
        int i9 = 0;
        int length2 = this.f7386mY[0].length;
        if (this.mExtrapolate) {
            double d10 = dArr[0];
            if (d9 <= d10) {
                getSlope(d10, this.mSlopeTemp);
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) (this.f7386mY[0][i10] + ((d9 - this.f7385mT[0]) * this.mSlopeTemp[i10]));
                }
                return;
            }
            int i11 = length - 1;
            double d11 = dArr[i11];
            if (d9 >= d11) {
                getSlope(d11, this.mSlopeTemp);
                while (i9 < length2) {
                    fArr[i9] = (float) (this.f7386mY[i11][i9] + ((d9 - this.f7385mT[i11]) * this.mSlopeTemp[i9]));
                    i9++;
                }
                return;
            }
        } else {
            if (d9 <= dArr[0]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    fArr[i12] = (float) this.f7386mY[0][i12];
                }
                return;
            }
            int i13 = length - 1;
            if (d9 >= dArr[i13]) {
                while (i9 < length2) {
                    fArr[i9] = (float) this.f7386mY[i13][i9];
                    i9++;
                }
                return;
            }
        }
        int i14 = 0;
        while (i14 < length - 1) {
            if (d9 == this.f7385mT[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    fArr[i15] = (float) this.f7386mY[i14][i15];
                }
            }
            double[] dArr2 = this.f7385mT;
            int i16 = i14 + 1;
            double d12 = dArr2[i16];
            if (d9 < d12) {
                double d13 = dArr2[i14];
                double d14 = (d9 - d13) / (d12 - d13);
                while (i9 < length2) {
                    double[][] dArr3 = this.f7386mY;
                    fArr[i9] = (float) ((dArr3[i14][i9] * (1.0d - d14)) + (dArr3[i16][i9] * d14));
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
        double[] dArr = this.f7385mT;
        int length = dArr.length;
        int i10 = 0;
        if (this.mExtrapolate) {
            double d12 = dArr[0];
            if (d9 <= d12) {
                d10 = this.f7386mY[0][i9];
                d11 = d9 - d12;
                slope = getSlope(d12, i9);
            } else {
                int i11 = length - 1;
                double d13 = dArr[i11];
                if (d9 >= d13) {
                    d10 = this.f7386mY[i11][i9];
                    d11 = d9 - d13;
                    slope = getSlope(d13, i9);
                }
            }
            return d10 + (d11 * slope);
        }
        if (d9 <= dArr[0]) {
            return this.f7386mY[0][i9];
        }
        int i12 = length - 1;
        if (d9 >= dArr[i12]) {
            return this.f7386mY[i12][i9];
        }
        while (i10 < length - 1) {
            double[] dArr2 = this.f7385mT;
            double d14 = dArr2[i10];
            if (d9 == d14) {
                return this.f7386mY[i10][i9];
            }
            int i13 = i10 + 1;
            double d15 = dArr2[i13];
            if (d9 < d15) {
                double d16 = (d9 - d14) / (d15 - d14);
                double[][] dArr3 = this.f7386mY;
                return (dArr3[i10][i9] * (1.0d - d16)) + (dArr3[i13][i9] * d16);
            }
            i10 = i13;
        }
        return 0.0d;
    }
}
