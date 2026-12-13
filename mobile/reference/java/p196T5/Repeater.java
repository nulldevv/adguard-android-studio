package p196T5;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.RepeaterContent;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableTransform;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.l, reason: use source file name */
/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: classes2.dex */
public class Repeater implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10075a;

    /* JADX INFO: renamed from: b */
    public final AnimatableFloatValue f10076b;

    /* JADX INFO: renamed from: c */
    public final AnimatableFloatValue f10077c;

    /* JADX INFO: renamed from: d */
    public final AnimatableTransform f10078d;

    /* JADX INFO: renamed from: e */
    public final boolean f10079e;

    public Repeater(String str, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, AnimatableTransform animatableTransform, boolean z9) {
        this.f10075a = str;
        this.f10076b = animatableFloatValue;
        this.f10077c = animatableFloatValue2;
        this.f10078d = animatableTransform;
        this.f10079e = z9;
    }

    @Override // p196T5.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RepeaterContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m11587b() {
        return this.f10076b;
    }

    /* JADX INFO: renamed from: c */
    public String m11588c() {
        return this.f10075a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m11589d() {
        return this.f10077c;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableTransform m11590e() {
        return this.f10078d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m11591f() {
        return this.f10079e;
    }
}
