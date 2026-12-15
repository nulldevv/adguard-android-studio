package G6;

import M6.b;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.Paint.Style;
import android.text.TextPaint;
import java.util.Arrays;
import java.util.Locale;

/** MarkwonTheme.java */
public class c {
    public static final float[] x = new float[]{2.0F, 1.5F, 1.17F, 1.0F, 0.83F, 0.67F};
    public final int a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final Typeface n;
    public final Typeface o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final Typeface t;
    public final float[] u;
    public final int v;
    public final int w;

    public c(G6.c$a value) {
        this.a = G6.c$a.a(value);
        this.b = G6.c$a.b(value);
        this.c = G6.c$a.m(value);
        this.d = G6.c$a.q(value);
        this.e = G6.c$a.r(value);
        this.f = G6.c$a.s(value);
        this.g = G6.c$a.t(value);
        this.h = G6.c$a.u(value);
        this.i = G6.c$a.v(value);
        this.j = G6.c$a.w(value);
        this.k = G6.c$a.c(value);
        this.l = G6.c$a.d(value);
        this.m = G6.c$a.e(value);
        this.n = G6.c$a.f(value);
        this.o = G6.c$a.g(value);
        this.p = G6.c$a.h(value);
        this.q = G6.c$a.i(value);
        this.r = G6.c$a.j(value);
        this.s = G6.c$a.k(value);
        this.t = G6.c$a.l(value);
        this.u = G6.c$a.n(value);
        this.v = G6.c$a.o(value);
        this.w = G6.c$a.p(value);
    }

    public static G6.c$a i(Context context) {
        b value = M6.b.a(context);
        return new G6.c$a().B(value.b(8)).x(value.b(24)).y(value.b(4)).A(value.b(1)).C(value.b(1)).E(value.b(4));
    }

    public void a(Paint paint) {
        int number = this.e;
        int number2 = number;
        if (number == 0) {
            number2 = M6.a.a(paint.getColor(), 25);
        }

        paint.setStyle(Style.FILL);
        paint.setColor(number2);
    }

    public void b(Paint paint) {
        int number = this.j;
        if (number == 0) {
            number = this.i;
        }

        if (number != 0) {
            paint.setColor(number);
        }

        Typeface typeface = this.o;
        if (typeface == null) {
            typeface = this.n;
        }

        if (typeface != null) {
            paint.setTypeface(typeface);
            number = this.q;
            if (number <= 0) {
                number = this.p;
            }

            if (number > 0) {
                paint.setTextSize(number);
            }
        } else {
            paint.setTypeface(Typeface.MONOSPACE);
            number = this.q;
            if (number <= 0) {
                number = this.p;
            }

            if (number > 0) {
                paint.setTextSize(number);
            } else {
                paint.setTextSize(paint.getTextSize() * 0.87F);
            }
        }
    }

    public void c(Paint paint) {
        int number = this.i;
        if (number != 0) {
            paint.setColor(number);
        }

        Typeface typeface = this.n;
        if (typeface != null) {
            paint.setTypeface(typeface);
            number = this.p;
            if (number > 0) {
                paint.setTextSize(number);
            }
        } else {
            paint.setTypeface(Typeface.MONOSPACE);
            number = this.p;
            if (number > 0) {
                paint.setTextSize(number);
            } else {
                paint.setTextSize(paint.getTextSize() * 0.87F);
            }
        }
    }

    public void d(Paint paint) {
        int number = this.s;
        if (number == 0) {
            number = M6.a.a(paint.getColor(), 75);
        }

        paint.setColor(number);
        paint.setStyle(Style.FILL);
        number = this.r;
        if (number >= 0) {
            paint.setStrokeWidth(number);
        }
    }

    public void e(Paint paint, int number) {
        Typeface typeface = this.t;
        if (typeface == null) {
            paint.setFakeBoldText(true);
        } else {
            paint.setTypeface(typeface);
        }

        float[] values = this.u;
        if (values == null) {
            values = x;
        }

        if (values != null && values.length >= number) {
            paint.setTextSize(paint.getTextSize() * values[number - 1]);
        } else {
            throw new IllegalStateException(
                String.format(Locale.US, "Supplied heading level: %d is invalid, where configured heading sizes are: `%s`", number, Arrays.toString(values))
            );
        }
    }

    public void f(TextPaint textPaint) {
        textPaint.setUnderlineText(this.b);
        int number = this.a;
        if (number != 0) {
            textPaint.setColor(number);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }

    public void g(Paint paint) {
        int color = this.f;
        if (color == 0) {
            color = paint.getColor();
        }

        paint.setColor(color);
        color = this.g;
        if (color != 0) {
            paint.setStrokeWidth(color);
        }
    }

    public void h(Paint paint) {
        int number = this.v;
        if (number == 0) {
            number = M6.a.a(paint.getColor(), 25);
        }

        paint.setColor(number);
        paint.setStyle(Style.FILL);
        number = this.w;
        if (number >= 0) {
            paint.setStrokeWidth(number);
        }
    }

    public int j() {
        return this.c;
    }

    public int k() {
        int number = this.d;
        int number2 = number;
        if (number == 0) {
            number2 = (int)(this.c * 0.25F + 0.5F);
        }

        return number2;
    }

    public int l(int number) {
        int number2 = Math.min(this.c, number) / 2;
        int number3 = this.h;
        number = number2;
        if (number3 != 0) {
            if (number3 > number2) {
                number = number2;
            } else {
                number = number3;
            }
        }

        return number;
    }

    public int m(Paint paint) {
        int number = this.k;
        if (number == 0) {
            number = M6.a.a(paint.getColor(), 25);
        }

        return number;
    }

    public int n(Paint paint) {
        int number = this.l;
        if (number == 0) {
            number = this.k;
        }

        if (number == 0) {
            number = M6.a.a(paint.getColor(), 25);
        }

        return number;
    }

    public int o() {
        return this.m;
    }
}
