package p131O4;

import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p104L4.GradientColorKeyframeAnimation;
import p140P4.GradientColor;
import p194V4.Keyframe;

/* JADX INFO: renamed from: O4.c, reason: use source file name */
/* JADX INFO: compiled from: AnimatableGradientColorValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableGradientColorValue extends BaseAnimatableValue<GradientColor, GradientColor> {
    public AnimatableGradientColorValue(List<Keyframe<GradientColor>> list) {
        super(list);
    }

    @Override // p131O4.BaseAnimatableValue, p131O4.AnimatableValue
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ boolean mo4730l() {
        return super.mo4730l();
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<GradientColor, GradientColor> mo4731m() {
        return new GradientColorKeyframeAnimation(this.f3959a);
    }

    @Override // p131O4.BaseAnimatableValue, p131O4.AnimatableValue
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ List mo4732n() {
        return super.mo4732n();
    }

    @Override // p131O4.BaseAnimatableValue
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
