package p131O4;

import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p104L4.ColorKeyframeAnimation;
import p194V4.Keyframe;

/* JADX INFO: renamed from: O4.a, reason: use source file name */
/* JADX INFO: compiled from: AnimatableColorValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableColorValue extends BaseAnimatableValue<Integer, Integer> {
    public AnimatableColorValue(List<Keyframe<Integer>> list) {
        super(list);
    }

    @Override // p131O4.BaseAnimatableValue, p131O4.AnimatableValue
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ boolean mo4730l() {
        return super.mo4730l();
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<Integer, Integer> mo4731m() {
        return new ColorKeyframeAnimation(this.f3959a);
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
