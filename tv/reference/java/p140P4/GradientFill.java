package p140P4;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.GradientFillContent;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableGradientColorValue;
import p131O4.AnimatableIntegerValue;
import p131O4.AnimatablePointValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.e, reason: use source file name */
/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientFill implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final GradientType f4361a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f4362b;

    /* JADX INFO: renamed from: c */
    public final AnimatableGradientColorValue f4363c;

    /* JADX INFO: renamed from: d */
    public final AnimatableIntegerValue f4364d;

    /* JADX INFO: renamed from: e */
    public final AnimatablePointValue f4365e;

    /* JADX INFO: renamed from: f */
    public final AnimatablePointValue f4366f;

    /* JADX INFO: renamed from: g */
    public final String f4367g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final AnimatableFloatValue f4368h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final AnimatableFloatValue f4369i;

    /* JADX INFO: renamed from: j */
    public final boolean f4370j;

    public GradientFill(String str, GradientType gradientType, Path.FillType fillType, AnimatableGradientColorValue animatableGradientColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatablePointValue animatablePointValue, AnimatablePointValue animatablePointValue2, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, boolean z9) {
        this.f4361a = gradientType;
        this.f4362b = fillType;
        this.f4363c = animatableGradientColorValue;
        this.f4364d = animatableIntegerValue;
        this.f4365e = animatablePointValue;
        this.f4366f = animatablePointValue2;
        this.f4367g = str;
        this.f4368h = animatableFloatValue;
        this.f4369i = animatableFloatValue2;
        this.f4370j = z9;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new GradientFillContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatablePointValue m5140b() {
        return this.f4366f;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m5141c() {
        return this.f4362b;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableGradientColorValue m5142d() {
        return this.f4363c;
    }

    /* JADX INFO: renamed from: e */
    public GradientType m5143e() {
        return this.f4361a;
    }

    /* JADX INFO: renamed from: f */
    public String m5144f() {
        return this.f4367g;
    }

    /* JADX INFO: renamed from: g */
    public AnimatableIntegerValue m5145g() {
        return this.f4364d;
    }

    /* JADX INFO: renamed from: h */
    public AnimatablePointValue m5146h() {
        return this.f4365e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m5147i() {
        return this.f4370j;
    }
}
