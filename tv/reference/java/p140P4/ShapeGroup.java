package p140P4;

import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import java.util.Arrays;
import java.util.List;
import p095K4.Content;
import p095K4.ContentGroup;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.p, reason: use source file name */
/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeGroup implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4423a;

    /* JADX INFO: renamed from: b */
    public final List<ContentModel> f4424b;

    /* JADX INFO: renamed from: c */
    public final boolean f4425c;

    public ShapeGroup(String str, List<ContentModel> list, boolean z9) {
        this.f4423a = str;
        this.f4424b = list;
        this.f4425c = z9;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new ContentGroup(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public List<ContentModel> m5202b() {
        return this.f4424b;
    }

    /* JADX INFO: renamed from: c */
    public String m5203c() {
        return this.f4423a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5204d() {
        return this.f4425c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f4423a + "' Shapes: " + Arrays.toString(this.f4424b.toArray()) + CoreConstants.CURLY_RIGHT;
    }
}
