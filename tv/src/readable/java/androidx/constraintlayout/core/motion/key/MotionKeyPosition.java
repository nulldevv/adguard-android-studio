package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import androidx.constraintlayout.core.motion.utils.TypedValues$Position;
import java.util.HashMap;
import java.util.HashSet;

public class MotionKeyPosition extends MotionKey {
    static final int KEY_TYPE = 2;
    static final String NAME = "KeyPosition";
    protected static final float SELECTION_SLOPE = 20.0F;
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    public float mAltPercentX;
    public float mAltPercentY;
    private float mCalculatedPositionX;
    private float mCalculatedPositionY;
    public int mCurveFit;
    public int mDrawPath;
    public int mPathMotionArc;
    public float mPercentHeight;
    public float mPercentWidth;
    public float mPercentX;
    public float mPercentY;
    public int mPositionType;
    public String mTransitionEasing;

    public MotionKeyPosition() {
        int number = MotionKey.UNSET;
        this.mCurveFit = number;
        this.mTransitionEasing = null;
        this.mPathMotionArc = number;
        this.mDrawPath = 0;
        this.mPercentWidth = Float.NaN;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = Float.NaN;
        this.mPercentY = Float.NaN;
        this.mAltPercentX = Float.NaN;
        this.mAltPercentY = Float.NaN;
        this.mPositionType = 0;
        this.mCalculatedPositionX = Float.NaN;
        this.mCalculatedPositionY = Float.NaN;
        super.mType = 2;
    }

    private void calcCartesianPosition(float amount, float amount2, float mPercentX, float mAltPercentY) {
        float amount3 = mPercentX - amount;
        float amount4 = mAltPercentY - amount2;
        boolean flag = Float.isNaN(this.mPercentX);
        float mAltPercentX = 0.0F;
        if (flag) {
            mPercentX = 0.0F;
        } else {
            mPercentX = this.mPercentX;
        }

        if (Float.isNaN(this.mAltPercentY)) {
            mAltPercentY = 0.0F;
        } else {
            mAltPercentY = this.mAltPercentY;
        }

        float mPercentY;
        if (Float.isNaN(this.mPercentY)) {
            mPercentY = 0.0F;
        } else {
            mPercentY = this.mPercentY;
        }

        if (!Float.isNaN(this.mAltPercentX)) {
            mAltPercentX = this.mAltPercentX;
        }

        this.mCalculatedPositionX = (int)(amount + mPercentX * amount3 + mAltPercentX * amount4);
        this.mCalculatedPositionY = (int)(amount2 + amount3 * mAltPercentY + amount4 * mPercentY);
    }

    private void calcPathPosition(float amount, float amount2, float amount3, float amount4) {
        amount3 -= amount;
        float amount5 = amount4 - amount2;
        amount4 = -amount5;
        float mPercentX = this.mPercentX;
        float mPercentY = this.mPercentY;
        this.mCalculatedPositionX = amount + amount3 * mPercentX + amount4 * mPercentY;
        this.mCalculatedPositionY = amount2 + amount5 * mPercentX + amount3 * mPercentY;
    }

    private void calcScreenPosition(int number, int number2) {
        float amount = number;
        float mPercentX = this.mPercentX;
        float amount2 = 0;
        this.mCalculatedPositionX = amount * mPercentX + amount2;
        this.mCalculatedPositionY = number2 * mPercentX + amount2;
    }

    public void addValues(HashMap hashMap) {
    }

    public void calcPosition(int number, int number2, float amount, float amount2, float amount3, float amount4) {
        int mPositionType = this.mPositionType;
        if (mPositionType != 1) {
            if (mPositionType != 2) {
                this.calcCartesianPosition(amount, amount2, amount3, amount4);
            } else {
                this.calcScreenPosition(number, number2);
            }
        } else {
            this.calcPathPosition(amount, amount2, amount3, amount4);
        }
    }

    public MotionKey clone() {
        return new MotionKeyPosition().copy(this);
    }

    public MotionKey copy(MotionKey motionKey) {
        super.copy(motionKey);
        MotionKeyPosition motionKeyPosition = (MotionKeyPosition)motionKey;
        this.mTransitionEasing = motionKeyPosition.mTransitionEasing;
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        this.mPercentWidth = motionKeyPosition.mPercentWidth;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = motionKeyPosition.mPercentX;
        this.mPercentY = motionKeyPosition.mPercentY;
        this.mAltPercentX = motionKeyPosition.mAltPercentX;
        this.mAltPercentY = motionKeyPosition.mAltPercentY;
        this.mCalculatedPositionX = motionKeyPosition.mCalculatedPositionX;
        this.mCalculatedPositionY = motionKeyPosition.mCalculatedPositionY;
        return this;
    }

    public void getAttributeNames(HashSet hashSet) {
    }

    public int getId(String text) {
        return TypedValues$Position.getId(text);
    }

    public float getPositionX() {
        return this.mCalculatedPositionX;
    }

    public float getPositionY() {
        return this.mCalculatedPositionY;
    }

    public boolean intersects(int number, int number2, FloatRect floatRect, FloatRect floatRect2, float amount, float amount2) {
        this.calcPosition(number, number2, floatRect.centerX(), floatRect.centerY(), floatRect2.centerX(), floatRect2.centerY());
        return Math.abs(amount - this.mCalculatedPositionX) < 20.0F && Math.abs(amount2 - this.mCalculatedPositionY) < 20.0F;
    }

    public void positionAttributes(MotionWidget motionWidget, FloatRect floatRect, FloatRect floatRect2, float amount, float amount2, String[] strings, float[] values) {
        int mPositionType = this.mPositionType;
        if (mPositionType != 1) {
            if (mPositionType != 2) {
                this.positionCartAttributes(floatRect, floatRect2, amount, amount2, strings, values);
            } else {
                this.positionScreenAttributes(motionWidget, floatRect, floatRect2, amount, amount2, strings, values);
            }
        } else {
            this.positionPathAttributes(floatRect, floatRect2, amount, amount2, strings, values);
        }
    }

    public void positionCartAttributes(FloatRect floatRect, FloatRect floatRect2, float amount, float amount2, String[] strings, float[] values) {
        float amount3 = floatRect.centerX();
        float amount4 = floatRect.centerY();
        float amount5 = floatRect2.centerX();
        float amount6 = floatRect2.centerY();
        amount5 -= amount3;
        amount6 -= amount4;
        String text = strings[0];
        if (text != null) {
            if ("percentX".equals(text)) {
                values[0] = (amount - amount3) / amount5;
                values[1] = (amount2 - amount4) / amount6;
            } else {
                values[1] = (amount - amount3) / amount5;
                values[0] = (amount2 - amount4) / amount6;
            }
        } else {
            strings[0] = "percentX";
            values[0] = (amount - amount3) / amount5;
            strings[1] = "percentY";
            values[1] = (amount2 - amount4) / amount6;
        }
    }

    public void positionPathAttributes(FloatRect floatRect, FloatRect floatRect2, float amount, float amount2, String[] strings, float[] values) {
        float amount3 = floatRect.centerX();
        float amount4 = floatRect.centerY();
        float amount5 = floatRect2.centerX();
        float amount6 = floatRect2.centerY();
        amount5 -= amount3;
        float amount7 = amount6 - amount4;
        amount6 = (float)Math.hypot(amount5, amount7);
        if (amount6 < 1.0E-4) {
            System.out.println("distance ~ 0");
            values[0] = 0.0F;
            values[1] = 0.0F;
        } else {
            amount5 /= amount6;
            amount7 /= amount6;
            amount2 -= amount4;
            amount3 = amount - amount3;
            amount = (amount5 * amount2 - amount3 * amount7) / amount6;
            amount2 = (amount5 * amount3 + amount7 * amount2) / amount6;
            String text = strings[0];
            if (text != null) {
                if ("percentX".equals(text)) {
                    values[0] = amount2;
                    values[1] = amount;
                }
            } else {
                strings[0] = "percentX";
                strings[1] = "percentY";
                values[0] = amount2;
                values[1] = amount;
            }
        }
    }

    public void positionScreenAttributes(MotionWidget parent, FloatRect floatRect, FloatRect floatRect2, float amount, float amount2, String[] strings, float[] values) {
        floatRect.centerX();
        floatRect.centerY();
        floatRect2.centerX();
        floatRect2.centerY();
        parent = parent.getParent();
        int width = parent.getWidth();
        int height = parent.getHeight();
        String text = strings[0];
        if (text != null) {
            if ("percentX".equals(text)) {
                values[0] = amount / width;
                values[1] = amount2 / height;
            } else {
                values[1] = amount / width;
                values[0] = amount2 / height;
            }
        } else {
            strings[0] = "percentX";
            values[0] = amount / width;
            strings[1] = "percentY";
            values[1] = amount2 / height;
        }
    }

    public boolean setValue(int number, float mPercentWidth) {
        switch (number) {
            case 503:
                this.mPercentWidth = mPercentWidth;
                break;
            case 504:
                this.mPercentHeight = mPercentWidth;
                break;
            case 505:
                this.mPercentWidth = mPercentWidth;
                this.mPercentHeight = mPercentWidth;
                break;
            case 506:
                this.mPercentX = mPercentWidth;
                break;
            case 507:
                this.mPercentY = mPercentWidth;
                break;
            default:
                return super.setValue(number, mPercentWidth);
        }

        return true;
    }

    public boolean setValue(int number, int mPositionType) {
        if (number != 100) {
            if (number != 508) {
                if (number != 510) {
                    return super.setValue(number, mPositionType);
                }

                this.mPositionType = mPositionType;
            } else {
                this.mCurveFit = mPositionType;
            }
        } else {
            super.mFramePosition = mPositionType;
        }

        return true;
    }

    public boolean setValue(int number, String text) {
        if (number != 501) {
            return super.setValue(number, text);
        } else {
            this.mTransitionEasing = text.toString();
            return true;
        }
    }
}
