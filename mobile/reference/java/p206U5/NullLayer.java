package p206U5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;

/* JADX INFO: renamed from: U5.f, reason: use source file name */
/* JADX INFO: compiled from: NullLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class NullLayer extends BaseLayer {
    public NullLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        super(lottieDrawable, layer2);
    }

    @Override // p206U5.BaseLayer, p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo9240e(rectF, matrix, z9);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo11817t(Canvas canvas, Matrix matrix, int i10) {
    }
}
