package p095K4;

import java.util.ArrayList;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p140P4.ShapeTrimPath;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: K4.u, reason: use source file name */
/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class TrimPathContent implements Content, BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: a */
    public final String f2768a;

    /* JADX INFO: renamed from: b */
    public final boolean f2769b;

    /* JADX INFO: renamed from: c */
    public final List<BaseKeyframeAnimation.b> f2770c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ShapeTrimPath.a f2771d;

    /* JADX INFO: renamed from: e */
    public final BaseKeyframeAnimation<?, Float> f2772e;

    /* JADX INFO: renamed from: f */
    public final BaseKeyframeAnimation<?, Float> f2773f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<?, Float> f2774g;

    public TrimPathContent(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        this.f2768a = shapeTrimPath.m5219c();
        this.f2769b = shapeTrimPath.m5223g();
        this.f2771d = shapeTrimPath.m5222f();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m = shapeTrimPath.m5221e().mo4731m();
        this.f2772e = baseKeyframeAnimationMo4731m;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m2 = shapeTrimPath.m5218b().mo4731m();
        this.f2773f = baseKeyframeAnimationMo4731m2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m3 = shapeTrimPath.m5220d().mo4731m();
        this.f2774g = baseKeyframeAnimationMo4731m3;
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m3);
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseKeyframeAnimationMo4731m2.m3600a(this);
        baseKeyframeAnimationMo4731m3.m3600a(this);
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        for (int i9 = 0; i9 < this.f2770c.size(); i9++) {
            this.f2770c.get(i9).mo3324a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3363c(BaseKeyframeAnimation.b bVar) {
        this.f2770c.add(bVar);
    }

    /* JADX INFO: renamed from: f */
    public BaseKeyframeAnimation<?, Float> m3364f() {
        return this.f2773f;
    }

    /* JADX INFO: renamed from: g */
    public BaseKeyframeAnimation<?, Float> m3365g() {
        return this.f2774g;
    }

    /* JADX INFO: renamed from: i */
    public BaseKeyframeAnimation<?, Float> m3366i() {
        return this.f2772e;
    }

    /* JADX INFO: renamed from: j */
    public ShapeTrimPath.a m3367j() {
        return this.f2771d;
    }

    /* JADX INFO: renamed from: k */
    public boolean m3368k() {
        return this.f2769b;
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
    }
}
