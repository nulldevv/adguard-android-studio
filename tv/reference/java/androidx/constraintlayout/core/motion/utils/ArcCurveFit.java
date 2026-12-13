package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArcCurveFit extends CurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    Arc[] mArcs;
    private boolean mExtrapolate = true;
    private final double[] mTime;

    public static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] ourPercent = new double[91];
        boolean linear;
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        public Arc(int i9, double d9, double d10, double d11, double d12, double d13, double d14) {
            this.linear = false;
            this.mVertical = i9 == 1;
            this.mTime1 = d9;
            this.mTime2 = d10;
            this.mOneOverDeltaTime = 1.0d / (d10 - d9);
            if (3 == i9) {
                this.linear = true;
            }
            double d15 = d13 - d11;
            double d16 = d14 - d12;
            if (!this.linear && Math.abs(d15) >= EPSILON && Math.abs(d16) >= EPSILON) {
                this.mLut = new double[TypedValues.TYPE_TARGET];
                boolean z9 = this.mVertical;
                this.mEllipseA = d15 * ((double) (z9 ? -1 : 1));
                this.mEllipseB = d16 * ((double) (z9 ? 1 : -1));
                this.mEllipseCenterX = z9 ? d13 : d11;
                this.mEllipseCenterY = z9 ? d12 : d14;
                buildTable(d11, d12, d13, d14);
                this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
                return;
            }
            this.linear = true;
            this.mX1 = d11;
            this.mX2 = d13;
            this.mY1 = d12;
            this.mY2 = d14;
            double dHypot = Math.hypot(d16, d15);
            this.mArcDistance = dHypot;
            this.mArcVelocity = dHypot * this.mOneOverDeltaTime;
            double d17 = this.mTime2;
            double d18 = this.mTime1;
            this.mEllipseCenterX = d15 / (d17 - d18);
            this.mEllipseCenterY = d16 / (d17 - d18);
        }

        private void buildTable(double d9, double d10, double d11, double d12) {
            double dHypot;
            double d13 = d11 - d9;
            double d14 = d10 - d12;
            int i9 = 0;
            double d15 = 0.0d;
            double d16 = 0.0d;
            double d17 = 0.0d;
            while (true) {
                double[] dArr = ourPercent;
                if (i9 >= dArr.length) {
                    break;
                }
                double d18 = d15;
                double radians = Math.toRadians((((double) i9) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d13;
                double dCos = Math.cos(radians) * d14;
                if (i9 > 0) {
                    dHypot = Math.hypot(dSin - d16, dCos - d17) + d18;
                    ourPercent[i9] = dHypot;
                } else {
                    dHypot = d18;
                }
                i9++;
                d17 = dCos;
                d15 = dHypot;
                d16 = dSin;
            }
            double d19 = d15;
            this.mArcDistance = d19;
            int i10 = 0;
            while (true) {
                double[] dArr2 = ourPercent;
                if (i10 >= dArr2.length) {
                    break;
                }
                dArr2[i10] = dArr2[i10] / d19;
                i10++;
            }
            int i11 = 0;
            while (true) {
                double[] dArr3 = this.mLut;
                if (i11 >= dArr3.length) {
                    return;
                }
                double length = ((double) i11) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(ourPercent, length);
                if (iBinarySearch >= 0) {
                    this.mLut[i11] = ((double) iBinarySearch) / ((double) (ourPercent.length - 1));
                } else if (iBinarySearch == -1) {
                    this.mLut[i11] = 0.0d;
                } else {
                    int i12 = -iBinarySearch;
                    int i13 = i12 - 2;
                    double[] dArr4 = ourPercent;
                    double d20 = dArr4[i13];
                    this.mLut[i11] = (((double) i13) + ((length - d20) / (dArr4[i12 - 1] - d20))) / ((double) (dArr4.length - 1));
                }
                i11++;
            }
        }

        public double getDX() {
            double d9 = this.mEllipseA * this.mTmpCosAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d9, (-this.mEllipseB) * this.mTmpSinAngle);
            if (this.mVertical) {
                d9 = -d9;
            }
            return d9 * dHypot;
        }

        public double getDY() {
            double d9 = this.mEllipseA * this.mTmpCosAngle;
            double d10 = (-this.mEllipseB) * this.mTmpSinAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d9, d10);
            return this.mVertical ? (-d10) * dHypot : d10 * dHypot;
        }

        public double getLinearDX(double d9) {
            return this.mEllipseCenterX;
        }

        public double getLinearDY(double d9) {
            return this.mEllipseCenterY;
        }

        public double getLinearX(double d9) {
            double d10 = (d9 - this.mTime1) * this.mOneOverDeltaTime;
            double d11 = this.mX1;
            return d11 + (d10 * (this.mX2 - d11));
        }

        public double getLinearY(double d9) {
            double d10 = (d9 - this.mTime1) * this.mOneOverDeltaTime;
            double d11 = this.mY1;
            return d11 + (d10 * (this.mY2 - d11));
        }

        public double getX() {
            return this.mEllipseCenterX + (this.mEllipseA * this.mTmpSinAngle);
        }

        public double getY() {
            return this.mEllipseCenterY + (this.mEllipseB * this.mTmpCosAngle);
        }

        public double lookup(double d9) {
            if (d9 <= 0.0d) {
                return 0.0d;
            }
            if (d9 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.mLut;
            double length = d9 * ((double) (dArr.length - 1));
            int i9 = (int) length;
            double d10 = length - ((double) i9);
            double d11 = dArr[i9];
            return d11 + (d10 * (dArr[i9 + 1] - d11));
        }

        public void setPoint(double d9) {
            double dLookup = lookup((this.mVertical ? this.mTime2 - d9 : d9 - this.mTime1) * this.mOneOverDeltaTime) * 1.5707963267948966d;
            this.mTmpSinAngle = Math.sin(dLookup);
            this.mTmpCosAngle = Math.cos(dLookup);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public ArcCurveFit(int[] iArr, double[] dArr, double[][] dArr2) {
        this.mTime = dArr;
        this.mArcs = new Arc[dArr.length - 1];
        int i9 = 1;
        int i10 = 1;
        int i11 = 0;
        while (true) {
            Arc[] arcArr = this.mArcs;
            if (i11 >= arcArr.length) {
                return;
            }
            int i12 = iArr[i11];
            if (i12 == 0) {
                i10 = 3;
            } else if (i12 == 1) {
                i9 = 1;
                i10 = i9;
            } else {
                if (i12 != 2) {
                    if (i12 == 3) {
                        if (i9 != 1) {
                            i9 = 1;
                        }
                        i10 = i9;
                    }
                }
                i9 = 2;
                i10 = i9;
            }
            double d9 = dArr[i11];
            int i13 = i11 + 1;
            double d10 = dArr[i13];
            double[] dArr3 = dArr2[i11];
            double d11 = dArr3[0];
            double d12 = dArr3[1];
            double[] dArr4 = dArr2[i13];
            arcArr[i11] = new Arc(i10, d9, d10, d11, d12, dArr4[0], dArr4[1]);
            i11 = i13;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d9, double[] dArr) {
        if (this.mExtrapolate) {
            Arc[] arcArr = this.mArcs;
            Arc arc = arcArr[0];
            double d10 = arc.mTime1;
            if (d9 < d10) {
                double d11 = d9 - d10;
                if (arc.linear) {
                    dArr[0] = arc.getLinearX(d10) + (this.mArcs[0].getLinearDX(d10) * d11);
                    dArr[1] = this.mArcs[0].getLinearY(d10) + (d11 * this.mArcs[0].getLinearDY(d10));
                    return;
                } else {
                    arc.setPoint(d10);
                    dArr[0] = this.mArcs[0].getX() + (this.mArcs[0].getDX() * d11);
                    dArr[1] = this.mArcs[0].getY() + (d11 * this.mArcs[0].getDY());
                    return;
                }
            }
            if (d9 > arcArr[arcArr.length - 1].mTime2) {
                double d12 = arcArr[arcArr.length - 1].mTime2;
                double d13 = d9 - d12;
                int length = arcArr.length - 1;
                Arc arc2 = arcArr[length];
                if (arc2.linear) {
                    dArr[0] = arc2.getLinearX(d12) + (this.mArcs[length].getLinearDX(d12) * d13);
                    dArr[1] = this.mArcs[length].getLinearY(d12) + (d13 * this.mArcs[length].getLinearDY(d12));
                    return;
                } else {
                    arc2.setPoint(d9);
                    dArr[0] = this.mArcs[length].getX() + (this.mArcs[length].getDX() * d13);
                    dArr[1] = this.mArcs[length].getY() + (d13 * this.mArcs[length].getDY());
                    return;
                }
            }
        } else {
            Arc[] arcArr2 = this.mArcs;
            double d14 = arcArr2[0].mTime1;
            if (d9 < d14) {
                d9 = d14;
            }
            if (d9 > arcArr2[arcArr2.length - 1].mTime2) {
                d9 = arcArr2[arcArr2.length - 1].mTime2;
            }
        }
        int i9 = 0;
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i9 >= arcArr3.length) {
                return;
            }
            Arc arc3 = arcArr3[i9];
            if (d9 <= arc3.mTime2) {
                if (arc3.linear) {
                    dArr[0] = arc3.getLinearX(d9);
                    dArr[1] = this.mArcs[i9].getLinearY(d9);
                    return;
                } else {
                    arc3.setPoint(d9);
                    dArr[0] = this.mArcs[i9].getX();
                    dArr[1] = this.mArcs[i9].getY();
                    return;
                }
            }
            i9++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double d9, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        double d10 = arcArr[0].mTime1;
        if (d9 < d10) {
            d9 = d10;
        } else if (d9 > arcArr[arcArr.length - 1].mTime2) {
            d9 = arcArr[arcArr.length - 1].mTime2;
        }
        int i9 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i9 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i9];
            if (d9 <= arc.mTime2) {
                if (arc.linear) {
                    dArr[0] = arc.getLinearDX(d9);
                    dArr[1] = this.mArcs[i9].getLinearDY(d9);
                    return;
                } else {
                    arc.setPoint(d9);
                    dArr[0] = this.mArcs[i9].getDX();
                    dArr[1] = this.mArcs[i9].getDY();
                    return;
                }
            }
            i9++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mTime;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double d9, int i9) {
        Arc[] arcArr = this.mArcs;
        int i10 = 0;
        double d10 = arcArr[0].mTime1;
        if (d9 < d10) {
            d9 = d10;
        }
        if (d9 > arcArr[arcArr.length - 1].mTime2) {
            d9 = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i10 >= arcArr2.length) {
                return Double.NaN;
            }
            Arc arc = arcArr2[i10];
            if (d9 <= arc.mTime2) {
                if (arc.linear) {
                    if (i9 == 0) {
                        return arc.getLinearDX(d9);
                    }
                    return arc.getLinearDY(d9);
                }
                arc.setPoint(d9);
                if (i9 == 0) {
                    return this.mArcs[i10].getDX();
                }
                return this.mArcs[i10].getDY();
            }
            i10++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d9, float[] fArr) {
        if (this.mExtrapolate) {
            Arc[] arcArr = this.mArcs;
            Arc arc = arcArr[0];
            double d10 = arc.mTime1;
            if (d9 < d10) {
                double d11 = d9 - d10;
                if (arc.linear) {
                    fArr[0] = (float) (arc.getLinearX(d10) + (this.mArcs[0].getLinearDX(d10) * d11));
                    fArr[1] = (float) (this.mArcs[0].getLinearY(d10) + (d11 * this.mArcs[0].getLinearDY(d10)));
                    return;
                } else {
                    arc.setPoint(d10);
                    fArr[0] = (float) (this.mArcs[0].getX() + (this.mArcs[0].getDX() * d11));
                    fArr[1] = (float) (this.mArcs[0].getY() + (d11 * this.mArcs[0].getDY()));
                    return;
                }
            }
            if (d9 > arcArr[arcArr.length - 1].mTime2) {
                double d12 = arcArr[arcArr.length - 1].mTime2;
                double d13 = d9 - d12;
                int length = arcArr.length - 1;
                Arc arc2 = arcArr[length];
                if (arc2.linear) {
                    fArr[0] = (float) (arc2.getLinearX(d12) + (this.mArcs[length].getLinearDX(d12) * d13));
                    fArr[1] = (float) (this.mArcs[length].getLinearY(d12) + (d13 * this.mArcs[length].getLinearDY(d12)));
                    return;
                } else {
                    arc2.setPoint(d9);
                    fArr[0] = (float) this.mArcs[length].getX();
                    fArr[1] = (float) this.mArcs[length].getY();
                    return;
                }
            }
        } else {
            Arc[] arcArr2 = this.mArcs;
            double d14 = arcArr2[0].mTime1;
            if (d9 < d14) {
                d9 = d14;
            } else if (d9 > arcArr2[arcArr2.length - 1].mTime2) {
                d9 = arcArr2[arcArr2.length - 1].mTime2;
            }
        }
        int i9 = 0;
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i9 >= arcArr3.length) {
                return;
            }
            Arc arc3 = arcArr3[i9];
            if (d9 <= arc3.mTime2) {
                if (arc3.linear) {
                    fArr[0] = (float) arc3.getLinearX(d9);
                    fArr[1] = (float) this.mArcs[i9].getLinearY(d9);
                    return;
                } else {
                    arc3.setPoint(d9);
                    fArr[0] = (float) this.mArcs[i9].getX();
                    fArr[1] = (float) this.mArcs[i9].getY();
                    return;
                }
            }
            i9++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double d9, int i9) {
        double linearY;
        double linearDY;
        double y9;
        double dy;
        double linearY2;
        double linearDY2;
        int i10 = 0;
        if (this.mExtrapolate) {
            Arc[] arcArr = this.mArcs;
            Arc arc = arcArr[0];
            double d10 = arc.mTime1;
            if (d9 < d10) {
                double d11 = d9 - d10;
                if (arc.linear) {
                    if (i9 == 0) {
                        linearY2 = arc.getLinearX(d10);
                        linearDY2 = this.mArcs[0].getLinearDX(d10);
                    } else {
                        linearY2 = arc.getLinearY(d10);
                        linearDY2 = this.mArcs[0].getLinearDY(d10);
                    }
                    return linearY2 + (d11 * linearDY2);
                }
                arc.setPoint(d10);
                if (i9 == 0) {
                    y9 = this.mArcs[0].getX();
                    dy = this.mArcs[0].getDX();
                } else {
                    y9 = this.mArcs[0].getY();
                    dy = this.mArcs[0].getDY();
                }
                return y9 + (d11 * dy);
            }
            if (d9 > arcArr[arcArr.length - 1].mTime2) {
                double d12 = arcArr[arcArr.length - 1].mTime2;
                double d13 = d9 - d12;
                int length = arcArr.length - 1;
                if (i9 == 0) {
                    linearY = arcArr[length].getLinearX(d12);
                    linearDY = this.mArcs[length].getLinearDX(d12);
                } else {
                    linearY = arcArr[length].getLinearY(d12);
                    linearDY = this.mArcs[length].getLinearDY(d12);
                }
                return linearY + (d13 * linearDY);
            }
        } else {
            Arc[] arcArr2 = this.mArcs;
            double d14 = arcArr2[0].mTime1;
            if (d9 < d14) {
                d9 = d14;
            } else if (d9 > arcArr2[arcArr2.length - 1].mTime2) {
                d9 = arcArr2[arcArr2.length - 1].mTime2;
            }
        }
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i10 >= arcArr3.length) {
                return Double.NaN;
            }
            Arc arc2 = arcArr3[i10];
            if (d9 <= arc2.mTime2) {
                if (arc2.linear) {
                    if (i9 == 0) {
                        return arc2.getLinearX(d9);
                    }
                    return arc2.getLinearY(d9);
                }
                arc2.setPoint(d9);
                if (i9 == 0) {
                    return this.mArcs[i10].getX();
                }
                return this.mArcs[i10].getY();
            }
            i10++;
        }
    }
}
