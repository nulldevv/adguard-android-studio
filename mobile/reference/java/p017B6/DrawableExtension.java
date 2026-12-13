package p017B6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Px;
import androidx.core.graphics.drawable.DrawableCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B6.b, reason: use source file name */
/* JADX INFO: compiled from: DrawableExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001f\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "", "tintColor", "e", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "width", "height", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "", "", "c", "([Landroid/graphics/drawable/Drawable;)Z", "b", "([Landroid/graphics/drawable/Drawable;)I", "a", "(Landroid/graphics/drawable/Drawable;)I", "balloon_release"}, m34210k = 2, m34211mv = {1, 4, 2})
public final class DrawableExtension {
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int m749a(Drawable drawable) {
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int m750b(Drawable[] getIntrinsicHeight) {
        Intrinsics3.m34267g(getIntrinsicHeight, "$this$getIntrinsicHeight");
        return _Ranges.m40819c(m749a(getIntrinsicHeight[0]), m749a(getIntrinsicHeight[2]));
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ boolean m751c(Drawable[] isExistHorizontalDrawable) {
        Intrinsics3.m34267g(isExistHorizontalDrawable, "$this$isExistHorizontalDrawable");
        return (isExistHorizontalDrawable[0] == null && isExistHorizontalDrawable[2] == null) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ Drawable m752d(Drawable resize, Context context, @Px Integer num, @Px Integer num2) {
        Intrinsics3.m34267g(resize, "$this$resize");
        Intrinsics3.m34267g(context, "context");
        if (num == null || num2 == null) {
            return resize;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(num.intValue(), num2.intValue(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        resize.setBounds(0, 0, num.intValue(), num2.intValue());
        resize.draw(canvas);
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ Drawable m753e(Drawable tint, @ColorInt Integer num) {
        Intrinsics3.m34267g(tint, "$this$tint");
        if (num != null) {
            DrawableCompat.setTintList(DrawableCompat.wrap(tint), ColorStateList.valueOf(num.intValue()));
        }
        return tint;
    }
}
