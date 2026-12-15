package X4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.widget.Button;
import android.widget.ImageView;
import kotlin.jvm.internal.p;
import p5.m;
import x5.n;
import y3.c;

/** ViewColorStrategyExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000h\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0004\u00a2\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u000f\u001a\u00020\u000e\"\f\b\u0000\u0010\t*\u00020\u0007*\u00020\b*\u00028\u00002\u0006\u0010\n\u001a\u00020\u00012\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000b\u00a2\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\n\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\u000e*\u00020\u00142\u0006\u0010\n\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u001b\u001a\u0004\u0018\u00010\u0004*\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001d\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001\u00a2\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010 \u001a\u00020\u000e*\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\b \u0010!\u001a\u001b\u0010#\u001a\u00020\u000e*\u00020\"2\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\b#\u0010$\u001a\u000f\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\b&\u0010'\u00a8\u0006("},
    d2 = {"", "LX4/a;", "j", "(Z)LX4/a;", "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Lp5/a;", "Lp5/l;", "T", "colorStrategy", "", "normalIconId", "neutralIconId", "Le7/E;", "i", "(Lp5/a;LX4/a;II)V", "Lp5/m;", "h", "(Lp5/m;LX4/a;)V", "Lp5/b;", "e", "(Lp5/b;LX4/a;)V", "Lx5/n;", "", "LE5/b;", "packageName", "c", "(Lx5/n;Ljava/lang/String;LX4/a;)Landroid/graphics/drawable/Drawable;", "f", "(Landroid/graphics/drawable/Drawable;LX4/a;)Landroid/graphics/drawable/Drawable;", "Landroid/widget/ImageView;", "g", "(Landroid/widget/ImageView;LX4/a;)V", "Landroid/widget/Button;", "d", "(Landroid/widget/Button;LX4/a;)V", "Landroid/graphics/ColorMatrixColorFilter;", "b", "()Landroid/graphics/ColorMatrixColorFilter;", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class b {
    private b() {}

    public static final Drawable a(Drawable drawable) {
        Drawable drawable2;
        label21: {
            p.g(drawable, "<this>");
            ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable2 = constantState.newDrawable();
                if (drawable2 != null) {
                    drawable2 = drawable2.mutate();
                    break label21;
                }
            }

            drawable2 = null;
        }

        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0F);
        if (drawable2 != null) {
            drawable2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }

        if (drawable2 != null) {
            drawable = drawable2;
        }

        return drawable;
    }

    public static final ColorMatrixColorFilter b() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0F);
        return new ColorMatrixColorFilter(colorMatrix);
    }

    public static final Drawable c(n value, String packageName, a value2) {
        p.g(value, "<this>");
        p.g(packageName, "packageName");
        E5.b value3 = (E5.b)value.i(packageName);
        a value4 = a.Normal;
        Object value5 = null;
        Drawable drawable;
        if (value2 == value4) {
            Drawable drawable2;
            if (value3 != null) {
                drawable2 = value3.a();
            } else {
                drawable2 = null;
            }

            if (drawable2 != null) {
                drawable2.setColorFilter(null);
            }

            drawable = (Drawable)value5;
            if (value3 != null) {
                drawable = value3.a();
            }
        } else {
            drawable = (Drawable)value5;
            if (value3 != null) {
                Drawable drawable3 = value3.a();
                drawable = (Drawable)value5;
                if (drawable3 != null) {
                    drawable = a(drawable3);
                }
            }
        }

        return drawable;
    }

    public static final void d(Button button, a value) {
        p.g(button, "<this>");
        ColorStateList colorStateList;
        if (value == a.GrayedOut) {
            Context context = button.getContext();
            p.f(context, "getContext(...)");
            colorStateList = ColorStateList.valueOf(c.a(context, i3.b.R));
        } else {
            colorStateList = null;
        }

        button.setBackgroundTintList(colorStateList);
    }

    public static final void e(p5.b value, a colorStrategy) {
        p.g(value, "<this>");
        p.g(colorStrategy, "colorStrategy");
        int number = X4.b$a.a[colorStrategy.ordinal()];
        if (number != 1) {
            if (number == 2) {
                value.setCompoundButtonDrawableColorFilter(b());
            }
        } else {
            value.setCompoundButtonDrawableColorFilter(null);
        }
    }

    public static final Drawable f(Drawable drawable, a colorStrategy) {
        p.g(drawable, "<this>");
        p.g(colorStrategy, "colorStrategy");
        if (colorStrategy == a.Normal) {
            drawable.setColorFilter(null);
        } else {
            drawable = a(drawable);
        }

        return drawable;
    }

    public static final void g(ImageView imageView, a value) {
        p.g(imageView, "<this>");
        ColorStateList colorStateList;
        if (value == a.GrayedOut) {
            Context context = imageView.getContext();
            p.f(context, "getContext(...)");
            colorStateList = ColorStateList.valueOf(c.a(context, i3.b.R));
        } else {
            colorStateList = null;
        }

        imageView.setImageTintList(colorStateList);
    }

    public static final void h(m value, a colorStrategy) {
        p.g(value, "<this>");
        p.g(colorStrategy, "colorStrategy");
        int number = X4.b$a.a[colorStrategy.ordinal()];
        if (number != 1) {
            if (number == 2) {
                value.setTrackTintListColorByAttribute(i3.b.e0);
                value.setThumbTintListColorByAttribute(i3.b.d0);
            }
        } else {
            value.setTrackTintListColorByAttribute(0);
            value.setThumbTintListColorByAttribute(0);
        }
    }

    public static final void i(p5.a value, a colorStrategy, int number, int number2) {
        p.g(value, "<this>");
        p.g(colorStrategy, "colorStrategy");
        int number3 = X4.b$a.a[colorStrategy.ordinal()];
        if (number3 != 1) {
            if (number3 == 2) {
                value.setActiveStartIcon(number2);
                value.setNonActiveStartIcon(number2);
            }
        } else {
            value.setActiveStartIcon(number);
            value.setNonActiveStartIcon(number2);
        }
    }

    public static final a j(boolean flag) {
        a value;
        if (flag) {
            value = a.Normal;
        } else {
            value = a.GrayedOut;
        }

        return value;
    }
}
