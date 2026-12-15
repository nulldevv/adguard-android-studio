package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/** Flow.java */
class Flow$WidgetsList {
    private ConstraintWidget biggest;
    int biggestDimension;
    private ConstraintAnchor mBottom;
    private int mCount;
    private int mHeight;
    private ConstraintAnchor mLeft;
    private int mMax;
    private int mNbMatchConstraintsWidgets;
    private int mOrientation;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    private ConstraintAnchor mRight;
    private int mStartIndex;
    private ConstraintAnchor mTop;
    private int mWidth;
    final Flow this$0;

    public Flow$WidgetsList(Flow this$0, int mOrientation, ConstraintAnchor mLeft, ConstraintAnchor mTop, ConstraintAnchor mRight, ConstraintAnchor mBottom, int mMax) {
        this.this$0 = this$0;
        this.biggest = null;
        this.biggestDimension = 0;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mStartIndex = 0;
        this.mCount = 0;
        this.mNbMatchConstraintsWidgets = 0;
        this.mMax = 0;
        this.mOrientation = mOrientation;
        this.mLeft = mLeft;
        this.mTop = mTop;
        this.mRight = mRight;
        this.mBottom = mBottom;
        this.mPaddingLeft = this$0.getPaddingLeft();
        this.mPaddingTop = this$0.getPaddingTop();
        this.mPaddingRight = this$0.getPaddingRight();
        this.mPaddingBottom = this$0.getPaddingBottom();
        this.mMax = mMax;
    }

    public static ConstraintWidget access$2000(Flow$WidgetsList widgetsList) {
        return widgetsList.biggest;
    }

    private void recomputeDimensions() {
        this.mWidth = 0;
        this.mHeight = 0;
        this.biggest = null;
        this.biggestDimension = 0;
        int mCount = this.mCount;

        for (int index = 0; index < mCount && this.mStartIndex + index < Flow.access$400(this.this$0); index++) {
            ConstraintWidget constraintWidget = Flow.access$500(this.this$0)[this.mStartIndex + index];
            if (this.mOrientation == 0) {
                int width = constraintWidget.getWidth();
                int number = Flow.access$000(this.this$0);
                if (constraintWidget.getVisibility() == 8) {
                    number = 0;
                }

                this.mWidth += width + number;
                number = Flow.access$300(this.this$0, constraintWidget, this.mMax);
                if (this.biggest == null || this.biggestDimension < number) {
                    this.biggest = constraintWidget;
                    this.biggestDimension = number;
                    this.mHeight = number;
                }
            } else {
                int number2 = Flow.access$200(this.this$0, constraintWidget, this.mMax);
                int number3 = Flow.access$300(this.this$0, constraintWidget, this.mMax);
                int number4 = Flow.access$100(this.this$0);
                if (constraintWidget.getVisibility() == 8) {
                    number4 = 0;
                }

                this.mHeight += number3 + number4;
                if (this.biggest == null || this.biggestDimension < number2) {
                    this.biggest = constraintWidget;
                    this.biggestDimension = number2;
                    this.mWidth = number2;
                }
            }
        }
    }

    public void add(ConstraintWidget biggest) {
        int mOrientation = this.mOrientation;
        int number = 0;
        int number2 = 0;
        if (mOrientation == 0) {
            mOrientation = Flow.access$200(this.this$0, biggest, this.mMax);
            if (biggest.getHorizontalDimensionBehaviour() == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.mNbMatchConstraintsWidgets++;
                mOrientation = 0;
            }

            number = Flow.access$000(this.this$0);
            if (biggest.getVisibility() == 8) {
                number = number2;
            }

            this.mWidth += mOrientation + number;
            mOrientation = Flow.access$300(this.this$0, biggest, this.mMax);
            if (this.biggest == null || this.biggestDimension < mOrientation) {
                this.biggest = biggest;
                this.biggestDimension = mOrientation;
                this.mHeight = mOrientation;
            }
        } else {
            int number3 = Flow.access$200(this.this$0, biggest, this.mMax);
            mOrientation = Flow.access$300(this.this$0, biggest, this.mMax);
            if (biggest.getVerticalDimensionBehaviour() == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.mNbMatchConstraintsWidgets++;
                mOrientation = 0;
            }

            number2 = Flow.access$100(this.this$0);
            if (biggest.getVisibility() != 8) {
                number = number2;
            }

            this.mHeight += mOrientation + number;
            if (this.biggest == null || this.biggestDimension < number3) {
                this.biggest = biggest;
                this.biggestDimension = number3;
                this.mWidth = number3;
            }
        }

        this.mCount++;
    }

    public void clear() {
        this.biggestDimension = 0;
        this.biggest = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mStartIndex = 0;
        this.mCount = 0;
        this.mNbMatchConstraintsWidgets = 0;
    }

    public void createConstraints(boolean flag, int number, boolean flag2) {
        int mCount = this.mCount;

        for (int index = 0; index < mCount && this.mStartIndex + index < Flow.access$400(this.this$0); index++) {
            ConstraintWidget constraintWidget = Flow.access$500(this.this$0)[this.mStartIndex + index];
            if (constraintWidget != null) {
                constraintWidget.resetAnchors();
            }
        }

        if (mCount != 0 && this.biggest != null) {
            boolean flag3 = flag2 && number == 0;

            int mOrientation = 0;
            int number2 = -1;
            int number3 = -1;

            while (mOrientation < mCount) {
                int number4;
                if (flag) {
                    number4 = mCount - 1 - mOrientation;
                } else {
                    number4 = mOrientation;
                }

                if (this.mStartIndex + number4 >= Flow.access$400(this.this$0)) {
                    break;
                }

                int number5 = number2;
                int number6 = number3;
                if (Flow.access$500(this.this$0)[this.mStartIndex + number4].getVisibility() == 0) {
                    number3 = number2;
                    if (number2 == -1) {
                        number3 = mOrientation;
                    }

                    number6 = mOrientation;
                    number5 = number3;
                }

                mOrientation++;
                number2 = number5;
                number3 = number6;
            }

            mOrientation = this.mOrientation;
            ConstraintWidget constraintWidget2 = null;
            ConstraintWidget constraintWidget3 = null;
            if (mOrientation == 0) {
                ConstraintWidget biggest = this.biggest;
                biggest.setVerticalChainStyle(Flow.access$600(this.this$0));
                int mPaddingTop = this.mPaddingTop;
                mOrientation = mPaddingTop;
                if (number > 0) {
                    mOrientation = mPaddingTop + Flow.access$100(this.this$0);
                }

                biggest.mTop.connect(this.mTop, mOrientation);
                if (flag2) {
                    biggest.mBottom.connect(this.mBottom, this.mPaddingBottom);
                }

                if (number > 0) {
                    this.mTop.mOwner.mBottom.connect(biggest.mTop, 0);
                }

                label266: {
                    if (Flow.access$700(this.this$0) == 3 && !biggest.hasBaseline()) {
                        for (int index2 = 0; index2 < mCount; index2++) {
                            if (flag) {
                                mOrientation = mCount - 1 - index2;
                            } else {
                                mOrientation = index2;
                            }

                            if (this.mStartIndex + mOrientation >= Flow.access$400(this.this$0)) {
                                break;
                            }

                            constraintWidget2 = Flow.access$500(this.this$0)[this.mStartIndex + mOrientation];
                            if (constraintWidget2.hasBaseline()) {
                                break label266;
                            }
                        }
                    }

                    constraintWidget2 = biggest;
                }

                mOrientation = 0;

                while (mOrientation < mCount) {
                    if (flag) {
                        number = mCount - 1 - mOrientation;
                    } else {
                        number = mOrientation;
                    }

                    if (this.mStartIndex + number >= Flow.access$400(this.this$0)) {
                        break;
                    }

                    ConstraintWidget constraintWidget4 = Flow.access$500(this.this$0)[this.mStartIndex + number];
                    if (mOrientation == 0) {
                        constraintWidget4.connect(constraintWidget4.mLeft, this.mLeft, this.mPaddingLeft);
                    }

                    if (number == 0) {
                        mPaddingTop = Flow.access$800(this.this$0);
                        float amount = Flow.access$900(this.this$0);
                        float amount2 = amount;
                        if (flag) {
                            amount2 = 1.0F - amount;
                        }

                        label239: {
                            label311: {
                                if (this.mStartIndex == 0 && Flow.access$1000(this.this$0) != -1) {
                                    number = Flow.access$1000(this.this$0);
                                    if (!flag) {
                                        amount2 = Flow.access$1100(this.this$0);
                                        break label311;
                                    }

                                    amount2 = Flow.access$1100(this.this$0);
                                } else {
                                    number = mPaddingTop;
                                    amount = amount2;
                                    if (!flag2) {
                                        break label239;
                                    }

                                    number = mPaddingTop;
                                    amount = amount2;
                                    if (Flow.access$1200(this.this$0) == -1) {
                                        break label239;
                                    }

                                    number = Flow.access$1200(this.this$0);
                                    if (!flag) {
                                        amount2 = Flow.access$1300(this.this$0);
                                        break label311;
                                    }

                                    amount2 = Flow.access$1300(this.this$0);
                                }

                                amount2 = 1.0F - amount2;
                            }

                            amount = amount2;
                        }

                        constraintWidget4.setHorizontalChainStyle(number);
                        constraintWidget4.setHorizontalBiasPercent(amount);
                    }

                    if (mOrientation == mCount - 1) {
                        constraintWidget4.connect(constraintWidget4.mRight, this.mRight, this.mPaddingRight);
                    }

                    if (constraintWidget3 != null) {
                        constraintWidget4.mLeft.connect(constraintWidget3.mRight, Flow.access$000(this.this$0));
                        if (mOrientation == number2) {
                            constraintWidget4.mLeft.setGoneMargin(this.mPaddingLeft);
                        }

                        constraintWidget3.mRight.connect(constraintWidget4.mLeft, 0);
                        if (mOrientation == number3 + 1) {
                            constraintWidget3.mRight.setGoneMargin(this.mPaddingRight);
                        }
                    }

                    if (constraintWidget4 != biggest) {
                        if (Flow.access$700(this.this$0) == 3 && constraintWidget2.hasBaseline() && constraintWidget4 != constraintWidget2 && constraintWidget4.hasBaseline()) {
                            constraintWidget4.mBaseline.connect(constraintWidget2.mBaseline, 0);
                        } else {
                            number = Flow.access$700(this.this$0);
                            if (number != 0) {
                                if (number != 1) {
                                    if (flag3) {
                                        constraintWidget4.mTop.connect(this.mTop, this.mPaddingTop);
                                        constraintWidget4.mBottom.connect(this.mBottom, this.mPaddingBottom);
                                    } else {
                                        constraintWidget4.mTop.connect(biggest.mTop, 0);
                                        constraintWidget4.mBottom.connect(biggest.mBottom, 0);
                                    }
                                } else {
                                    constraintWidget4.mBottom.connect(biggest.mBottom, 0);
                                }
                            } else {
                                constraintWidget4.mTop.connect(biggest.mTop, 0);
                            }
                        }
                    }

                    mOrientation++;
                    constraintWidget3 = constraintWidget4;
                }
            } else {
                ConstraintWidget biggest2 = this.biggest;
                biggest2.setHorizontalChainStyle(Flow.access$800(this.this$0));
                int mPaddingLeft = this.mPaddingLeft;
                mOrientation = mPaddingLeft;
                if (number > 0) {
                    mOrientation = mPaddingLeft + Flow.access$000(this.this$0);
                }

                if (flag) {
                    biggest2.mRight.connect(this.mRight, mOrientation);
                    if (flag2) {
                        biggest2.mLeft.connect(this.mLeft, this.mPaddingRight);
                    }

                    if (number > 0) {
                        this.mRight.mOwner.mLeft.connect(biggest2.mRight, 0);
                    }
                } else {
                    biggest2.mLeft.connect(this.mLeft, mOrientation);
                    if (flag2) {
                        biggest2.mRight.connect(this.mRight, this.mPaddingRight);
                    }

                    if (number > 0) {
                        this.mLeft.mOwner.mRight.connect(biggest2.mLeft, 0);
                    }
                }

                mOrientation = 0;

                while (mOrientation < mCount && this.mStartIndex + mOrientation < Flow.access$400(this.this$0)) {
                    constraintWidget3 = Flow.access$500(this.this$0)[this.mStartIndex + mOrientation];
                    if (mOrientation == 0) {
                        constraintWidget3.connect(constraintWidget3.mTop, this.mTop, this.mPaddingTop);
                        mPaddingLeft = Flow.access$600(this.this$0);
                        float amount3 = Flow.access$1400(this.this$0);
                        float amount4;
                        if (this.mStartIndex == 0 && Flow.access$1500(this.this$0) != -1) {
                            number = Flow.access$1500(this.this$0);
                            amount4 = Flow.access$1600(this.this$0);
                        } else {
                            number = mPaddingLeft;
                            amount4 = amount3;
                            if (flag2) {
                                number = mPaddingLeft;
                                amount4 = amount3;
                                if (Flow.access$1700(this.this$0) != -1) {
                                    number = Flow.access$1700(this.this$0);
                                    amount4 = Flow.access$1800(this.this$0);
                                }
                            }
                        }

                        constraintWidget3.setVerticalChainStyle(number);
                        constraintWidget3.setVerticalBiasPercent(amount4);
                    }

                    if (mOrientation == mCount - 1) {
                        constraintWidget3.connect(constraintWidget3.mBottom, this.mBottom, this.mPaddingBottom);
                    }

                    if (constraintWidget2 != null) {
                        constraintWidget3.mTop.connect(constraintWidget2.mBottom, Flow.access$100(this.this$0));
                        if (mOrientation == number2) {
                            constraintWidget3.mTop.setGoneMargin(this.mPaddingTop);
                        }

                        constraintWidget2.mBottom.connect(constraintWidget3.mTop, 0);
                        if (mOrientation == number3 + 1) {
                            constraintWidget2.mBottom.setGoneMargin(this.mPaddingBottom);
                        }
                    }

                    if (constraintWidget3 != biggest2) {
                        if (flag) {
                            number = Flow.access$1900(this.this$0);
                            if (number != 0) {
                                if (number != 1) {
                                    if (number == 2) {
                                        constraintWidget3.mLeft.connect(biggest2.mLeft, 0);
                                        constraintWidget3.mRight.connect(biggest2.mRight, 0);
                                    }
                                } else {
                                    constraintWidget3.mLeft.connect(biggest2.mLeft, 0);
                                }
                            } else {
                                constraintWidget3.mRight.connect(biggest2.mRight, 0);
                            }
                        } else {
                            number = Flow.access$1900(this.this$0);
                            if (number != 0) {
                                if (number != 1) {
                                    if (number == 2) {
                                        if (flag3) {
                                            constraintWidget3.mLeft.connect(this.mLeft, this.mPaddingLeft);
                                            constraintWidget3.mRight.connect(this.mRight, this.mPaddingRight);
                                        } else {
                                            constraintWidget3.mLeft.connect(biggest2.mLeft, 0);
                                            constraintWidget3.mRight.connect(biggest2.mRight, 0);
                                        }
                                    }
                                } else {
                                    constraintWidget3.mRight.connect(biggest2.mRight, 0);
                                }
                            } else {
                                constraintWidget3.mLeft.connect(biggest2.mLeft, 0);
                            }
                        }
                    }

                    mOrientation++;
                    constraintWidget2 = constraintWidget3;
                }
            }
        }
    }

    public int getHeight() {
        return this.mOrientation == 1 ? this.mHeight - Flow.access$100(this.this$0) : this.mHeight;
    }

    public int getWidth() {
        return this.mOrientation == 0 ? this.mWidth - Flow.access$000(this.this$0) : this.mWidth;
    }

    public void measureMatchConstraints(int number) {
        int mNbMatchConstraintsWidgets = this.mNbMatchConstraintsWidgets;
        if (mNbMatchConstraintsWidgets != 0) {
            int mCount = this.mCount;
            mNbMatchConstraintsWidgets = number / mNbMatchConstraintsWidgets;

            for (int index = 0; index < mCount && this.mStartIndex + index < Flow.access$400(this.this$0); index++) {
                ConstraintWidget constraintWidget = Flow.access$500(this.this$0)[this.mStartIndex + index];
                if (this.mOrientation == 0) {
                    if (constraintWidget != null && constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.mMatchConstraintDefaultWidth == 0
                        )
                     {
                        this.this$0.measure(constraintWidget, ConstraintWidget$DimensionBehaviour.FIXED, mNbMatchConstraintsWidgets, constraintWidget.getVerticalDimensionBehaviour(), constraintWidget.getHeight());
                    }
                } else if (constraintWidget != null
                    && constraintWidget.getVerticalDimensionBehaviour() == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
                    && constraintWidget.mMatchConstraintDefaultHeight == 0) {
                    this.this$0.measure(constraintWidget, constraintWidget.getHorizontalDimensionBehaviour(), constraintWidget.getWidth(), ConstraintWidget$DimensionBehaviour.FIXED, mNbMatchConstraintsWidgets);
                }
            }

            this.recomputeDimensions();
        }
    }

    public void setStartIndex(int mStartIndex) {
        this.mStartIndex = mStartIndex;
    }

    public void setup(
        int var1, ConstraintAnchor var2, ConstraintAnchor var3, ConstraintAnchor var4, ConstraintAnchor var5, int var6, int var7, int var8, int var9, int var10
    ) {
        this.mOrientation = var1;
        this.mLeft = var2;
        this.mTop = var3;
        this.mRight = var4;
        this.mBottom = var5;
        this.mPaddingLeft = var6;
        this.mPaddingTop = var7;
        this.mPaddingRight = var8;
        this.mPaddingBottom = var9;
        this.mMax = var10;
    }
}
