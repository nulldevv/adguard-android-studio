package p149Q4;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import java.util.List;
import java.util.Locale;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableTextFrame;
import p131O4.AnimatableTextProperties;
import p131O4.AnimatableTransform;
import p140P4.BlurEffect;
import p140P4.ContentModel;
import p140P4.Mask;
import p167S4.DropShadowEffect;
import p194V4.Keyframe;

/* JADX INFO: renamed from: Q4.e, reason: use source file name */
/* JADX INFO: compiled from: Layer.java */
/* JADX INFO: loaded from: classes2.dex */
public class Layer2 {

    /* JADX INFO: renamed from: a */
    public final List<ContentModel> f4795a;

    /* JADX INFO: renamed from: b */
    public final LottieComposition f4796b;

    /* JADX INFO: renamed from: c */
    public final String f4797c;

    /* JADX INFO: renamed from: d */
    public final long f4798d;

    /* JADX INFO: renamed from: e */
    public final a f4799e;

    /* JADX INFO: renamed from: f */
    public final long f4800f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final String f4801g;

    /* JADX INFO: renamed from: h */
    public final List<Mask> f4802h;

    /* JADX INFO: renamed from: i */
    public final AnimatableTransform f4803i;

    /* JADX INFO: renamed from: j */
    public final int f4804j;

    /* JADX INFO: renamed from: k */
    public final int f4805k;

    /* JADX INFO: renamed from: l */
    public final int f4806l;

    /* JADX INFO: renamed from: m */
    public final float f4807m;

    /* JADX INFO: renamed from: n */
    public final float f4808n;

    /* JADX INFO: renamed from: o */
    public final int f4809o;

    /* JADX INFO: renamed from: p */
    public final int f4810p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public final AnimatableTextFrame f4811q;

    /* JADX INFO: renamed from: r */
    @Nullable
    public final AnimatableTextProperties f4812r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public final AnimatableFloatValue f4813s;

    /* JADX INFO: renamed from: t */
    public final List<Keyframe<Float>> f4814t;

    /* JADX INFO: renamed from: u */
    public final b f4815u;

    /* JADX INFO: renamed from: v */
    public final boolean f4816v;

    /* JADX INFO: renamed from: w */
    @Nullable
    public final BlurEffect f4817w;

    /* JADX INFO: renamed from: x */
    @Nullable
    public final DropShadowEffect f4818x;

    /* JADX INFO: renamed from: Q4.e$a */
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

    /* JADX INFO: renamed from: Q4.e$b */
    /* JADX INFO: compiled from: Layer.java */
    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer2(List<ContentModel> list, LottieComposition lottieComposition, String str, long j9, a aVar, long j10, @Nullable String str2, List<Mask> list2, AnimatableTransform animatableTransform, int i9, int i10, int i11, float f9, float f10, int i12, int i13, @Nullable AnimatableTextFrame animatableTextFrame, @Nullable AnimatableTextProperties animatableTextProperties, List<Keyframe<Float>> list3, b bVar, @Nullable AnimatableFloatValue animatableFloatValue, boolean z9, @Nullable BlurEffect blurEffect, @Nullable DropShadowEffect dropShadowEffect) {
        this.f4795a = list;
        this.f4796b = lottieComposition;
        this.f4797c = str;
        this.f4798d = j9;
        this.f4799e = aVar;
        this.f4800f = j10;
        this.f4801g = str2;
        this.f4802h = list2;
        this.f4803i = animatableTransform;
        this.f4804j = i9;
        this.f4805k = i10;
        this.f4806l = i11;
        this.f4807m = f9;
        this.f4808n = f10;
        this.f4809o = i12;
        this.f4810p = i13;
        this.f4811q = animatableTextFrame;
        this.f4812r = animatableTextProperties;
        this.f4814t = list3;
        this.f4815u = bVar;
        this.f4813s = animatableFloatValue;
        this.f4816v = z9;
        this.f4817w = blurEffect;
        this.f4818x = dropShadowEffect;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public BlurEffect m5477a() {
        return this.f4817w;
    }

    /* JADX INFO: renamed from: b */
    public LottieComposition m5478b() {
        return this.f4796b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public DropShadowEffect m5479c() {
        return this.f4818x;
    }

    /* JADX INFO: renamed from: d */
    public long m5480d() {
        return this.f4798d;
    }

    /* JADX INFO: renamed from: e */
    public List<Keyframe<Float>> m5481e() {
        return this.f4814t;
    }

    /* JADX INFO: renamed from: f */
    public a m5482f() {
        return this.f4799e;
    }

    /* JADX INFO: renamed from: g */
    public List<Mask> m5483g() {
        return this.f4802h;
    }

    /* JADX INFO: renamed from: h */
    public b m5484h() {
        return this.f4815u;
    }

    /* JADX INFO: renamed from: i */
    public String m5485i() {
        return this.f4797c;
    }

    /* JADX INFO: renamed from: j */
    public long m5486j() {
        return this.f4800f;
    }

    /* JADX INFO: renamed from: k */
    public int m5487k() {
        return this.f4810p;
    }

    /* JADX INFO: renamed from: l */
    public int m5488l() {
        return this.f4809o;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public String m5489m() {
        return this.f4801g;
    }

    /* JADX INFO: renamed from: n */
    public List<ContentModel> m5490n() {
        return this.f4795a;
    }

    /* JADX INFO: renamed from: o */
    public int m5491o() {
        return this.f4806l;
    }

    /* JADX INFO: renamed from: p */
    public int m5492p() {
        return this.f4805k;
    }

    /* JADX INFO: renamed from: q */
    public int m5493q() {
        return this.f4804j;
    }

    /* JADX INFO: renamed from: r */
    public float m5494r() {
        return this.f4808n / this.f4796b.m12644e();
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public AnimatableTextFrame m5495s() {
        return this.f4811q;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public AnimatableTextProperties m5496t() {
        return this.f4812r;
    }

    public String toString() {
        return m5501y("");
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public AnimatableFloatValue m5497u() {
        return this.f4813s;
    }

    /* JADX INFO: renamed from: v */
    public float m5498v() {
        return this.f4807m;
    }

    /* JADX INFO: renamed from: w */
    public AnimatableTransform m5499w() {
        return this.f4803i;
    }

    /* JADX INFO: renamed from: x */
    public boolean m5500x() {
        return this.f4816v;
    }

    /* JADX INFO: renamed from: y */
    public String m5501y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m5485i());
        sb.append("\n");
        Layer2 layer2M12659t = this.f4796b.m12659t(m5486j());
        if (layer2M12659t != null) {
            sb.append("\t\tParents: ");
            sb.append(layer2M12659t.m5485i());
            Layer2 layer2M12659t2 = this.f4796b.m12659t(layer2M12659t.m5486j());
            while (layer2M12659t2 != null) {
                sb.append("->");
                sb.append(layer2M12659t2.m5485i());
                layer2M12659t2 = this.f4796b.m12659t(layer2M12659t2.m5486j());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!m5483g().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m5483g().size());
            sb.append("\n");
        }
        if (m5493q() != 0 && m5492p() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m5493q()), Integer.valueOf(m5492p()), Integer.valueOf(m5491o())));
        }
        if (!this.f4795a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (ContentModel contentModel : this.f4795a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(contentModel);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
