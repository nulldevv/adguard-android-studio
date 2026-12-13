package p087J5;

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
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J5.b, reason: use source file name */
/* JADX INFO: compiled from: DrawableExtension.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Landroid/graphics/drawable/Drawable;", "", "tintColor", "b", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "width", "height", "a", "(Landroid/graphics/drawable/Drawable;Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "balloon_release"}, m19803k = 2, m19804mv = {1, 4, 2})
public final class DrawableExtension {
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ Drawable m2945a(Drawable resize, Context context, @Px Integer num, @Px Integer num2) {
        Intrinsics.m19859f(resize, "$this$resize");
        Intrinsics.m19859f(context, "context");
        if (num == null || num2 == null) {
            return resize;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(num.intValue(), num2.intValue(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        resize.setBounds(0, 0, num.intValue(), num2.intValue());
        resize.draw(canvas);
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ Drawable m2946b(Drawable tint, @ColorInt Integer num) {
        Intrinsics.m19859f(tint, "$this$tint");
        if (num != null) {
            DrawableCompat.setTintList(DrawableCompat.wrap(tint), ColorStateList.valueOf(num.intValue()));
        }
        return tint;
    }
}
