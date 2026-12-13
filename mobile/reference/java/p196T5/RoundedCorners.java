package p196T5;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.RoundedCornersContent;
import p186S5.AnimatableValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.m, reason: use source file name */
/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes2.dex */
public class RoundedCorners implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10080a;

    /* JADX INFO: renamed from: b */
    public final AnimatableValue<Float, Float> f10081b;

    public RoundedCorners(String str, AnimatableValue<Float, Float> animatableValue) {
        this.f10080a = str;
        this.f10081b = animatableValue;
    }

    @Override // p196T5.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RoundedCornersContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableValue<Float, Float> m11592b() {
        return this.f10081b;
    }

    /* JADX INFO: renamed from: c */
    public String m11593c() {
        return this.f10080a;
    }
}
