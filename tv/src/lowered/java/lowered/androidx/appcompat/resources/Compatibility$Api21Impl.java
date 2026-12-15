package lowered.androidx.appcompat.resources;

/** Compatibility.java (androidx.appcompat.resources.Compatibility$Api21Impl) */
public final class Compatibility$Api21Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object createFromXmlInner(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.android.graphics.drawable.Drawable.createFromXmlInner(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** getChangingConfigurations(Landroid/content/res/TypedArray;)I */
    public static int getChangingConfigurations(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.content.res.TypedArray) arg1).getChangingConfigurations();
        return iA0;
    }

    /** inflate(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflate(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.android.graphics.drawable.Drawable) arg1).inflate(arg2, arg3, arg4, arg5);
        return;
    }
}
