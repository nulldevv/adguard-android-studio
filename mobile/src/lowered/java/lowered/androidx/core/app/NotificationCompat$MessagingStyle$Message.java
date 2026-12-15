package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$MessagingStyle$Message) */
public final class NotificationCompat$MessagingStyle$Message {
    public static final String KEY_DATA_MIME_TYPE = "type";
    public static final String KEY_DATA_URI = "uri";
    public static final String KEY_EXTRAS_BUNDLE = "extras";
    public static final String KEY_NOTIFICATION_PERSON = "sender_person";
    public static final String KEY_PERSON = "person";
    public static final String KEY_SENDER = "sender";
    public static final String KEY_TEXT = "text";
    public static final String KEY_TIMESTAMP = "time";
    public String mDataMimeType;
    /** Landroid/net/Uri; */
    public Object mDataUri;
    /** Landroid/os/Bundle; */
    public Object mExtras;
    /** Landroidx/core/app/Person; */
    public Object mPerson;
    /** Ljava/lang/CharSequence; */
    public Object mText;
    public long mTimestamp;

    /** <init>(Ljava/lang/CharSequence;JLandroidx/core/app/Person;)V */
    public static void initialize(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mExtras = o0;
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mText = arg1;
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mTimestamp = arg2;
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mPerson = arg3;
        return;
    }

    /** <init>(Ljava/lang/CharSequence;JLjava/lang/CharSequence;)V */
    public static void initialize$2(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.Person$Builder.$allocate();
        ((api.androidx.core.app.Person$Builder) o0).$init();
        arg3 = ((api.androidx.core.app.Person$Builder) o0).setName(arg3);
        arg3 = ((api.androidx.core.app.Person$Builder) arg3).build();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).$init(arg1, arg2, arg3);
        return;
    }

    /** getBundleArrayForMessages(Ljava/util/List;)[Landroid/os/Bundle; */
    public static Object getBundleArrayForMessages(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    o0 = new api.android.os.Bundle[i0];
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.app.NotificationCompat$MessagingStyle$Message.class);
                    o3 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o3).toBundle();
                    ((Object[]) o0)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getMessageFromBundle(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$MessagingStyle$Message; */
    public static Object getMessageFromBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extras";
                    o1 = "uri";
                    o2 = "type";
                    o3 = "sender";
                    o4 = "sender_person";
                    o5 = "person";
                    o6 = "time";
                    o7 = "text";
                    i8 = 0;
                    o8 = null;
                case 1:
                    try {
                        i9 = ((api.android.os.BaseBundle) arg1).containsKey(o7);
                        if (i9 == 0) { block = 17; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    try {
                        i9 = ((api.android.os.BaseBundle) arg1).containsKey(o6);
                        if (i9 != 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 3:
                    try {
                        block = 17; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 4:
                    try {
                        i9 = ((api.android.os.BaseBundle) arg1).containsKey(o5);
                        if (i9 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.android.os.Bundle) arg1).getBundle(o5);
                        o3 = api.androidx.core.app.Person.fromBundle(o3);
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 6:
                    try {
                        i5 = ((api.android.os.BaseBundle) arg1).containsKey(o4);
                        if (i5 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.android.os.Bundle) arg1).getParcelable(o4);
                        o3 = bridge.Runtime.cast(o3, api.android.app.Person.class);
                        o3 = api.androidx.core.app.Person.fromAndroidPerson(o3);
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.android.os.BaseBundle) arg1).containsKey(o3);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 9:
                    try {
                        o4 = api.androidx.core.app.Person$Builder.$allocate();
                        ((api.androidx.core.app.Person$Builder) o4).$init();
                        o3 = ((api.android.os.Bundle) arg1).getCharSequence(o3);
                        o3 = ((api.androidx.core.app.Person$Builder) o4).setName(o3);
                        o3 = ((api.androidx.core.app.Person$Builder) o3).build();
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 10:
                    try {
                        o3 = o8;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 11:
                    try {
                        o4 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.$allocate();
                        o5 = ((api.android.os.Bundle) arg1).getCharSequence(o7);
                        l6 = ((api.android.os.BaseBundle) arg1).getLong(o6);
                        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o4).$init(o5, l6, o3);
                        i3 = ((api.android.os.BaseBundle) arg1).containsKey(o2);
                        if (i3 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 12:
                    try {
                        i3 = ((api.android.os.BaseBundle) arg1).containsKey(o1);
                        if (i3 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.android.os.BaseBundle) arg1).getString(o2);
                        o1 = ((api.android.os.Bundle) arg1).getParcelable(o1);
                        o1 = bridge.Runtime.cast(o1, api.android.net.Uri.class);
                        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o4).setData(o2, o1);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                        if (i1 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 15:
                    try {
                        o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o4).getExtras();
                        arg1 = ((api.android.os.Bundle) arg1).getBundle(o0);
                        ((api.android.os.Bundle) o1).putAll(arg1);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    return o4;
                case 17:
                    return o8;
            }
        }
    }

    /** getMessagesFromBundleArray([Landroid/os/Parcelable;)Ljava/util/List; */
    public static Object getMessagesFromBundleArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    i3 = (o2 instanceof api.android.os.Bundle ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    o2 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.getMessageFromBundle(o2);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.List) o0).add(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** toBundle()Landroid/os/Bundle; */
    public static Object toBundle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mText;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "text";
                    ((api.android.os.Bundle) o0).putCharSequence(o2, o1);
                case 2:
                    o1 = "time";
                    l2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mTimestamp;
                    ((api.android.os.BaseBundle) o0).putLong(o1, l2);
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mPerson;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = "sender";
                    o1 = ((api.androidx.core.app.Person) o1).getName();
                    ((api.android.os.Bundle) o0).putCharSequence(o2, o1);
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mPerson;
                    o1 = ((api.androidx.core.app.Person) o1).toAndroidPerson();
                    o1 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message$Api28Impl.castToParcelable(o1);
                    o2 = "sender_person";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mDataMimeType;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = "type";
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                case 6:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mDataUri;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = "uri";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 8:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mExtras;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o2 = "extras";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                case 10:
                    return o0;
            }
        }
    }

    /** getDataMimeType()Ljava/lang/String; */
    public static Object getDataMimeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mDataMimeType;
        return o0;
    }

    /** getDataUri()Landroid/net/Uri; */
    public static Object getDataUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mDataUri;
        return o0;
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mExtras;
        return o0;
    }

    /** getPerson()Landroidx/core/app/Person; */
    public static Object getPerson(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mPerson;
        return o0;
    }

    /** getSender()Ljava/lang/CharSequence; */
    public static Object getSender(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mPerson;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.app.Person) o0).getName();
                case 3:
                    return o0;
            }
        }
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mText;
        return o0;
    }

    /** getTimestamp()J */
    public static long getTimestamp(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mTimestamp;
        return l0;
    }

    /** setData(Ljava/lang/String;Landroid/net/Uri;)Landroidx/core/app/NotificationCompat$MessagingStyle$Message; */
    public static Object setData(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mDataMimeType = arg1;
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).mDataUri = arg2;
        return self;
    }

    /** toAndroidMessage()Landroid/app/Notification$MessagingStyle$Message; */
    public static Object toAndroidMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).getPerson();
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).getText();
                    l2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).getTimestamp();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.app.Person) o0).toAndroidPerson();
                case 3:
                    o0 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message$Api28Impl.createMessage(o1, l2, o0);
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).getDataMimeType();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).getDataMimeType();
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) self).getDataUri();
                    api.androidx.core.app.NotificationCompat$MessagingStyle$Message$Api24Impl.setData(o0, o1, o2);
                case 5:
                    return o0;
            }
        }
    }
}
