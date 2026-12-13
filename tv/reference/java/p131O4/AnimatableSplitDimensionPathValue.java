package p131O4;

import android.graphics.PointF;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p104L4.SplitDimensionPathKeyframeAnimation;
import p194V4.Keyframe;

/* JADX INFO: renamed from: O4.i, reason: use source file name */
/* JADX INFO: compiled from: AnimatableSplitDimensionPathValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableSplitDimensionPathValue implements AnimatableValue<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final AnimatableFloatValue f3944a;

    /* JADX INFO: renamed from: b */
    public final AnimatableFloatValue f3945b;

    public AnimatableSplitDimensionPathValue(AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2) {
        this.f3944a = animatableFloatValue;
        this.f3945b = animatableFloatValue2;
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo4730l() {
        return this.f3944a.mo4730l() && this.f3945b.mo4730l();
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<PointF, PointF> mo4731m() {
        return new SplitDimensionPathKeyframeAnimation(this.f3944a.mo4731m(), this.f3945b.mo4731m());
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List<Keyframe<PointF>> mo4732n() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
