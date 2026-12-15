package lowered.androidx.window.embedding;

/** EmbeddingCompat.kt (androidx.window.embedding.EmbeddingCompat$Companion) */
public final class EmbeddingCompat$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.embedding.EmbeddingCompat$Companion) self).$init();
        return;
    }

    /** embeddingComponent()Landroidx/window/extensions/embedding/ActivityEmbeddingComponent; */
    public static Object embeddingComponent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.window.embedding.EmbeddingCompat$Companion) self).isEmbeddingAvailable();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.window.extensions.WindowExtensionsProvider.getWindowExtensions();
                    o0 = ((api.androidx.window.extensions.WindowExtensions) o0).getActivityEmbeddingComponent();
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = api.androidx.window.embedding.EmptyEmbeddingComponent.$allocate();
                    ((api.androidx.window.embedding.EmptyEmbeddingComponent) o0).$init();
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.extensions.embedding.ActivityEmbeddingComponent.class);
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.window.embedding.EmptyEmbeddingComponent.$allocate();
                    ((api.androidx.window.embedding.EmptyEmbeddingComponent) o0).$init();
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.extensions.embedding.ActivityEmbeddingComponent.class);
                case 4:
                    return o0;
            }
        }
    }

    /** getExtensionApiLevel()Ljava/lang/Integer; */
    public static Object getExtensionApiLevel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "EmbeddingCompat";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.androidx.window.extensions.WindowExtensionsProvider.getWindowExtensions();
                        i2 = ((api.androidx.window.extensions.WindowExtensions) o2).getVendorApiLevel();
                        o1 = api.java.lang.Integer.valueOf(i2);
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    o2 = "Stub Extension";
                    api.android.util.Log.d(o0, o2);
                    block = 5; continue;
                case 4:
                    o2 = "Embedding extension version not found";
                    api.android.util.Log.d(o0, o2);
                case 5:
                    return o1;
            }
        }
    }

    /** isEmbeddingAvailable()Z */
    public static int isEmbeddingAvailable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "EmbeddingCompat";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.androidx.window.extensions.WindowExtensionsProvider.getWindowExtensions();
                        o0 = ((api.androidx.window.extensions.WindowExtensions) o2).getActivityEmbeddingComponent();
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i1 = 1;
                    block = 6; continue;
                case 4:
                    o2 = "Stub Extension";
                    api.android.util.Log.d(o0, o2);
                    block = 6; continue;
                case 5:
                    o2 = "Embedding extension version not found";
                    api.android.util.Log.d(o0, o2);
                case 6:
                    return i1;
            }
        }
    }
}
