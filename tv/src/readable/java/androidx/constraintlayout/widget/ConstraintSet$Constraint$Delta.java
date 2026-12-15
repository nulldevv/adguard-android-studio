package androidx.constraintlayout.widget;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$Constraint;
import java.util.Arrays;

/** ConstraintSet.java */
class ConstraintSet$Constraint$Delta {
    private static final int INITIAL_BOOLEAN = 4;
    private static final int INITIAL_FLOAT = 10;
    private static final int INITIAL_INT = 10;
    private static final int INITIAL_STRING = 5;
    int mCountBoolean;
    int mCountFloat;
    int mCountInt;
    int mCountString;
    int[] mTypeBoolean;
    int[] mTypeFloat;
    int[] mTypeInt = new int[10];
    int[] mTypeString;
    boolean[] mValueBoolean;
    float[] mValueFloat;
    int[] mValueInt = new int[10];
    String[] mValueString;

    public ConstraintSet$Constraint$Delta() {
        this.mCountInt = 0;
        this.mTypeFloat = new int[10];
        this.mValueFloat = new float[10];
        this.mCountFloat = 0;
        this.mTypeString = new int[5];
        this.mValueString = new String[5];
        this.mCountString = 0;
        this.mTypeBoolean = new int[4];
        this.mValueBoolean = new boolean[4];
        this.mCountBoolean = 0;
    }

    public void add(int number, float amount) {
        int mCountFloat = this.mCountFloat;
        int[] mTypeFloat = this.mTypeFloat;
        if (mCountFloat >= mTypeFloat.length) {
            this.mTypeFloat = Arrays.copyOf(mTypeFloat, mTypeFloat.length * 2);
            float[] mValueFloat = this.mValueFloat;
            this.mValueFloat = Arrays.copyOf(mValueFloat, mValueFloat.length * 2);
        }

        mTypeFloat = this.mTypeFloat;
        mCountFloat = this.mCountFloat;
        mTypeFloat[mCountFloat] = number;
        float[] mValueFloat2 = this.mValueFloat;
        this.mCountFloat = mCountFloat + 1;
        mValueFloat2[mCountFloat] = amount;
    }

    public void add(int number, int number2) {
        int mCountInt = this.mCountInt;
        int[] mTypeInt = this.mTypeInt;
        if (mCountInt >= mTypeInt.length) {
            this.mTypeInt = Arrays.copyOf(mTypeInt, mTypeInt.length * 2);
            mTypeInt = this.mValueInt;
            this.mValueInt = Arrays.copyOf(mTypeInt, mTypeInt.length * 2);
        }

        mTypeInt = this.mTypeInt;
        mCountInt = this.mCountInt;
        mTypeInt[mCountInt] = number;
        mTypeInt = this.mValueInt;
        this.mCountInt = mCountInt + 1;
        mTypeInt[mCountInt] = number2;
    }

    public void add(int number, String text) {
        int mCountString = this.mCountString;
        int[] mTypeString = this.mTypeString;
        if (mCountString >= mTypeString.length) {
            this.mTypeString = Arrays.copyOf(mTypeString, mTypeString.length * 2);
            String[] mValueString = this.mValueString;
            this.mValueString = (String[])Arrays.copyOf((Object[])mValueString, mValueString.length * 2);
        }

        mTypeString = this.mTypeString;
        mCountString = this.mCountString;
        mTypeString[mCountString] = number;
        String[] mValueString2 = this.mValueString;
        this.mCountString = mCountString + 1;
        mValueString2[mCountString] = text;
    }

    public void add(int number, boolean flag) {
        int mCountBoolean = this.mCountBoolean;
        int[] mTypeBoolean = this.mTypeBoolean;
        if (mCountBoolean >= mTypeBoolean.length) {
            this.mTypeBoolean = Arrays.copyOf(mTypeBoolean, mTypeBoolean.length * 2);
            boolean[] mValueBoolean = this.mValueBoolean;
            this.mValueBoolean = Arrays.copyOf(mValueBoolean, mValueBoolean.length * 2);
        }

        mTypeBoolean = this.mTypeBoolean;
        mCountBoolean = this.mCountBoolean;
        mTypeBoolean[mCountBoolean] = number;
        boolean[] mValueBoolean2 = this.mValueBoolean;
        this.mCountBoolean = mCountBoolean + 1;
        mValueBoolean2[mCountBoolean] = flag;
    }

    public void applyDelta(ConstraintSet$Constraint constraint) {
        byte octet = 0;

        for (int index = 0; index < this.mCountInt; index++) {
            ConstraintSet.access$300(constraint, this.mTypeInt[index], this.mValueInt[index]);
        }

        for (int index2 = 0; index2 < this.mCountFloat; index2++) {
            ConstraintSet.access$400(constraint, this.mTypeFloat[index2], this.mValueFloat[index2]);
        }

        int number = 0;

        while (true) {
            int number2 = octet;
            if (number >= this.mCountString) {
                while (number2 < this.mCountBoolean) {
                    ConstraintSet.access$600(constraint, this.mTypeBoolean[number2], this.mValueBoolean[number2]);
                    number2++;
                }

                return;
            }

            ConstraintSet.access$500(constraint, this.mTypeString[number], this.mValueString[number]);
            number++;
        }
    }

    public void printDelta(String text) {
        Log.v(text, "int");
        byte octet = 0;

        for (int index = 0; index < this.mCountInt; index++) {
            StringBuilder builder = new StringBuilder();
            builder.append(this.mTypeInt[index]);
            builder.append(" = ");
            builder.append(this.mValueInt[index]);
            Log.v(text, builder.toString());
        }

        Log.v(text, "float");

        for (int index2 = 0; index2 < this.mCountFloat; index2++) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append(this.mTypeFloat[index2]);
            builder2.append(" = ");
            builder2.append(this.mValueFloat[index2]);
            Log.v(text, builder2.toString());
        }

        Log.v(text, "strings");

        for (int index3 = 0; index3 < this.mCountString; index3++) {
            StringBuilder builder3 = new StringBuilder();
            builder3.append(this.mTypeString[index3]);
            builder3.append(" = ");
            builder3.append(this.mValueString[index3]);
            Log.v(text, builder3.toString());
        }

        Log.v(text, "boolean");

        for (int index4 = octet; index4 < this.mCountBoolean; index4++) {
            StringBuilder builder4 = new StringBuilder();
            builder4.append(this.mTypeBoolean[index4]);
            builder4.append(" = ");
            builder4.append(this.mValueBoolean[index4]);
            Log.v(text, builder4.toString());
        }
    }
}
