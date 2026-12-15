package lowered.androidx.core.content.res;

/** TypedArray.kt (androidx.core.content.res.TypedArrayApi26ImplKt) */
public final class TypedArrayApi26ImplKt {
    /** Landroidx/core/content/res/TypedArrayApi26ImplKt; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.content.res.TypedArrayApi26ImplKt.$allocate();
        ((api.androidx.core.content.res.TypedArrayApi26ImplKt) o0).$init();
        api.androidx.core.content.res.TypedArrayApi26ImplKt.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getFont(Landroid/content/res/TypedArray;I)Landroid/graphics/Typeface; */
    public static Object getFont(Object typedArray, int index) throws Throwable {
        typedArray = ((api.android.content.res.TypedArray) typedArray).getFont(index);
        api.kotlin.jvm.internal.Intrinsics.d(typedArray);
        return typedArray;
    }
}
