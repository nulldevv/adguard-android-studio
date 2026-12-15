package lowered.androidx.window.embedding;

/** ExtensionEmbeddingBackend.kt (androidx.window.embedding.ExtensionEmbeddingBackend$Companion) */
public final class ExtensionEmbeddingBackend$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.embedding.ExtensionEmbeddingBackend$Companion) self).$init();
        return;
    }

    /** initAndVerifyEmbeddingExtension()Landroidx/window/embedding/EmbeddingInterfaceCompat; */
    public static Object initAndVerifyEmbeddingExtension(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "EmbeddingBackend";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.androidx.window.embedding.EmbeddingCompat.Companion;
                        o3 = ((api.androidx.window.embedding.EmbeddingCompat$Companion) o2).getExtensionApiLevel();
                        i3 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$Companion) self).isExtensionVersionSupported(o3);
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.androidx.window.embedding.EmbeddingCompat$Companion) o2).isEmbeddingAvailable();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.androidx.window.embedding.EmbeddingCompat.$allocate();
                        ((api.androidx.window.embedding.EmbeddingCompat) o2).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o1 = o2;
                    block = 6; continue;
                case 5:
                    o2 = caughtError;
                    o3 = "Failed to load embedding extension: ";
                    o2 = api.kotlin.jvm.internal.Intrinsics.o(o3, o2);
                    api.android.util.Log.d(o0, o2);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o2 = "No supported embedding extension found";
                    api.android.util.Log.d(o0, o2);
                case 8:
                    return o1;
            }
        }
    }

    /** getInstance()Landroidx/window/embedding/ExtensionEmbeddingBackend; */
    public static Object getInstance(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.access$getGlobalInstance$cp();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.access$getGlobalLock$cp();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 2:
                    try {
                        o1 = api.androidx.window.embedding.ExtensionEmbeddingBackend.access$getGlobalInstance$cp();
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.window.embedding.ExtensionEmbeddingBackend.Companion;
                        o1 = ((api.androidx.window.embedding.ExtensionEmbeddingBackend$Companion) o1).initAndVerifyEmbeddingExtension();
                        o2 = api.androidx.window.embedding.ExtensionEmbeddingBackend.$allocate();
                        ((api.androidx.window.embedding.ExtensionEmbeddingBackend) o2).$init(o1);
                        api.androidx.window.embedding.ExtensionEmbeddingBackend.access$setGlobalInstance$cp(o2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    block = 8; continue;
                case 7:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
                case 8:
                    o0 = api.androidx.window.embedding.ExtensionEmbeddingBackend.access$getGlobalInstance$cp();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    return o0;
            }
        }
    }

    /** isExtensionVersionSupported(Ljava/lang/Integer;)Z */
    public static int isExtensionVersionSupported(Object self, Object extensionVersion) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (extensionVersion != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = ((api.java.lang.Integer) extensionVersion).intValue();
                    i1 = 1;
                    if (iA1 < i1) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    return i0;
            }
        }
    }
}
