package p186S5;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p156P5.TransformKeyframeAnimation;
import p196T5.ContentModel;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: S5.l, reason: use source file name */
/* JADX INFO: compiled from: AnimatableTransform.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableTransform implements ContentModel {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final AnimatablePathValue f9391a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final AnimatableValue<PointF, PointF> f9392b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final AnimatableScaleValue f9393c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final AnimatableFloatValue f9394d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final AnimatableIntegerValue f9395e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final AnimatableFloatValue f9396f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final AnimatableFloatValue f9397g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final AnimatableFloatValue f9398h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final AnimatableFloatValue f9399i;

    public AnimatableTransform() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // p196T5.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public TransformKeyframeAnimation m10832b() {
        return new TransformKeyframeAnimation(this);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public AnimatablePathValue m10833c() {
        return this.f9391a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m10834d() {
        return this.f9399i;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public AnimatableIntegerValue m10835e() {
        return this.f9395e;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public AnimatableValue<PointF, PointF> m10836f() {
        return this.f9392b;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public AnimatableFloatValue m10837g() {
        return this.f9394d;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public AnimatableScaleValue m10838h() {
        return this.f9393c;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public AnimatableFloatValue m10839i() {
        return this.f9396f;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public AnimatableFloatValue m10840j() {
        return this.f9397g;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public AnimatableFloatValue m10841k() {
        return this.f9398h;
    }

    public AnimatableTransform(@Nullable AnimatablePathValue animatablePathValue, @Nullable AnimatableValue<PointF, PointF> animatableValue, @Nullable AnimatableScaleValue animatableScaleValue, @Nullable AnimatableFloatValue animatableFloatValue, @Nullable AnimatableIntegerValue animatableIntegerValue, @Nullable AnimatableFloatValue animatableFloatValue2, @Nullable AnimatableFloatValue animatableFloatValue3, @Nullable AnimatableFloatValue animatableFloatValue4, @Nullable AnimatableFloatValue animatableFloatValue5) {
        this.f9391a = animatablePathValue;
        this.f9392b = animatableValue;
        this.f9393c = animatableScaleValue;
        this.f9394d = animatableFloatValue;
        this.f9395e = animatableIntegerValue;
        this.f9398h = animatableFloatValue2;
        this.f9399i = animatableFloatValue3;
        this.f9396f = animatableFloatValue4;
        this.f9397g = animatableFloatValue5;
    }
}
