package p113M4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import ch.qos.logback.core.net.SyslogConstants;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.fasterxml.jackson.core.JsonPointer;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p185U4.Logger3;
import p185U4.Utils2;

/* JADX INFO: renamed from: M4.b, reason: use source file name */
/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class ImageAssetManager {

    /* JADX INFO: renamed from: d */
    public static final Object f3414d = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f3415a;

    /* JADX INFO: renamed from: b */
    public final String f3416b;

    /* JADX INFO: renamed from: c */
    public final Map<String, LottieImageAsset> f3417c;

    public ImageAssetManager(Drawable.Callback callback, String str, ImageAssetDelegate imageAssetDelegate, Map<String, LottieImageAsset> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f3416b = str;
        } else {
            this.f3416b = str + JsonPointer.SEPARATOR;
        }
        if (callback instanceof View) {
            this.f3415a = ((View) callback).getContext();
            this.f3417c = map;
            m4117d(imageAssetDelegate);
        } else {
            Logger3.m6533c("LottieDrawable must be inside of a view for images to work.");
            this.f3417c = new HashMap();
            this.f3415a = null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Bitmap m4114a(String str) {
        LottieImageAsset lottieImageAsset = this.f3417c.get(str);
        if (lottieImageAsset == null) {
            return null;
        }
        Bitmap bitmapM12582a = lottieImageAsset.m12582a();
        if (bitmapM12582a != null) {
            return bitmapM12582a;
        }
        String strM12583b = lottieImageAsset.m12583b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = SyslogConstants.LOG_LOCAL4;
        if (strM12583b.startsWith("data:") && strM12583b.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM12583b.substring(strM12583b.indexOf(44) + 1), 0);
                return m4116c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e9) {
                Logger3.m6534d("data URL did not have correct base64 format.", e9);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f3416b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return m4116c(str, Utils2.m6581l(BitmapFactory.decodeStream(this.f3415a.getAssets().open(this.f3416b + strM12583b), null, options), lottieImageAsset.m12586e(), lottieImageAsset.m12584c()));
            } catch (IllegalArgumentException e10) {
                Logger3.m6534d("Unable to decode image.", e10);
                return null;
            }
        } catch (IOException e11) {
            Logger3.m6534d("Unable to open asset.", e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m4115b(Context context) {
        return (context == null && this.f3415a == null) || this.f3415a.equals(context);
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m4116c(String str, @Nullable Bitmap bitmap) {
        synchronized (f3414d) {
            this.f3417c.get(str).m12587f(bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public void m4117d(@Nullable ImageAssetDelegate imageAssetDelegate) {
    }
}
