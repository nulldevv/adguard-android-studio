package p149Q4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;

/* JADX INFO: renamed from: Q4.f, reason: use source file name */
/* JADX INFO: compiled from: NullLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class NullLayer extends BaseLayer {
    public NullLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        super(lottieDrawable, layer2);
    }

    @Override // p149Q4.BaseLayer, p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo3327e(rectF, matrix, z9);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo5469t(Canvas canvas, Matrix matrix, int i9) {
    }
}
