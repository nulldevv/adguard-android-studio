package p140P4;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.List;
import p095K4.Content;
import p095K4.StrokeContent;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableIntegerValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.r, reason: use source file name */
/* JADX INFO: compiled from: ShapeStroke.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeStroke implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4430a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final AnimatableFloatValue f4431b;

    /* JADX INFO: renamed from: c */
    public final List<AnimatableFloatValue> f4432c;

    /* JADX INFO: renamed from: d */
    public final AnimatableColorValue f4433d;

    /* JADX INFO: renamed from: e */
    public final AnimatableIntegerValue f4434e;

    /* JADX INFO: renamed from: f */
    public final AnimatableFloatValue f4435f;

    /* JADX INFO: renamed from: g */
    public final b f4436g;

    /* JADX INFO: renamed from: h */
    public final c f4437h;

    /* JADX INFO: renamed from: i */
    public final float f4438i;

    /* JADX INFO: renamed from: j */
    public final boolean f4439j;

    /* JADX INFO: renamed from: P4.r$a */
    /* JADX INFO: compiled from: ShapeStroke.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4440a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f4441b;

        static {
            int[] iArr = new int[c.values().length];
            f4441b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4441b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4441b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f4440a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4440a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4440a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: P4.r$b */
    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i9 = a.f4440a[ordinal()];
            if (i9 != 1) {
                return i9 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: renamed from: P4.r$c */
    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i9 = a.f4441b[ordinal()];
            if (i9 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i9 == 2) {
                return Paint.Join.MITER;
            }
            if (i9 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public ShapeStroke(String str, @Nullable AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableColorValue animatableColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue2, b bVar, c cVar, float f9, boolean z9) {
        this.f4430a = str;
        this.f4431b = animatableFloatValue;
        this.f4432c = list;
        this.f4433d = animatableColorValue;
        this.f4434e = animatableIntegerValue;
        this.f4435f = animatableFloatValue2;
        this.f4436g = bVar;
        this.f4437h = cVar;
        this.f4438i = f9;
        this.f4439j = z9;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new StrokeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public b m5208b() {
        return this.f4436g;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableColorValue m5209c() {
        return this.f4433d;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m5210d() {
        return this.f4431b;
    }

    /* JADX INFO: renamed from: e */
    public c m5211e() {
        return this.f4437h;
    }

    /* JADX INFO: renamed from: f */
    public List<AnimatableFloatValue> m5212f() {
        return this.f4432c;
    }

    /* JADX INFO: renamed from: g */
    public float m5213g() {
        return this.f4438i;
    }

    /* JADX INFO: renamed from: h */
    public String m5214h() {
        return this.f4430a;
    }

    /* JADX INFO: renamed from: i */
    public AnimatableIntegerValue m5215i() {
        return this.f4434e;
    }

    /* JADX INFO: renamed from: j */
    public AnimatableFloatValue m5216j() {
        return this.f4435f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m5217k() {
        return this.f4439j;
    }
}
