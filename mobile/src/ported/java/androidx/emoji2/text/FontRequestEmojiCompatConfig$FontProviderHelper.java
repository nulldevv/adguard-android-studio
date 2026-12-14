package androidx.emoji2.text;

/** FontRequestEmojiCompatConfig.java */
public class FontRequestEmojiCompatConfig$FontProviderHelper {
    public FontRequestEmojiCompatConfig$FontProviderHelper() {}

    public android.graphics.Typeface buildTypeface(android.content.Context context, androidx.core.provider.FontsContractCompat$FontInfo fontInfo) {
        androidx.core.provider.FontsContractCompat$FontInfo[] array = new androidx.core.provider.FontsContractCompat$FontInfo[] {fontInfo};
        return androidx.core.provider.FontsContractCompat.buildTypeface(context, (android.os.CancellationSignal) null, array);
    }

    public androidx.core.provider.FontsContractCompat$FontFamilyResult fetchFonts(android.content.Context context, androidx.core.provider.FontRequest fontRequest) {
        return androidx.core.provider.FontsContractCompat.fetchFonts(context, (android.os.CancellationSignal) null, fontRequest);
    }

    public void registerObserver(android.content.Context context, android.net.Uri uri, android.database.ContentObserver contentObserver) {
        android.content.ContentResolver contentResolver = context.getContentResolver();
        contentResolver.registerContentObserver(uri, false, contentObserver);
    }

    public void unregisterObserver(android.content.Context context, android.database.ContentObserver contentObserver) {
        android.content.ContentResolver contentResolver = context.getContentResolver();
        contentResolver.unregisterContentObserver(contentObserver);
    }
}
