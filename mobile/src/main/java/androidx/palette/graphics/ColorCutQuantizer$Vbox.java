package androidx.palette.graphics;

import java.util.Arrays;

/** ColorCutQuantizer.java */
class ColorCutQuantizer$Vbox {
    private int mLowerIndex;
    private int mMaxBlue;
    private int mMaxGreen;
    private int mMaxRed;
    private int mMinBlue;
    private int mMinGreen;
    private int mMinRed;
    private int mPopulation;
    private int mUpperIndex;
    final ColorCutQuantizer this$0;

    public ColorCutQuantizer$Vbox(ColorCutQuantizer this$0, int mLowerIndex, int mUpperIndex) {
        this.this$0 = this$0;
        this.mLowerIndex = mLowerIndex;
        this.mUpperIndex = mUpperIndex;
        this.fitBox();
    }

    public final boolean canSplit() {
        int colorCount = this.getColorCount();
        boolean flag = true;
        if (colorCount <= 1) {
            flag = false;
        }

        return flag;
    }

    public final int findSplitPoint() {
        int mLowerIndex = this.getLongestColorDimension();
        ColorCutQuantizer colorCutQuantizer = this.this$0;
        int[] indices = colorCutQuantizer.mColors;
        int[] indices2 = colorCutQuantizer.mHistogram;
        ColorCutQuantizer.modifySignificantOctet(indices, mLowerIndex, this.mLowerIndex, this.mUpperIndex);
        Arrays.sort(indices, this.mLowerIndex, this.mUpperIndex + 1);
        ColorCutQuantizer.modifySignificantOctet(indices, mLowerIndex, this.mLowerIndex, this.mUpperIndex);
        int number = this.mPopulation / 2;
        mLowerIndex = this.mLowerIndex;
        int number2 = 0;

        while (true) {
            int mUpperIndex = this.mUpperIndex;
            if (mLowerIndex > mUpperIndex) {
                return this.mLowerIndex;
            }

            number2 += indices2[indices[mLowerIndex]];
            if (number2 >= number) {
                return Math.min(mUpperIndex - 1, mLowerIndex);
            }

            mLowerIndex++;
        }
    }

    public final void fitBox() {
        ColorCutQuantizer colorCutQuantizer = this.this$0;
        int[] indices = colorCutQuantizer.mColors;
        int[] indices2 = colorCutQuantizer.mHistogram;
        int mLowerIndex = this.mLowerIndex;
        int number = Integer.MAX_VALUE;
        int number2 = Integer.MIN_VALUE;
        int number3 = Integer.MIN_VALUE;
        int number4 = number3;
        int number5 = 0;
        int number6 = Integer.MAX_VALUE;
        int number7 = Integer.MAX_VALUE;

        while (mLowerIndex <= this.mUpperIndex) {
            int number8 = indices[mLowerIndex];
            int number9 = number5 + indices2[number8];
            int number10 = ColorCutQuantizer.quantizedRed(number8);
            int number11 = ColorCutQuantizer.quantizedGreen(number8);
            number8 = ColorCutQuantizer.quantizedBlue(number8);
            number5 = number2;
            if (number10 > number2) {
                number5 = number10;
            }

            number2 = number;
            if (number10 < number) {
                number2 = number10;
            }

            number10 = number3;
            if (number11 > number3) {
                number10 = number11;
            }

            number3 = number6;
            if (number11 < number6) {
                number3 = number11;
            }

            number11 = number4;
            if (number8 > number4) {
                number11 = number8;
            }

            number4 = number7;
            if (number8 < number7) {
                number4 = number8;
            }

            mLowerIndex++;
            number = number2;
            number6 = number3;
            number7 = number4;
            number2 = number5;
            number3 = number10;
            number4 = number11;
            number5 = number9;
        }

        this.mMinRed = number;
        this.mMaxRed = number2;
        this.mMinGreen = number6;
        this.mMaxGreen = number3;
        this.mMinBlue = number7;
        this.mMaxBlue = number4;
        this.mPopulation = number5;
    }

    public final Palette$Swatch getAverageColor() {
        ColorCutQuantizer colorCutQuantizer = this.this$0;
        int[] indices = colorCutQuantizer.mColors;
        int[] indices2 = colorCutQuantizer.mHistogram;
        int mLowerIndex = this.mLowerIndex;
        int number = 0;
        int number2 = 0;
        int number3 = 0;

        int number4;
        for (number4 = number3; mLowerIndex <= this.mUpperIndex; mLowerIndex++) {
            int number5 = indices[mLowerIndex];
            int number6 = indices2[number5];
            number2 += number6;
            number += ColorCutQuantizer.quantizedRed(number5) * number6;
            number3 += ColorCutQuantizer.quantizedGreen(number5) * number6;
            number4 += number6 * ColorCutQuantizer.quantizedBlue(number5);
        }

        float amount = number;
        float amount2 = number2;
        return new Palette$Swatch(ColorCutQuantizer.approximateToRgb888(Math.round(amount / amount2), Math.round(number3 / amount2), Math.round(number4 / amount2)), number2);
    }

    public final int getColorCount() {
        return this.mUpperIndex + 1 - this.mLowerIndex;
    }

    public final int getLongestColorDimension() {
        int number = this.mMaxRed - this.mMinRed;
        int number2 = this.mMaxGreen - this.mMinGreen;
        int number3 = this.mMaxBlue - this.mMinBlue;
        if (number >= number2 && number >= number3) {
            return -3;
        } else {
            return number2 >= number && number2 >= number3 ? -2 : -1;
        }
    }

    public final int getVolume() {
        return (this.mMaxRed - this.mMinRed + 1) * (this.mMaxGreen - this.mMinGreen + 1) * (this.mMaxBlue - this.mMinBlue + 1);
    }

    public final ColorCutQuantizer$Vbox splitBox() {
        if (this.canSplit()) {
            int number = this.findSplitPoint();
            ColorCutQuantizer$Vbox vbox = new ColorCutQuantizer$Vbox(this.this$0, number + 1, this.mUpperIndex);
            this.mUpperIndex = number;
            this.fitBox();
            return vbox;
        } else {
            throw new IllegalStateException("Can not split a box with only 1 color");
        }
    }
}
