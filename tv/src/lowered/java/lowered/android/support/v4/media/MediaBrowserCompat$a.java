package lowered.android.support.v4.media;

/** MediaBrowserCompat.java (android.support.v4.media.MediaBrowserCompat$a) */
public final class MediaBrowserCompat$a {
    /** Ljava/lang/ref/WeakReference; */
    public Object a;
    /** Ljava/lang/ref/WeakReference; */
    public Object b;

    /** <init>(Landroid/support/v4/media/MediaBrowserCompat$i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.os.Handler) self).$init();
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.android.support.v4.media.MediaBrowserCompat$a) self).a = o0;
        return;
    }

    /** a(Landroid/os/Messenger;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.android.support.v4.media.MediaBrowserCompat$a) self).b = o0;
        return;
    }

    /** handleMessage(Landroid/os/Message;)V */
    public static void handleMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i5 = 0, i10 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "MediaBrowserCompat";
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$a) self).b;
                    if (o1 == null) { block = 16; continue; }
                case 1:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    if (o1 == null) { block = 16; continue; }
                case 2:
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$a) self).a;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 16; continue;
                case 4:
                    o1 = ((api.android.os.Message) arg1).getData();
                    api.android.support.v4.media.session.MediaSessionCompat.a(o1);
                    o2 = ((api.android.support.v4.media.MediaBrowserCompat$a) self).a;
                    o2 = ((api.java.lang.ref.Reference) o2).get();
                    o2 = bridge.Runtime.cast(o2, api.android.support.v4.media.MediaBrowserCompat$i.class);
                    o3 = ((api.android.support.v4.media.MediaBrowserCompat$a) self).b;
                    o3 = ((api.java.lang.ref.Reference) o3).get();
                    o9 = o3;
                    o9 = bridge.Runtime.cast(o9, api.android.os.Messenger.class);
                    i10 = 1;
                case 5:
                    try {
                        i3 = ((api.android.os.Message) arg1).what;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 6:
                    o4 = "data_media_item_id";
                    if (i3 == i10) { block = 12; continue; }
                case 7:
                    i5 = 2;
                    if (i3 == i5) { block = 11; continue; }
                case 8:
                    i5 = 3;
                    if (i3 == i5) { block = 10; continue; }
                case 9:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "Unhandled message: ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append$2(arg1);
                        o3 = "\n  Client version: ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(i10);
                        o3 = "\n  Service version: ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        i3 = ((api.android.os.Message) arg1).arg1;
                        ((api.java.lang.StringBuilder) o1).append(i3);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                        block = 16; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        o3 = "data_options";
                        o7 = ((api.android.os.Bundle) o1).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.a(o7);
                        o3 = "data_notify_children_changed_options";
                        o8 = ((api.android.os.Bundle) o1).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.a(o8);
                        o5 = ((api.android.os.BaseBundle) o1).getString(o4);
                        o3 = "data_media_item_list";
                        o6 = ((api.android.os.Bundle) o1).getParcelableArrayList(o3);
                        o3 = o2;
                        o4 = o9;
                        ((api.android.support.v4.media.MediaBrowserCompat$i) o3).c(o4, o5, o6, o7, o8);
                        block = 16; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    try {
                        ((api.android.support.v4.media.MediaBrowserCompat$i) o2).g(o9);
                        block = 16; continue;
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o3 = "data_root_hints";
                        o3 = ((api.android.os.Bundle) o1).getBundle(o3);
                        api.android.support.v4.media.session.MediaSessionCompat.a(o3);
                        o4 = ((api.android.os.BaseBundle) o1).getString(o4);
                        o5 = "data_media_session_token";
                        o1 = ((api.android.os.Bundle) o1).getParcelable(o5);
                        o1 = bridge.Runtime.cast(o1, api.android.support.v4.media.session.MediaSessionCompat$Token.class);
                        ((api.android.support.v4.media.MediaBrowserCompat$i) o2).b(o9, o4, o1, o3);
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    o1 = "Could not unparcel the data.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, o1);
                    iA1 = ((api.android.os.Message) arg1).what;
                    if (iA1 != i10) { block = 16; continue; }
                case 15:
                    ((api.android.support.v4.media.MediaBrowserCompat$i) o2).g(o9);
                case 16:
                    return;
            }
        }
    }
}
