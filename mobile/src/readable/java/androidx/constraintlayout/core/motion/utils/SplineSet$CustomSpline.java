package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar;

/** SplineSet.java */
public class SplineSet$CustomSpline extends SplineSet {
    String mAttributeName;
    KeyFrameArray$CustomVar mConstraintAttributeList;
    float[] mTempValues;

    public SplineSet$CustomSpline(String text, KeyFrameArray$CustomVar mConstraintAttributeList) {
        this.mAttributeName = text.split(",")[1];
        this.mConstraintAttributeList = mConstraintAttributeList;
    }

    public void setPoint(int number, float amount) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    public void setPoint(int number, CustomVariable customVariable) {
        this.mConstraintAttributeList.append(number, customVariable);
    }

    public void setProperty(MotionWidget motionWidget, float amount) {
        super.mCurveFit.getPos(amount, this.mTempValues);
        this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(motionWidget, this.mTempValues);
    }

    public void setProperty(TypedValues typedValues, float amount) {
        this.setProperty((MotionWidget)typedValues, amount);
    }

    public void setup(int number) {
        int number2 = this.mConstraintAttributeList.size();
        int number3 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
        double[] values = new double[number2];
        this.mTempValues = new float[number3];
        double[][] values2 = new double[number2][number3];

        for (int index = 0; index < number2; index++) {
            int number4 = this.mConstraintAttributeList.keyAt(index);
            CustomVariable customVariable = this.mConstraintAttributeList.valueAt(index);
            values[index] = number4 * 0.01;
            customVariable.getValuesToInterpolate(this.mTempValues);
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
