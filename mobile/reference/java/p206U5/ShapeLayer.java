package p206U5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.Collections;
import java.util.List;
import p146O5.ContentGroup;
import p176R5.KeyPath;
import p196T5.BlurEffect;
import p196T5.ShapeGroup;
import p226W5.DropShadowEffect;

/* JADX INFO: renamed from: U5.g, reason: use source file name */
/* JADX INFO: compiled from: ShapeLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final ContentGroup f10425D;

    /* JADX INFO: renamed from: E */
    public final CompositionLayer f10426E;

    public ShapeLayer(LottieDrawable lottieDrawable, Layer2 layer2, CompositionLayer compositionLayer) {
        super(lottieDrawable, layer2);
        this.f10426E = compositionLayer;
        ContentGroup contentGroup = new ContentGroup(lottieDrawable, this, new ShapeGroup("__container", layer2.m11838n(), false));
        this.f10425D = contentGroup;
        contentGroup.mo9238b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: H */
    public void mo11799H(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        this.f10425D.mo9239c(keyPath, i10, list, keyPath2);
    }

    @Override // p206U5.BaseLayer, p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo9240e(rectF, matrix, z9);
        this.f10425D.mo9240e(rectF, this.f10374o, z9);
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo11817t(@NonNull Canvas canvas, Matrix matrix, int i10) {
        this.f10425D.mo9243h(canvas, matrix, i10);
    }

    @Override // p206U5.BaseLayer
    @Nullable
    /* JADX INFO: renamed from: v */
    public BlurEffect mo11818v() {
        BlurEffect blurEffectMo11818v = super.mo11818v();
        return blurEffectMo11818v != null ? blurEffectMo11818v : this.f10426E.mo11818v();
    }

    @Override // p206U5.BaseLayer
    @Nullable
    /* JADX INFO: renamed from: x */
    public DropShadowEffect mo11820x() {
        DropShadowEffect dropShadowEffectMo11820x = super.mo11820x();
        return dropShadowEffectMo11820x != null ? dropShadowEffectMo11820x : this.f10426E.mo11820x();
    }
}
