package androidx.constraintlayout.motion.utils;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;

/** ViewSpline.java */
public class ViewSpline$CustomSet extends ViewSpline {
    String mAttributeName;
    SparseArray mConstraintAttributeList;
    float[] mTempValues;

    public ViewSpline$CustomSet(String text, SparseArray mConstraintAttributeList) {
        this.mAttributeName = text.split(",")[1];
        this.mConstraintAttributeList = mConstraintAttributeList;
    }

    public void setPoint(int number, float amount) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    public void setPoint(int number, ConstraintAttribute constraintAttribute) {
        this.mConstraintAttributeList.append(number, constraintAttribute);
    }

    public void setProperty(View view, float amount) {
        super.mCurveFit.getPos(amount, this.mTempValues);
        ((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0)).setInterpolatedValue(view, this.mTempValues);
    }

    public void setup(int number) {
        int number2 = this.mConstraintAttributeList.size();
        int number3 = ((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0)).numberOfInterpolatedValues();
        double[] values = new double[number2];
        this.mTempValues = new float[number3];
        double[][] values2 = new double[number2][number3];

        for (int index = 0; index < number2; index++) {
            int number4 = this.mConstraintAttributeList.keyAt(index);
            ConstraintAttribute constraintAttribute = (ConstraintAttribute)this.mConstraintAttributeList.valueAt(index);
            values[index] = number4 * 0.01;
            constraintAttribute.getValuesToInterpolate(this.mTempValues);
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
