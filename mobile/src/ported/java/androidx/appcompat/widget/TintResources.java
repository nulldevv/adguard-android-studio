package androidx.appcompat.widget;

/** TintResources.java */
class TintResources extends androidx.appcompat.widget.ResourcesWrapper {
    private final java.lang.ref.WeakReference mContextRef;

    public TintResources(android.content.Context context, android.content.res.Resources resources) {
        super(resources);
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) context);
        this.mContextRef = weakReference;
    }

    public android.graphics.drawable.Drawable getDrawable(int value) {
        android.graphics.drawable.Drawable drawable = this.getDrawableCanonical(value);
        java.lang.ref.WeakReference weakReference = this.mContextRef;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.content.Context context = (android.content.Context) object;
        if (drawable == null) {
            return drawable;
        }
        if (context == null) {
            return drawable;
        }
        androidx.appcompat.widget.ResourceManagerInternal resourceManagerInternal = androidx.appcompat.widget.ResourceManagerInternal.get();
        resourceManagerInternal.tintDrawableUsingColorFilter(context, value, drawable);
        return drawable;
    }
}
