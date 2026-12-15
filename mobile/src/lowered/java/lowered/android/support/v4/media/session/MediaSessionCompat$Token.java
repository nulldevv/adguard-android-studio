package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat$Token) */
public final class MediaSessionCompat$Token {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Landroid/support/v4/media/session/b; */
    public Object j;
    /** Landroidx/versionedparcelable/VersionedParcelable; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.MediaSessionCompat$Token$a.$allocate();
        ((api.android.support.v4.media.session.MediaSessionCompat$Token$a) o0).$init();
        api.android.support.v4.media.session.MediaSessionCompat$Token.CREATOR = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).$init(arg1, o0, o0);
        return;
    }

    /** <init>(Ljava/lang/Object;Landroid/support/v4/media/session/b;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/lang/Object;Landroid/support/v4/media/session/b;Landroidx/versionedparcelable/VersionedParcelable;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).e = o0;
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).i = arg1;
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).j = arg2;
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).k = arg3;
        return;
    }

    /** a(Ljava/lang/Object;)Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.android.support.v4.media.session.MediaSessionCompat$Token.b(arg1, o0);
        return arg1;
    }

    /** b(Ljava/lang/Object;Landroid/support/v4/media/session/b;)Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.android.media.session.MediaSession$Token ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.android.support.v4.media.session.MediaSessionCompat$Token.$allocate();
                    ((api.android.support.v4.media.session.MediaSessionCompat$Token) o0).$init(arg1, arg2);
                    return o0;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "token is not a valid MediaSession.Token object";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** d()Landroid/support/v4/media/session/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).j;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** e()Landroidx/versionedparcelable/VersionedParcelable; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).k;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.android.support.v4.media.session.MediaSessionCompat$Token ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.support.v4.media.session.MediaSessionCompat$Token.class);
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).i;
                    if (o1 != null) { block = 9; continue; }
                case 5:
                    arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) arg1).i;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
                case 9:
                    arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) arg1).i;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    iA1 = ((api.java.lang.Object) o1).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** f()Ljava/lang/Object; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).i;
        return o0;
    }

    /** g(Landroid/support/v4/media/session/b;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).j = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(Landroidx/versionedparcelable/VersionedParcelable;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).k = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    return i0;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) self).i;
        o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
        ((api.android.os.Parcel) arg1).writeParcelable(o0, arg2);
        return;
    }
}
