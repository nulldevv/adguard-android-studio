package p196T5;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.List;
import p146O5.Content;
import p146O5.StrokeContent;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableIntegerValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.r, reason: use source file name */
/* JADX INFO: compiled from: ShapeStroke.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeStroke implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10098a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final AnimatableFloatValue f10099b;

    /* JADX INFO: renamed from: c */
    public final List<AnimatableFloatValue> f10100c;

    /* JADX INFO: renamed from: d */
    public final AnimatableColorValue f10101d;

    /* JADX INFO: renamed from: e */
    public final AnimatableIntegerValue f10102e;

    /* JADX INFO: renamed from: f */
    public final AnimatableFloatValue f10103f;

    /* JADX INFO: renamed from: g */
    public final b f10104g;

    /* JADX INFO: renamed from: h */
    public final c f10105h;

    /* JADX INFO: renamed from: i */
    public final float f10106i;

    /* JADX INFO: renamed from: j */
    public final boolean f10107j;

    /* JADX INFO: renamed from: T5.r$a */
    /* JADX INFO: compiled from: ShapeStroke.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10108a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f10109b;

        static {
            int[] iArr = new int[c.values().length];
            f10109b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10109b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10109b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f10108a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10108a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10108a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: T5.r$b */
    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i10 = a.f10108a[ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: renamed from: T5.r$c */
    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i10 = a.f10109b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public ShapeStroke(String str, @Nullable AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableColorValue animatableColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue2, b bVar, c cVar, float f10, boolean z9) {
        this.f10098a = str;
        this.f10099b = animatableFloatValue;
        this.f10100c = list;
        this.f10101d = animatableColorValue;
        this.f10102e = animatableIntegerValue;
        this.f10103f = animatableFloatValue2;
        this.f10104g = bVar;
        this.f10105h = cVar;
        this.f10106i = f10;
        this.f10107j = z9;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new StrokeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public b m11611b() {
        return this.f10104g;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableColorValue m11612c() {
        return this.f10101d;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m11613d() {
        return this.f10099b;
    }

    /* JADX INFO: renamed from: e */
    public c m11614e() {
        return this.f10105h;
    }

    /* JADX INFO: renamed from: f */
    public List<AnimatableFloatValue> m11615f() {
        return this.f10100c;
    }

    /* JADX INFO: renamed from: g */
    public float m11616g() {
        return this.f10106i;
    }

    /* JADX INFO: renamed from: h */
    public String m11617h() {
        return this.f10098a;
    }

    /* JADX INFO: renamed from: i */
    public AnimatableIntegerValue m11618i() {
        return this.f10102e;
    }

    /* JADX INFO: renamed from: j */
    public AnimatableFloatValue m11619j() {
        return this.f10103f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m11620k() {
        return this.f10107j;
    }
}
