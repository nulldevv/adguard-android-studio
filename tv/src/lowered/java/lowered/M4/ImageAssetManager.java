package lowered.M4;

/** ImageAssetManager.java (M4.b) */
public final class ImageAssetManager {
    /** Ljava/lang/Object; */
    public static Object d;
    /** Landroid/content/Context; */
    public Object a;
    public String b;
    /** Ljava/util/Map; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.M4.ImageAssetManager.d = o0;
        return;
    }

    /** <init>(Landroid/graphics/drawable/Drawable$Callback;Ljava/lang/String;Lcom/airbnb/lottie/b;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = api.android.text.TextUtils.isEmpty(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg2).length();
                    i0 = i0 + -1;
                    i0 = ((api.java.lang.String) arg2).charAt(i0);
                    i1 = 47;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.M4.ImageAssetManager) self).b = arg2;
                    block = 4; continue;
                case 3:
                    ((api.M4.ImageAssetManager) self).b = arg2;
                case 4:
                    iA2 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (iA2 != 0) { block = 6; continue; }
                case 5:
                    arg1 = "LottieDrawable must be inside of a view for images to work.";
                    api.U4.Logger.c(arg1);
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    ((api.M4.ImageAssetManager) self).c = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.M4.ImageAssetManager) self).a = arg1;
                    return;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    ((api.M4.ImageAssetManager) self).a = arg1;
                    ((api.M4.ImageAssetManager) self).c = arg4;
                    ((api.M4.ImageAssetManager) self).d(arg3);
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Landroid/graphics/Bitmap; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M4.ImageAssetManager) self).c;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieImageAsset.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.com.airbnb.lottie.LottieImageAsset) o0).a();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o2 = ((api.com.airbnb.lottie.LottieImageAsset) o0).b();
                    o3 = api.android.graphics.BitmapFactory$Options.$allocate();
                    ((api.android.graphics.BitmapFactory$Options) o3).$init();
                    i4 = 1;
                    ((api.android.graphics.BitmapFactory$Options) o3).inScaled = i4;
                    i5 = 160;
                    ((api.android.graphics.BitmapFactory$Options) o3).inDensity = i5;
                    o5 = "data:";
                    i5 = ((api.java.lang.String) o2).startsWith(o5);
                    if (i5 == 0) { block = 10; continue; }
                case 5:
                    o5 = "base64,";
                    i5 = ((api.java.lang.String) o2).indexOf(o5);
                    if (i5 <= 0) { block = 10; continue; }
                case 6:
                    i0 = 44;
                case 7:
                    try {
                        i0 = ((api.java.lang.String) o2).indexOf(i0);
                        i0 = i0 + i4;
                        o0 = ((api.java.lang.String) o2).substring(i0);
                        i2 = 0;
                        o2 = null;
                        o0 = api.android.util.Base64.decode(o0, i2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.android.graphics.BitmapFactory.decodeByteArray(o0, i2, i1, o3);
                    arg1 = ((api.M4.ImageAssetManager) self).c(arg1, o0);
                    return arg1;
                case 9:
                    arg1 = caughtError;
                    o0 = "data URL did not have correct base64 format.";
                    api.U4.Logger.d(o0, arg1);
                    return o1;
                case 10:
                    try {
                        o4 = ((api.M4.ImageAssetManager) self).b;
                        i4 = api.android.text.TextUtils.isEmpty(o4);
                        if (i4 != 0) { block = 16; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.M4.ImageAssetManager) self).a;
                        o4 = ((api.android.content.Context) o4).getAssets();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = ((api.M4.ImageAssetManager) self).b;
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o5).$toString();
                        o2 = ((api.android.content.res.AssetManager) o4).open(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        o1 = api.android.graphics.BitmapFactory.decodeStream(o2, o1, o3);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    i2 = ((api.com.airbnb.lottie.LottieImageAsset) o0).e();
                    i0 = ((api.com.airbnb.lottie.LottieImageAsset) o0).c();
                    o0 = api.U4.Utils.l(o1, i2, i0);
                    arg1 = ((api.M4.ImageAssetManager) self).c(arg1, o0);
                    return arg1;
                case 14:
                    arg1 = caughtError;
                    o0 = "Unable to decode image.";
                    api.U4.Logger.d(o0, arg1);
                    return o1;
                case 15:
                    arg1 = caughtError;
                    block = 17; continue;
                case 16:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        o0 = "You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder";
                        ((api.java.lang.IllegalStateException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    o0 = "Unable to open asset.";
                    api.U4.Logger.d(o0, arg1);
                    return o1;
            }
        }
    }

    /** b(Landroid/content/Context;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M4.ImageAssetManager) self).a;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.M4.ImageAssetManager) self).a;
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** c(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.M4.ImageAssetManager.d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.M4.ImageAssetManager) self).c;
                        arg1 = ((api.java.util.Map) o1).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieImageAsset.class);
                        ((api.com.airbnb.lottie.LottieImageAsset) arg1).f(arg2);
                        bridge.Runtime.unlock(o0);
                        return arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Lcom/airbnb/lottie/b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        return;
    }
}
