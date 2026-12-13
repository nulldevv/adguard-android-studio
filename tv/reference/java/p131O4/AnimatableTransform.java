package p131O4;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p104L4.TransformKeyframeAnimation;
import p140P4.ContentModel;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: O4.l, reason: use source file name */
/* JADX INFO: compiled from: AnimatableTransform.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableTransform implements ContentModel {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final AnimatablePathValue f3950a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final AnimatableValue<PointF, PointF> f3951b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final AnimatableScaleValue f3952c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final AnimatableFloatValue f3953d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final AnimatableIntegerValue f3954e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final AnimatableFloatValue f3955f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final AnimatableFloatValue f3956g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final AnimatableFloatValue f3957h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final AnimatableFloatValue f3958i;

    public AnimatableTransform() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // p140P4.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public TransformKeyframeAnimation m4736b() {
        return new TransformKeyframeAnimation(this);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public AnimatablePathValue m4737c() {
        return this.f3950a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m4738d() {
        return this.f3958i;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public AnimatableIntegerValue m4739e() {
        return this.f3954e;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public AnimatableValue<PointF, PointF> m4740f() {
        return this.f3951b;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public AnimatableFloatValue m4741g() {
        return this.f3953d;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public AnimatableScaleValue m4742h() {
        return this.f3952c;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public AnimatableFloatValue m4743i() {
        return this.f3955f;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public AnimatableFloatValue m4744j() {
        return this.f3956g;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public AnimatableFloatValue m4745k() {
        return this.f3957h;
    }

    public AnimatableTransform(@Nullable AnimatablePathValue animatablePathValue, @Nullable AnimatableValue<PointF, PointF> animatableValue, @Nullable AnimatableScaleValue animatableScaleValue, @Nullable AnimatableFloatValue animatableFloatValue, @Nullable AnimatableIntegerValue animatableIntegerValue, @Nullable AnimatableFloatValue animatableFloatValue2, @Nullable AnimatableFloatValue animatableFloatValue3, @Nullable AnimatableFloatValue animatableFloatValue4, @Nullable AnimatableFloatValue animatableFloatValue5) {
        this.f3950a = animatablePathValue;
        this.f3951b = animatableValue;
        this.f3952c = animatableScaleValue;
        this.f3953d = animatableFloatValue;
        this.f3954e = animatableIntegerValue;
        this.f3957h = animatableFloatValue2;
        this.f3958i = animatableFloatValue3;
        this.f3955f = animatableFloatValue4;
        this.f3956g = animatableFloatValue5;
    }
}
