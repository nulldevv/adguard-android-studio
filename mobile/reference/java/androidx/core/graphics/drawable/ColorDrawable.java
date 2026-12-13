package androidx.core.graphics.drawable;

import android.annotation.SuppressLint;
import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.graphics.drawable.ColorDrawableKt, reason: use source file name */
/* JADX INFO: compiled from: ColorDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0086\b¨\u0006\u0004"}, m34209d2 = {"toDrawable", "Landroid/graphics/drawable/ColorDrawable;", "Landroid/graphics/Color;", "", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class ColorDrawable {
    public static final android.graphics.drawable.ColorDrawable toDrawable(@ColorInt int i10) {
        return new android.graphics.drawable.ColorDrawable(i10);
    }

    @RequiresApi(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final android.graphics.drawable.ColorDrawable toDrawable(Color color) {
        return new android.graphics.drawable.ColorDrawable(color.toArgb());
    }
}
