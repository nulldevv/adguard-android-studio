package p156P5;

import java.util.List;
import p196T5.GradientColor;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: P5.e, reason: use source file name */
/* JADX INFO: compiled from: GradientColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientColorKeyframeAnimation extends KeyframeAnimation<GradientColor> {

    /* JADX INFO: renamed from: i */
    public final GradientColor f8354i;

    public GradientColorKeyframeAnimation(List<Keyframe<GradientColor>> list) {
        super(list);
        GradientColor gradientColor = list.get(0).f12708b;
        int iM11541c = gradientColor != null ? gradientColor.m11541c() : 0;
        this.f8354i = new GradientColor(new float[iM11541c], new int[iM11541c]);
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public GradientColor mo9621i(Keyframe<GradientColor> keyframe, float f10) {
        this.f8354i.m11542d(keyframe.f12708b, keyframe.f12709c, f10);
        return this.f8354i;
    }
}
