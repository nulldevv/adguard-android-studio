package lowered.androidx.appcompat.widget;

/** ResourcesWrapper.java (androidx.appcompat.widget.ResourcesWrapper) */
public final class ResourcesWrapper {
    /** Landroid/content/res/Resources; */
    public Object mResources;

    /** <init>(Landroid/content/res/Resources;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.android.content.res.Resources) arg1).getAssets();
        o1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
        o2 = ((api.android.content.res.Resources) arg1).getConfiguration();
        ((api.android.content.res.Resources) self).$init(o0, o1, o2);
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources = arg1;
        return;
    }

    /** getAnimation(I)Landroid/content/res/XmlResourceParser; */
    public static Object getAnimation(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getAnimation(arg1);
        return oA1;
    }

    /** getBoolean(I)Z */
    public static int getBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        return arg1;
    }

    /** getColor(I)I */
    public static int getColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = ((api.android.content.res.Resources) o0).getColor(arg1);
        return arg1;
    }

    /** getColorStateList(I)Landroid/content/res/ColorStateList; */
    public static Object getColorStateList(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getColorStateList(arg1);
        return oA1;
    }

    /** getConfiguration()Landroid/content/res/Configuration; */
    public static Object getConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        o0 = ((api.android.content.res.Resources) o0).getConfiguration();
        return o0;
    }

    /** getDimension(I)F */
    public static float getDimension(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        return Float.intBitsToFloat(arg1);
    }

    /** getDimensionPixelOffset(I)I */
    public static int getDimensionPixelOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(arg1);
        return arg1;
    }

    /** getDimensionPixelSize(I)I */
    public static int getDimensionPixelSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        return arg1;
    }

    /** getDisplayMetrics()Landroid/util/DisplayMetrics; */
    public static Object getDisplayMetrics(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        return o0;
    }

    /** getDrawable(I)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getDrawable(arg1);
        return oA1;
    }

    /** getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = api.androidx.core.content.res.ResourcesCompat.getDrawable(o0, arg1, arg2);
        return oA1;
    }

    /** getDrawableCanonical(I)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableCanonical(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.android.content.res.Resources) self).$parent$getDrawable(arg1);
        return oA1;
    }

    /** getDrawableForDensity(II)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableForDensity(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        i1 = 0;
        o1 = null;
        oA1 = api.androidx.core.content.res.ResourcesCompat.getDrawableForDensity(o0, arg1, arg2, o1);
        return oA1;
    }

    /** getDrawableForDensity(IILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableForDensity$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = api.androidx.core.content.res.ResourcesCompat.getDrawableForDensity(o0, arg1, arg2, arg3);
        return oA1;
    }

    /** getFraction(III)F */
    public static float getFraction(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getFraction(arg1, arg2, arg3));
        return Float.intBitsToFloat(arg1);
    }

    /** getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I */
    public static int getIdentifier(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        iA1 = ((api.android.content.res.Resources) o0).getIdentifier(arg1, arg2, arg3);
        return iA1;
    }

    /** getIntArray(I)[I */
    public static Object getIntArray(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getIntArray(arg1);
        return oA1;
    }

    /** getInteger(I)I */
    public static int getInteger(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = ((api.android.content.res.Resources) o0).getInteger(arg1);
        return arg1;
    }

    /** getLayout(I)Landroid/content/res/XmlResourceParser; */
    public static Object getLayout(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getLayout(arg1);
        return oA1;
    }

    /** getMovie(I)Landroid/graphics/Movie; */
    public static Object getMovie(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getMovie(arg1);
        return oA1;
    }

    /** getQuantityString(II)Ljava/lang/String; */
    public static Object getQuantityString(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getQuantityString(arg1, arg2);
        return oA1;
    }

    /** getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getQuantityString$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getQuantityString(arg1, arg2, arg3);
        return oA1;
    }

    /** getQuantityText(II)Ljava/lang/CharSequence; */
    public static Object getQuantityText(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getQuantityText(arg1, arg2);
        return oA1;
    }

    /** getResourceEntryName(I)Ljava/lang/String; */
    public static Object getResourceEntryName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getResourceEntryName(arg1);
        return oA1;
    }

    /** getResourceName(I)Ljava/lang/String; */
    public static Object getResourceName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getResourceName(arg1);
        return oA1;
    }

    /** getResourcePackageName(I)Ljava/lang/String; */
    public static Object getResourcePackageName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getResourcePackageName(arg1);
        return oA1;
    }

    /** getResourceTypeName(I)Ljava/lang/String; */
    public static Object getResourceTypeName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getResourceTypeName(arg1);
        return oA1;
    }

    /** getString(I)Ljava/lang/String; */
    public static Object getString(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        return oA1;
    }

    /** getString(I[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getString$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1, arg2);
        return oA1;
    }

    /** getStringArray(I)[Ljava/lang/String; */
    public static Object getStringArray(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getStringArray(arg1);
        return oA1;
    }

    /** getText(I)Ljava/lang/CharSequence; */
    public static Object getText(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
        return oA1;
    }

    /** getText(ILjava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object getText$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getText(arg1, arg2);
        return oA1;
    }

    /** getTextArray(I)[Ljava/lang/CharSequence; */
    public static Object getTextArray(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getTextArray(arg1);
        return oA1;
    }

    /** getValue(ILandroid/util/TypedValue;Z)V */
    public static void getValue(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        ((api.android.content.res.Resources) o0).getValue(arg1, arg2, arg3);
        return;
    }

    /** getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V */
    public static void getValue$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        ((api.android.content.res.Resources) o0).getValue(arg1, arg2, arg3);
        return;
    }

    /** getValueForDensity(IILandroid/util/TypedValue;Z)V */
    public static void getValueForDensity(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        ((api.android.content.res.Resources) o0).getValueForDensity(arg1, arg2, arg3, arg4);
        return;
    }

    /** getXml(I)Landroid/content/res/XmlResourceParser; */
    public static Object getXml(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getXml(arg1);
        return oA1;
    }

    /** obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray; */
    public static Object obtainAttributes(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        arg1 = ((api.android.content.res.Resources) o0).obtainAttributes(arg1, arg2);
        return arg1;
    }

    /** obtainTypedArray(I)Landroid/content/res/TypedArray; */
    public static Object obtainTypedArray(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).obtainTypedArray(arg1);
        return oA1;
    }

    /** openRawResource(I)Ljava/io/InputStream; */
    public static Object openRawResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).openRawResource(arg1);
        return oA1;
    }

    /** openRawResource(ILandroid/util/TypedValue;)Ljava/io/InputStream; */
    public static Object openRawResource$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).openRawResource(arg1, arg2);
        return oA1;
    }

    /** openRawResourceFd(I)Landroid/content/res/AssetFileDescriptor; */
    public static Object openRawResourceFd(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).openRawResourceFd(arg1);
        return oA1;
    }

    /** parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V */
    public static void parseBundleExtra(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        ((api.android.content.res.Resources) o0).parseBundleExtra(arg1, arg2, arg3);
        return;
    }

    /** parseBundleExtras(Landroid/content/res/XmlResourceParser;Landroid/os/Bundle;)V */
    public static void parseBundleExtras(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
        ((api.android.content.res.Resources) o0).parseBundleExtras(arg1, arg2);
        return;
    }

    /** updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V */
    public static void updateConfiguration(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.content.res.Resources) self).$parent$updateConfiguration(arg1, arg2);
                    o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).mResources;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.content.res.Resources) o0).updateConfiguration(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
