package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.MediaControllerCompat$a$a */
public final class MediaControllerCompat$a$a {
    /** Ljava/lang/ref/WeakReference; */
    public Object a;

    /** <init>(Landroid/support/v4/media/session/MediaControllerCompat$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.media.session.MediaController$Callback) self).$init();
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a = o0;
        return;
    }

    /** onAudioInfoChanged(Landroid/media/session/MediaController$PlaybackInfo;)V */
    public static void onAudioInfoChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o7 = api.android.support.v4.media.session.MediaControllerCompat$c.$allocate();
                    i2 = ((api.android.media.session.MediaController$PlaybackInfo) arg1).getPlaybackType();
                    o1 = ((api.android.media.session.MediaController$PlaybackInfo) arg1).getAudioAttributes();
                    o3 = api.androidx.media.AudioAttributesCompat.wrap(o1);
                    i4 = ((api.android.media.session.MediaController$PlaybackInfo) arg1).getVolumeControl();
                    i5 = ((api.android.media.session.MediaController$PlaybackInfo) arg1).getMaxVolume();
                    i6 = ((api.android.media.session.MediaController$PlaybackInfo) arg1).getCurrentVolume();
                    o1 = o7;
                    ((api.android.support.v4.media.session.MediaControllerCompat$c) o1).$init(i2, o3, i4, i5, i6);
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).a(o7);
                case 2:
                    return;
            }
        }
    }

    /** onExtrasChanged(Landroid/os/Bundle;)V */
    public static void onExtrasChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg1);
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).b(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onMetadataChanged(Landroid/media/MediaMetadata;)V */
    public static void onMetadataChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.support.v4.media.MediaMetadataCompat.b(arg1);
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).c(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onPlaybackStateChanged(Landroid/media/session/PlaybackState;)V */
    public static void onPlaybackStateChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).b;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.android.support.v4.media.session.PlaybackStateCompat.a(arg1);
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).d(arg1);
                case 4:
                    return;
            }
        }
    }

    /** onQueueChanged(Ljava/util/List;)V */
    public static void onQueueChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.support.v4.media.session.MediaSessionCompat$QueueItem.b(arg1);
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).e(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onQueueTitleChanged(Ljava/lang/CharSequence;)V */
    public static void onQueueTitleChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).f(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onSessionDestroyed()V */
    public static void onSessionDestroyed(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).g();
                case 2:
                    return;
            }
        }
    }

    /** onSessionEvent(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onSessionEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$a) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).h(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
