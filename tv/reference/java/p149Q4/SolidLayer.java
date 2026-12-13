package p149Q4;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import p086J4.LPaint;
import p104L4.BaseKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: Q4.h, reason: use source file name */
/* JADX INFO: compiled from: SolidLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class SolidLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final RectF f4821D;

    /* JADX INFO: renamed from: E */
    public final Paint f4822E;

    /* JADX INFO: renamed from: F */
    public final float[] f4823F;

    /* JADX INFO: renamed from: G */
    public final Path f4824G;

    /* JADX INFO: renamed from: H */
    public final Layer2 f4825H;

    /* JADX INFO: renamed from: I */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f4826I;

    public SolidLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        super(lottieDrawable, layer2);
        this.f4821D = new RectF();
        LPaint lPaint = new LPaint();
        this.f4822E = lPaint;
        this.f4823F = new float[8];
        this.f4824G = new Path();
        this.f4825H = layer2;
        lPaint.setAlpha(0);
        lPaint.setStyle(Paint.Style.FILL);
        lPaint.setColor(layer2.m5491o());
    }

    @Override // p149Q4.BaseLayer, p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo3327e(rectF, matrix, z9);
        this.f4821D.set(0.0f, 0.0f, this.f4825H.m5493q(), this.f4825H.m5492p());
        this.f4768o.mapRect(this.f4821D);
        rectF.set(this.f4821D);
    }

    @Override // p149Q4.BaseLayer, p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo3329g(t9, lottieValueCallback);
        if (t9 == LottieProperty.f11322K) {
            if (lottieValueCallback == null) {
                this.f4826I = null;
            } else {
                this.f4826I = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            }
        }
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo5469t(Canvas canvas, Matrix matrix, int i9) {
        int iAlpha = Color.alpha(this.f4825H.m5491o());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i9 / 255.0f) * (((iAlpha / 255.0f) * (this.f4777x.m3663h() == null ? 100 : this.f4777x.m3663h().mo3607h().intValue())) / 100.0f) * 255.0f);
        this.f4822E.setAlpha(iIntValue);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f4826I;
        if (baseKeyframeAnimation != null) {
            this.f4822E.setColorFilter(baseKeyframeAnimation.mo3607h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f4823F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f4825H.m5493q();
            float[] fArr2 = this.f4823F;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f4825H.m5493q();
            this.f4823F[5] = this.f4825H.m5492p();
            float[] fArr3 = this.f4823F;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f4825H.m5492p();
            matrix.mapPoints(this.f4823F);
            this.f4824G.reset();
            Path path = this.f4824G;
            float[] fArr4 = this.f4823F;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f4824G;
            float[] fArr5 = this.f4823F;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f4824G;
            float[] fArr6 = this.f4823F;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f4824G;
            float[] fArr7 = this.f4823F;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f4824G;
            float[] fArr8 = this.f4823F;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f4824G.close();
            canvas.drawPath(this.f4824G, this.f4822E);
        }
    }
}
