package p104L4;

import java.util.List;
import p140P4.GradientColor;
import p194V4.Keyframe;

/* JADX INFO: renamed from: L4.e, reason: use source file name */
/* JADX INFO: compiled from: GradientColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientColorKeyframeAnimation extends KeyframeAnimation<GradientColor> {

    /* JADX INFO: renamed from: i */
    public final GradientColor f2969i;

    public GradientColorKeyframeAnimation(List<Keyframe<GradientColor>> list) {
        super(list);
        GradientColor gradientColor = list.get(0).f5921b;
        int iM5138c = gradientColor != null ? gradientColor.m5138c() : 0;
        this.f2969i = new GradientColor(new float[iM5138c], new int[iM5138c]);
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public GradientColor mo3608i(Keyframe<GradientColor> keyframe, float f9) {
        this.f2969i.m5139d(keyframe.f5921b, keyframe.f5922c, f9);
        return this.f2969i;
    }
}
