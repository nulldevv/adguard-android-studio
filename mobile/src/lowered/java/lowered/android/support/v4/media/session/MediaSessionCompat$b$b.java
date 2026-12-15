package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat$b$b) */
public final class MediaSessionCompat$b$b {
    /** Landroid/support/v4/media/session/MediaSessionCompat$b; */
    public Object a;

    /** <init>(Landroid/support/v4/media/session/MediaSessionCompat$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a = arg1;
        ((api.android.media.session.MediaSession$Callback) self).$init();
        return;
    }

    /** a(Landroid/support/v4/media/session/MediaSessionCompat$c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.media.session.MediaSessionCompat$c) arg1).i(o0);
        return;
    }

    /** b()Landroid/support/v4/media/session/MediaSessionCompat$d; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b) o0).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).d;
                        o1 = ((api.java.lang.ref.Reference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.android.support.v4.media.session.MediaSessionCompat$d.class);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    o2 = ((api.android.support.v4.media.session.MediaSessionCompat$d) o1).e();
                    if (o0 != o2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return o1;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    throw (Throwable) o1;
            }
        }
    }

    /** c(Landroid/support/v4/media/session/MediaSessionCompat$c;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onCommand(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/ResultReceiver;)V */
    public static void onCommand(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                case 3:
                    try {
                        o1 = "android.support.v4.media.session.command.GET_EXTRA_BINDER";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        i2 = 0;
                        o2 = null;
                        if (i1 == 0) { block = 8; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 4:
                    try {
                        arg1 = api.android.os.Bundle.$allocate();
                        ((api.android.os.Bundle) arg1).$init();
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$d) o0).a();
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) arg2).d();
                        o3 = "android.support.v4.media.session.EXTRA_BINDER";
                        if (o1 != null) { block = 6; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 5:
                    try {
                        block = 7; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.android.os.IInterface) o1).asBinder();
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 7:
                    try {
                        api.androidx.core.app.BundleCompat.putBinder(arg1, o3, o2);
                        o1 = "android.support.v4.media.session.SESSION_TOKEN2";
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) arg2).e();
                        api.androidx.versionedparcelable.ParcelUtils.putVersionedParcelable(arg1, o1, arg2);
                        iA2 = 0;
                        arg2 = null;
                        ((api.android.os.ResultReceiver) arg3).send(iA2, arg1);
                        block = 26; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 8:
                    try {
                        o1 = "android.support.v4.media.session.command.ADD_QUEUE_ITEM";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 9:
                    o3 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION";
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    try {
                        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        arg2 = ((api.android.os.Bundle) arg2).getParcelable(o3);
                        arg2 = bridge.Runtime.cast(arg2, api.android.support.v4.media.MediaDescriptionCompat.class);
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).b(arg2);
                        block = 26; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 11:
                    try {
                        o1 = "android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 12:
                    o4 = "android.support.v4.media.session.command.ARGUMENT_INDEX";
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    try {
                        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        arg3 = ((api.android.os.Bundle) arg2).getParcelable(o3);
                        arg3 = bridge.Runtime.cast(arg3, api.android.support.v4.media.MediaDescriptionCompat.class);
                        iA2 = ((api.android.os.BaseBundle) arg2).getInt(o4);
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).c(arg3, iA2);
                        block = 26; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 14:
                    try {
                        o1 = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 16; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 15:
                    try {
                        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        arg2 = ((api.android.os.Bundle) arg2).getParcelable(o3);
                        arg2 = bridge.Runtime.cast(arg2, api.android.support.v4.media.MediaDescriptionCompat.class);
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).q(arg2);
                        block = 26; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 16:
                    try {
                        o1 = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 23; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 17:
                    try {
                        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$d) o0).h;
                        if (arg1 == null) { block = 26; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 18:
                    try {
                        iA1 = -1;
                        iA1 = ((api.android.os.BaseBundle) arg2).getInt(o4, iA1);
                        if (iA1 < 0) { block = 21; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 19:
                    try {
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$d) o0).h;
                        iA2 = ((api.java.util.List) arg2).size();
                        if (iA1 >= iA2) { block = 21; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 20:
                    try {
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$d) o0).h;
                        arg1 = ((api.java.util.List) arg2).get(iA1);
                        o2 = arg1;
                        o2 = bridge.Runtime.cast(o2, api.android.support.v4.media.session.MediaSessionCompat$QueueItem.class);
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 21:
                    try {
                        if (o2 == null) { block = 26; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 22:
                    try {
                        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) o2).d();
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).q(arg2);
                        block = 26; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 23:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).d(arg1, arg2, arg3);
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    block = 26; continue;
                case 25:
                    arg1 = "MediaSessionCompat";
                    arg2 = "Could not unparcel the extra data.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, arg2);
                case 26:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onCustomAction(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onCustomAction(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                case 3:
                    try {
                        o1 = "android.support.v4.media.session.action.PLAY_FROM_URI";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 4:
                    o2 = "android.support.v4.media.session.action.ARGUMENT_URI";
                    o3 = "android.support.v4.media.session.action.ARGUMENT_EXTRAS";
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    try {
                        arg1 = ((api.android.os.Bundle) arg2).getParcelable(o2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.net.Uri.class);
                        arg2 = ((api.android.os.Bundle) arg2).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).l(arg1, arg2);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 6:
                    try {
                        o1 = "android.support.v4.media.session.action.PREPARE";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 8; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).m();
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 8:
                    try {
                        o1 = "android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 10; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 9:
                    try {
                        arg1 = "android.support.v4.media.session.action.ARGUMENT_MEDIA_ID";
                        arg1 = ((api.android.os.BaseBundle) arg2).getString(arg1);
                        arg2 = ((api.android.os.Bundle) arg2).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).n(arg1, arg2);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 10:
                    try {
                        o1 = "android.support.v4.media.session.action.PREPARE_FROM_SEARCH";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 12; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 11:
                    try {
                        arg1 = "android.support.v4.media.session.action.ARGUMENT_QUERY";
                        arg1 = ((api.android.os.BaseBundle) arg2).getString(arg1);
                        arg2 = ((api.android.os.Bundle) arg2).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).o(arg1, arg2);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 12:
                    try {
                        o1 = "android.support.v4.media.session.action.PREPARE_FROM_URI";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 14; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.android.os.Bundle) arg2).getParcelable(o2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.net.Uri.class);
                        arg2 = ((api.android.os.Bundle) arg2).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).p(arg1, arg2);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 14:
                    try {
                        o1 = "android.support.v4.media.session.action.SET_CAPTIONING_ENABLED";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 16; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 15:
                    try {
                        arg1 = "android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED";
                        iA1 = ((api.android.os.BaseBundle) arg2).getBoolean(arg1);
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg2).t(iA1);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 16:
                    try {
                        o1 = "android.support.v4.media.session.action.SET_REPEAT_MODE";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 18; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 17:
                    try {
                        arg1 = "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE";
                        iA1 = ((api.android.os.BaseBundle) arg2).getInt(arg1);
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg2).x(iA1);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 18:
                    try {
                        o1 = "android.support.v4.media.session.action.SET_SHUFFLE_MODE";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 20; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 19:
                    try {
                        arg1 = "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE";
                        iA1 = ((api.android.os.BaseBundle) arg2).getInt(arg1);
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg2).y(iA1);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 20:
                    try {
                        o1 = "android.support.v4.media.session.action.SET_RATING";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 22; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 21:
                    try {
                        arg1 = "android.support.v4.media.session.action.ARGUMENT_RATING";
                        arg1 = ((api.android.os.Bundle) arg2).getParcelable(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.support.v4.media.RatingCompat.class);
                        arg2 = ((api.android.os.Bundle) arg2).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).w(arg1, arg2);
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 22:
                    try {
                        o1 = "android.support.v4.media.session.action.SET_PLAYBACK_SPEED";
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 == 0) { block = 24; continue; }
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 23:
                    try {
                        arg1 = "android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED";
                        i1 = 0x3f800000;
                        iA1 = Float.floatToRawIntBits(((api.android.os.Bundle) arg2).getFloat(arg1, Float.intBitsToFloat(i1)));
                        arg2 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg2).u(Float.intBitsToFloat(iA1));
                        block = 27; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 24:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).e(arg1, arg2);
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    arg1 = "MediaSessionCompat";
                    arg2 = "Could not unparcel the data.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, arg2);
                case 27:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onFastForward()V */
    public static void onFastForward(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).f();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onMediaButtonEvent(Landroid/content/Intent;)Z */
    public static int onMediaButtonEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o2 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    i2 = ((api.android.support.v4.media.session.MediaSessionCompat$b) o2).g(arg1);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.android.media.session.MediaSession$Callback) self).$parent$onMediaButtonEvent(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).h();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPlay()V */
    public static void onPlay(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).i();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPlayFromMediaId(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPlayFromMediaId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).j(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPlayFromSearch(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPlayFromSearch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).k(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPlayFromUri(Landroid/net/Uri;Landroid/os/Bundle;)V */
    public static void onPlayFromUri(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).l(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPrepare()V */
    public static void onPrepare(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).m();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPrepareFromMediaId(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPrepareFromMediaId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).n(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPrepareFromSearch(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPrepareFromSearch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).o(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onPrepareFromUri(Landroid/net/Uri;Landroid/os/Bundle;)V */
    public static void onPrepareFromUri(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).p(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onRewind()V */
    public static void onRewind(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).r();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onSeekTo(J)V */
    public static void onSeekTo(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).s(arg1);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onSetPlaybackSpeed(F)V */
    public static void onSetPlaybackSpeed(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).u(Float.intBitsToFloat(bits1));
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onSetRating(Landroid/media/Rating;)V */
    public static void onSetRating(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    arg1 = api.android.support.v4.media.RatingCompat.a(arg1);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).v(arg1);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onSkipToNext()V */
    public static void onSkipToNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).z();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onSkipToPrevious()V */
    public static void onSkipToPrevious(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).A();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onSkipToQueueItem(J)V */
    public static void onSkipToQueueItem(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).B(arg1);
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).c(o0);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).C();
                    ((api.android.support.v4.media.session.MediaSessionCompat$b$b) self).a(o0);
                    return;
            }
        }
    }
}
