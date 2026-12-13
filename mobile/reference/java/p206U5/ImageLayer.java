package p206U5;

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
import p136N5.LPaint;
import p156P5.BaseKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p246Y5.Utils2;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: U5.d, reason: use source file name */
/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class ImageLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final Paint f10395D;

    /* JADX INFO: renamed from: E */
    public final Rect f10396E;

    /* JADX INFO: renamed from: F */
    public final Rect f10397F;

    /* JADX INFO: renamed from: G */
    @Nullable
    public final LottieImageAsset f10398G;

    /* JADX INFO: renamed from: H */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f10399H;

    /* JADX INFO: renamed from: I */
    @Nullable
    public BaseKeyframeAnimation<Bitmap, Bitmap> f10400I;

    public ImageLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        super(lottieDrawable, layer2);
        this.f10395D = new LPaint(3);
        this.f10396E = new Rect();
        this.f10397F = new Rect();
        this.f10398G = lottieDrawable.m24496M(layer2.m11837m());
    }

    @Nullable
    /* JADX INFO: renamed from: O */
    public final Bitmap m11824O() {
        Bitmap bitmapMo9620h;
        BaseKeyframeAnimation<Bitmap, Bitmap> baseKeyframeAnimation = this.f10400I;
        if (baseKeyframeAnimation != null && (bitmapMo9620h = baseKeyframeAnimation.mo9620h()) != null) {
            return bitmapMo9620h;
        }
        Bitmap bitmapM24480E = this.f10375p.m24480E(this.f10376q.m11837m());
        if (bitmapM24480E != null) {
            return bitmapM24480E;
        }
        LottieImageAsset lottieImageAsset = this.f10398G;
        if (lottieImageAsset != null) {
            return lottieImageAsset.m24559a();
        }
        return null;
    }

    @Override // p206U5.BaseLayer, p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo9240e(rectF, matrix, z9);
        if (this.f10398G != null) {
            float fM13865e = Utils2.m13865e();
            rectF.set(0.0f, 0.0f, this.f10398G.m24563e() * fM13865e, this.f10398G.m24561c() * fM13865e);
            this.f10374o.mapRect(rectF);
        }
    }

    @Override // p206U5.BaseLayer, p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo9242g(t10, lottieValueCallback);
        if (t10 == LottieProperty.f25709K) {
            if (lottieValueCallback == null) {
                this.f10399H = null;
                return;
            } else {
                this.f10399H = new ValueCallbackKeyframeAnimation(lottieValueCallback);
                return;
            }
        }
        if (t10 == LottieProperty.f25712N) {
            if (lottieValueCallback == null) {
                this.f10400I = null;
            } else {
                this.f10400I = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            }
        }
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo11817t(@NonNull Canvas canvas, Matrix matrix, int i10) {
        Bitmap bitmapM11824O = m11824O();
        if (bitmapM11824O == null || bitmapM11824O.isRecycled() || this.f10398G == null) {
            return;
        }
        float fM13865e = Utils2.m13865e();
        this.f10395D.setAlpha(i10);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f10399H;
        if (baseKeyframeAnimation != null) {
            this.f10395D.setColorFilter(baseKeyframeAnimation.mo9620h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f10396E.set(0, 0, bitmapM11824O.getWidth(), bitmapM11824O.getHeight());
        if (this.f10375p.m24498N()) {
            this.f10397F.set(0, 0, (int) (this.f10398G.m24563e() * fM13865e), (int) (this.f10398G.m24561c() * fM13865e));
        } else {
            this.f10397F.set(0, 0, (int) (bitmapM11824O.getWidth() * fM13865e), (int) (bitmapM11824O.getHeight() * fM13865e));
        }
        canvas.drawBitmap(bitmapM11824O, this.f10396E, this.f10397F, this.f10395D);
        canvas.restore();
    }
}
