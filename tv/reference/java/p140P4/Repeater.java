package p140P4;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.RepeaterContent;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableTransform;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.l, reason: use source file name */
/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: classes2.dex */
public class Repeater implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4407a;

    /* JADX INFO: renamed from: b */
    public final AnimatableFloatValue f4408b;

    /* JADX INFO: renamed from: c */
    public final AnimatableFloatValue f4409c;

    /* JADX INFO: renamed from: d */
    public final AnimatableTransform f4410d;

    /* JADX INFO: renamed from: e */
    public final boolean f4411e;

    public Repeater(String str, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, AnimatableTransform animatableTransform, boolean z9) {
        this.f4407a = str;
        this.f4408b = animatableFloatValue;
        this.f4409c = animatableFloatValue2;
        this.f4410d = animatableTransform;
        this.f4411e = z9;
    }

    @Override // p140P4.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RepeaterContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m5184b() {
        return this.f4408b;
    }

    /* JADX INFO: renamed from: c */
    public String m5185c() {
        return this.f4407a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m5186d() {
        return this.f4409c;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableTransform m5187e() {
        return this.f4410d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5188f() {
        return this.f4411e;
    }
}
