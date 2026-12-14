package lowered.androidx.core.net;

/** androidx.core.net.UriCompat */
public final class UriCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** toSafeString(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object toSafeString(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.net.Uri) arg1).getScheme();
                    o1 = ((api.android.net.Uri) arg1).getSchemeSpecificPart();
                    i2 = 58;
                    i3 = 64;
                    if (o0 == null) { block = 29; continue; }
                case 1:
                    o4 = "tel";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 18; continue; }
                case 2:
                    o4 = "sip";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 18; continue; }
                case 3:
                    o4 = "sms";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 18; continue; }
                case 4:
                    o4 = "smsto";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 18; continue; }
                case 5:
                    o4 = "mailto";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 18; continue; }
                case 6:
                    o4 = "nfc";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 18; continue;
                case 8:
                    o4 = "http";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 12; continue; }
                case 9:
                    o4 = "https";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 12; continue; }
                case 10:
                    o4 = "ftp";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    o4 = "rtsp";
                    i4 = ((api.java.lang.String) o0).equalsIgnoreCase(o4);
                    if (i4 == 0) { block = 29; continue; }
                case 12:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = "//";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o4 = ((api.android.net.Uri) arg1).getHost();
                    o5 = "";
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    o4 = ((api.android.net.Uri) arg1).getHost();
                    block = 15; continue;
                case 14:
                    o4 = o5;
                case 15:
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    i4 = ((api.android.net.Uri) arg1).getPort();
                    i6 = -1;
                    if (i4 == i6) { block = 17; continue; }
                case 16:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ":";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    iA0 = ((api.android.net.Uri) arg1).getPort();
                    ((api.java.lang.StringBuilder) o4).append(iA0);
                    o5 = ((api.java.lang.StringBuilder) o4).$toString();
                case 17:
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    arg1 = "/...";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 29; continue;
                case 18:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init(i3);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(i2);
                    if (o1 == null) { block = 28; continue; }
                case 19:
                    i0 = 0;
                    o0 = null;
                case 20:
                    i2 = ((api.java.lang.String) o1).length();
                    if (i0 >= i2) { block = 28; continue; }
                case 21:
                    i2 = ((api.java.lang.String) o1).charAt(i0);
                    i4 = 45;
                    if (i2 == i4) { block = 26; continue; }
                case 22:
                    if (i2 == i3) { block = 26; continue; }
                case 23:
                    i4 = 46;
                    if (i2 != i4) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i2 = 120;
                    ((api.java.lang.StringBuilder) arg1).append$2(i2);
                    block = 27; continue;
                case 26:
                    ((api.java.lang.StringBuilder) arg1).append$2(i2);
                case 27:
                    i0 = i0 + 1;
                    block = 20; continue;
                case 28:
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 29:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init(i3);
                    if (o0 == null) { block = 31; continue; }
                case 30:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(i2);
                case 31:
                    if (o1 == null) { block = 33; continue; }
                case 32:
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                case 33:
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }
}
