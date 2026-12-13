package p196T5;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.GradientFillContent;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableGradientColorValue;
import p186S5.AnimatableIntegerValue;
import p186S5.AnimatablePointValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.e, reason: use source file name */
/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientFill implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final GradientType f10029a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f10030b;

    /* JADX INFO: renamed from: c */
    public final AnimatableGradientColorValue f10031c;

    /* JADX INFO: renamed from: d */
    public final AnimatableIntegerValue f10032d;

    /* JADX INFO: renamed from: e */
    public final AnimatablePointValue f10033e;

    /* JADX INFO: renamed from: f */
    public final AnimatablePointValue f10034f;

    /* JADX INFO: renamed from: g */
    public final String f10035g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final AnimatableFloatValue f10036h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final AnimatableFloatValue f10037i;

    /* JADX INFO: renamed from: j */
    public final boolean f10038j;

    public GradientFill(String str, GradientType gradientType, Path.FillType fillType, AnimatableGradientColorValue animatableGradientColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatablePointValue animatablePointValue, AnimatablePointValue animatablePointValue2, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, boolean z9) {
        this.f10029a = gradientType;
        this.f10030b = fillType;
        this.f10031c = animatableGradientColorValue;
        this.f10032d = animatableIntegerValue;
        this.f10033e = animatablePointValue;
        this.f10034f = animatablePointValue2;
        this.f10035g = str;
        this.f10036h = animatableFloatValue;
        this.f10037i = animatableFloatValue2;
        this.f10038j = z9;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new GradientFillContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatablePointValue m11543b() {
        return this.f10034f;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m11544c() {
        return this.f10030b;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableGradientColorValue m11545d() {
        return this.f10031c;
    }

    /* JADX INFO: renamed from: e */
    public GradientType m11546e() {
        return this.f10029a;
    }

    /* JADX INFO: renamed from: f */
    public String m11547f() {
        return this.f10035g;
    }

    /* JADX INFO: renamed from: g */
    public AnimatableIntegerValue m11548g() {
        return this.f10032d;
    }

    /* JADX INFO: renamed from: h */
    public AnimatablePointValue m11549h() {
        return this.f10033e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m11550i() {
        return this.f10038j;
    }
}
