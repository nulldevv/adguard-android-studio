package p186S5;

import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p156P5.GradientColorKeyframeAnimation;
import p196T5.GradientColor;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: S5.c, reason: use source file name */
/* JADX INFO: compiled from: AnimatableGradientColorValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableGradientColorValue extends BaseAnimatableValue<GradientColor, GradientColor> {
    public AnimatableGradientColorValue(List<Keyframe<GradientColor>> list) {
        super(list);
    }

    @Override // p186S5.BaseAnimatableValue, p186S5.AnimatableValue
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ boolean mo10826l() {
        return super.mo10826l();
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<GradientColor, GradientColor> mo10827m() {
        return new GradientColorKeyframeAnimation(this.f9400a);
    }

    @Override // p186S5.BaseAnimatableValue, p186S5.AnimatableValue
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ List mo10828n() {
        return super.mo10828n();
    }

    @Override // p186S5.BaseAnimatableValue
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
