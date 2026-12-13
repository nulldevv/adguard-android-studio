package p149Q4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieProperty;
import p086J4.LPaint;
import p104L4.BaseKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p185U4.Utils2;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: Q4.d, reason: use source file name */
/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class ImageLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final Paint f4789D;

    /* JADX INFO: renamed from: E */
    public final Rect f4790E;

    /* JADX INFO: renamed from: F */
    public final Rect f4791F;

    /* JADX INFO: renamed from: G */
    @Nullable
    public final LottieImageAsset f4792G;

    /* JADX INFO: renamed from: H */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f4793H;

    /* JADX INFO: renamed from: I */
    @Nullable
    public BaseKeyframeAnimation<Bitmap, Bitmap> f4794I;

    public ImageLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        super(lottieDrawable, layer2);
        this.f4789D = new LPaint(3);
        this.f4790E = new Rect();
        this.f4791F = new Rect();
        this.f4792G = lottieDrawable.m12520M(layer2.m5489m());
    }

    @Nullable
    /* JADX INFO: renamed from: O */
    public final Bitmap m5476O() {
        Bitmap bitmapMo3607h;
        BaseKeyframeAnimation<Bitmap, Bitmap> baseKeyframeAnimation = this.f4794I;
        if (baseKeyframeAnimation != null && (bitmapMo3607h = baseKeyframeAnimation.mo3607h()) != null) {
            return bitmapMo3607h;
        }
        Bitmap bitmapM12504E = this.f4769p.m12504E(this.f4770q.m5489m());
        if (bitmapM12504E != null) {
            return bitmapM12504E;
        }
        LottieImageAsset lottieImageAsset = this.f4792G;
        if (lottieImageAsset != null) {
            return lottieImageAsset.m12582a();
        }
        return null;
    }

    @Override // p149Q4.BaseLayer, p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo3327e(rectF, matrix, z9);
        if (this.f4792G != null) {
            float fM6574e = Utils2.m6574e();
            rectF.set(0.0f, 0.0f, this.f4792G.m12586e() * fM6574e, this.f4792G.m12584c() * fM6574e);
            this.f4768o.mapRect(rectF);
        }
    }

    @Override // p149Q4.BaseLayer, p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo3329g(t9, lottieValueCallback);
        if (t9 == LottieProperty.f11322K) {
            if (lottieValueCallback == null) {
                this.f4793H = null;
                return;
            } else {
                this.f4793H = new ValueCallbackKeyframeAnimation(lottieValueCallback);
                return;
            }
        }
        if (t9 == LottieProperty.f11325N) {
            if (lottieValueCallback == null) {
                this.f4794I = null;
            } else {
                this.f4794I = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            }
        }
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo5469t(@NonNull Canvas canvas, Matrix matrix, int i9) {
        Bitmap bitmapM5476O = m5476O();
        if (bitmapM5476O == null || bitmapM5476O.isRecycled() || this.f4792G == null) {
            return;
        }
        float fM6574e = Utils2.m6574e();
        this.f4789D.setAlpha(i9);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f4793H;
        if (baseKeyframeAnimation != null) {
            this.f4789D.setColorFilter(baseKeyframeAnimation.mo3607h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f4790E.set(0, 0, bitmapM5476O.getWidth(), bitmapM5476O.getHeight());
        if (this.f4769p.m12522N()) {
            this.f4791F.set(0, 0, (int) (this.f4792G.m12586e() * fM6574e), (int) (this.f4792G.m12584c() * fM6574e));
        } else {
            this.f4791F.set(0, 0, (int) (bitmapM5476O.getWidth() * fM6574e), (int) (bitmapM5476O.getHeight() * fM6574e));
        }
        canvas.drawBitmap(bitmapM5476O, this.f4790E, this.f4791F, this.f4789D);
        canvas.restore();
    }
}
