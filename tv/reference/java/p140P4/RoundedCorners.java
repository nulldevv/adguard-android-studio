package p140P4;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.RoundedCornersContent;
import p131O4.AnimatableValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.m, reason: use source file name */
/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes2.dex */
public class RoundedCorners implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4412a;

    /* JADX INFO: renamed from: b */
    public final AnimatableValue<Float, Float> f4413b;

    public RoundedCorners(String str, AnimatableValue<Float, Float> animatableValue) {
        this.f4412a = str;
        this.f4413b = animatableValue;
    }

    @Override // p140P4.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RoundedCornersContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableValue<Float, Float> m5189b() {
        return this.f4413b;
    }

    /* JADX INFO: renamed from: c */
    public String m5190c() {
        return this.f4412a;
    }
}
