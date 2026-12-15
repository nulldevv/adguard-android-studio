package androidx.constraintlayout.motion.utils;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.widget.ConstraintAttribute;

/** ViewTimeCycle.java */
public class ViewTimeCycle$CustomSet extends ViewTimeCycle {
    String mAttributeName;
    float[] mCache;
    SparseArray mConstraintAttributeList;
    float[] mTempValues;
    SparseArray mWaveProperties = new SparseArray();

    public ViewTimeCycle$CustomSet(String text, SparseArray mConstraintAttributeList) {
        this.mAttributeName = text.split(",")[1];
        this.mConstraintAttributeList = mConstraintAttributeList;
    }

    public void setPoint(int number, float amount, float amount2, int number2, float amount3) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
    }

    public void setPoint(int number, ConstraintAttribute constraintAttribute, float amount, int number2, float amount2) {
        this.mConstraintAttributeList.append(number, constraintAttribute);
        this.mWaveProperties.append(number, new float[]{amount, amount2});
        super.mWaveShape = Math.max(super.mWaveShape, number2);
    }

    public boolean setProperty(View view, float amount, long number, KeyCache keyCache) {
        super.mCurveFit.getPos(amount, this.mTempValues);
        float[] mTempValues = this.mTempValues;
        amount = mTempValues[mTempValues.length - 2];
        float amount2 = mTempValues[mTempValues.length - 1];
        long number2 = super.last_time;
        if (Float.isNaN(super.last_cycle)) {
            float floatValue = keyCache.getFloatValue(view, this.mAttributeName, 0);
            super.last_cycle = floatValue;
            if (Float.isNaN(floatValue)) {
                super.last_cycle = 0.0F;
            }
        }

        float amount3 = (float)((super.last_cycle + (number - number2) * 1.0E-9 * amount) % 1.0);
        super.last_cycle = amount3;
        super.last_time = number;
        float amount4 = this.calcWave(amount3);
        super.mContinue = false;
        int number3 = 0;

        while (true) {
            float[] mCache = this.mCache;
            if (number3 >= mCache.length) {
                ((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0)).setInterpolatedValue(view, this.mCache);
                if (amount != 0.0F) {
                    super.mContinue = true;
                }

                return super.mContinue;
            }

            boolean flag = super.mContinue;
            amount3 = this.mTempValues[number3];
            boolean flag2 = amount3 != 0.0;

            super.mContinue = flag | flag2;
            mCache[number3] = amount3 * amount4 + amount2;
            number3++;
        }
    }

    public void setup(int number) {
        int number2 = this.mConstraintAttributeList.size();
        int number3 = ((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0)).numberOfInterpolatedValues();
        double[] values = new double[number2];
        int number4 = number3 + 2;
        this.mTempValues = new float[number4];
        this.mCache = new float[number3];
        double[][] values2 = new double[number2][number4];

        for (int index = 0; index < number2; index++) {
            int number5 = this.mConstraintAttributeList.keyAt(index);
            ConstraintAttribute constraintAttribute = (ConstraintAttribute)this.mConstraintAttributeList.valueAt(index);
            float[] values3 = (float[])this.mWaveProperties.valueAt(index);
            values[index] = number5 * 0.01;
            constraintAttribute.getValuesToInterpolate(this.mTempValues);
            number5 = 0;

            while (true) {
                float[] mTempValues = this.mTempValues;
                if (number5 >= mTempValues.length) {
                    double[] values4 = values2[index];
                    values4[number3] = values3[0];
                    values4[number3 + 1] = values3[1];
                    break;
                }

                values2[index][number5] = mTempValues[number5];
                number5++;
            }
        }

        super.mCurveFit = CurveFit.get(number, values, values2);
    }
}
