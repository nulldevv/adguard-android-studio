package p206U5;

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
import p136N5.LPaint;
import p156P5.BaseKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: U5.h, reason: use source file name */
/* JADX INFO: compiled from: SolidLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class SolidLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final RectF f10427D;

    /* JADX INFO: renamed from: E */
    public final Paint f10428E;

    /* JADX INFO: renamed from: F */
    public final float[] f10429F;

    /* JADX INFO: renamed from: G */
    public final Path f10430G;

    /* JADX INFO: renamed from: H */
    public final Layer2 f10431H;

    /* JADX INFO: renamed from: I */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f10432I;

    public SolidLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        super(lottieDrawable, layer2);
        this.f10427D = new RectF();
        LPaint lPaint = new LPaint();
        this.f10428E = lPaint;
        this.f10429F = new float[8];
        this.f10430G = new Path();
        this.f10431H = layer2;
        lPaint.setAlpha(0);
        lPaint.setStyle(Paint.Style.FILL);
        lPaint.setColor(layer2.m11839o());
    }

    @Override // p206U5.BaseLayer, p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo9240e(rectF, matrix, z9);
        this.f10427D.set(0.0f, 0.0f, this.f10431H.m11841q(), this.f10431H.m11840p());
        this.f10374o.mapRect(this.f10427D);
        rectF.set(this.f10427D);
    }

    @Override // p206U5.BaseLayer, p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo9242g(t10, lottieValueCallback);
        if (t10 == LottieProperty.f25709K) {
            if (lottieValueCallback == null) {
                this.f10432I = null;
            } else {
                this.f10432I = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            }
        }
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo11817t(Canvas canvas, Matrix matrix, int i10) {
        int iAlpha = Color.alpha(this.f10431H.m11839o());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i10 / 255.0f) * (((iAlpha / 255.0f) * (this.f10383x.m9676h() == null ? 100 : this.f10383x.m9676h().mo9620h().intValue())) / 100.0f) * 255.0f);
        this.f10428E.setAlpha(iIntValue);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f10432I;
        if (baseKeyframeAnimation != null) {
            this.f10428E.setColorFilter(baseKeyframeAnimation.mo9620h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f10429F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f10431H.m11841q();
            float[] fArr2 = this.f10429F;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f10431H.m11841q();
            this.f10429F[5] = this.f10431H.m11840p();
            float[] fArr3 = this.f10429F;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f10431H.m11840p();
            matrix.mapPoints(this.f10429F);
            this.f10430G.reset();
            Path path = this.f10430G;
            float[] fArr4 = this.f10429F;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f10430G;
            float[] fArr5 = this.f10429F;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f10430G;
            float[] fArr6 = this.f10429F;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f10430G;
            float[] fArr7 = this.f10429F;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f10430G;
            float[] fArr8 = this.f10429F;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f10430G.close();
            canvas.drawPath(this.f10430G, this.f10428E);
        }
    }
}
