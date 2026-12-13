package p186S5;

import android.graphics.PointF;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p156P5.PathKeyframeAnimation;
import p156P5.PointKeyframeAnimation;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: S5.e, reason: use source file name */
/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatablePathValue implements AnimatableValue<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final List<Keyframe<PointF>> f9384a;

    public AnimatablePathValue(List<Keyframe<PointF>> list) {
        this.f9384a = list;
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo10826l() {
        return this.f9384a.size() == 1 && this.f9384a.get(0).m14070h();
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation<PointF, PointF> mo10827m() {
        return this.f9384a.get(0).m14070h() ? new PointKeyframeAnimation(this.f9384a) : new PathKeyframeAnimation(this.f9384a);
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List<Keyframe<PointF>> mo10828n() {
        return this.f9384a;
    }
}
