package p186S5;

import android.graphics.PointF;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p156P5.SplitDimensionPathKeyframeAnimation;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: S5.i, reason: use source file name */
/* JADX INFO: compiled from: AnimatableSplitDimensionPathValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableSplitDimensionPathValue implements AnimatableValue<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final AnimatableFloatValue f9385a;

    /* JADX INFO: renamed from: b */
    public final AnimatableFloatValue f9386b;

    public AnimatableSplitDimensionPathValue(AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2) {
        this.f9385a = animatableFloatValue;
        this.f9386b = animatableFloatValue2;
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo10826l() {
        return this.f9385a.mo10826l() && this.f9386b.mo10826l();
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<PointF, PointF> mo10827m() {
        return new SplitDimensionPathKeyframeAnimation(this.f9385a.mo10827m(), this.f9386b.mo10827m());
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List<Keyframe<PointF>> mo10828n() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
