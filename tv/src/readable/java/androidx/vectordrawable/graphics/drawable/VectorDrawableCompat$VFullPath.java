package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.Resources.Theme;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.util.AttributeSet;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath;
import org.xmlpull.v1.XmlPullParser;

/** VectorDrawableCompat.java */
class VectorDrawableCompat$VFullPath extends VectorDrawableCompat$VPath {
    float mFillAlpha;
    ComplexColorCompat mFillColor;
    float mStrokeAlpha;
    ComplexColorCompat mStrokeColor;
    Cap mStrokeLineCap;
    Join mStrokeLineJoin;
    float mStrokeMiterlimit;
    float mStrokeWidth = 0.0F;
    private int[] mThemeAttrs;
    float mTrimPathEnd;
    float mTrimPathOffset;
    float mTrimPathStart;

    public VectorDrawableCompat$VFullPath() {
        this.mStrokeAlpha = 1.0F;
        this.mFillAlpha = 1.0F;
        this.mTrimPathStart = 0.0F;
        this.mTrimPathEnd = 1.0F;
        this.mTrimPathOffset = 0.0F;
        this.mStrokeLineCap = Cap.BUTT;
        this.mStrokeLineJoin = Join.MITER;
        this.mStrokeMiterlimit = 4.0F;
    }

    public VectorDrawableCompat$VFullPath(VectorDrawableCompat$VFullPath vFullPath) {
        super(vFullPath);
        this.mStrokeAlpha = 1.0F;
        this.mFillAlpha = 1.0F;
        this.mTrimPathStart = 0.0F;
        this.mTrimPathEnd = 1.0F;
        this.mTrimPathOffset = 0.0F;
        this.mStrokeLineCap = Cap.BUTT;
        this.mStrokeLineJoin = Join.MITER;
        this.mStrokeMiterlimit = 4.0F;
        this.mThemeAttrs = vFullPath.mThemeAttrs;
        this.mStrokeColor = vFullPath.mStrokeColor;
        this.mStrokeWidth = vFullPath.mStrokeWidth;
        this.mStrokeAlpha = vFullPath.mStrokeAlpha;
        this.mFillColor = vFullPath.mFillColor;
        super.mFillRule = vFullPath.mFillRule;
        this.mFillAlpha = vFullPath.mFillAlpha;
        this.mTrimPathStart = vFullPath.mTrimPathStart;
        this.mTrimPathEnd = vFullPath.mTrimPathEnd;
        this.mTrimPathOffset = vFullPath.mTrimPathOffset;
        this.mStrokeLineCap = vFullPath.mStrokeLineCap;
        this.mStrokeLineJoin = vFullPath.mStrokeLineJoin;
        this.mStrokeMiterlimit = vFullPath.mStrokeMiterlimit;
    }

    private Cap getStrokeLineCap(int number, Cap cap) {
        if (number != 0) {
            if (number != 1) {
                return number != 2 ? cap : Cap.SQUARE;
            } else {
                return Cap.ROUND;
            }
        } else {
            return Cap.BUTT;
        }
    }

    private Join getStrokeLineJoin(int number, Join join) {
        if (number != 0) {
            if (number != 1) {
                return number != 2 ? join : Join.BEVEL;
            } else {
                return Join.ROUND;
            }
        } else {
            return Join.MITER;
        }
    }

    private void updateStateFromTypedArray(TypedArray typedArray, XmlPullParser xmlPullParser, Theme theme) {
        this.mThemeAttrs = null;
        if (TypedArrayUtils.hasAttribute(xmlPullParser, "pathData")) {
            String string = typedArray.getString(0);
            if (string != null) {
                super.mPathName = string;
            }

            string = typedArray.getString(2);
            if (string != null) {
                super.mNodes = PathParser.createNodesFromPathData(string);
            }

            this.mFillColor = TypedArrayUtils.getNamedComplexColor(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
            this.mFillAlpha = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "fillAlpha", 12, this.mFillAlpha);
            this.mStrokeLineCap = this.getStrokeLineCap(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.mStrokeLineCap);
            this.mStrokeLineJoin = this.getStrokeLineJoin(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.mStrokeLineJoin);
            this.mStrokeMiterlimit = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.mStrokeMiterlimit);
            this.mStrokeColor = TypedArrayUtils.getNamedComplexColor(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
            this.mStrokeAlpha = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "strokeAlpha", 11, this.mStrokeAlpha);
            this.mStrokeWidth = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "strokeWidth", 4, this.mStrokeWidth);
            this.mTrimPathEnd = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "trimPathEnd", 6, this.mTrimPathEnd);
            this.mTrimPathOffset = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "trimPathOffset", 7, this.mTrimPathOffset);
            this.mTrimPathStart = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "trimPathStart", 5, this.mTrimPathStart);
            super.mFillRule = TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "fillType", 13, super.mFillRule);
        }
    }

    public void applyTheme(Theme theme) {
    }

    public boolean canApplyTheme() {
        boolean flag = this.mThemeAttrs != null;

        return flag;
    }

    public float getFillAlpha() {
        return this.mFillAlpha;
    }

    public int getFillColor() {
        return this.mFillColor.getColor();
    }

    public float getStrokeAlpha() {
        return this.mStrokeAlpha;
    }

    public int getStrokeColor() {
        return this.mStrokeColor.getColor();
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    public float getTrimPathEnd() {
        return this.mTrimPathEnd;
    }

    public float getTrimPathOffset() {
        return this.mTrimPathOffset;
    }

    public float getTrimPathStart() {
        return this.mTrimPathStart;
    }

    public void inflate(Resources resources, AttributeSet attributeSet, Theme theme, XmlPullParser xmlPullParser) {
        TypedArray typedArray = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, AndroidResources.STYLEABLE_VECTOR_DRAWABLE_PATH);
        this.updateStateFromTypedArray(typedArray, xmlPullParser, theme);
        typedArray.recycle();
    }

    public boolean isStateful() {
        boolean flag;
        if (!this.mFillColor.isStateful() && !this.mStrokeColor.isStateful()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean onStateChanged(int[] indices) {
        boolean flag = this.mFillColor.onStateChanged(indices);
        return this.mStrokeColor.onStateChanged(indices) | flag;
    }

    public void setFillAlpha(float mFillAlpha) {
        this.mFillAlpha = mFillAlpha;
    }

    public void setFillColor(int number) {
        this.mFillColor.setColor(number);
    }

    public void setStrokeAlpha(float mStrokeAlpha) {
        this.mStrokeAlpha = mStrokeAlpha;
    }

    public void setStrokeColor(int number) {
        this.mStrokeColor.setColor(number);
    }

    public void setStrokeWidth(float mStrokeWidth) {
        this.mStrokeWidth = mStrokeWidth;
    }

    public void setTrimPathEnd(float mTrimPathEnd) {
        this.mTrimPathEnd = mTrimPathEnd;
    }

    public void setTrimPathOffset(float mTrimPathOffset) {
        this.mTrimPathOffset = mTrimPathOffset;
    }

    public void setTrimPathStart(float mTrimPathStart) {
        this.mTrimPathStart = mTrimPathStart;
    }
}
