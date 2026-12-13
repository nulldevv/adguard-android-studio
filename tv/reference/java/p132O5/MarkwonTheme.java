package p132O5;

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
import p186U5.ColorUtils2;
import p186U5.Dip;

/* JADX INFO: renamed from: O5.c, reason: use source file name */
/* JADX INFO: compiled from: MarkwonTheme.java */
/* JADX INFO: loaded from: classes2.dex */
public class MarkwonTheme {

    /* JADX INFO: renamed from: x */
    public static final float[] f3969x = {2.0f, 1.5f, 1.17f, 1.0f, 0.83f, 0.67f};

    /* JADX INFO: renamed from: a */
    public final int f3970a;

    /* JADX INFO: renamed from: b */
    public final boolean f3971b;

    /* JADX INFO: renamed from: c */
    public final int f3972c;

    /* JADX INFO: renamed from: d */
    public final int f3973d;

    /* JADX INFO: renamed from: e */
    public final int f3974e;

    /* JADX INFO: renamed from: f */
    public final int f3975f;

    /* JADX INFO: renamed from: g */
    public final int f3976g;

    /* JADX INFO: renamed from: h */
    public final int f3977h;

    /* JADX INFO: renamed from: i */
    public final int f3978i;

    /* JADX INFO: renamed from: j */
    public final int f3979j;

    /* JADX INFO: renamed from: k */
    public final int f3980k;

    /* JADX INFO: renamed from: l */
    public final int f3981l;

    /* JADX INFO: renamed from: m */
    public final int f3982m;

    /* JADX INFO: renamed from: n */
    public final Typeface f3983n;

    /* JADX INFO: renamed from: o */
    public final Typeface f3984o;

    /* JADX INFO: renamed from: p */
    public final int f3985p;

    /* JADX INFO: renamed from: q */
    public final int f3986q;

    /* JADX INFO: renamed from: r */
    public final int f3987r;

    /* JADX INFO: renamed from: s */
    public final int f3988s;

    /* JADX INFO: renamed from: t */
    public final Typeface f3989t;

    /* JADX INFO: renamed from: u */
    public final float[] f3990u;

    /* JADX INFO: renamed from: v */
    public final int f3991v;

    /* JADX INFO: renamed from: w */
    public final int f3992w;

    /* JADX INFO: renamed from: O5.c$a */
    /* JADX INFO: compiled from: MarkwonTheme.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f3993a;

        /* JADX INFO: renamed from: c */
        public int f3995c;

        /* JADX INFO: renamed from: d */
        public int f3996d;

        /* JADX INFO: renamed from: e */
        public int f3997e;

        /* JADX INFO: renamed from: f */
        public int f3998f;

        /* JADX INFO: renamed from: g */
        public int f3999g;

        /* JADX INFO: renamed from: h */
        public int f4000h;

        /* JADX INFO: renamed from: i */
        public int f4001i;

        /* JADX INFO: renamed from: j */
        public int f4002j;

        /* JADX INFO: renamed from: k */
        public int f4003k;

        /* JADX INFO: renamed from: l */
        public int f4004l;

        /* JADX INFO: renamed from: m */
        public int f4005m;

        /* JADX INFO: renamed from: n */
        public Typeface f4006n;

        /* JADX INFO: renamed from: o */
        public Typeface f4007o;

        /* JADX INFO: renamed from: p */
        public int f4008p;

        /* JADX INFO: renamed from: q */
        public int f4009q;

        /* JADX INFO: renamed from: s */
        public int f4011s;

        /* JADX INFO: renamed from: t */
        public Typeface f4012t;

        /* JADX INFO: renamed from: u */
        public float[] f4013u;

        /* JADX INFO: renamed from: v */
        public int f4014v;

        /* JADX INFO: renamed from: b */
        public boolean f3994b = true;

        /* JADX INFO: renamed from: r */
        public int f4010r = -1;

        /* JADX INFO: renamed from: w */
        public int f4015w = -1;

        @NonNull
        /* JADX INFO: renamed from: A */
        public a m4824A(@Px int i9) {
            this.f3999g = i9;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: B */
        public a m4825B(@Px int i9) {
            this.f4005m = i9;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: C */
        public a m4826C(@Px int i9) {
            this.f4010r = i9;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: D */
        public a m4827D(@NonNull @Size(6) float[] fArr) {
            this.f4013u = fArr;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: E */
        public a m4828E(@Px int i9) {
            this.f4015w = i9;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: x */
        public a m4829x(@Px int i9) {
            this.f3995c = i9;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: y */
        public a m4830y(@Px int i9) {
            this.f3996d = i9;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: z */
        public MarkwonTheme m4831z() {
            return new MarkwonTheme(this);
        }
    }

    public MarkwonTheme(@NonNull a aVar) {
        this.f3970a = aVar.f3993a;
        this.f3971b = aVar.f3994b;
        this.f3972c = aVar.f3995c;
        this.f3973d = aVar.f3996d;
        this.f3974e = aVar.f3997e;
        this.f3975f = aVar.f3998f;
        this.f3976g = aVar.f3999g;
        this.f3977h = aVar.f4000h;
        this.f3978i = aVar.f4001i;
        this.f3979j = aVar.f4002j;
        this.f3980k = aVar.f4003k;
        this.f3981l = aVar.f4004l;
        this.f3982m = aVar.f4005m;
        this.f3983n = aVar.f4006n;
        this.f3984o = aVar.f4007o;
        this.f3985p = aVar.f4008p;
        this.f3986q = aVar.f4009q;
        this.f3987r = aVar.f4010r;
        this.f3988s = aVar.f4011s;
        this.f3989t = aVar.f4012t;
        this.f3990u = aVar.f4013u;
        this.f3991v = aVar.f4014v;
        this.f3992w = aVar.f4015w;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public static a m4786i(@NonNull Context context) {
        Dip dipM6589a = Dip.m6589a(context);
        return new a().m4825B(dipM6589a.m6590b(8)).m4829x(dipM6589a.m6590b(24)).m4830y(dipM6589a.m6590b(4)).m4824A(dipM6589a.m6590b(1)).m4826C(dipM6589a.m6590b(1)).m4828E(dipM6589a.m6590b(4));
    }

    /* JADX INFO: renamed from: a */
    public void m4787a(@NonNull Paint paint) {
        int iM6588a = this.f3974e;
        if (iM6588a == 0) {
            iM6588a = ColorUtils2.m6588a(paint.getColor(), 25);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iM6588a);
    }

    /* JADX INFO: renamed from: b */
    public void m4788b(@NonNull Paint paint) {
        int i9 = this.f3979j;
        if (i9 == 0) {
            i9 = this.f3978i;
        }
        if (i9 != 0) {
            paint.setColor(i9);
        }
        Typeface typeface = this.f3984o;
        if (typeface == null) {
            typeface = this.f3983n;
        }
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i10 = this.f3986q;
            if (i10 <= 0) {
                i10 = this.f3985p;
            }
            if (i10 > 0) {
                paint.setTextSize(i10);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i11 = this.f3986q;
        if (i11 <= 0) {
            i11 = this.f3985p;
        }
        if (i11 > 0) {
            paint.setTextSize(i11);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m4789c(@NonNull Paint paint) {
        int i9 = this.f3978i;
        if (i9 != 0) {
            paint.setColor(i9);
        }
        Typeface typeface = this.f3983n;
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i10 = this.f3985p;
            if (i10 > 0) {
                paint.setTextSize(i10);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i11 = this.f3985p;
        if (i11 > 0) {
            paint.setTextSize(i11);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4790d(@NonNull Paint paint) {
        int iM6588a = this.f3988s;
        if (iM6588a == 0) {
            iM6588a = ColorUtils2.m6588a(paint.getColor(), 75);
        }
        paint.setColor(iM6588a);
        paint.setStyle(Paint.Style.FILL);
        int i9 = this.f3987r;
        if (i9 >= 0) {
            paint.setStrokeWidth(i9);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m4791e(@NonNull Paint paint, @IntRange(from = KotlinModule.serialVersionUID, m9175to = 6) int i9) {
        Typeface typeface = this.f3989t;
        if (typeface == null) {
            paint.setFakeBoldText(true);
        } else {
            paint.setTypeface(typeface);
        }
        float[] fArr = this.f3990u;
        if (fArr == null) {
            fArr = f3969x;
        }
        if (fArr == null || fArr.length < i9) {
            throw new IllegalStateException(String.format(Locale.US, "Supplied heading level: %d is invalid, where configured heading sizes are: `%s`", Integer.valueOf(i9), Arrays.toString(fArr)));
        }
        paint.setTextSize(paint.getTextSize() * fArr[i9 - 1]);
    }

    /* JADX INFO: renamed from: f */
    public void m4792f(@NonNull TextPaint textPaint) {
        textPaint.setUnderlineText(this.f3971b);
        int i9 = this.f3970a;
        if (i9 != 0) {
            textPaint.setColor(i9);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m4793g(@NonNull Paint paint) {
        int color = this.f3975f;
        if (color == 0) {
            color = paint.getColor();
        }
        paint.setColor(color);
        int i9 = this.f3976g;
        if (i9 != 0) {
            paint.setStrokeWidth(i9);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m4794h(@NonNull Paint paint) {
        int iM6588a = this.f3991v;
        if (iM6588a == 0) {
            iM6588a = ColorUtils2.m6588a(paint.getColor(), 25);
        }
        paint.setColor(iM6588a);
        paint.setStyle(Paint.Style.FILL);
        int i9 = this.f3992w;
        if (i9 >= 0) {
            paint.setStrokeWidth(i9);
        }
    }

    /* JADX INFO: renamed from: j */
    public int m4795j() {
        return this.f3972c;
    }

    /* JADX INFO: renamed from: k */
    public int m4796k() {
        int i9 = this.f3973d;
        return i9 == 0 ? (int) ((this.f3972c * 0.25f) + 0.5f) : i9;
    }

    /* JADX INFO: renamed from: l */
    public int m4797l(int i9) {
        int iMin = Math.min(this.f3972c, i9) / 2;
        int i10 = this.f3977h;
        return (i10 == 0 || i10 > iMin) ? iMin : i10;
    }

    /* JADX INFO: renamed from: m */
    public int m4798m(@NonNull Paint paint) {
        int i9 = this.f3980k;
        return i9 != 0 ? i9 : ColorUtils2.m6588a(paint.getColor(), 25);
    }

    /* JADX INFO: renamed from: n */
    public int m4799n(@NonNull Paint paint) {
        int i9 = this.f3981l;
        if (i9 == 0) {
            i9 = this.f3980k;
        }
        return i9 != 0 ? i9 : ColorUtils2.m6588a(paint.getColor(), 25);
    }

    /* JADX INFO: renamed from: o */
    public int m4800o() {
        return this.f3982m;
    }
}
