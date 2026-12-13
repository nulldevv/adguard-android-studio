package p196T5;

import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.TrimPathContent;
import p186S5.AnimatableFloatValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.s, reason: use source file name */
/* JADX INFO: compiled from: ShapeTrimPath.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeTrimPath implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10110a;

    /* JADX INFO: renamed from: b */
    public final a f10111b;

    /* JADX INFO: renamed from: c */
    public final AnimatableFloatValue f10112c;

    /* JADX INFO: renamed from: d */
    public final AnimatableFloatValue f10113d;

    /* JADX INFO: renamed from: e */
    public final AnimatableFloatValue f10114e;

    /* JADX INFO: renamed from: f */
    public final boolean f10115f;

    /* JADX INFO: renamed from: T5.s$a */
    /* JADX INFO: compiled from: ShapeTrimPath.java */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a forId(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public ShapeTrimPath(String str, a aVar, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, boolean z9) {
        this.f10110a = str;
        this.f10111b = aVar;
        this.f10112c = animatableFloatValue;
        this.f10113d = animatableFloatValue2;
        this.f10114e = animatableFloatValue3;
        this.f10115f = z9;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new TrimPathContent(baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m11621b() {
        return this.f10113d;
    }

    /* JADX INFO: renamed from: c */
    public String m11622c() {
        return this.f10110a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m11623d() {
        return this.f10114e;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue m11624e() {
        return this.f10112c;
    }

    /* JADX INFO: renamed from: f */
    public a m11625f() {
        return this.f10111b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m11626g() {
        return this.f10115f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f10112c + ", end: " + this.f10113d + ", offset: " + this.f10114e + "}";
    }
}
