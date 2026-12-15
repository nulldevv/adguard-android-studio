package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import org.xmlpull.v1.XmlPullParser;

public class ArcMotion extends PathMotion {
    private static final float DEFAULT_MAX_ANGLE_DEGREES = 70.0F;
    private static final float DEFAULT_MAX_TANGENT = (float)Math.tan(Math.toRadians(35.0));
    private static final float DEFAULT_MIN_ANGLE_DEGREES = 0.0F;
    private float mMaximumAngle;
    private float mMaximumTangent;
    private float mMinimumHorizontalAngle = 0.0F;
    private float mMinimumHorizontalTangent;
    private float mMinimumVerticalAngle = 0.0F;
    private float mMinimumVerticalTangent;

    public ArcMotion() {
        this.mMaximumAngle = 70.0F;
        this.mMinimumHorizontalTangent = 0.0F;
        this.mMinimumVerticalTangent = 0.0F;
        this.mMaximumTangent = DEFAULT_MAX_TANGENT;
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMaximumAngle = 70.0F;
        this.mMinimumHorizontalTangent = 0.0F;
        this.mMinimumVerticalTangent = 0.0F;
        this.mMaximumTangent = DEFAULT_MAX_TANGENT;
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, Styleable.ARC_MOTION);
        XmlPullParser xmlPullParser = (XmlPullParser)attributeSet;
        this.setMinimumVerticalAngle(TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "minimumVerticalAngle", 1, 0.0F));
        this.setMinimumHorizontalAngle(TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "minimumHorizontalAngle", 0, 0.0F));
        this.setMaximumAngle(TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "maximumAngle", 2, 70.0F));
        typedArray.recycle();
    }

    private static float toTangent(float amount) {
        if (!(amount < 0.0F) && !(amount > 90.0F)) {
            return (float)Math.tan(Math.toRadians(amount / 2.0F));
        } else {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
    }

    public float getMaximumAngle() {
        return this.mMaximumAngle;
    }

    public float getMinimumHorizontalAngle() {
        return this.mMinimumHorizontalAngle;
    }

    public float getMinimumVerticalAngle() {
        return this.mMinimumVerticalAngle;
    }

    public Path getPath(float amount, float amount2, float amount3, float amount4) {
        Path path = new Path();
        path.moveTo(amount, amount2);
        float mMinimumVerticalTangent = amount3 - amount;
        float amount5 = amount4 - amount2;
        float amount6 = mMinimumVerticalTangent * mMinimumVerticalTangent + amount5 * amount5;
        float amount7 = (amount + amount3) / 2.0F;
        float amount8 = (amount2 + amount4) / 2.0F;
        float amount9 = 0.25F * amount6;
        boolean flag = amount2 > amount4;

        if (Math.abs(mMinimumVerticalTangent) < Math.abs(amount5)) {
            amount5 = Math.abs(amount6 / (amount5 * 2.0F));
            if (flag) {
                amount5 += amount4;
                amount6 = amount3;
            } else {
                amount5 += amount2;
                amount6 = amount;
            }

            mMinimumVerticalTangent = this.mMinimumVerticalTangent;
        } else {
            amount6 /= mMinimumVerticalTangent * 2.0F;
            if (flag) {
                amount5 = amount2;
                amount6 += amount;
            } else {
                amount6 = amount3 - amount6;
                amount5 = amount4;
            }

            mMinimumVerticalTangent = this.mMinimumHorizontalTangent;
        }

        mMinimumVerticalTangent = amount9 * mMinimumVerticalTangent * mMinimumVerticalTangent;
        float amount10 = amount7 - amount6;
        float mMaximumTangent = amount8 - amount5;
        amount10 = amount10 * amount10 + mMaximumTangent * mMaximumTangent;
        mMaximumTangent = this.mMaximumTangent;
        amount9 = amount9 * mMaximumTangent * mMaximumTangent;
        if (!(amount10 < mMinimumVerticalTangent)) {
            if (amount10 > amount9) {
                mMinimumVerticalTangent = amount9;
            } else {
                mMinimumVerticalTangent = 0.0F;
            }
        }

        mMaximumTangent = amount5;
        amount9 = amount6;
        if (mMinimumVerticalTangent != 0.0F) {
            mMinimumVerticalTangent = (float)Math.sqrt(mMinimumVerticalTangent / amount10);
            amount9 = (amount6 - amount7) * mMinimumVerticalTangent + amount7;
            mMaximumTangent = amount8 + mMinimumVerticalTangent * (amount5 - amount8);
        }

        path.cubicTo((amount + amount9) / 2.0F, (amount2 + mMaximumTangent) / 2.0F, (amount9 + amount3) / 2.0F, (mMaximumTangent + amount4) / 2.0F, amount3, amount4);
        return path;
    }

    public void setMaximumAngle(float mMaximumAngle) {
        this.mMaximumAngle = mMaximumAngle;
        this.mMaximumTangent = toTangent(mMaximumAngle);
    }

    public void setMinimumHorizontalAngle(float mMinimumHorizontalAngle) {
        this.mMinimumHorizontalAngle = mMinimumHorizontalAngle;
        this.mMinimumHorizontalTangent = toTangent(mMinimumHorizontalAngle);
    }

    public void setMinimumVerticalAngle(float mMinimumVerticalAngle) {
        this.mMinimumVerticalAngle = mMinimumVerticalAngle;
        this.mMinimumVerticalTangent = toTangent(mMinimumVerticalAngle);
    }
}
