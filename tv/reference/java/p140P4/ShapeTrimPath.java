package p140P4;

import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.TrimPathContent;
import p131O4.AnimatableFloatValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.s, reason: use source file name */
/* JADX INFO: compiled from: ShapeTrimPath.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeTrimPath implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4442a;

    /* JADX INFO: renamed from: b */
    public final a f4443b;

    /* JADX INFO: renamed from: c */
    public final AnimatableFloatValue f4444c;

    /* JADX INFO: renamed from: d */
    public final AnimatableFloatValue f4445d;

    /* JADX INFO: renamed from: e */
    public final AnimatableFloatValue f4446e;

    /* JADX INFO: renamed from: f */
    public final boolean f4447f;

    /* JADX INFO: renamed from: P4.s$a */
    /* JADX INFO: compiled from: ShapeTrimPath.java */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a forId(int i9) {
            if (i9 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i9 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i9);
        }
    }

    public ShapeTrimPath(String str, a aVar, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, boolean z9) {
        this.f4442a = str;
        this.f4443b = aVar;
        this.f4444c = animatableFloatValue;
        this.f4445d = animatableFloatValue2;
        this.f4446e = animatableFloatValue3;
        this.f4447f = z9;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new TrimPathContent(baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m5218b() {
        return this.f4445d;
    }

    /* JADX INFO: renamed from: c */
    public String m5219c() {
        return this.f4442a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m5220d() {
        return this.f4446e;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue m5221e() {
        return this.f4444c;
    }

    /* JADX INFO: renamed from: f */
    public a m5222f() {
        return this.f4443b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m5223g() {
        return this.f4447f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f4444c + ", end: " + this.f4445d + ", offset: " + this.f4446e + "}";
    }
}
