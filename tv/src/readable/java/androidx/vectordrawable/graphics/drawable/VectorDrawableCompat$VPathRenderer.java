package androidx.vectordrawable.graphics.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Shader;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path.FillType;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ComplexColorCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath;

/** VectorDrawableCompat.java */
class VectorDrawableCompat$VPathRenderer {
    private static final Matrix IDENTITY_MATRIX = new Matrix();
    float mBaseHeight;
    float mBaseWidth;
    private int mChangingConfigurations;
    Paint mFillPaint;
    private final Matrix mFinalPathMatrix = new Matrix();
    Boolean mIsStateful;
    private final Path mPath;
    private PathMeasure mPathMeasure;
    private final Path mRenderPath;
    int mRootAlpha;
    final VectorDrawableCompat$VGroup mRootGroup;
    String mRootName;
    Paint mStrokePaint;
    final ArrayMap mVGTargetsMap;
    float mViewportHeight;
    float mViewportWidth;

    public VectorDrawableCompat$VPathRenderer() {
        this.mBaseWidth = 0.0F;
        this.mBaseHeight = 0.0F;
        this.mViewportWidth = 0.0F;
        this.mViewportHeight = 0.0F;
        this.mRootAlpha = 255;
        this.mRootName = null;
        this.mIsStateful = null;
        this.mVGTargetsMap = new ArrayMap();
        this.mRootGroup = new VectorDrawableCompat$VGroup();
        this.mPath = new Path();
        this.mRenderPath = new Path();
    }

    public VectorDrawableCompat$VPathRenderer(VectorDrawableCompat$VPathRenderer vPathRenderer) {
        this.mBaseWidth = 0.0F;
        this.mBaseHeight = 0.0F;
        this.mViewportWidth = 0.0F;
        this.mViewportHeight = 0.0F;
        this.mRootAlpha = 255;
        this.mRootName = null;
        this.mIsStateful = null;
        ArrayMap arrayMap = new ArrayMap();
        this.mVGTargetsMap = arrayMap;
        this.mRootGroup = new VectorDrawableCompat$VGroup(vPathRenderer.mRootGroup, arrayMap);
        this.mPath = new Path(vPathRenderer.mPath);
        this.mRenderPath = new Path(vPathRenderer.mRenderPath);
        this.mBaseWidth = vPathRenderer.mBaseWidth;
        this.mBaseHeight = vPathRenderer.mBaseHeight;
        this.mViewportWidth = vPathRenderer.mViewportWidth;
        this.mViewportHeight = vPathRenderer.mViewportHeight;
        this.mChangingConfigurations = vPathRenderer.mChangingConfigurations;
        this.mRootAlpha = vPathRenderer.mRootAlpha;
        this.mRootName = vPathRenderer.mRootName;
        String text = vPathRenderer.mRootName;
        if (text != null) {
            arrayMap.put(text, this);
        }

        this.mIsStateful = vPathRenderer.mIsStateful;
    }

    private static float cross(float amount, float amount2, float amount3, float amount4) {
        return amount * amount4 - amount2 * amount3;
    }

    private void drawGroupTree(VectorDrawableCompat$VGroup vGroup, Matrix matrix, Canvas canvas, int number, int number2, ColorFilter colorFilter) {
        vGroup.mStackedMatrix.set(matrix);
        vGroup.mStackedMatrix.preConcat(vGroup.mLocalMatrix);
        canvas.save();

        for (int index = 0; index < vGroup.mChildren.size(); index++) {
            VectorDrawableCompat$VObject vObject = (VectorDrawableCompat$VObject)vGroup.mChildren.get(index);
            if (vObject instanceof VectorDrawableCompat$VGroup) {
                this.drawGroupTree((VectorDrawableCompat$VGroup)vObject, vGroup.mStackedMatrix, canvas, number, number2, colorFilter);
            } else if (vObject instanceof VectorDrawableCompat$VPath) {
                this.drawPath(vGroup, (VectorDrawableCompat$VPath)vObject, canvas, number, number2, colorFilter);
            }
        }

        canvas.restore();
    }

    private void drawPath(VectorDrawableCompat$VGroup vGroup, VectorDrawableCompat$VPath vPath, Canvas canvas, int number, int number2, ColorFilter colorFilter) {
        float matrixScale = number / this.mViewportWidth;
        float length = number2 / this.mViewportHeight;
        float amount = Math.min(matrixScale, length);
        Matrix matrix = vGroup.mStackedMatrix;
        this.mFinalPathMatrix.set(matrix);
        this.mFinalPathMatrix.postScale(matrixScale, length);
        matrixScale = this.getMatrixScale(matrix);
        if (matrixScale != 0.0F) {
            vPath.toPath(this.mPath);
            Path mPath = this.mPath;
            this.mRenderPath.reset();
            if (vPath.isClipPath()) {
                Path mRenderPath = this.mRenderPath;
                FillType fillType;
                if (vPath.mFillRule == 0) {
                    fillType = FillType.WINDING;
                } else {
                    fillType = FillType.EVEN_ODD;
                }

                mRenderPath.setFillType(fillType);
                this.mRenderPath.addPath(mPath, this.mFinalPathMatrix);
                canvas.clipPath(this.mRenderPath);
            } else {
                VectorDrawableCompat$VFullPath vFullPath = (VectorDrawableCompat$VFullPath)vPath;
                float amount2 = vFullPath.mTrimPathStart;
                if (amount2 != 0.0F || vFullPath.mTrimPathEnd != 1.0F) {
                    float amount3 = vFullPath.mTrimPathOffset;
                    float amount4 = vFullPath.mTrimPathEnd;
                    if (this.mPathMeasure == null) {
                        this.mPathMeasure = new PathMeasure();
                    }

                    this.mPathMeasure.setPath(this.mPath, false);
                    length = this.mPathMeasure.getLength();
                    amount2 = (amount2 + amount3) % 1.0F * length;
                    amount3 = (amount4 + amount3) % 1.0F * length;
                    mPath.reset();
                    if (amount2 > amount3) {
                        this.mPathMeasure.getSegment(amount2, length, mPath, true);
                        this.mPathMeasure.getSegment(0.0F, amount3, mPath, true);
                    } else {
                        this.mPathMeasure.getSegment(amount2, amount3, mPath, true);
                    }

                    mPath.rLineTo(0.0F, 0.0F);
                }

                this.mRenderPath.addPath(mPath, this.mFinalPathMatrix);
                if (vFullPath.mFillColor.willDraw()) {
                    ComplexColorCompat complexColorCompat = vFullPath.mFillColor;
                    if (this.mFillPaint == null) {
                        Paint paint = new Paint(1);
                        this.mFillPaint = paint;
                        paint.setStyle(Style.FILL);
                    }

                    Paint mFillPaint = this.mFillPaint;
                    if (complexColorCompat.isGradient()) {
                        Shader shader = complexColorCompat.getShader();
                        shader.setLocalMatrix(this.mFinalPathMatrix);
                        mFillPaint.setShader(shader);
                        mFillPaint.setAlpha(Math.round(vFullPath.mFillAlpha * 255.0F));
                    } else {
                        mFillPaint.setShader(null);
                        mFillPaint.setAlpha(255);
                        mFillPaint.setColor(VectorDrawableCompat.applyAlpha(complexColorCompat.getColor(), vFullPath.mFillAlpha));
                    }

                    mFillPaint.setColorFilter(colorFilter);
                    Path mRenderPath2 = this.mRenderPath;
                    FillType fillType2;
                    if (vFullPath.mFillRule == 0) {
                        fillType2 = FillType.WINDING;
                    } else {
                        fillType2 = FillType.EVEN_ODD;
                    }

                    mRenderPath2.setFillType(fillType2);
                    canvas.drawPath(this.mRenderPath, mFillPaint);
                }

                if (vFullPath.mStrokeColor.willDraw()) {
                    ComplexColorCompat complexColorCompat2 = vFullPath.mStrokeColor;
                    if (this.mStrokePaint == null) {
                        Paint paint2 = new Paint(1);
                        this.mStrokePaint = paint2;
                        paint2.setStyle(Style.STROKE);
                    }

                    Paint mStrokePaint = this.mStrokePaint;
                    Join join = vFullPath.mStrokeLineJoin;
                    if (join != null) {
                        mStrokePaint.setStrokeJoin(join);
                    }

                    Cap cap = vFullPath.mStrokeLineCap;
                    if (cap != null) {
                        mStrokePaint.setStrokeCap(cap);
                    }

                    mStrokePaint.setStrokeMiter(vFullPath.mStrokeMiterlimit);
                    if (complexColorCompat2.isGradient()) {
                        Shader shader2 = complexColorCompat2.getShader();
                        shader2.setLocalMatrix(this.mFinalPathMatrix);
                        mStrokePaint.setShader(shader2);
                        mStrokePaint.setAlpha(Math.round(vFullPath.mStrokeAlpha * 255.0F));
                    } else {
                        mStrokePaint.setShader(null);
                        mStrokePaint.setAlpha(255);
                        mStrokePaint.setColor(VectorDrawableCompat.applyAlpha(complexColorCompat2.getColor(), vFullPath.mStrokeAlpha));
                    }

                    mStrokePaint.setColorFilter(colorFilter);
                    mStrokePaint.setStrokeWidth(vFullPath.mStrokeWidth * (amount * matrixScale));
                    canvas.drawPath(this.mRenderPath, mStrokePaint);
                }
            }
        }
    }

    private float getMatrixScale(Matrix matrix) {
        float amount = 0.0F;
        float[] values = new float[]{0.0F, 1.0F, 1.0F, 0.0F};
        matrix.mapVectors(values);
        float amount2 = (float)Math.hypot(values[0], values[1]);
        float amount3 = (float)Math.hypot(values[2], values[3]);
        float amount4 = cross(values[0], values[1], values[2], values[3]);
        amount2 = Math.max(amount2, amount3);
        if (amount2 > 0.0F) {
            amount = Math.abs(amount4) / amount2;
        }

        return amount;
    }

    public void draw(Canvas canvas, int number, int number2, ColorFilter colorFilter) {
        this.drawGroupTree(this.mRootGroup, IDENTITY_MATRIX, canvas, number, number2, colorFilter);
    }

    public float getAlpha() {
        return this.getRootAlpha() / 255.0F;
    }

    public int getRootAlpha() {
        return this.mRootAlpha;
    }

    public boolean isStateful() {
        if (this.mIsStateful == null) {
            this.mIsStateful = this.mRootGroup.isStateful();
        }

        return this.mIsStateful;
    }

    public boolean onStateChanged(int[] indices) {
        return this.mRootGroup.onStateChanged(indices);
    }

    public void setAlpha(float amount) {
        this.setRootAlpha((int)(amount * 255.0F));
    }

    public void setRootAlpha(int mRootAlpha) {
        this.mRootAlpha = mRootAlpha;
    }
}
