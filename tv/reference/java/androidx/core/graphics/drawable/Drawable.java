package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.Px;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.graphics.drawable.DrawableKt, reason: use source file name */
/* JADX INFO: compiled from: Drawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\b\u001a9\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0003\u0010\n\u001a\u00020\u00012\b\b\u0003\u0010\u000b\u001a\u00020\u00012\b\b\u0003\u0010\f\u001a\u00020\u00012\b\b\u0003\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Landroid/graphics/drawable/Drawable;", "", "width", "height", "Landroid/graphics/Bitmap$Config;", "config", "Landroid/graphics/Bitmap;", "toBitmap", "(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "toBitmapOrNull", "left", "top", "right", "bottom", "Lm6/E;", "updateBounds", "(Landroid/graphics/drawable/Drawable;IIII)V", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Drawable {
    public static final Bitmap toBitmap(android.graphics.drawable.Drawable drawable, @Px int i9, @Px int i10, Bitmap.Config config) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() == null) {
                throw new IllegalArgumentException("bitmap is null");
            }
            if (config == null || bitmapDrawable.getBitmap().getConfig() == config) {
                return (i9 == bitmapDrawable.getBitmap().getWidth() && i10 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i9, i10, true);
            }
        }
        Rect bounds = drawable.getBounds();
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i9, i10, config);
        drawable.setBounds(0, 0, i9, i10);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i11, i12, i13, i14);
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap toBitmap$default(android.graphics.drawable.Drawable drawable, int i9, int i10, Bitmap.Config config, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = drawable.getIntrinsicWidth();
        }
        if ((i11 & 2) != 0) {
            i10 = drawable.getIntrinsicHeight();
        }
        if ((i11 & 4) != 0) {
            config = null;
        }
        return toBitmap(drawable, i9, i10, config);
    }

    public static final Bitmap toBitmapOrNull(android.graphics.drawable.Drawable drawable, @Px int i9, @Px int i10, Bitmap.Config config) {
        if ((drawable instanceof BitmapDrawable) && ((BitmapDrawable) drawable).getBitmap() == null) {
            return null;
        }
        return toBitmap(drawable, i9, i10, config);
    }

    public static /* synthetic */ Bitmap toBitmapOrNull$default(android.graphics.drawable.Drawable drawable, int i9, int i10, Bitmap.Config config, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = drawable.getIntrinsicWidth();
        }
        if ((i11 & 2) != 0) {
            i10 = drawable.getIntrinsicHeight();
        }
        if ((i11 & 4) != 0) {
            config = null;
        }
        return toBitmapOrNull(drawable, i9, i10, config);
    }

    public static final void updateBounds(android.graphics.drawable.Drawable drawable, @Px int i9, @Px int i10, @Px int i11, @Px int i12) {
        drawable.setBounds(i9, i10, i11, i12);
    }

    public static /* synthetic */ void updateBounds$default(android.graphics.drawable.Drawable drawable, int i9, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i9 = drawable.getBounds().left;
        }
        if ((i13 & 2) != 0) {
            i10 = drawable.getBounds().top;
        }
        if ((i13 & 4) != 0) {
            i11 = drawable.getBounds().right;
        }
        if ((i13 & 8) != 0) {
            i12 = drawable.getBounds().bottom;
        }
        updateBounds(drawable, i9, i10, i11, i12);
    }
}
