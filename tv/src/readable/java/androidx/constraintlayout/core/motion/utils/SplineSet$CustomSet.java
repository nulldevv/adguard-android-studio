package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray;
import androidx.constraintlayout.core.state.WidgetFrame;

/** SplineSet.java */
public class SplineSet$CustomSet extends SplineSet {
    String mAttributeName;
    KeyFrameArray$CustomArray mConstraintAttributeList;
    float[] mTempValues;

    public SplineSet$CustomSet(String text, KeyFrameArray$CustomArray mConstraintAttributeList) {
        this.mAttributeName = text.split(",")[1];
        this.mConstraintAttributeList = mConstraintAttributeList;
    }

    public void setPoint(int number, float amount) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    public void setPoint(int number, CustomAttribute customAttribute) {
        this.mConstraintAttributeList.append(number, customAttribute);
    }

    public void setProperty(WidgetFrame widgetFrame, float amount) {
        super.mCurveFit.getPos(amount, this.mTempValues);
        this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(widgetFrame, this.mTempValues);
    }

    public void setup(int number) {
        int number2 = this.mConstraintAttributeList.size();
        int number3 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
        double[] values = new double[number2];
        this.mTempValues = new float[number3];
        double[][] values2 = new double[number2][number3];

        for (int index = 0; index < number2; index++) {
            int number4 = this.mConstraintAttributeList.keyAt(index);
            CustomAttribute customAttribute = this.mConstraintAttributeList.valueAt(index);
            values[index] = number4 * 0.01;
            customAttribute.getValuesToInterpolate(this.mTempValues);
            number4 = 0;

            while (true) {
                float[] mTempValues = this.mTempValues;
                if (number4 >= mTempValues.length) {
                    break;
                }

                values2[index][number4] = mTempValues[number4];
                number4++;
            }
        }

        super.mCurveFit = CurveFit.get(number, values, values2);
    }
}
