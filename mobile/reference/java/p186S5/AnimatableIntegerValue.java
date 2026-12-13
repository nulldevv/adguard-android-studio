package p186S5;

import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p156P5.IntegerKeyframeAnimation;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: S5.d, reason: use source file name */
/* JADX INFO: compiled from: AnimatableIntegerValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableIntegerValue extends BaseAnimatableValue<Integer, Integer> {
    public AnimatableIntegerValue(List<Keyframe<Integer>> list) {
        super(list);
    }

    @Override // p186S5.BaseAnimatableValue, p186S5.AnimatableValue
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ boolean mo10826l() {
        return super.mo10826l();
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<Integer, Integer> mo10827m() {
        return new IntegerKeyframeAnimation(this.f9400a);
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
