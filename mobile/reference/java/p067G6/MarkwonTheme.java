package p067G6;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.annotation.Size;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.Arrays;
import java.util.Locale;
import p127M6.ColorUtils2;
import p127M6.Dip;

/* JADX INFO: renamed from: G6.c, reason: use source file name */
/* JADX INFO: compiled from: MarkwonTheme.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkwonTheme {

    /* JADX INFO: renamed from: x */
    public static final float[] f2635x = {2.0f, 1.5f, 1.17f, 1.0f, 0.83f, 0.67f};

    /* JADX INFO: renamed from: a */
    public final int f2636a;

    /* JADX INFO: renamed from: b */
    public final boolean f2637b;

    /* JADX INFO: renamed from: c */
    public final int f2638c;

    /* JADX INFO: renamed from: d */
    public final int f2639d;

    /* JADX INFO: renamed from: e */
    public final int f2640e;

    /* JADX INFO: renamed from: f */
    public final int f2641f;

    /* JADX INFO: renamed from: g */
    public final int f2642g;

    /* JADX INFO: renamed from: h */
    public final int f2643h;

    /* JADX INFO: renamed from: i */
    public final int f2644i;

    /* JADX INFO: renamed from: j */
    public final int f2645j;

    /* JADX INFO: renamed from: k */
    public final int f2646k;

    /* JADX INFO: renamed from: l */
    public final int f2647l;

    /* JADX INFO: renamed from: m */
    public final int f2648m;

    /* JADX INFO: renamed from: n */
    public final Typeface f2649n;

    /* JADX INFO: renamed from: o */
    public final Typeface f2650o;

    /* JADX INFO: renamed from: p */
    public final int f2651p;

    /* JADX INFO: renamed from: q */
    public final int f2652q;

    /* JADX INFO: renamed from: r */
    public final int f2653r;

    /* JADX INFO: renamed from: s */
    public final int f2654s;

    /* JADX INFO: renamed from: t */
    public final Typeface f2655t;

    /* JADX INFO: renamed from: u */
    public final float[] f2656u;

    /* JADX INFO: renamed from: v */
    public final int f2657v;

    /* JADX INFO: renamed from: w */
    public final int f2658w;

    /* JADX INFO: renamed from: G6.c$a */
    /* JADX INFO: compiled from: MarkwonTheme.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f2659a;

        /* JADX INFO: renamed from: c */
        public int f2661c;

        /* JADX INFO: renamed from: d */
        public int f2662d;

        /* JADX INFO: renamed from: e */
        public int f2663e;

        /* JADX INFO: renamed from: f */
        public int f2664f;

        /* JADX INFO: renamed from: g */
        public int f2665g;

        /* JADX INFO: renamed from: h */
        public int f2666h;

        /* JADX INFO: renamed from: i */
        public int f2667i;

        /* JADX INFO: renamed from: j */
        public int f2668j;

        /* JADX INFO: renamed from: k */
        public int f2669k;

        /* JADX INFO: renamed from: l */
        public int f2670l;

        /* JADX INFO: renamed from: m */
        public int f2671m;

        /* JADX INFO: renamed from: n */
        public Typeface f2672n;

        /* JADX INFO: renamed from: o */
        public Typeface f2673o;

        /* JADX INFO: renamed from: p */
        public int f2674p;

        /* JADX INFO: renamed from: q */
        public int f2675q;

        /* JADX INFO: renamed from: s */
        public int f2677s;

        /* JADX INFO: renamed from: t */
        public Typeface f2678t;

        /* JADX INFO: renamed from: u */
        public float[] f2679u;

        /* JADX INFO: renamed from: v */
        public int f2680v;

        /* JADX INFO: renamed from: b */
        public boolean f2660b = true;

        /* JADX INFO: renamed from: r */
        public int f2676r = -1;

        /* JADX INFO: renamed from: w */
        public int f2681w = -1;

        @NonNull
        /* JADX INFO: renamed from: A */
        public a m3882A(@Px int i10) {
            this.f2665g = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: B */
        public a m3883B(@Px int i10) {
            this.f2671m = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: C */
        public a m3884C(@Px int i10) {
            this.f2676r = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: D */
        public a m3885D(@NonNull @Size(6) float[] fArr) {
            this.f2679u = fArr;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: E */
        public a m3886E(@Px int i10) {
            this.f2681w = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: x */
        public a m3887x(@Px int i10) {
            this.f2661c = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: y */
        public a m3888y(@Px int i10) {
            this.f2662d = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: z */
        public MarkwonTheme m3889z() {
            return new MarkwonTheme(this);
        }
    }

    public MarkwonTheme(@NonNull a aVar) {
        this.f2636a = aVar.f2659a;
        this.f2637b = aVar.f2660b;
        this.f2638c = aVar.f2661c;
        this.f2639d = aVar.f2662d;
        this.f2640e = aVar.f2663e;
        this.f2641f = aVar.f2664f;
        this.f2642g = aVar.f2665g;
        this.f2643h = aVar.f2666h;
        this.f2644i = aVar.f2667i;
        this.f2645j = aVar.f2668j;
        this.f2646k = aVar.f2669k;
        this.f2647l = aVar.f2670l;
        this.f2648m = aVar.f2671m;
        this.f2649n = aVar.f2672n;
        this.f2650o = aVar.f2673o;
        this.f2651p = aVar.f2674p;
        this.f2652q = aVar.f2675q;
        this.f2653r = aVar.f2676r;
        this.f2654s = aVar.f2677s;
        this.f2655t = aVar.f2678t;
        this.f2656u = aVar.f2679u;
        this.f2657v = aVar.f2680v;
        this.f2658w = aVar.f2681w;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public static a m3844i(@NonNull Context context) {
        Dip dipM7890a = Dip.m7890a(context);
        return new a().m3883B(dipM7890a.m7891b(8)).m3887x(dipM7890a.m7891b(24)).m3888y(dipM7890a.m7891b(4)).m3882A(dipM7890a.m7891b(1)).m3884C(dipM7890a.m7891b(1)).m3886E(dipM7890a.m7891b(4));
    }

    /* JADX INFO: renamed from: a */
    public void m3845a(@NonNull Paint paint) {
        int iM7889a = this.f2640e;
        if (iM7889a == 0) {
            iM7889a = ColorUtils2.m7889a(paint.getColor(), 25);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iM7889a);
    }

    /* JADX INFO: renamed from: b */
    public void m3846b(@NonNull Paint paint) {
        int i10 = this.f2645j;
        if (i10 == 0) {
            i10 = this.f2644i;
        }
        if (i10 != 0) {
            paint.setColor(i10);
        }
        Typeface typeface = this.f2650o;
        if (typeface == null) {
            typeface = this.f2649n;
        }
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i11 = this.f2652q;
            if (i11 <= 0) {
                i11 = this.f2651p;
            }
            if (i11 > 0) {
                paint.setTextSize(i11);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i12 = this.f2652q;
        if (i12 <= 0) {
            i12 = this.f2651p;
        }
        if (i12 > 0) {
            paint.setTextSize(i12);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3847c(@NonNull Paint paint) {
        int i10 = this.f2644i;
        if (i10 != 0) {
            paint.setColor(i10);
        }
        Typeface typeface = this.f2649n;
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i11 = this.f2651p;
            if (i11 > 0) {
                paint.setTextSize(i11);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i12 = this.f2651p;
        if (i12 > 0) {
            paint.setTextSize(i12);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m3848d(@NonNull Paint paint) {
        int iM7889a = this.f2654s;
        if (iM7889a == 0) {
            iM7889a = ColorUtils2.m7889a(paint.getColor(), 75);
        }
        paint.setColor(iM7889a);
        paint.setStyle(Paint.Style.FILL);
        int i10 = this.f2653r;
        if (i10 >= 0) {
            paint.setStrokeWidth(i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m3849e(@NonNull Paint paint, @IntRange(from = KotlinModule.serialVersionUID, m14825to = 6) int i10) {
        Typeface typeface = this.f2655t;
        if (typeface == null) {
            paint.setFakeBoldText(true);
        } else {
            paint.setTypeface(typeface);
        }
        float[] fArr = this.f2656u;
        if (fArr == null) {
            fArr = f2635x;
        }
        if (fArr == null || fArr.length < i10) {
            throw new IllegalStateException(String.format(Locale.US, "Supplied heading level: %d is invalid, where configured heading sizes are: `%s`", Integer.valueOf(i10), Arrays.toString(fArr)));
        }
        paint.setTextSize(paint.getTextSize() * fArr[i10 - 1]);
    }

    /* JADX INFO: renamed from: f */
    public void m3850f(@NonNull TextPaint textPaint) {
        textPaint.setUnderlineText(this.f2637b);
        int i10 = this.f2636a;
        if (i10 != 0) {
            textPaint.setColor(i10);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m3851g(@NonNull Paint paint) {
        int color = this.f2641f;
        if (color == 0) {
            color = paint.getColor();
        }
        paint.setColor(color);
        int i10 = this.f2642g;
        if (i10 != 0) {
            paint.setStrokeWidth(i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m3852h(@NonNull Paint paint) {
        int iM7889a = this.f2657v;
        if (iM7889a == 0) {
            iM7889a = ColorUtils2.m7889a(paint.getColor(), 25);
        }
        paint.setColor(iM7889a);
        paint.setStyle(Paint.Style.FILL);
        int i10 = this.f2658w;
        if (i10 >= 0) {
            paint.setStrokeWidth(i10);
        }
    }

    /* JADX INFO: renamed from: j */
    public int m3853j() {
        return this.f2638c;
    }

    /* JADX INFO: renamed from: k */
    public int m3854k() {
        int i10 = this.f2639d;
        return i10 == 0 ? (int) ((this.f2638c * 0.25f) + 0.5f) : i10;
    }

    /* JADX INFO: renamed from: l */
    public int m3855l(int i10) {
        int iMin = Math.min(this.f2638c, i10) / 2;
        int i11 = this.f2643h;
        return (i11 == 0 || i11 > iMin) ? iMin : i11;
    }

    /* JADX INFO: renamed from: m */
    public int m3856m(@NonNull Paint paint) {
        int i10 = this.f2646k;
        return i10 != 0 ? i10 : ColorUtils2.m7889a(paint.getColor(), 25);
    }

    /* JADX INFO: renamed from: n */
    public int m3857n(@NonNull Paint paint) {
        int i10 = this.f2647l;
        if (i10 == 0) {
            i10 = this.f2646k;
        }
        return i10 != 0 ? i10 : ColorUtils2.m7889a(paint.getColor(), 25);
    }

    /* JADX INFO: renamed from: o */
    public int m3858o() {
        return this.f2648m;
    }
}
