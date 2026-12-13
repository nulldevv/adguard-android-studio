package p235X4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p046E5.Icon;
import p363i3.C8495b;
import p442p5.ActiveStartIcon;
import p442p5.CompoundButton;
import p442p5.StartImage;
import p442p5.Switch;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: X4.b, reason: use source file name */
/* JADX INFO: compiled from: ViewColorStrategyExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u000f\u001a\u00020\u000e\"\f\b\u0000\u0010\t*\u00020\u0007*\u00020\b*\u00028\u00002\u0006\u0010\n\u001a\u00020\u00012\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\u000e*\u00020\u00142\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u001b\u001a\u0004\u0018\u00010\u0004*\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001d\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010 \u001a\u00020\u000e*\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b \u0010!\u001a\u001b\u0010#\u001a\u00020\u000e*\u00020\"2\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'¨\u0006("}, m34209d2 = {"", "LX4/a;", "j", "(Z)LX4/a;", "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Lp5/a;", "Lp5/l;", "T", "colorStrategy", "", "normalIconId", "neutralIconId", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lp5/a;LX4/a;II)V", "Lp5/m;", "h", "(Lp5/m;LX4/a;)V", "Lp5/b;", "e", "(Lp5/b;LX4/a;)V", "Lx5/n;", "", "LE5/b;", "packageName", "c", "(Lx5/n;Ljava/lang/String;LX4/a;)Landroid/graphics/drawable/Drawable;", "f", "(Landroid/graphics/drawable/Drawable;LX4/a;)Landroid/graphics/drawable/Drawable;", "Landroid/widget/ImageView;", "g", "(Landroid/widget/ImageView;LX4/a;)V", "Landroid/widget/Button;", DateTokenConverter.CONVERTER_KEY, "(Landroid/widget/Button;LX4/a;)V", "Landroid/graphics/ColorMatrixColorFilter;", "b", "()Landroid/graphics/ColorMatrixColorFilter;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ViewColorStrategyExtensions {

    /* JADX INFO: renamed from: X4.b$a */
    /* JADX INFO: compiled from: ViewColorStrategyExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12198a;

        static {
            int[] iArr = new int[ColorStrategy.values().length];
            try {
                iArr[ColorStrategy.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorStrategy.GrayedOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12198a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Drawable m13520a(Drawable drawable) {
        Drawable drawableNewDrawable;
        Intrinsics3.m34267g(drawable, "<this>");
        Drawable.ConstantState constantState = drawable.getConstantState();
        Drawable drawableMutate = (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null) ? null : drawableNewDrawable.mutate();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        if (drawableMutate != null) {
            drawableMutate.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
        return drawableMutate == null ? drawable : drawableMutate;
    }

    /* JADX INFO: renamed from: b */
    public static final ColorMatrixColorFilter m13521b() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        return new ColorMatrixColorFilter(colorMatrix);
    }

    /* JADX INFO: renamed from: c */
    public static final Drawable m13522c(MemCache<String, Icon> memCache, String packageName, ColorStrategy colorStrategy) {
        Drawable drawable;
        Intrinsics3.m34267g(memCache, "<this>");
        Intrinsics3.m34267g(packageName, "packageName");
        Icon iconM39907i = memCache.m39907i(packageName);
        if (colorStrategy != ColorStrategy.Normal) {
            if (iconM39907i == null || (drawable = iconM39907i.getDrawable()) == null) {
                return null;
            }
            return m13520a(drawable);
        }
        Drawable drawable2 = iconM39907i != null ? iconM39907i.getDrawable() : null;
        if (drawable2 != null) {
            drawable2.setColorFilter(null);
        }
        if (iconM39907i != null) {
            return iconM39907i.getDrawable();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final void m13523d(Button button, ColorStrategy colorStrategy) {
        ColorStateList colorStateListValueOf;
        Intrinsics3.m34267g(button, "<this>");
        if (colorStrategy == ColorStrategy.GrayedOut) {
            Context context = button.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            colorStateListValueOf = ColorStateList.valueOf(ColorExtensions.m40365a(context, C8495b.f33090R));
        } else {
            colorStateListValueOf = null;
        }
        button.setBackgroundTintList(colorStateListValueOf);
    }

    /* JADX INFO: renamed from: e */
    public static final void m13524e(CompoundButton compoundButton, ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(compoundButton, "<this>");
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        int i10 = a.f12198a[colorStrategy.ordinal()];
        if (i10 == 1) {
            compoundButton.setCompoundButtonDrawableColorFilter(null);
        } else {
            if (i10 != 2) {
                return;
            }
            compoundButton.setCompoundButtonDrawableColorFilter(m13521b());
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Drawable m13525f(Drawable drawable, ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(drawable, "<this>");
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        if (colorStrategy != ColorStrategy.Normal) {
            return m13520a(drawable);
        }
        drawable.setColorFilter(null);
        return drawable;
    }

    /* JADX INFO: renamed from: g */
    public static final void m13526g(ImageView imageView, ColorStrategy colorStrategy) {
        ColorStateList colorStateListValueOf;
        Intrinsics3.m34267g(imageView, "<this>");
        if (colorStrategy == ColorStrategy.GrayedOut) {
            Context context = imageView.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            colorStateListValueOf = ColorStateList.valueOf(ColorExtensions.m40365a(context, C8495b.f33090R));
        } else {
            colorStateListValueOf = null;
        }
        imageView.setImageTintList(colorStateListValueOf);
    }

    /* JADX INFO: renamed from: h */
    public static final void m13527h(Switch r10, ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(r10, "<this>");
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        int i10 = a.f12198a[colorStrategy.ordinal()];
        if (i10 == 1) {
            r10.setTrackTintListColorByAttribute(0);
            r10.setThumbTintListColorByAttribute(0);
        } else {
            if (i10 != 2) {
                return;
            }
            r10.setTrackTintListColorByAttribute(C8495b.f33121e0);
            r10.setThumbTintListColorByAttribute(C8495b.f33118d0);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final <T extends ActiveStartIcon & StartImage> void m13528i(T t10, ColorStrategy colorStrategy, @DrawableRes int i10, @DrawableRes int i11) {
        Intrinsics3.m34267g(t10, "<this>");
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        int i12 = a.f12198a[colorStrategy.ordinal()];
        if (i12 == 1) {
            t10.setActiveStartIcon(i10);
            t10.setNonActiveStartIcon(i11);
        } else {
            if (i12 != 2) {
                return;
            }
            t10.setActiveStartIcon(i11);
            t10.setNonActiveStartIcon(i11);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final ColorStrategy m13529j(boolean z9) {
        return z9 ? ColorStrategy.Normal : ColorStrategy.GrayedOut;
    }
}
