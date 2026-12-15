package lowered.androidx.media;

/** MediaSessionManager.java (androidx.media.MediaSessionManager) */
public final class MediaSessionManager {
    public static final boolean DEBUG = false;
    public static final String TAG = "MediaSessionManager";
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** Landroidx/media/MediaSessionManager; */
    public static volatile Object sSessionManager;
    /** Landroidx/media/MediaSessionManager$MediaSessionManagerImpl; */
    public Object mImpl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "MediaSessionManager";
        i1 = 3;
        i0 = api.android.util.Log.isLoggable(o0, i1);
        api.androidx.media.MediaSessionManager.DEBUG = i0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.media.MediaSessionManager.sLock = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.media.MediaSessionManagerImplApi28.$allocate();
        ((api.androidx.media.MediaSessionManagerImplApi28) o0).$init(arg1);
        ((api.androidx.media.MediaSessionManager) self).mImpl = o0;
        return;
    }

    /** getSessionManager(Landroid/content/Context;)Landroidx/media/MediaSessionManager; */
    public static Object getSessionManager(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.media.MediaSessionManager.sLock;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.androidx.media.MediaSessionManager.sSessionManager;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.media.MediaSessionManager.$allocate();
                        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                        ((api.androidx.media.MediaSessionManager) o1).$init(arg1);
                        api.androidx.media.MediaSessionManager.sSessionManager = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.androidx.media.MediaSessionManager.sSessionManager;
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "context cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaSessionManager) self).mImpl;
        o0 = ((api.androidx.media.MediaSessionManager$MediaSessionManagerImpl) o0).getContext();
        return o0;
    }

    /** isTrustedForMediaControl(Landroidx/media/MediaSessionManager$RemoteUserInfo;)Z */
    public static int isTrustedForMediaControl(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaSessionManager) self).mImpl;
                    arg1 = ((api.androidx.media.MediaSessionManager$RemoteUserInfo) arg1).mImpl;
                    iA1 = ((api.androidx.media.MediaSessionManager$MediaSessionManagerImpl) o0).isTrustedForMediaControl(arg1);
                    return iA1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "userInfo should not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
