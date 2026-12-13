package p140P4;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.List;
import p095K4.Content;
import p095K4.GradientStrokeContent;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableGradientColorValue;
import p131O4.AnimatableIntegerValue;
import p131O4.AnimatablePointValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.f, reason: use source file name */
/* JADX INFO: compiled from: GradientStroke.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientStroke implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4371a;

    /* JADX INFO: renamed from: b */
    public final GradientType f4372b;

    /* JADX INFO: renamed from: c */
    public final AnimatableGradientColorValue f4373c;

    /* JADX INFO: renamed from: d */
    public final AnimatableIntegerValue f4374d;

    /* JADX INFO: renamed from: e */
    public final AnimatablePointValue f4375e;

    /* JADX INFO: renamed from: f */
    public final AnimatablePointValue f4376f;

    /* JADX INFO: renamed from: g */
    public final AnimatableFloatValue f4377g;

    /* JADX INFO: renamed from: h */
    public final ShapeStroke.b f4378h;

    /* JADX INFO: renamed from: i */
    public final ShapeStroke.c f4379i;

    /* JADX INFO: renamed from: j */
    public final float f4380j;

    /* JADX INFO: renamed from: k */
    public final List<AnimatableFloatValue> f4381k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final AnimatableFloatValue f4382l;

    /* JADX INFO: renamed from: m */
    public final boolean f4383m;

    public GradientStroke(String str, GradientType gradientType, AnimatableGradientColorValue animatableGradientColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatablePointValue animatablePointValue, AnimatablePointValue animatablePointValue2, AnimatableFloatValue animatableFloatValue, ShapeStroke.b bVar, ShapeStroke.c cVar, float f9, List<AnimatableFloatValue> list, @Nullable AnimatableFloatValue animatableFloatValue2, boolean z9) {
        this.f4371a = str;
        this.f4372b = gradientType;
        this.f4373c = animatableGradientColorValue;
        this.f4374d = animatableIntegerValue;
        this.f4375e = animatablePointValue;
        this.f4376f = animatablePointValue2;
        this.f4377g = animatableFloatValue;
        this.f4378h = bVar;
        this.f4379i = cVar;
        this.f4380j = f9;
        this.f4381k = list;
        this.f4382l = animatableFloatValue2;
        this.f4383m = z9;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new GradientStrokeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public ShapeStroke.b m5148b() {
        return this.f4378h;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue m5149c() {
        return this.f4382l;
    }

    /* JADX INFO: renamed from: d */
    public AnimatablePointValue m5150d() {
        return this.f4376f;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableGradientColorValue m5151e() {
        return this.f4373c;
    }

    /* JADX INFO: renamed from: f */
    public GradientType m5152f() {
        return this.f4372b;
    }

    /* JADX INFO: renamed from: g */
    public ShapeStroke.c m5153g() {
        return this.f4379i;
    }

    /* JADX INFO: renamed from: h */
    public List<AnimatableFloatValue> m5154h() {
        return this.f4381k;
    }

    /* JADX INFO: renamed from: i */
    public float m5155i() {
        return this.f4380j;
    }

    /* JADX INFO: renamed from: j */
    public String m5156j() {
        return this.f4371a;
    }

    /* JADX INFO: renamed from: k */
    public AnimatableIntegerValue m5157k() {
        return this.f4374d;
    }

    /* JADX INFO: renamed from: l */
    public AnimatablePointValue m5158l() {
        return this.f4375e;
    }

    /* JADX INFO: renamed from: m */
    public AnimatableFloatValue m5159m() {
        return this.f4377g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m5160n() {
        return this.f4383m;
    }
}
