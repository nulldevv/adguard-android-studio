package lowered.androidx.appcompat.widget;

/** VectorEnabledTintResources.java (androidx.appcompat.widget.VectorEnabledTintResources) */
public final class VectorEnabledTintResources {
    public static final int MAX_SDK_WHERE_REQUIRED = 20;
    public static boolean sCompatVectorFromResourcesEnabled;
    /** Ljava/lang/ref/WeakReference; */
    public Object mContextRef;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/content/res/Resources;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).$init(arg2);
        arg2 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg2).$init(arg1);
        ((api.androidx.appcompat.widget.VectorEnabledTintResources) self).mContextRef = arg2;
        return;
    }

    /** isCompatVectorFromResourcesEnabled()Z */
    public static int isCompatVectorFromResourcesEnabled() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.widget.VectorEnabledTintResources.sCompatVectorFromResourcesEnabled;
        return i0;
    }

    /** setCompatVectorFromResourcesEnabled(Z)V */
    public static void setCompatVectorFromResourcesEnabled(int arg1) throws Throwable {
        api.androidx.appcompat.widget.VectorEnabledTintResources.sCompatVectorFromResourcesEnabled = arg1;
        return;
    }

    /** shouldBeUsed()Z */
    public static int shouldBeUsed() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        api.androidx.appcompat.widget.VectorEnabledTintResources.isCompatVectorFromResourcesEnabled();
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getAnimation(I)Landroid/content/res/XmlResourceParser; */
    public static Object getAnimation(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getAnimation(arg1);
        return oA1;
    }

    /** getBoolean(I)Z */
    public static int getBoolean(Object self, int arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getBoolean(arg1);
        return arg1;
    }

    /** getColor(I)I */
    public static int getColor(Object self, int arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getColor(arg1);
        return arg1;
    }

    /** getColorStateList(I)Landroid/content/res/ColorStateList; */
    public static Object getColorStateList(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getColorStateList(arg1);
        return oA1;
    }

    /** getConfiguration()Landroid/content/res/Configuration; */
    public static Object getConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getConfiguration();
        return o0;
    }

    /** getDimension(I)F */
    public static float getDimension(Object self, int arg1) throws Throwable {
        arg1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getDimension(arg1));
        return Float.intBitsToFloat(arg1);
    }

    /** getDimensionPixelOffset(I)I */
    public static int getDimensionPixelOffset(Object self, int arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getDimensionPixelOffset(arg1);
        return arg1;
    }

    /** getDimensionPixelSize(I)I */
    public static int getDimensionPixelSize(Object self, int arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getDimensionPixelSize(arg1);
        return arg1;
    }

    /** getDisplayMetrics()Landroid/util/DisplayMetrics; */
    public static Object getDisplayMetrics(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getDisplayMetrics();
        return o0;
    }

    /** getDrawable(I)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.VectorEnabledTintResources) self).mContextRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.appcompat.widget.ResourceManagerInternal.get();
                    oA1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o1).onDrawableLoadedFromResources(o0, self, arg1);
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).getDrawableCanonical(arg1);
                    return oA1;
            }
        }
    }

    /** getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getDrawable(arg1, arg2);
        return oA1;
    }

    /** getDrawableForDensity(II)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableForDensity(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getDrawableForDensity(arg1, arg2);
        return oA1;
    }

    /** getDrawableForDensity(IILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableForDensity$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getDrawableForDensity(arg1, arg2, arg3);
        return oA1;
    }

    /** getFraction(III)F */
    public static float getFraction(Object self, int arg1, int arg2, int arg3) throws Throwable {
        arg1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getFraction(arg1, arg2, arg3));
        return Float.intBitsToFloat(arg1);
    }

    /** getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I */
    public static int getIdentifier(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getIdentifier(arg1, arg2, arg3);
        return iA1;
    }

    /** getIntArray(I)[I */
    public static Object getIntArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getIntArray(arg1);
        return oA1;
    }

    /** getInteger(I)I */
    public static int getInteger(Object self, int arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getInteger(arg1);
        return arg1;
    }

    /** getLayout(I)Landroid/content/res/XmlResourceParser; */
    public static Object getLayout(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getLayout(arg1);
        return oA1;
    }

    /** getMovie(I)Landroid/graphics/Movie; */
    public static Object getMovie(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getMovie(arg1);
        return oA1;
    }

    /** getQuantityString(II)Ljava/lang/String; */
    public static Object getQuantityString(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getQuantityString(arg1, arg2);
        return oA1;
    }

    /** getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getQuantityString$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getQuantityString(arg1, arg2, arg3);
        return oA1;
    }

    /** getQuantityText(II)Ljava/lang/CharSequence; */
    public static Object getQuantityText(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getQuantityText(arg1, arg2);
        return oA1;
    }

    /** getResourceEntryName(I)Ljava/lang/String; */
    public static Object getResourceEntryName(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getResourceEntryName(arg1);
        return oA1;
    }

    /** getResourceName(I)Ljava/lang/String; */
    public static Object getResourceName(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getResourceName(arg1);
        return oA1;
    }

    /** getResourcePackageName(I)Ljava/lang/String; */
    public static Object getResourcePackageName(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getResourcePackageName(arg1);
        return oA1;
    }

    /** getResourceTypeName(I)Ljava/lang/String; */
    public static Object getResourceTypeName(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getResourceTypeName(arg1);
        return oA1;
    }

    /** getString(I)Ljava/lang/String; */
    public static Object getString(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getString(arg1);
        return oA1;
    }

    /** getString(I[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getString$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getString(arg1, arg2);
        return oA1;
    }

    /** getStringArray(I)[Ljava/lang/String; */
    public static Object getStringArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getStringArray(arg1);
        return oA1;
    }

    /** getText(I)Ljava/lang/CharSequence; */
    public static Object getText(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getText(arg1);
        return oA1;
    }

    /** getText(ILjava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object getText$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getText(arg1, arg2);
        return oA1;
    }

    /** getTextArray(I)[Ljava/lang/CharSequence; */
    public static Object getTextArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getTextArray(arg1);
        return oA1;
    }

    /** getValue(ILandroid/util/TypedValue;Z)V */
    public static void getValue(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getValue(arg1, arg2, arg3);
        return;
    }

    /** getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V */
    public static void getValue$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getValue(arg1, arg2, arg3);
        return;
    }

    /** getValueForDensity(IILandroid/util/TypedValue;Z)V */
    public static void getValueForDensity(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getValueForDensity(arg1, arg2, arg3, arg4);
        return;
    }

    /** getXml(I)Landroid/content/res/XmlResourceParser; */
    public static Object getXml(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$getXml(arg1);
        return oA1;
    }

    /** obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray; */
    public static Object obtainAttributes(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$obtainAttributes(arg1, arg2);
        return arg1;
    }

    /** obtainTypedArray(I)Landroid/content/res/TypedArray; */
    public static Object obtainTypedArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$obtainTypedArray(arg1);
        return oA1;
    }

    /** openRawResource(I)Ljava/io/InputStream; */
    public static Object openRawResource(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$openRawResource(arg1);
        return oA1;
    }

    /** openRawResource(ILandroid/util/TypedValue;)Ljava/io/InputStream; */
    public static Object openRawResource$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$openRawResource(arg1, arg2);
        return oA1;
    }

    /** openRawResourceFd(I)Landroid/content/res/AssetFileDescriptor; */
    public static Object openRawResourceFd(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$openRawResourceFd(arg1);
        return oA1;
    }

    /** parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V */
    public static void parseBundleExtra(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$parseBundleExtra(arg1, arg2, arg3);
        return;
    }

    /** parseBundleExtras(Landroid/content/res/XmlResourceParser;Landroid/os/Bundle;)V */
    public static void parseBundleExtras(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$parseBundleExtras(arg1, arg2);
        return;
    }

    /** updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V */
    public static void updateConfiguration(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ResourcesWrapper) self).$parent$updateConfiguration(arg1, arg2);
        return;
    }
}
