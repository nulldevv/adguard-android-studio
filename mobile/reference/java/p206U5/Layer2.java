package p206U5;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import java.util.List;
import java.util.Locale;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableTextFrame;
import p186S5.AnimatableTextProperties;
import p186S5.AnimatableTransform;
import p196T5.BlurEffect;
import p196T5.ContentModel;
import p196T5.Mask;
import p226W5.DropShadowEffect;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: U5.e, reason: use source file name */
/* JADX INFO: compiled from: Layer.java */
/* JADX INFO: loaded from: classes2.dex */
public class Layer2 {

    /* JADX INFO: renamed from: a */
    public final List<ContentModel> f10401a;

    /* JADX INFO: renamed from: b */
    public final LottieComposition f10402b;

    /* JADX INFO: renamed from: c */
    public final String f10403c;

    /* JADX INFO: renamed from: d */
    public final long f10404d;

    /* JADX INFO: renamed from: e */
    public final a f10405e;

    /* JADX INFO: renamed from: f */
    public final long f10406f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final String f10407g;

    /* JADX INFO: renamed from: h */
    public final List<Mask> f10408h;

    /* JADX INFO: renamed from: i */
    public final AnimatableTransform f10409i;

    /* JADX INFO: renamed from: j */
    public final int f10410j;

    /* JADX INFO: renamed from: k */
    public final int f10411k;

    /* JADX INFO: renamed from: l */
    public final int f10412l;

    /* JADX INFO: renamed from: m */
    public final float f10413m;

    /* JADX INFO: renamed from: n */
    public final float f10414n;

    /* JADX INFO: renamed from: o */
    public final int f10415o;

    /* JADX INFO: renamed from: p */
    public final int f10416p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public final AnimatableTextFrame f10417q;

    /* JADX INFO: renamed from: r */
    @Nullable
    public final AnimatableTextProperties f10418r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public final AnimatableFloatValue f10419s;

    /* JADX INFO: renamed from: t */
    public final List<Keyframe<Float>> f10420t;

    /* JADX INFO: renamed from: u */
    public final b f10421u;

    /* JADX INFO: renamed from: v */
    public final boolean f10422v;

    /* JADX INFO: renamed from: w */
    @Nullable
    public final BlurEffect f10423w;

    /* JADX INFO: renamed from: x */
    @Nullable
    public final DropShadowEffect f10424x;

    /* JADX INFO: renamed from: U5.e$a */
    /* JADX INFO: compiled from: Layer.java */
    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* JADX INFO: renamed from: U5.e$b */
    /* JADX INFO: compiled from: Layer.java */
    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer2(List<ContentModel> list, LottieComposition lottieComposition, String str, long j10, a aVar, long j11, @Nullable String str2, List<Mask> list2, AnimatableTransform animatableTransform, int i10, int i11, int i12, float f10, float f11, int i13, int i14, @Nullable AnimatableTextFrame animatableTextFrame, @Nullable AnimatableTextProperties animatableTextProperties, List<Keyframe<Float>> list3, b bVar, @Nullable AnimatableFloatValue animatableFloatValue, boolean z9, @Nullable BlurEffect blurEffect, @Nullable DropShadowEffect dropShadowEffect) {
        this.f10401a = list;
        this.f10402b = lottieComposition;
        this.f10403c = str;
        this.f10404d = j10;
        this.f10405e = aVar;
        this.f10406f = j11;
        this.f10407g = str2;
        this.f10408h = list2;
        this.f10409i = animatableTransform;
        this.f10410j = i10;
        this.f10411k = i11;
        this.f10412l = i12;
        this.f10413m = f10;
        this.f10414n = f11;
        this.f10415o = i13;
        this.f10416p = i14;
        this.f10417q = animatableTextFrame;
        this.f10418r = animatableTextProperties;
        this.f10420t = list3;
        this.f10421u = bVar;
        this.f10419s = animatableFloatValue;
        this.f10422v = z9;
        this.f10423w = blurEffect;
        this.f10424x = dropShadowEffect;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public BlurEffect m11825a() {
        return this.f10423w;
    }

    /* JADX INFO: renamed from: b */
    public LottieComposition m11826b() {
        return this.f10402b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public DropShadowEffect m11827c() {
        return this.f10424x;
    }

    /* JADX INFO: renamed from: d */
    public long m11828d() {
        return this.f10404d;
    }

    /* JADX INFO: renamed from: e */
    public List<Keyframe<Float>> m11829e() {
        return this.f10420t;
    }

    /* JADX INFO: renamed from: f */
    public a m11830f() {
        return this.f10405e;
    }

    /* JADX INFO: renamed from: g */
    public List<Mask> m11831g() {
        return this.f10408h;
    }

    /* JADX INFO: renamed from: h */
    public b m11832h() {
        return this.f10421u;
    }

    /* JADX INFO: renamed from: i */
    public String m11833i() {
        return this.f10403c;
    }

    /* JADX INFO: renamed from: j */
    public long m11834j() {
        return this.f10406f;
    }

    /* JADX INFO: renamed from: k */
    public int m11835k() {
        return this.f10416p;
    }

    /* JADX INFO: renamed from: l */
    public int m11836l() {
        return this.f10415o;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public String m11837m() {
        return this.f10407g;
    }

    /* JADX INFO: renamed from: n */
    public List<ContentModel> m11838n() {
        return this.f10401a;
    }

    /* JADX INFO: renamed from: o */
    public int m11839o() {
        return this.f10412l;
    }

    /* JADX INFO: renamed from: p */
    public int m11840p() {
        return this.f10411k;
    }

    /* JADX INFO: renamed from: q */
    public int m11841q() {
        return this.f10410j;
    }

    /* JADX INFO: renamed from: r */
    public float m11842r() {
        return this.f10414n / this.f10402b.m24622e();
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public AnimatableTextFrame m11843s() {
        return this.f10417q;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public AnimatableTextProperties m11844t() {
        return this.f10418r;
    }

    public String toString() {
        return m11849y("");
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public AnimatableFloatValue m11845u() {
        return this.f10419s;
    }

    /* JADX INFO: renamed from: v */
    public float m11846v() {
        return this.f10413m;
    }

    /* JADX INFO: renamed from: w */
    public AnimatableTransform m11847w() {
        return this.f10409i;
    }

    /* JADX INFO: renamed from: x */
    public boolean m11848x() {
        return this.f10422v;
    }

    /* JADX INFO: renamed from: y */
    public String m11849y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m11833i());
        sb.append("\n");
        Layer2 layer2M24637t = this.f10402b.m24637t(m11834j());
        if (layer2M24637t != null) {
            sb.append("\t\tParents: ");
            sb.append(layer2M24637t.m11833i());
            Layer2 layer2M24637t2 = this.f10402b.m24637t(layer2M24637t.m11834j());
            while (layer2M24637t2 != null) {
                sb.append("->");
                sb.append(layer2M24637t2.m11833i());
                layer2M24637t2 = this.f10402b.m24637t(layer2M24637t2.m11834j());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!m11831g().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m11831g().size());
            sb.append("\n");
        }
        if (m11841q() != 0 && m11840p() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m11841q()), Integer.valueOf(m11840p()), Integer.valueOf(m11839o())));
        }
        if (!this.f10401a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (ContentModel contentModel : this.f10401a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(contentModel);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
