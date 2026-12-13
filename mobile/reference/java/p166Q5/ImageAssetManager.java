package p166Q5;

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
import p246Y5.Logger3;
import p246Y5.Utils2;

/* JADX INFO: renamed from: Q5.b, reason: use source file name */
/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class ImageAssetManager {

    /* JADX INFO: renamed from: d */
    public static final Object f8712d = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f8713a;

    /* JADX INFO: renamed from: b */
    public final String f8714b;

    /* JADX INFO: renamed from: c */
    public final Map<String, LottieImageAsset> f8715c;

    public ImageAssetManager(Drawable.Callback callback, String str, ImageAssetDelegate imageAssetDelegate, Map<String, LottieImageAsset> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f8714b = str;
        } else {
            this.f8714b = str + JsonPointer.SEPARATOR;
        }
        if (callback instanceof View) {
            this.f8713a = ((View) callback).getContext();
            this.f8715c = map;
            m10237d(imageAssetDelegate);
        } else {
            Logger3.m13824c("LottieDrawable must be inside of a view for images to work.");
            this.f8715c = new HashMap();
            this.f8713a = null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Bitmap m10234a(String str) {
        LottieImageAsset lottieImageAsset = this.f8715c.get(str);
        if (lottieImageAsset == null) {
            return null;
        }
        Bitmap bitmapM24559a = lottieImageAsset.m24559a();
        if (bitmapM24559a != null) {
            return bitmapM24559a;
        }
        String strM24560b = lottieImageAsset.m24560b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = SyslogConstants.LOG_LOCAL4;
        if (strM24560b.startsWith("data:") && strM24560b.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM24560b.substring(strM24560b.indexOf(44) + 1), 0);
                return m10236c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e10) {
                Logger3.m13825d("data URL did not have correct base64 format.", e10);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f8714b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return m10236c(str, Utils2.m13872l(BitmapFactory.decodeStream(this.f8713a.getAssets().open(this.f8714b + strM24560b), null, options), lottieImageAsset.m24563e(), lottieImageAsset.m24561c()));
            } catch (IllegalArgumentException e11) {
                Logger3.m13825d("Unable to decode image.", e11);
                return null;
            }
        } catch (IOException e12) {
            Logger3.m13825d("Unable to open asset.", e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m10235b(Context context) {
        return (context == null && this.f8713a == null) || this.f8713a.equals(context);
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m10236c(String str, @Nullable Bitmap bitmap) {
        synchronized (f8712d) {
            this.f8715c.get(str).m24564f(bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public void m10237d(@Nullable ImageAssetDelegate imageAssetDelegate) {
    }
}
