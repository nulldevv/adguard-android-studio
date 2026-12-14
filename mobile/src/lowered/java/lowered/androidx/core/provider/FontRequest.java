package lowered.androidx.core.provider;

/** androidx.core.provider.FontRequest */
public final class FontRequest {
    /** Ljava/util/List; */
    public Object mCertificates;
    public int mCertificatesArray;
    public String mIdentifier;
    public String mProviderAuthority;
    public String mProviderPackage;
    public String mQuery;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.androidx.core.provider.FontRequest) self).mProviderAuthority = o0;
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.androidx.core.provider.FontRequest) self).mProviderPackage = o0;
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(arg3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.androidx.core.provider.FontRequest) self).mQuery = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.provider.FontRequest) self).mCertificates = o0;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.core.util.Preconditions.checkArgument(i0);
                    ((api.androidx.core.provider.FontRequest) self).mCertificatesArray = arg4;
                    arg1 = ((api.androidx.core.provider.FontRequest) self).createIdentifier(arg1, arg2, arg3);
                    ((api.androidx.core.provider.FontRequest) self).mIdentifier = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA4 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        ((api.androidx.core.provider.FontRequest) self).mProviderAuthority = o0;
        o0 = api.androidx.core.util.Preconditions.checkNotNull(arg2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        ((api.androidx.core.provider.FontRequest) self).mProviderPackage = o0;
        o0 = api.androidx.core.util.Preconditions.checkNotNull(arg3);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        ((api.androidx.core.provider.FontRequest) self).mQuery = o0;
        arg4 = api.androidx.core.util.Preconditions.checkNotNull(arg4);
        arg4 = bridge.Runtime.cast(arg4, api.java.util.List.class);
        ((api.androidx.core.provider.FontRequest) self).mCertificates = arg4;
        iA4 = 0;
        arg4 = null;
        ((api.androidx.core.provider.FontRequest) self).mCertificatesArray = iA4;
        arg1 = ((api.androidx.core.provider.FontRequest) self).createIdentifier(arg1, arg2, arg3);
        ((api.androidx.core.provider.FontRequest) self).mIdentifier = arg1;
        return;
    }

    /** createIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object createIdentifier(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "-";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** getCertificates()Ljava/util/List; */
    public static Object getCertificates(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.provider.FontRequest) self).mCertificates;
        return o0;
    }

    /** getCertificatesArrayResId()I */
    public static int getCertificatesArrayResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.provider.FontRequest) self).mCertificatesArray;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.provider.FontRequest) self).mIdentifier;
        return o0;
    }

    /** getIdentifier()Ljava/lang/String; */
    public static Object getIdentifier(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.provider.FontRequest) self).mIdentifier;
        return o0;
    }

    /** getProviderAuthority()Ljava/lang/String; */
    public static Object getProviderAuthority(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.provider.FontRequest) self).mProviderAuthority;
        return o0;
    }

    /** getProviderPackage()Ljava/lang/String; */
    public static Object getProviderPackage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.provider.FontRequest) self).mProviderPackage;
        return o0;
    }

    /** getQuery()Ljava/lang/String; */
    public static Object getQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.provider.FontRequest) self).mQuery;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "FontRequest {mProviderAuthority: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.core.provider.FontRequest) self).mProviderAuthority;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ", mProviderPackage: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.core.provider.FontRequest) self).mProviderPackage;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ", mQuery: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.core.provider.FontRequest) self).mQuery;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ", mCertificates:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    o3 = ((api.androidx.core.provider.FontRequest) self).mCertificates;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 6; continue; }
                case 2:
                    o3 = " [";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.androidx.core.provider.FontRequest) self).mCertificates;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i4 = i1;
                case 3:
                    i5 = ((api.java.util.List) o3).size();
                    if (i4 >= i5) { block = 5; continue; }
                case 4:
                    o5 = " \"";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o5 = ((api.java.util.List) o3).get(i4);
                    o5 = bridge.Runtime.cast(o5, byte[].class);
                    o5 = api.android.util.Base64.encodeToString(o5, i1);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o5 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    i4 = i4 + 1;
                    block = 3; continue;
                case 5:
                    o3 = " ]";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    o1 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "mCertificatesArray: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.core.provider.FontRequest) self).mCertificatesArray;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
