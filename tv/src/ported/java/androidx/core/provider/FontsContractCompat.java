package androidx.core.provider;

/** FontsContractCompat.java */
public class FontsContractCompat {
    public static final String PARCEL_FONT_RESULTS = "font_results";
    static final int RESULT_CODE_PROVIDER_NOT_FOUND = -1;
    static final int RESULT_CODE_WRONG_CERTIFICATES = -2;

    private FontsContractCompat() {}

    public static android.graphics.Typeface buildTypeface(android.content.Context context, android.os.CancellationSignal cancellationSignal, androidx.core.provider.FontsContractCompat$FontInfo[] array) {
        return androidx.core.graphics.TypefaceCompat.createFromFontInfo(context, cancellationSignal, array, 0);
    }

    public static androidx.core.provider.FontsContractCompat$FontFamilyResult fetchFonts(android.content.Context context, android.os.CancellationSignal cancellationSignal, androidx.core.provider.FontRequest fontRequest) {
        return androidx.core.provider.FontProvider.getFontFamilyResult(context, fontRequest, cancellationSignal);
    }

    public static android.graphics.Typeface getFontSync(android.content.Context context, androidx.core.provider.FontRequest fontRequest, androidx.core.content.res.ResourcesCompat$FontCallback fontCallback, android.os.Handler handler, boolean flag, int value, int value2) {
        androidx.core.graphics.TypefaceCompat$ResourcesCallbackAdapter resourcesCallbackAdapter = new androidx.core.graphics.TypefaceCompat$ResourcesCallbackAdapter(fontCallback);
        android.os.Handler handler2 = androidx.core.content.res.ResourcesCompat$FontCallback.getHandler(handler);
        return androidx.core.provider.FontsContractCompat.requestFont(context, fontRequest, value2, flag, value, handler2, (androidx.core.provider.FontsContractCompat$FontRequestCallback) resourcesCallbackAdapter);
    }

    public static android.content.pm.ProviderInfo getProvider(android.content.pm.PackageManager packageManager, androidx.core.provider.FontRequest fontRequest, android.content.res.Resources resources) {
        return androidx.core.provider.FontProvider.getProvider(packageManager, fontRequest, resources);
    }

    public static java.util.Map prepareFontData(android.content.Context context, androidx.core.provider.FontsContractCompat$FontInfo[] array, android.os.CancellationSignal cancellationSignal) {
        return androidx.core.graphics.TypefaceCompatUtil.readFontInfoIntoByteBuffer(context, array, cancellationSignal);
    }

    public static android.graphics.Typeface requestFont(android.content.Context context, androidx.core.provider.FontRequest fontRequest, int value, boolean flag, int value2, android.os.Handler handler, androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback) {
        androidx.core.provider.CallbackWithHandler callbackWithHandler = new androidx.core.provider.CallbackWithHandler(fontRequestCallback, handler);
        if (!flag) {
            return androidx.core.provider.FontRequestWorker.requestFontAsync(context, fontRequest, value, (java.util.concurrent.Executor) null, callbackWithHandler);
        }
        return androidx.core.provider.FontRequestWorker.requestFontSync(context, fontRequest, callbackWithHandler, value, value2);
    }

    public static void requestFont(android.content.Context context, androidx.core.provider.FontRequest fontRequest, androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback, android.os.Handler handler) {
        androidx.core.provider.CallbackWithHandler callbackWithHandler = new androidx.core.provider.CallbackWithHandler(fontRequestCallback);
        java.util.concurrent.Executor executor = androidx.core.provider.RequestExecutor.createHandlerExecutor(handler);
        android.content.Context context2 = context.getApplicationContext();
        androidx.core.provider.FontRequestWorker.requestFontAsync(context2, fontRequest, 0, executor, callbackWithHandler);
    }

    public static void resetCache() {
        androidx.core.provider.FontRequestWorker.resetTypefaceCache();
    }

    public static void resetTypefaceCache() {
        androidx.core.provider.FontRequestWorker.resetTypefaceCache();
    }
}
