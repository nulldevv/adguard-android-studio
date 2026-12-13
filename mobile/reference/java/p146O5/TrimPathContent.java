package p146O5;

import java.util.ArrayList;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p196T5.ShapeTrimPath;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: O5.u, reason: use source file name */
/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class TrimPathContent implements Content, BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: a */
    public final String f7942a;

    /* JADX INFO: renamed from: b */
    public final boolean f7943b;

    /* JADX INFO: renamed from: c */
    public final List<BaseKeyframeAnimation.b> f7944c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ShapeTrimPath.a f7945d;

    /* JADX INFO: renamed from: e */
    public final BaseKeyframeAnimation<?, Float> f7946e;

    /* JADX INFO: renamed from: f */
    public final BaseKeyframeAnimation<?, Float> f7947f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<?, Float> f7948g;

    public TrimPathContent(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        this.f7942a = shapeTrimPath.m11622c();
        this.f7943b = shapeTrimPath.m11626g();
        this.f7945d = shapeTrimPath.m11625f();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m = shapeTrimPath.m11624e().mo10827m();
        this.f7946e = baseKeyframeAnimationMo10827m;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m2 = shapeTrimPath.m11621b().mo10827m();
        this.f7947f = baseKeyframeAnimationMo10827m2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m3 = shapeTrimPath.m11623d().mo10827m();
        this.f7948g = baseKeyframeAnimationMo10827m3;
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m3);
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseKeyframeAnimationMo10827m2.m9613a(this);
        baseKeyframeAnimationMo10827m3.m9613a(this);
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        for (int i10 = 0; i10 < this.f7944c.size(); i10++) {
            this.f7944c.get(i10).mo9237a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m9276c(BaseKeyframeAnimation.b bVar) {
        this.f7944c.add(bVar);
    }

    /* JADX INFO: renamed from: f */
    public BaseKeyframeAnimation<?, Float> m9277f() {
        return this.f7947f;
    }

    /* JADX INFO: renamed from: g */
    public BaseKeyframeAnimation<?, Float> m9278g() {
        return this.f7948g;
    }

    /* JADX INFO: renamed from: i */
    public BaseKeyframeAnimation<?, Float> m9279i() {
        return this.f7946e;
    }

    /* JADX INFO: renamed from: j */
    public ShapeTrimPath.a m9280j() {
        return this.f7945d;
    }

    /* JADX INFO: renamed from: k */
    public boolean m9281k() {
        return this.f7943b;
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
    }
}
