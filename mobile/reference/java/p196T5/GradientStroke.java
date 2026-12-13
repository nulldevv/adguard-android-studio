package p196T5;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.List;
import p146O5.Content;
import p146O5.GradientStrokeContent;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableGradientColorValue;
import p186S5.AnimatableIntegerValue;
import p186S5.AnimatablePointValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.f, reason: use source file name */
/* JADX INFO: compiled from: GradientStroke.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientStroke implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10039a;

    /* JADX INFO: renamed from: b */
    public final GradientType f10040b;

    /* JADX INFO: renamed from: c */
    public final AnimatableGradientColorValue f10041c;

    /* JADX INFO: renamed from: d */
    public final AnimatableIntegerValue f10042d;

    /* JADX INFO: renamed from: e */
    public final AnimatablePointValue f10043e;

    /* JADX INFO: renamed from: f */
    public final AnimatablePointValue f10044f;

    /* JADX INFO: renamed from: g */
    public final AnimatableFloatValue f10045g;

    /* JADX INFO: renamed from: h */
    public final ShapeStroke.b f10046h;

    /* JADX INFO: renamed from: i */
    public final ShapeStroke.c f10047i;

    /* JADX INFO: renamed from: j */
    public final float f10048j;

    /* JADX INFO: renamed from: k */
    public final List<AnimatableFloatValue> f10049k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final AnimatableFloatValue f10050l;

    /* JADX INFO: renamed from: m */
    public final boolean f10051m;

    public GradientStroke(String str, GradientType gradientType, AnimatableGradientColorValue animatableGradientColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatablePointValue animatablePointValue, AnimatablePointValue animatablePointValue2, AnimatableFloatValue animatableFloatValue, ShapeStroke.b bVar, ShapeStroke.c cVar, float f10, List<AnimatableFloatValue> list, @Nullable AnimatableFloatValue animatableFloatValue2, boolean z9) {
        this.f10039a = str;
        this.f10040b = gradientType;
        this.f10041c = animatableGradientColorValue;
        this.f10042d = animatableIntegerValue;
        this.f10043e = animatablePointValue;
        this.f10044f = animatablePointValue2;
        this.f10045g = animatableFloatValue;
        this.f10046h = bVar;
        this.f10047i = cVar;
        this.f10048j = f10;
        this.f10049k = list;
        this.f10050l = animatableFloatValue2;
        this.f10051m = z9;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new GradientStrokeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public ShapeStroke.b m11551b() {
        return this.f10046h;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue m11552c() {
        return this.f10050l;
    }

    /* JADX INFO: renamed from: d */
    public AnimatablePointValue m11553d() {
        return this.f10044f;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableGradientColorValue m11554e() {
        return this.f10041c;
    }

    /* JADX INFO: renamed from: f */
    public GradientType m11555f() {
        return this.f10040b;
    }

    /* JADX INFO: renamed from: g */
    public ShapeStroke.c m11556g() {
        return this.f10047i;
    }

    /* JADX INFO: renamed from: h */
    public List<AnimatableFloatValue> m11557h() {
        return this.f10049k;
    }

    /* JADX INFO: renamed from: i */
    public float m11558i() {
        return this.f10048j;
    }

    /* JADX INFO: renamed from: j */
    public String m11559j() {
        return this.f10039a;
    }

    /* JADX INFO: renamed from: k */
    public AnimatableIntegerValue m11560k() {
        return this.f10042d;
    }

    /* JADX INFO: renamed from: l */
    public AnimatablePointValue m11561l() {
        return this.f10043e;
    }

    /* JADX INFO: renamed from: m */
    public AnimatableFloatValue m11562m() {
        return this.f10045g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m11563n() {
        return this.f10051m;
    }
}
