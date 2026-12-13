package p149Q4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.Collections;
import java.util.List;
import p095K4.ContentGroup;
import p122N4.KeyPath;
import p140P4.BlurEffect;
import p140P4.ShapeGroup;
import p167S4.DropShadowEffect;

/* JADX INFO: renamed from: Q4.g, reason: use source file name */
/* JADX INFO: compiled from: ShapeLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final ContentGroup f4819D;

    /* JADX INFO: renamed from: E */
    public final CompositionLayer f4820E;

    public ShapeLayer(LottieDrawable lottieDrawable, Layer2 layer2, CompositionLayer compositionLayer) {
        super(lottieDrawable, layer2);
        this.f4820E = compositionLayer;
        ContentGroup contentGroup = new ContentGroup(lottieDrawable, this, new ShapeGroup("__container", layer2.m5490n(), false));
        this.f4819D = contentGroup;
        contentGroup.mo3325b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: H */
    public void mo5451H(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        this.f4819D.mo3326c(keyPath, i9, list, keyPath2);
    }

    @Override // p149Q4.BaseLayer, p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo3327e(rectF, matrix, z9);
        this.f4819D.mo3327e(rectF, this.f4768o, z9);
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo5469t(@NonNull Canvas canvas, Matrix matrix, int i9) {
        this.f4819D.mo3330h(canvas, matrix, i9);
    }

    @Override // p149Q4.BaseLayer
    @Nullable
    /* JADX INFO: renamed from: v */
    public BlurEffect mo5470v() {
        BlurEffect blurEffectMo5470v = super.mo5470v();
        return blurEffectMo5470v != null ? blurEffectMo5470v : this.f4820E.mo5470v();
    }

    @Override // p149Q4.BaseLayer
    @Nullable
    /* JADX INFO: renamed from: x */
    public DropShadowEffect mo5472x() {
        DropShadowEffect dropShadowEffectMo5472x = super.mo5472x();
        return dropShadowEffectMo5472x != null ? dropShadowEffectMo5472x : this.f4820E.mo5472x();
    }
}
