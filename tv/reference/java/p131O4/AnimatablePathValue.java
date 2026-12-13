package p131O4;

import android.graphics.PointF;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p104L4.PathKeyframeAnimation;
import p104L4.PointKeyframeAnimation;
import p194V4.Keyframe;

/* JADX INFO: renamed from: O4.e, reason: use source file name */
/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatablePathValue implements AnimatableValue<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final List<Keyframe<PointF>> f3943a;

    public AnimatablePathValue(List<Keyframe<PointF>> list) {
        this.f3943a = list;
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo4730l() {
        return this.f3943a.size() == 1 && this.f3943a.get(0).m6958h();
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<PointF, PointF> mo4731m() {
        return this.f3943a.get(0).m6958h() ? new PointKeyframeAnimation(this.f3943a) : new PathKeyframeAnimation(this.f3943a);
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List<Keyframe<PointF>> mo4732n() {
        return this.f3943a;
    }
}
