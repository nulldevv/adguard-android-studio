package lowered.androidx.core.net;

/** androidx.core.net.MailTo */
public final class MailTo {
    public static final String BCC = "bcc";
    public static final String BODY = "body";
    public static final String CC = "cc";
    public static final String MAILTO = "mailto";
    public static final String MAILTO_SCHEME = "mailto:";
    public static final String SUBJECT = "subject";
    public static final String TO = "to";
    /** Ljava/util/HashMap; */
    public Object mHeaders;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.core.net.MailTo) self).mHeaders = o0;
        return;
    }

    /** isMailTo(Landroid/net/Uri;)Z */
    public static int isMailTo(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = "mailto";
                    arg1 = ((api.android.net.Uri) arg1).getScheme();
                    iA0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** isMailTo(Ljava/lang/String;)Z */
    public static int isMailTo$2(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = "mailto:";
                    iA0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** parse(Landroid/net/Uri;)Landroidx/core/net/MailTo; */
    public static Object parse(Object arg1) throws Throwable {
        arg1 = ((api.android.net.Uri) arg1).$toString();
        arg1 = api.androidx.core.net.MailTo.parse(arg1);
        return arg1;
    }

    /** parse(Ljava/lang/String;)Landroidx/core/net/MailTo; */
    public static Object parse$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    i0 = api.androidx.core.net.MailTo.isMailTo(arg1);
                    if (i0 == 0) { block = 19; continue; }
                case 1:
                    i0 = 35;
                    i0 = ((api.java.lang.String) arg1).indexOf(i0);
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.String) arg1).substring(i2, i0);
                case 3:
                    i0 = 63;
                    i0 = ((api.java.lang.String) arg1).indexOf(i0);
                    i3 = 0;
                    o3 = null;
                    i4 = 7;
                    i5 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.String) arg1).substring(i4);
                    arg1 = api.android.net.Uri.decode(arg1);
                    o1 = arg1;
                    arg1 = o3;
                    block = 6; continue;
                case 5:
                    o1 = ((api.java.lang.String) arg1).substring(i4, i0);
                    o1 = api.android.net.Uri.decode(o1);
                    i0 = i0 + i5;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                case 6:
                    o0 = api.androidx.core.net.MailTo.$allocate();
                    ((api.androidx.core.net.MailTo) o0).$init();
                    if (arg1 == null) { block = 16; continue; }
                case 7:
                    o4 = "&";
                    arg1 = ((api.java.lang.String) arg1).split(o4);
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i6 = i2;
                case 8:
                    if (i6 >= i4) { block = 16; continue; }
                case 9:
                    o7 = ((Object[]) arg1)[i6];
                    o8 = "=";
                    i9 = 2;
                    o7 = ((api.java.lang.String) o7).split(o8, i9);
                    i8 = java.lang.reflect.Array.getLength(o7);
                    if (i8 != 0) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    o8 = ((Object[]) o7)[i2];
                    o8 = api.android.net.Uri.decode(o8);
                    o9 = api.java.util.Locale.ROOT;
                    o8 = ((api.java.lang.String) o8).toLowerCase(o9);
                    i9 = java.lang.reflect.Array.getLength(o7);
                    if (i9 <= i5) { block = 13; continue; }
                case 12:
                    o7 = ((Object[]) o7)[i5];
                    o7 = api.android.net.Uri.decode(o7);
                    block = 14; continue;
                case 13:
                    o7 = o3;
                case 14:
                    o9 = ((api.androidx.core.net.MailTo) o0).mHeaders;
                    ((api.java.util.HashMap) o9).put(o8, o7);
                case 15:
                    i6 = i6 + 1;
                    block = 8; continue;
                case 16:
                    arg1 = ((api.androidx.core.net.MailTo) o0).getTo();
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 18:
                    arg1 = ((api.androidx.core.net.MailTo) o0).mHeaders;
                    o2 = "to";
                    ((api.java.util.HashMap) arg1).put(o2, o1);
                    return o0;
                case 19:
                    arg1 = api.androidx.core.net.ParseException.$allocate();
                    o0 = "Not a mailto scheme";
                    ((api.androidx.core.net.ParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getBcc()Ljava/lang/String; */
    public static Object getBcc(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.net.MailTo) self).mHeaders;
        o1 = "bcc";
        o0 = ((api.java.util.HashMap) o0).get(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** getBody()Ljava/lang/String; */
    public static Object getBody(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.net.MailTo) self).mHeaders;
        o1 = "body";
        o0 = ((api.java.util.HashMap) o0).get(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** getCc()Ljava/lang/String; */
    public static Object getCc(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.net.MailTo) self).mHeaders;
        o1 = "cc";
        o0 = ((api.java.util.HashMap) o0).get(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** getHeaders()Ljava/util/Map; */
    public static Object getHeaders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.net.MailTo) self).mHeaders;
        return o0;
    }

    /** getSubject()Ljava/lang/String; */
    public static Object getSubject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.net.MailTo) self).mHeaders;
        o1 = "subject";
        o0 = ((api.java.util.HashMap) o0).get(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** getTo()Ljava/lang/String; */
    public static Object getTo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.net.MailTo) self).mHeaders;
        o1 = "to";
        o0 = ((api.java.util.HashMap) o0).get(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "mailto:";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    i1 = 63;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.androidx.core.net.MailTo) self).mHeaders;
                    o1 = ((api.java.util.HashMap) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.android.net.Uri.encode(o3);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i3 = 61;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = api.android.net.Uri.encode(o2);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = 38;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
