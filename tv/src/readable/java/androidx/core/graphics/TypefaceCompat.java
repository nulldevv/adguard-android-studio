package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Build.VERSION;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry;
import androidx.core.content.res.ResourcesCompat$FontCallback;
import androidx.core.graphics.TypefaceCompat$ResourcesCallbackAdapter;
import androidx.core.provider.FontsContractCompat;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.core.util.Preconditions;

public class TypefaceCompat {
    private static final LruCache sTypefaceCache;
    private static final TypefaceCompatBaseImpl sTypefaceCompatImpl;

    static {
        if (VERSION.SDK_INT >= 29) {
            sTypefaceCompatImpl = new TypefaceCompatApi29Impl();
        } else {
            sTypefaceCompatImpl = new TypefaceCompatApi28Impl();
        }

        sTypefaceCache = new LruCache(16);
    }

    private TypefaceCompat() {
    }

    public static void clearCache() {
        sTypefaceCache.evictAll();
    }

    public static Typeface create(Context context, Typeface typeface, int number) {
        if (context != null) {
            return Typeface.create(typeface, number);
        } else {
            throw new IllegalArgumentException("Context cannot be null");
        }
    }

    public static Typeface create(Context context, Typeface typeface, int number, boolean flag) {
        if (context != null) {
            Preconditions.checkArgumentInRange(number, 1, 1000, "weight");
            Typeface typeface2 = typeface;
            if (typeface == null) {
                typeface2 = Typeface.DEFAULT;
            }

            return sTypefaceCompatImpl.createWeightStyle(context, typeface2, number, flag);
        } else {
            throw new IllegalArgumentException("Context cannot be null");
        }
    }

    public static Typeface createFromFontInfo(Context context, CancellationSignal cancellationSignal, FontsContractCompat$FontInfo[] values, int number) {
        return sTypefaceCompatImpl.createFromFontInfo(context, cancellationSignal, values, number);
    }

    public static Typeface createFromResourcesFamilyXml(
        Context var0, FontResourcesParserCompat$FamilyResourceEntry var1, Resources var2, int var3, int var4, ResourcesCompat$FontCallback var5, Handler var6, boolean var7
    ) {
        return createFromResourcesFamilyXml(var0, var1, var2, var3, null, 0, var4, var5, var6, var7);
    }

    public static Typeface createFromResourcesFamilyXml(
        Context var0, FontResourcesParserCompat$FamilyResourceEntry var1, Resources var2, int var3, String var4, int var5, int var6, ResourcesCompat$FontCallback var7, Handler var8, boolean var9
    ) {
        Typeface var13;
        if (var1 instanceof FontResourcesParserCompat$ProviderResourceEntry) {
            FontResourcesParserCompat$ProviderResourceEntry var14 = (FontResourcesParserCompat$ProviderResourceEntry)var1;
            Typeface var12 = getSystemFontFamily(var14.getSystemFontFamilyName());
            if (var12 != null) {
                if (var7 != null) {
                    var7.callbackSuccessAsync(var12, var8);
                }

                return var12;
            }

            boolean var11;
            if (var9 ? var14.getFetchStrategy() != 0 : var7 != null) {
                var11 = false;
            } else {
                var11 = true;
            }

            int var10;
            if (var9) {
                var10 = var14.getTimeout();
            } else {
                var10 = -1;
            }

            var8 = ResourcesCompat$FontCallback.getHandler(var8);
            TypefaceCompat$ResourcesCallbackAdapter var16 = new TypefaceCompat$ResourcesCallbackAdapter(var7);
            var13 = FontsContractCompat.requestFont(var0, var14.getRequest(), var6, var11, var10, var8, var16);
        } else {
            Typeface var15 = sTypefaceCompatImpl.createFromFontFamilyFilesResourceEntry(var0, (FontResourcesParserCompat$FontFamilyFilesResourceEntry)var1, var2, var6);
            var13 = var15;
            if (var7 != null) {
                if (var15 != null) {
                    var7.callbackSuccessAsync(var15, var8);
                    var13 = var15;
                } else {
                    var7.callbackFailAsync(-3, var8);
                    var13 = var15;
                }
            }
        }

        if (var13 != null) {
            sTypefaceCache.put(createResourceUid(var2, var3, var4, var5, var6), var13);
        }

        return var13;
    }

    public static Typeface createFromResourcesFontFile(Context context, Resources resources, int number, String text, int number2) {
        return createFromResourcesFontFile(context, resources, number, text, 0, number2);
    }

    public static Typeface createFromResourcesFontFile(Context context, Resources resources, int number, String text, int number2, int number3) {
        Typeface typeface = sTypefaceCompatImpl.createFromResourcesFontFile(context, resources, number, text, number3);
        if (typeface != null) {
            String text2 = createResourceUid(resources, number, text, number2, number3);
            sTypefaceCache.put(text2, typeface);
        }

        return typeface;
    }

    private static String createResourceUid(Resources resources, int number, String text, int number2, int number3) {
        StringBuilder builder = new StringBuilder();
        builder.append(resources.getResourcePackageName(number));
        builder.append('-');
        builder.append(text);
        builder.append('-');
        builder.append(number2);
        builder.append('-');
        builder.append(number);
        builder.append('-');
        builder.append(number3);
        return builder.toString();
    }

    public static Typeface findFromCache(Resources resources, int number, int number2) {
        return findFromCache(resources, number, null, 0, number2);
    }

    public static Typeface findFromCache(Resources resources, int number, String text, int number2, int number3) {
        return (Typeface)sTypefaceCache.get(createResourceUid(resources, number, text, number2, number3));
    }

    private static Typeface getBestFontFromFamily(Context context, Typeface typeface, int number) {
        TypefaceCompatBaseImpl sTypefaceCompatImpl2 = sTypefaceCompatImpl;
        FontResourcesParserCompat$FontFamilyFilesResourceEntry fontFamily = sTypefaceCompatImpl2.getFontFamily(typeface);
        return fontFamily == null ? null : sTypefaceCompatImpl2.createFromFontFamilyFilesResourceEntry(context, fontFamily, context.getResources(), number);
    }

    private static Typeface getSystemFontFamily(String text) {
        Object value = null;
        Typeface typeface = (Typeface)value;
        if (text != null) {
            if (text.isEmpty()) {
                typeface = (Typeface)value;
            } else {
                Typeface typeface2 = Typeface.create(text, 0);
                Typeface typeface3 = Typeface.create(Typeface.DEFAULT, 0);
                typeface = (Typeface)value;
                if (typeface2 != null) {
                    typeface = (Typeface)value;
                    if (!typeface2.equals(typeface3)) {
                        typeface = typeface2;
                    }
                }
            }
        }

        return typeface;
    }
}
