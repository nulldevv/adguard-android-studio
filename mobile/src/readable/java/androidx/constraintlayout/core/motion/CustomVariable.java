package androidx.constraintlayout.core.motion;

public class CustomVariable {
    private static final String TAG = "TransitionLayout";
    boolean mBooleanValue;
    private float mFloatValue;
    private int mIntegerValue = Integer.MIN_VALUE;
    String mName;
    private String mStringValue;
    private int mType;

    public CustomVariable(CustomVariable customVariable) {
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = customVariable.mName;
        this.mType = customVariable.mType;
        this.mIntegerValue = customVariable.mIntegerValue;
        this.mFloatValue = customVariable.mFloatValue;
        this.mStringValue = customVariable.mStringValue;
        this.mBooleanValue = customVariable.mBooleanValue;
    }

    public CustomVariable(CustomVariable customVariable, Object value) {
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = customVariable.mName;
        this.mType = customVariable.mType;
        this.setValue(value);
    }

    public CustomVariable(String mName, int mType) {
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = mName;
        this.mType = mType;
    }

    public CustomVariable(String mName, int mType, float mFloatValue) {
        this.mStringValue = null;
        this.mName = mName;
        this.mType = mType;
        this.mFloatValue = mFloatValue;
    }

    public CustomVariable(String mName, int mType, int mFloatValue) {
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = mName;
        this.mType = mType;
        if (mType == 901) {
            this.mFloatValue = mFloatValue;
        } else {
            this.mIntegerValue = mFloatValue;
        }
    }

    public CustomVariable(String mName, int mType, Object value) {
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = mName;
        this.mType = mType;
        this.setValue(value);
    }

    public CustomVariable(String mName, int mType, String mStringValue) {
        this.mFloatValue = Float.NaN;
        this.mName = mName;
        this.mType = mType;
        this.mStringValue = mStringValue;
    }

    public CustomVariable(String mName, int mType, boolean mBooleanValue) {
        this.mFloatValue = Float.NaN;
        this.mStringValue = null;
        this.mName = mName;
        this.mType = mType;
        this.mBooleanValue = mBooleanValue;
    }

    private static int clamp(int number) {
        number = (number & ~(number >> 31)) - 255;
        return (number & number >> 31) + 255;
    }

    public static String colorString(int number) {
        StringBuilder builder = new StringBuilder();
        builder.append("00000000");
        builder.append(Integer.toHexString(number));
        String text = builder.toString();
        StringBuilder builder2 = new StringBuilder();
        builder2.append("#");
        builder2.append(text.substring(text.length() - 8));
        return builder2.toString();
    }

    public static int hsvToRgb(float amount, float amount2, float amount3) {
        amount *= 6.0F;
        int number = (int)amount;
        amount -= number;
        amount3 *= 255.0F;
        int number2 = (int)((1.0F - amount2) * amount3 + 0.5F);
        int number3 = (int)((1.0F - amount * amount2) * amount3 + 0.5F);
        int number4 = (int)((1.0F - (1.0F - amount) * amount2) * amount3 + 0.5F);
        int number5 = (int)(amount3 + 0.5F);
        if (number != 0) {
            if (number != 1) {
                if (number != 2) {
                    if (number != 3) {
                        if (number != 4) {
                            return number != 5 ? 0 : (number5 << 16) + (number2 << 8) + number3 | 0xFF000000;
                        } else {
                            return (number4 << 16) + (number2 << 8) + number5 | 0xFF000000;
                        }
                    } else {
                        return (number2 << 16) + (number3 << 8) + number5 | 0xFF000000;
                    }
                } else {
                    return (number2 << 16) + (number5 << 8) + number4 | 0xFF000000;
                }
            } else {
                return (number3 << 16) + (number5 << 8) + number2 | 0xFF000000;
            }
        } else {
            return (number5 << 16) + (number4 << 8) + number2 | 0xFF000000;
        }
    }

    public static int rgbaTocColor(float amount, float amount2, float amount3, float amount4) {
        int number = clamp((int)(amount * 255.0F));
        int number2 = clamp((int)(amount2 * 255.0F));
        int number3 = clamp((int)(amount3 * 255.0F));
        return number << 16 | clamp((int)(amount4 * 255.0F)) << 24 | number2 << 8 | number3;
    }

    public void applyToWidget(MotionWidget motionWidget) {
        int mType = this.mType;
        switch (mType) {
            case 900:
            case 902:
            case 906:
                motionWidget.setCustomAttribute(this.mName, mType, this.mIntegerValue);
                break;
            case 901:
            case 905:
                motionWidget.setCustomAttribute(this.mName, mType, this.mFloatValue);
                break;
            case 903:
                motionWidget.setCustomAttribute(this.mName, mType, this.mStringValue);
                break;
            case 904:
                motionWidget.setCustomAttribute(this.mName, mType, this.mBooleanValue);
        }
    }

    public CustomVariable copy() {
        return new CustomVariable(this);
    }

    public boolean diff(CustomVariable customVariable) {
        boolean flag = false;
        boolean flag2 = false;
        boolean flag3 = false;
        boolean flag4 = false;
        boolean flag5 = false;
        boolean flag6 = false;
        boolean flag7 = flag5;
        if (customVariable != null) {
            int mType = this.mType;
            if (mType != customVariable.mType) {
                flag7 = flag5;
            } else {
                switch (mType) {
                    case 900:
                    case 906:
                        flag7 = flag5;
                        if (this.mIntegerValue == customVariable.mIntegerValue) {
                            flag7 = true;
                        }
                        break;
                    case 901:
                        flag7 = flag4;
                        if (this.mFloatValue == customVariable.mFloatValue) {
                            flag7 = true;
                        }

                        return flag7;
                    case 902:
                        flag7 = flag3;
                        if (this.mIntegerValue == customVariable.mIntegerValue) {
                            flag7 = true;
                        }

                        return flag7;
                    case 903:
                        flag7 = flag2;
                        if (this.mIntegerValue == customVariable.mIntegerValue) {
                            flag7 = true;
                        }

                        return flag7;
                    case 904:
                        flag7 = flag;
                        if (this.mBooleanValue == customVariable.mBooleanValue) {
                            flag7 = true;
                        }

                        return flag7;
                    case 905:
                        flag7 = flag6;
                        if (this.mFloatValue == customVariable.mFloatValue) {
                            flag7 = true;
                        }

                        return flag7;
                    default:
                        return false;
                }
            }
        }

        return flag7;
    }

    public boolean getBooleanValue() {
        return this.mBooleanValue;
    }

    public int getColorValue() {
        return this.mIntegerValue;
    }

    public float getFloatValue() {
        return this.mFloatValue;
    }

    public int getIntegerValue() {
        return this.mIntegerValue;
    }

    public int getInterpolatedColor(float[] values) {
        int number = clamp((int)((float)Math.pow(values[0], 0.45454545454545453) * 255.0F));
        int number2 = clamp((int)((float)Math.pow(values[1], 0.45454545454545453) * 255.0F));
        int number3 = clamp((int)((float)Math.pow(values[2], 0.45454545454545453) * 255.0F));
        return clamp((int)(values[3] * 255.0F)) << 24 | number << 16 | number2 << 8 | number3;
    }

    public String getName() {
        return this.mName;
    }

    public String getStringValue() {
        return this.mStringValue;
    }

    public int getType() {
        return this.mType;
    }

    public float getValueToInterpolate() {
        switch (this.mType) {
            case 900:
                return this.mIntegerValue;
            case 901:
                return this.mFloatValue;
            case 902:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                float amount;
                if (this.mBooleanValue) {
                    amount = 1.0F;
                } else {
                    amount = 0.0F;
                }

                return amount;
            case 905:
                return this.mFloatValue;
            default:
                return Float.NaN;
        }
    }

    public void getValuesToInterpolate(float[] values) {
        switch (this.mType) {
            case 900:
                values[0] = this.mIntegerValue;
                break;
            case 901:
                values[0] = this.mFloatValue;
                break;
            case 902:
                int mIntegerValue = this.mIntegerValue;
                float amount = (float)Math.pow((mIntegerValue >> 16 & 0xFF) / 255.0F, 2.2);
                float amount2 = (float)Math.pow((mIntegerValue >> 8 & 0xFF) / 255.0F, 2.2);
                float amount3 = (float)Math.pow((mIntegerValue & 0xFF) / 255.0F, 2.2);
                values[0] = amount;
                values[1] = amount2;
                values[2] = amount3;
                values[3] = (mIntegerValue >> 24 & 0xFF) / 255.0F;
                break;
            case 903:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 904:
                float amount4;
                if (this.mBooleanValue) {
                    amount4 = 1.0F;
                } else {
                    amount4 = 0.0F;
                }

                values[0] = amount4;
                break;
            case 905:
                values[0] = this.mFloatValue;
        }
    }

    public boolean isContinuous() {
        int mType = this.mType;
        return mType != 903 && mType != 904 && mType != 906;
    }

    public int numberOfInterpolatedValues() {
        return this.mType != 902 ? 1 : 4;
    }

    public void setBooleanValue(boolean mBooleanValue) {
        this.mBooleanValue = mBooleanValue;
    }

    public void setFloatValue(float mFloatValue) {
        this.mFloatValue = mFloatValue;
    }

    public void setIntValue(int mIntegerValue) {
        this.mIntegerValue = mIntegerValue;
    }

    public void setInterpolatedValue(MotionWidget motionWidget, float[] values) {
        int mType = this.mType;
        boolean flag = true;
        switch (mType) {
            case 900:
                motionWidget.setCustomAttribute(this.mName, mType, (int)values[0]);
                break;
            case 901:
            case 905:
                motionWidget.setCustomAttribute(this.mName, mType, values[0]);
                break;
            case 902:
                mType = clamp((int)((float)Math.pow(values[0], 0.45454545454545453) * 255.0F));
                int number = clamp((int)((float)Math.pow(values[1], 0.45454545454545453) * 255.0F));
                int number2 = clamp((int)((float)Math.pow(values[2], 0.45454545454545453) * 255.0F));
                int number3 = clamp((int)(values[3] * 255.0F));
                motionWidget.setCustomAttribute(this.mName, this.mType, number3 << 24 | mType << 16 | number << 8 | number2);
                break;
            case 903:
            case 906:
                StringBuilder builder = new StringBuilder();
                builder.append("unable to interpolate ");
                builder.append(this.mName);
                throw new RuntimeException(builder.toString());
            case 904:
                String mName = this.mName;
                if (!(values[0] > 0.5F)) {
                    flag = false;
                }

                motionWidget.setCustomAttribute(mName, mType, flag);
        }
    }

    public void setStringValue(String mStringValue) {
        this.mStringValue = mStringValue;
    }

    public void setValue(Object value) {
        switch (this.mType) {
            case 900:
            case 906:
                this.mIntegerValue = (Integer)value;
                break;
            case 901:
                this.mFloatValue = (Float)value;
                break;
            case 902:
                this.mIntegerValue = (Integer)value;
                break;
            case 903:
                this.mStringValue = (String)value;
                break;
            case 904:
                this.mBooleanValue = (Boolean)value;
                break;
            case 905:
                this.mFloatValue = (Float)value;
        }
    }

    public void setValue(float[] values) {
        int mType = this.mType;
        boolean flag = true;
        switch (mType) {
            case 900:
            case 906:
                this.mIntegerValue = (int)values[0];
                break;
            case 901:
            case 905:
                this.mFloatValue = values[0];
                break;
            case 902:
                mType = hsvToRgb(values[0], values[1], values[2]);
                this.mIntegerValue = mType;
                this.mIntegerValue = clamp((int)(values[3] * 255.0F)) << 24 | mType & 16777215;
                break;
            case 903:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 904:
                if (!(values[0] > 0.5)) {
                    flag = false;
                }

                this.mBooleanValue = flag;
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.mName);
        builder.append(':');
        String text = builder.toString();
        switch (this.mType) {
            case 900:
                StringBuilder builder2 = new StringBuilder();
                builder2.append(text);
                builder2.append(this.mIntegerValue);
                return builder2.toString();
            case 901:
                StringBuilder builder3 = new StringBuilder();
                builder3.append(text);
                builder3.append(this.mFloatValue);
                return builder3.toString();
            case 902:
                StringBuilder builder4 = new StringBuilder();
                builder4.append(text);
                builder4.append(colorString(this.mIntegerValue));
                return builder4.toString();
            case 903:
                StringBuilder builder5 = new StringBuilder();
                builder5.append(text);
                builder5.append(this.mStringValue);
                return builder5.toString();
            case 904:
                StringBuilder builder6 = new StringBuilder();
                builder6.append(text);
                builder6.append(Boolean.valueOf(this.mBooleanValue));
                return builder6.toString();
            case 905:
                StringBuilder builder7 = new StringBuilder();
                builder7.append(text);
                builder7.append(this.mFloatValue);
                return builder7.toString();
            default:
                StringBuilder builder8 = new StringBuilder();
                builder8.append(text);
                builder8.append("????");
                return builder8.toString();
        }
    }
}
