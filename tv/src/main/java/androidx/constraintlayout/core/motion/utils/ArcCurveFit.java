package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc;

public class ArcCurveFit extends CurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    ArcCurveFit$Arc[] mArcs;
    private boolean mExtrapolate = true;
    private final double[] mTime;

    public ArcCurveFit(int[] indices, double[] mTime, double[][] values) {
        this.mTime = mTime;
        this.mArcs = new ArcCurveFit$Arc[mTime.length - 1];
        byte octet = 1;
        byte octet2 = 1;
        int number = 0;

        while (true) {
            ArcCurveFit$Arc[] mArcs = this.mArcs;
            if (number >= mArcs.length) {
                return;
            }

            int number2 = indices[number];
            label33:
            if (number2 != 0) {
                label31: {
                    label30: {
                        if (number2 != 1) {
                            if (number2 == 2) {
                                break label30;
                            }

                            if (number2 != 3) {
                                break label33;
                            }

                            if (octet == 1) {
                                break label30;
                            }
                        }

                        octet2 = 1;
                        break label31;
                    }

                    octet2 = 2;
                }

                octet = octet2;
                octet2 = octet2;
            } else {
                octet2 = 3;
            }

            double amount = mTime[number];
            number2 = number + 1;
            double amount2 = mTime[number2];
            double[] values2 = values[number];
            double amount3 = values2[0];
            double amount4 = values2[1];
            values2 = values[number2];
            mArcs[number] = new ArcCurveFit$Arc(octet2, amount, amount2, amount3, amount4, values2[0], values2[1]);
            number = number2;
        }
    }

    public double getPos(double linearX, int number) {
        boolean mExtrapolate = this.mExtrapolate;
        byte octet = 0;
        int number2;
        double amount;
        if (mExtrapolate) {
            ArcCurveFit$Arc[] mArcs = this.mArcs;
            ArcCurveFit$Arc arc = mArcs[0];
            amount = arc.mTime1;
            if (linearX < amount) {
                double amount2 = linearX - amount;
                if (arc.linear) {
                    if (number == 0) {
                        linearX = arc.getLinearX(amount);
                        amount = this.mArcs[0].getLinearDX(amount);
                    } else {
                        linearX = arc.getLinearY(amount);
                        amount = this.mArcs[0].getLinearDY(amount);
                    }

                    return linearX + amount2 * amount;
                }

                arc.setPoint(amount);
                if (number == 0) {
                    linearX = this.mArcs[0].getX();
                    amount = this.mArcs[0].getDX();
                } else {
                    linearX = this.mArcs[0].getY();
                    amount = this.mArcs[0].getDY();
                }

                return linearX + amount2 * amount;
            }

            number2 = octet;
            amount = linearX;
            if (linearX > mArcs[mArcs.length - 1].mTime2) {
                double amount3 = mArcs[mArcs.length - 1].mTime2;
                number2 = mArcs.length - 1;
                double amount4;
                if (number == 0) {
                    amount = mArcs[number2].getLinearX(amount3);
                    amount4 = this.mArcs[number2].getLinearDX(amount3);
                } else {
                    amount = mArcs[number2].getLinearY(amount3);
                    amount4 = this.mArcs[number2].getLinearDY(amount3);
                }

                return amount + (linearX - amount3) * amount4;
            }
        } else {
            ArcCurveFit$Arc[] mArcs2 = this.mArcs;
            amount = mArcs2[0].mTime1;
            if (linearX < amount) {
                number2 = octet;
            } else {
                number2 = octet;
                amount = linearX;
                if (linearX > mArcs2[mArcs2.length - 1].mTime2) {
                    amount = mArcs2[mArcs2.length - 1].mTime2;
                    number2 = octet;
                }
            }
        }

        while (true) {
            ArcCurveFit$Arc[] mArcs3 = this.mArcs;
            if (number2 >= mArcs3.length) {
                return Double.NaN;
            }

            ArcCurveFit$Arc arc2 = mArcs3[number2];
            if (amount <= arc2.mTime2) {
                if (arc2.linear) {
                    if (number == 0) {
                        return arc2.getLinearX(amount);
                    }

                    return arc2.getLinearY(amount);
                }

                arc2.setPoint(amount);
                if (number == 0) {
                    return this.mArcs[number2].getX();
                }

                return this.mArcs[number2].getY();
            }

            number2++;
        }
    }

    public void getPos(double amount, double[] values) {
        double amount2;
        if (this.mExtrapolate) {
            ArcCurveFit$Arc[] mArcs = this.mArcs;
            ArcCurveFit$Arc arc = mArcs[0];
            double amount3 = arc.mTime1;
            if (amount < amount3) {
                amount -= amount3;
                if (arc.linear) {
                    values[0] = arc.getLinearX(amount3) + this.mArcs[0].getLinearDX(amount3) * amount;
                    values[1] = this.mArcs[0].getLinearY(amount3) + amount * this.mArcs[0].getLinearDY(amount3);
                } else {
                    arc.setPoint(amount3);
                    values[0] = this.mArcs[0].getX() + this.mArcs[0].getDX() * amount;
                    values[1] = this.mArcs[0].getY() + amount * this.mArcs[0].getDY();
                }

                return;
            }

            amount2 = amount;
            if (amount > mArcs[mArcs.length - 1].mTime2) {
                amount2 = mArcs[mArcs.length - 1].mTime2;
                amount3 = amount - amount2;
                int number = mArcs.length - 1;
                ArcCurveFit$Arc arc2 = mArcs[number];
                if (arc2.linear) {
                    values[0] = arc2.getLinearX(amount2) + this.mArcs[number].getLinearDX(amount2) * amount3;
                    values[1] = this.mArcs[number].getLinearY(amount2) + amount3 * this.mArcs[number].getLinearDY(amount2);
                } else {
                    arc2.setPoint(amount);
                    values[0] = this.mArcs[number].getX() + this.mArcs[number].getDX() * amount3;
                    values[1] = this.mArcs[number].getY() + amount3 * this.mArcs[number].getDY();
                }

                return;
            }
        } else {
            ArcCurveFit$Arc[] mArcs2 = this.mArcs;
            amount2 = mArcs2[0].mTime1;
            double amount4 = amount;
            if (amount < amount2) {
                amount4 = amount2;
            }

            amount2 = amount4;
            if (amount4 > mArcs2[mArcs2.length - 1].mTime2) {
                amount2 = mArcs2[mArcs2.length - 1].mTime2;
            }
        }

        int number2 = 0;

        while (true) {
            ArcCurveFit$Arc[] mArcs3 = this.mArcs;
            if (number2 >= mArcs3.length) {
                return;
            }

            ArcCurveFit$Arc arc3 = mArcs3[number2];
            if (amount2 <= arc3.mTime2) {
                if (arc3.linear) {
                    values[0] = arc3.getLinearX(amount2);
                    values[1] = this.mArcs[number2].getLinearY(amount2);
                    return;
                }

                arc3.setPoint(amount2);
                values[0] = this.mArcs[number2].getX();
                values[1] = this.mArcs[number2].getY();
                return;
            }

            number2++;
        }
    }

    public void getPos(double amount, float[] values) {
        double amount2;
        if (this.mExtrapolate) {
            ArcCurveFit$Arc[] mArcs = this.mArcs;
            ArcCurveFit$Arc arc = mArcs[0];
            amount2 = arc.mTime1;
            if (amount < amount2) {
                amount -= amount2;
                if (arc.linear) {
                    values[0] = (float)(arc.getLinearX(amount2) + this.mArcs[0].getLinearDX(amount2) * amount);
                    values[1] = (float)(this.mArcs[0].getLinearY(amount2) + amount * this.mArcs[0].getLinearDY(amount2));
                } else {
                    arc.setPoint(amount2);
                    values[0] = (float)(this.mArcs[0].getX() + this.mArcs[0].getDX() * amount);
                    values[1] = (float)(this.mArcs[0].getY() + amount * this.mArcs[0].getDY());
                }

                return;
            }

            amount2 = amount;
            if (amount > mArcs[mArcs.length - 1].mTime2) {
                double amount3 = mArcs[mArcs.length - 1].mTime2;
                amount2 = amount - amount3;
                int number = mArcs.length - 1;
                arc = mArcs[number];
                if (arc.linear) {
                    values[0] = (float)(arc.getLinearX(amount3) + this.mArcs[number].getLinearDX(amount3) * amount2);
                    values[1] = (float)(this.mArcs[number].getLinearY(amount3) + amount2 * this.mArcs[number].getLinearDY(amount3));
                } else {
                    arc.setPoint(amount);
                    values[0] = (float)this.mArcs[number].getX();
                    values[1] = (float)this.mArcs[number].getY();
                }

                return;
            }
        } else {
            ArcCurveFit$Arc[] mArcs2 = this.mArcs;
            amount2 = mArcs2[0].mTime1;
            if (!(amount < amount2)) {
                amount2 = amount;
                if (amount > mArcs2[mArcs2.length - 1].mTime2) {
                    amount2 = mArcs2[mArcs2.length - 1].mTime2;
                }
            }
        }

        int number2 = 0;

        while (true) {
            ArcCurveFit$Arc[] mArcs3 = this.mArcs;
            if (number2 >= mArcs3.length) {
                return;
            }

            ArcCurveFit$Arc arc2 = mArcs3[number2];
            if (amount2 <= arc2.mTime2) {
                if (arc2.linear) {
                    values[0] = (float)arc2.getLinearX(amount2);
                    values[1] = (float)this.mArcs[number2].getLinearY(amount2);
                    return;
                }

                arc2.setPoint(amount2);
                values[0] = (float)this.mArcs[number2].getX();
                values[1] = (float)this.mArcs[number2].getY();
                return;
            }

            number2++;
        }
    }

    public double getSlope(double amount, int number) {
        ArcCurveFit$Arc[] mArcs = this.mArcs;
        byte octet = 0;
        double amount2 = mArcs[0].mTime1;
        double amount3 = amount;
        if (amount < amount2) {
            amount3 = amount2;
        }

        int number2 = octet;
        amount = amount3;
        if (amount3 > mArcs[mArcs.length - 1].mTime2) {
            amount = mArcs[mArcs.length - 1].mTime2;
            number2 = octet;
        }

        while (true) {
            mArcs = this.mArcs;
            if (number2 >= mArcs.length) {
                return Double.NaN;
            }

            ArcCurveFit$Arc arc = mArcs[number2];
            if (amount <= arc.mTime2) {
                if (arc.linear) {
                    if (number == 0) {
                        return arc.getLinearDX(amount);
                    }

                    return arc.getLinearDY(amount);
                }

                arc.setPoint(amount);
                if (number == 0) {
                    return this.mArcs[number2].getDX();
                }

                return this.mArcs[number2].getDY();
            }

            number2++;
        }
    }

    public void getSlope(double amount, double[] values) {
        ArcCurveFit$Arc[] mArcs = this.mArcs;
        double amount2 = mArcs[0].mTime1;
        if (!(amount < amount2)) {
            amount2 = amount;
            if (amount > mArcs[mArcs.length - 1].mTime2) {
                amount2 = mArcs[mArcs.length - 1].mTime2;
            }
        }

        int number = 0;

        while (true) {
            mArcs = this.mArcs;
            if (number >= mArcs.length) {
                return;
            }

            ArcCurveFit$Arc arc = mArcs[number];
            if (amount2 <= arc.mTime2) {
                if (arc.linear) {
                    values[0] = arc.getLinearDX(amount2);
                    values[1] = this.mArcs[number].getLinearDY(amount2);
                    return;
                }

                arc.setPoint(amount2);
                values[0] = this.mArcs[number].getDX();
                values[1] = this.mArcs[number].getDY();
                return;
            }

            number++;
        }
    }

    public double[] getTimePoints() {
        return this.mTime;
    }
}
