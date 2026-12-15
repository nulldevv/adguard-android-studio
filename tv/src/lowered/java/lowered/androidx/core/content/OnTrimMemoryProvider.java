package lowered.androidx.core.content;

/** OnTrimMemoryProvider.kt (androidx.core.content.OnTrimMemoryProvider) */
public abstract class OnTrimMemoryProvider {

    /** addOnTrimMemoryListener(Landroidx/core/util/Consumer;)V */
    public abstract void addOnTrimMemoryListener(Object listener);

    /** removeOnTrimMemoryListener(Landroidx/core/util/Consumer;)V */
    public abstract void removeOnTrimMemoryListener(Object listener);
}
