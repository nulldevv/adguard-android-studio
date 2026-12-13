package p140P4;

import android.graphics.Path;
import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.FillContent;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableIntegerValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.o, reason: use source file name */
/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeFill implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final boolean f4417a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f4418b;

    /* JADX INFO: renamed from: c */
    public final String f4419c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final AnimatableColorValue f4420d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final AnimatableIntegerValue f4421e;

    /* JADX INFO: renamed from: f */
    public final boolean f4422f;

    public ShapeFill(String str, boolean z9, Path.FillType fillType, @Nullable AnimatableColorValue animatableColorValue, @Nullable AnimatableIntegerValue animatableIntegerValue, boolean z10) {
        this.f4419c = str;
        this.f4417a = z9;
        this.f4418b = fillType;
        this.f4420d = animatableColorValue;
        this.f4421e = animatableIntegerValue;
        this.f4422f = z10;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new FillContent(lottieDrawable, baseLayer, this);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public AnimatableColorValue m5197b() {
        return this.f4420d;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m5198c() {
        return this.f4418b;
    }

    /* JADX INFO: renamed from: d */
    public String m5199d() {
        return this.f4419c;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public AnimatableIntegerValue m5200e() {
        return this.f4421e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5201f() {
        return this.f4422f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f4417a + CoreConstants.CURLY_RIGHT;
    }
}
