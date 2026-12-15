package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

public class Dimension {
    public static final Object FIXED_DIMENSION = new Object();
    public static final Object PARENT_DIMENSION = new Object();
    public static final Object PERCENT_DIMENSION = new Object();
    public static final Object RATIO_DIMENSION = new Object();
    public static final Object SPREAD_DIMENSION = new Object();
    public static final Object WRAP_DIMENSION = new Object();
    private final int WRAP_CONTENT = -2;
    Object mInitialValue;
    boolean mIsSuggested;
    int mMax;
    int mMin = 0;
    float mPercent;
    String mRatioString;
    int mValue;

    private Dimension() {
        this.mMax = Integer.MAX_VALUE;
        this.mPercent = 1.0F;
        this.mValue = 0;
        this.mRatioString = null;
        this.mInitialValue = WRAP_DIMENSION;
        this.mIsSuggested = false;
    }

    private Dimension(Object mInitialValue) {
        this.mMax = Integer.MAX_VALUE;
        this.mPercent = 1.0F;
        this.mValue = 0;
        this.mRatioString = null;
        this.mIsSuggested = false;
        this.mInitialValue = mInitialValue;
    }

    public static Dimension Fixed(int number) {
        Dimension dimension = new Dimension(FIXED_DIMENSION);
        dimension.fixed(number);
        return dimension;
    }

    public static Dimension Fixed(Object value) {
        Dimension dimension = new Dimension(FIXED_DIMENSION);
        dimension.fixed(value);
        return dimension;
    }

    public static Dimension Parent() {
        return new Dimension(PARENT_DIMENSION);
    }

    public static Dimension Percent(Object value, float amount) {
        Dimension dimension = new Dimension(PERCENT_DIMENSION);
        dimension.percent(value, amount);
        return dimension;
    }

    public static Dimension Ratio(String text) {
        Dimension dimension = new Dimension(RATIO_DIMENSION);
        dimension.ratio(text);
        return dimension;
    }

    public static Dimension Spread() {
        return new Dimension(SPREAD_DIMENSION);
    }

    public static Dimension Suggested(int number) {
        Dimension dimension = new Dimension();
        dimension.suggested(number);
        return dimension;
    }

    public static Dimension Suggested(Object value) {
        Dimension dimension = new Dimension();
        dimension.suggested(value);
        return dimension;
    }

    public static Dimension Wrap() {
        return new Dimension(WRAP_DIMENSION);
    }

    public void apply(State state, ConstraintWidget constraintWidget, int mMin) {
        String mRatioString = this.mRatioString;
        if (mRatioString != null) {
            constraintWidget.setDimensionRatio(mRatioString);
        }

        byte octet = 2;
        if (mMin == 0) {
            if (this.mIsSuggested) {
                constraintWidget.setHorizontalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
                Object mInitialValue = this.mInitialValue;
                byte octet2;
                if (mInitialValue == WRAP_DIMENSION) {
                    octet2 = 1;
                } else if (mInitialValue == PERCENT_DIMENSION) {
                    octet2 = octet;
                } else {
                    octet2 = 0;
                }

                constraintWidget.setHorizontalMatchStyle(octet2, this.mMin, this.mMax, this.mPercent);
            } else {
                mMin = this.mMin;
                if (mMin > 0) {
                    constraintWidget.setMinWidth(mMin);
                }

                mMin = this.mMax;
                if (mMin < Integer.MAX_VALUE) {
                    constraintWidget.setMaxWidth(mMin);
                }

                Object mInitialValue2 = this.mInitialValue;
                if (mInitialValue2 == WRAP_DIMENSION) {
                    constraintWidget.setHorizontalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
                } else if (mInitialValue2 == PARENT_DIMENSION) {
                    constraintWidget.setHorizontalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
                } else if (mInitialValue2 == null) {
                    constraintWidget.setHorizontalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.FIXED);
                    constraintWidget.setWidth(this.mValue);
                }
            }
        } else if (this.mIsSuggested) {
            constraintWidget.setVerticalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            Object mInitialValue3 = this.mInitialValue;
            byte octet3;
            if (mInitialValue3 == WRAP_DIMENSION) {
                octet3 = 1;
            } else if (mInitialValue3 == PERCENT_DIMENSION) {
                octet3 = octet;
            } else {
                octet3 = 0;
            }

            constraintWidget.setVerticalMatchStyle(octet3, this.mMin, this.mMax, this.mPercent);
        } else {
            mMin = this.mMin;
            if (mMin > 0) {
                constraintWidget.setMinHeight(mMin);
            }

            mMin = this.mMax;
            if (mMin < Integer.MAX_VALUE) {
                constraintWidget.setMaxHeight(mMin);
            }

            Object mInitialValue4 = this.mInitialValue;
            if (mInitialValue4 == WRAP_DIMENSION) {
                constraintWidget.setVerticalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
            } else if (mInitialValue4 == PARENT_DIMENSION) {
                constraintWidget.setVerticalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
            } else if (mInitialValue4 == null) {
                constraintWidget.setVerticalDimensionBehaviour(ConstraintWidget$DimensionBehaviour.FIXED);
                constraintWidget.setHeight(this.mValue);
            }
        }
    }

    public boolean equalsFixedValue(int number) {
        return this.mInitialValue == null && this.mValue == number;
    }

    public Dimension fixed(int mValue) {
        this.mInitialValue = null;
        this.mValue = mValue;
        return this;
    }

    public Dimension fixed(Object mInitialValue) {
        this.mInitialValue = mInitialValue;
        if (mInitialValue instanceof Integer) {
            this.mValue = (Integer)mInitialValue;
            this.mInitialValue = null;
        }

        return this;
    }

    public int getValue() {
        return this.mValue;
    }

    public Dimension max(int mMax) {
        if (this.mMax >= 0) {
            this.mMax = mMax;
        }

        return this;
    }

    public Dimension max(Object value) {
        Object value2 = WRAP_DIMENSION;
        if (value == value2 && this.mIsSuggested) {
            this.mInitialValue = value2;
            this.mMax = Integer.MAX_VALUE;
        }

        return this;
    }

    public Dimension min(int mMin) {
        if (mMin >= 0) {
            this.mMin = mMin;
        }

        return this;
    }

    public Dimension min(Object value) {
        if (value == WRAP_DIMENSION) {
            this.mMin = -2;
        }

        return this;
    }

    public Dimension percent(Object value, float mPercent) {
        this.mPercent = mPercent;
        return this;
    }

    public Dimension ratio(String mRatioString) {
        this.mRatioString = mRatioString;
        return this;
    }

    public void setValue(int mValue) {
        this.mIsSuggested = false;
        this.mInitialValue = null;
        this.mValue = mValue;
    }

    public Dimension suggested(int number) {
        this.mIsSuggested = true;
        return this;
    }

    public Dimension suggested(Object mInitialValue) {
        this.mInitialValue = mInitialValue;
        this.mIsSuggested = true;
        return this;
    }
}
