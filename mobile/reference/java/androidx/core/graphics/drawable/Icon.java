package androidx.core.graphics.drawable;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.graphics.drawable.IconKt, reason: use source file name */
/* JADX INFO: compiled from: Icon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0004H\u0087\b\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0005H\u0087\b¨\u0006\u0006"}, m34209d2 = {"toAdaptiveIcon", "Landroid/graphics/drawable/Icon;", "Landroid/graphics/Bitmap;", "toIcon", "Landroid/net/Uri;", "", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
@SuppressLint({"ClassVerificationFailure"})
public final class Icon {
    @RequiresApi(26)
    public static final android.graphics.drawable.Icon toAdaptiveIcon(Bitmap bitmap) {
        return android.graphics.drawable.Icon.createWithAdaptiveBitmap(bitmap);
    }

    @RequiresApi(26)
    public static final android.graphics.drawable.Icon toIcon(Bitmap bitmap) {
        return android.graphics.drawable.Icon.createWithBitmap(bitmap);
    }

    @RequiresApi(26)
    public static final android.graphics.drawable.Icon toIcon(Uri uri) {
        return android.graphics.drawable.Icon.createWithContentUri(uri);
    }

    @RequiresApi(26)
    public static final android.graphics.drawable.Icon toIcon(byte[] bArr) {
        return android.graphics.drawable.Icon.createWithData(bArr, 0, bArr.length);
    }
}
