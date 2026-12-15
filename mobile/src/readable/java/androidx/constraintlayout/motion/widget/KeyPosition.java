package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.KeyPosition$Loader;
import androidx.constraintlayout.widget.R.styleable;
import java.util.HashMap;

public class KeyPosition extends KeyPositionBase {
    public static final String DRAWPATH = "drawPath";
    static final int KEY_TYPE = 2;
    static final String NAME = "KeyPosition";
    public static final String PERCENT_HEIGHT = "percentHeight";
    public static final String PERCENT_WIDTH = "percentWidth";
    public static final String PERCENT_X = "percentX";
    public static final String PERCENT_Y = "percentY";
    public static final String SIZE_PERCENT = "sizePercent";
    private static final String TAG = "KeyPosition";
    public static final String TRANSITION_EASING = "transitionEasing";
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    float mAltPercentX;
    float mAltPercentY;
    private float mCalculatedPositionX;
    private float mCalculatedPositionY;
    int mDrawPath;
    int mPathMotionArc;
    float mPercentHeight;
    float mPercentWidth;
    float mPercentX;
    float mPercentY;
    int mPositionType;
    String mTransitionEasing = null;

    public KeyPosition() {
        this.mPathMotionArc = Key.UNSET;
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

    private void calcPathPosition(float amount, float amount2, float amount3, float mPercentX) {
        amount3 -= amount;
        float amount4 = mPercentX - amount2;
        float amount5 = -amount4;
        mPercentX = this.mPercentX;
        float mPercentY = this.mPercentY;
        this.mCalculatedPositionX = amount + amount3 * mPercentX + amount5 * mPercentY;
        this.mCalculatedPositionY = amount2 + amount4 * mPercentX + amount3 * mPercentY;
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

    public Key clone() {
        return new KeyPosition().copy(this);
    }

    public Key copy(Key key) {
        super.copy(key);
        KeyPosition keyPosition = (KeyPosition)key;
        this.mTransitionEasing = keyPosition.mTransitionEasing;
        this.mPathMotionArc = keyPosition.mPathMotionArc;
        this.mDrawPath = keyPosition.mDrawPath;
        this.mPercentWidth = keyPosition.mPercentWidth;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = keyPosition.mPercentX;
        this.mPercentY = keyPosition.mPercentY;
        this.mAltPercentX = keyPosition.mAltPercentX;
        this.mAltPercentY = keyPosition.mAltPercentY;
        this.mCalculatedPositionX = keyPosition.mCalculatedPositionX;
        this.mCalculatedPositionY = keyPosition.mCalculatedPositionY;
        return this;
    }

    public float getPositionX() {
        return this.mCalculatedPositionX;
    }

    public float getPositionY() {
        return this.mCalculatedPositionY;
    }

    public boolean intersects(int number, int number2, RectF rectF, RectF rectF2, float amount, float amount2) {
        this.calcPosition(number, number2, rectF.centerX(), rectF.centerY(), rectF2.centerX(), rectF2.centerY());
        return Math.abs(amount - this.mCalculatedPositionX) < 20.0F && Math.abs(amount2 - this.mCalculatedPositionY) < 20.0F;
    }

    public void load(Context context, AttributeSet attributeSet) {
        KeyPosition$Loader.access$000(this, context.obtainStyledAttributes(attributeSet, styleable.KeyPosition));
    }

    public void positionAttributes(View view, RectF rectF, RectF rectF2, float amount, float amount2, String[] strings, float[] values) {
        int mPositionType = this.mPositionType;
        if (mPositionType != 1) {
            if (mPositionType != 2) {
                this.positionCartAttributes(rectF, rectF2, amount, amount2, strings, values);
            } else {
                this.positionScreenAttributes(view, rectF, rectF2, amount, amount2, strings, values);
            }
        } else {
            this.positionPathAttributes(rectF, rectF2, amount, amount2, strings, values);
        }
    }

    public void positionCartAttributes(RectF rectF, RectF rectF2, float amount, float amount2, String[] strings, float[] values) {
        float amount3 = rectF.centerX();
        float amount4 = rectF.centerY();
        float amount5 = rectF2.centerX();
        float amount6 = rectF2.centerY();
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

    public void positionPathAttributes(RectF rectF, RectF rectF2, float amount, float amount2, String[] strings, float[] values) {
        float amount3 = rectF.centerX();
        float amount4 = rectF.centerY();
        float amount5 = rectF2.centerX();
        float amount6 = rectF2.centerY();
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

    public void positionScreenAttributes(View view, RectF rectF, RectF rectF2, float amount, float amount2, String[] strings, float[] values) {
        rectF.centerX();
        rectF.centerY();
        rectF2.centerX();
        rectF2.centerY();
        ViewGroup viewGroup = (ViewGroup)view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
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

    public void setType(int mPositionType) {
        this.mPositionType = mPositionType;
    }

    public void setValue(String text, Object value) {
        text.hashCode();
        int number = text.hashCode();
        byte octet = -1;
        switch (number) {
            case -1812823328:
                if (text.equals("transitionEasing")) {
                    octet = 0;
                }
                break;
            case -1127236479:
                if (text.equals("percentWidth")) {
                    octet = 1;
                }
                break;
            case -1017587252:
                if (text.equals("percentHeight")) {
                    octet = 2;
                }
                break;
            case -827014263:
                if (text.equals("drawPath")) {
                    octet = 3;
                }
                break;
            case -200259324:
                if (text.equals("sizePercent")) {
                    octet = 4;
                }
                break;
            case 428090547:
                if (text.equals("percentX")) {
                    octet = 5;
                }
                break;
            case 428090548:
                if (text.equals("percentY")) {
                    octet = 6;
                }
        }

        switch (octet) {
            case 0:
                this.mTransitionEasing = value.toString();
                break;
            case 1:
                this.mPercentWidth = this.toFloat(value);
                break;
            case 2:
                this.mPercentHeight = this.toFloat(value);
                break;
            case 3:
                this.mDrawPath = this.toInt(value);
                break;
            case 4:
                float amount = this.toFloat(value);
                this.mPercentWidth = amount;
                this.mPercentHeight = amount;
                break;
            case 5:
                this.mPercentX = this.toFloat(value);
                break;
            case 6:
                this.mPercentY = this.toFloat(value);
        }
    }
}
