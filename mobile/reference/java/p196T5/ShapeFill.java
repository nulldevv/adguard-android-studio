package p196T5;

import android.graphics.Path;
import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.FillContent;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableIntegerValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.o, reason: use source file name */
/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeFill implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final boolean f10085a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f10086b;

    /* JADX INFO: renamed from: c */
    public final String f10087c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final AnimatableColorValue f10088d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final AnimatableIntegerValue f10089e;

    /* JADX INFO: renamed from: f */
    public final boolean f10090f;

    public ShapeFill(String str, boolean z9, Path.FillType fillType, @Nullable AnimatableColorValue animatableColorValue, @Nullable AnimatableIntegerValue animatableIntegerValue, boolean z10) {
        this.f10087c = str;
        this.f10085a = z9;
        this.f10086b = fillType;
        this.f10088d = animatableColorValue;
        this.f10089e = animatableIntegerValue;
        this.f10090f = z10;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new FillContent(lottieDrawable, baseLayer, this);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public AnimatableColorValue m11600b() {
        return this.f10088d;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m11601c() {
        return this.f10086b;
    }

    /* JADX INFO: renamed from: d */
    public String m11602d() {
        return this.f10087c;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public AnimatableIntegerValue m11603e() {
        return this.f10089e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m11604f() {
        return this.f10090f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f10085a + CoreConstants.CURLY_RIGHT;
    }
}
