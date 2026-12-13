package p196T5;

import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import java.util.Arrays;
import java.util.List;
import p146O5.Content;
import p146O5.ContentGroup;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.p, reason: use source file name */
/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeGroup implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10091a;

    /* JADX INFO: renamed from: b */
    public final List<ContentModel> f10092b;

    /* JADX INFO: renamed from: c */
    public final boolean f10093c;

    public ShapeGroup(String str, List<ContentModel> list, boolean z9) {
        this.f10091a = str;
        this.f10092b = list;
        this.f10093c = z9;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new ContentGroup(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public List<ContentModel> m11605b() {
        return this.f10092b;
    }

    /* JADX INFO: renamed from: c */
    public String m11606c() {
        return this.f10091a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m11607d() {
        return this.f10093c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f10091a + "' Shapes: " + Arrays.toString(this.f10092b.toArray()) + CoreConstants.CURLY_RIGHT;
    }
}
