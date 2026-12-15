package lowered.G5;

/** NetworkerCommonPart.kt (G5.f) */
public final class NetworkerCommonPart {
    public String ADDRESS_MASK_DELIMITER;
    public String IPV4_REGEX;
    public String IPV4_ADDRESS_DELIMITER;
    public String IPV4_EMBEDDED_DELIMITER;
    public int IPV6_MAX_HEX_GROUPS;
    public int IPV6_MAX_HEX_DIGITS_PER_GROUP;
    public String IPV6_ADDRESS_START_BRACKET;
    public String IPV6_ADDRESS_END_BRACKET;
    public String IPV6_ADDRESS_DELIMITER;
    public String IPV6_COMPRESSED_ZEROES;
    public String IPV6_SEGMENT_DELIMITER;
    /** LC3/n; */
    public Object LOG;
    /** LN8/k; */
    public Object ipv4Validator;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "/";
        ((api.G5.NetworkerCommonPart) self).ADDRESS_MASK_DELIMITER = o0;
        o0 = "^((25[0-5]|(2[0-4]|1[0-9]|[1-9]|)[0-9])(\\.(?!$)|$)){4}$";
        ((api.G5.NetworkerCommonPart) self).IPV4_REGEX = o0;
        o1 = ":";
        ((api.G5.NetworkerCommonPart) self).IPV4_ADDRESS_DELIMITER = o1;
        o2 = ".";
        ((api.G5.NetworkerCommonPart) self).IPV4_EMBEDDED_DELIMITER = o2;
        i2 = 8;
        ((api.G5.NetworkerCommonPart) self).IPV6_MAX_HEX_GROUPS = i2;
        i2 = 4;
        ((api.G5.NetworkerCommonPart) self).IPV6_MAX_HEX_DIGITS_PER_GROUP = i2;
        o2 = "[";
        ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_START_BRACKET = o2;
        o2 = "]";
        ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_END_BRACKET = o2;
        o2 = "]:";
        ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_DELIMITER = o2;
        o2 = "::";
        ((api.G5.NetworkerCommonPart) self).IPV6_COMPRESSED_ZEROES = o2;
        ((api.G5.NetworkerCommonPart) self).IPV6_SEGMENT_DELIMITER = o1;
        o1 = api.C3.LoggerFactory.a;
        o2 = api.G5.Networker.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.G5.NetworkerCommonPart) self).LOG = o1;
        o1 = api.N8.Regex$k.$allocate();
        ((api.N8.Regex$k) o1).$init(o0);
        ((api.G5.NetworkerCommonPart) self).ipv4Validator = o1;
        return;
    }

    /** d(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z */
    public static int d(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    arg3 = 1;
                case 3:
                    iA0 = ((api.G5.NetworkerCommonPart) arg1).c(arg2, arg3);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: isValidIPAddress";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z */
    public static int f(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    arg3 = 1;
                case 3:
                    iA0 = ((api.G5.NetworkerCommonPart) arg1).e(arg2, arg3);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: isValidIPv4Address";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z */
    public static int i(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    arg3 = 1;
                case 3:
                    iA0 = ((api.G5.NetworkerCommonPart) arg1).h(arg2, arg3);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: isValidIPv4AddressWithMask";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z */
    public static int l(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    arg3 = 1;
                case 3:
                    iA0 = ((api.G5.NetworkerCommonPart) arg1).k(arg2, arg3);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: isValidIPv6Address";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z */
    public static int o(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    arg3 = 1;
                case 3:
                    iA0 = ((api.G5.NetworkerCommonPart) arg1).n(arg2, arg3);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: isValidIPv6AddressWithMask";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(I)Ljava/lang/String; */
    public static Object a(Object self, int ipAddress) throws Throwable {
        Object o0 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ipAddress & 255;
        i1 = ipAddress >> 8;
        i1 = i1 & 255;
        i2 = ipAddress >> 16;
        i2 = i2 & 255;
        ipAddress = ipAddress >> 24;
        ipAddress = ipAddress & 255;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        ((api.java.lang.StringBuilder) o3).append(i0);
        o0 = ".";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append(i1);
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append(i2);
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append(ipAddress);
        oA1 = ((api.java.lang.StringBuilder) o3).$toString();
        return oA1;
    }

    /** b()LC3/n; */
    public static Object getLOG(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G5.NetworkerCommonPart) self).LOG;
        return o0;
    }

    /** c(Ljava/lang/String;Z)Z */
    public static int c(Object self, Object address, int logErrors) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "address";
                    api.kotlin.jvm.internal.Intrinsics.g(address, o0);
                    i0 = ((api.G5.NetworkerCommonPart) self).e(address, logErrors);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.G5.NetworkerCommonPart) self).k(address, logErrors);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    address = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** e(Ljava/lang/String;Z)Z */
    public static int e(Object self, Object inet4Address, int logErrors) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "inet4Address";
        api.kotlin.jvm.internal.Intrinsics.g(inet4Address, o0);
        i0 = 1;
        iA1 = ((api.G5.NetworkerCommonPart) self).r(inet4Address, i0, logErrors);
        return iA1;
    }

    /** g(Ljava/lang/String;Z)Z */
    public static int g(Object self, Object inet4Address, int logErrors) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G5.NetworkerCommonPart) self).LOG;
                case 1:
                    try {
                        o1 = ((api.G5.NetworkerCommonPart) self).ipv4Validator;
                        iA1 = ((api.N8.Regex$k) o1).a(inet4Address);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA1;
                case 3:
                    if (logErrors == 0) { block = 5; continue; }
                case 4:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(inet4Address);
                    inet4Address = " is not a valid IPv4";
                    ((api.java.lang.StringBuilder) oA2).append(inet4Address);
                    inet4Address = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.C3.Logger) o0).error(inet4Address);
                case 5:
                    iA1 = 0;
                    inet4Address = null;
                    return iA1;
            }
        }
    }

    /** h(Ljava/lang/String;Z)Z */
    public static int h(Object self, Object addressWithMask, int logErrors) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "addressWithMask";
                    api.kotlin.jvm.internal.Intrinsics.g(addressWithMask, o0);
                    o0 = ((api.G5.NetworkerCommonPart) self).ADDRESS_MASK_DELIMITER;
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = addressWithMask;
                    addressWithMask = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                    i0 = ((api.java.util.List) addressWithMask).size();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = ((api.java.util.List) addressWithMask).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 1;
                    addressWithMask = ((api.java.util.List) addressWithMask).get(i1);
                    addressWithMask = bridge.Runtime.cast(addressWithMask, api.java.lang.String.class);
                    logErrors = ((api.G5.NetworkerCommonPart) self).g(o0, logErrors);
                    if (logErrors == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.G5.NetworkerCommonPart) self).j(addressWithMask);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i2 = i1;
                case 5:
                    return i2;
            }
        }
    }

    /** j(Ljava/lang/String;)Z */
    public static int j(Object self, Object mask) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    mask = api.N8.UStrings.c(mask);
                    i0 = 0;
                    o0 = null;
                    if (mask == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.e7.UInt) mask).j();
                    i1 = api.e7.UnsignedUtils.a(iA1, i0);
                    if (i1 < 0) { block = 4; continue; }
                case 2:
                    i1 = 32;
                    iA1 = api.e7.UnsignedUtils.a(iA1, i1);
                    if (iA1 > 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    return i0;
            }
        }
    }

    /** k(Ljava/lang/String;Z)Z */
    public static int k(Object self, Object inet6Address, int logErrors) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "inet6Address";
        api.kotlin.jvm.internal.Intrinsics.g(inet6Address, o0);
        i0 = 1;
        iA1 = ((api.G5.NetworkerCommonPart) self).s(inet6Address, i0, logErrors);
        return iA1;
    }

    /** m(Ljava/lang/String;Z)Z */
    public static int m(Object self, Object inet6Address, int logErrors) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o7 = inet6Address;
                    o8 = ((api.G5.NetworkerCommonPart) o0).LOG;
                    i9 = 0;
                    o9 = null;
                case 1:
                    try {
                        o1 = ((api.G5.NetworkerCommonPart) o0).IPV6_COMPRESSED_ZEROES;
                        i10 = 0;
                        o10 = null;
                        i11 = 2;
                        i12 = api.N8.o.P(o7, o1, i9, i11, o10);
                        if (i12 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.G5.NetworkerCommonPart) o0).IPV6_COMPRESSED_ZEROES;
                        i5 = 6;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = inet6Address;
                        i13 = api.N8.o.c0(o1, o2, i3, i4, i5, o6);
                        o2 = ((api.G5.NetworkerCommonPart) o0).IPV6_COMPRESSED_ZEROES;
                        i5 = 6;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = inet6Address;
                        i1 = api.N8.o.h0(o1, o2, i3, i4, i5, o6);
                        if (i13 == i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 3:
                    try {
                        return i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.G5.NetworkerCommonPart) o0).IPV6_SEGMENT_DELIMITER;
                        i1 = api.N8.o.K(o7, o1, i9, i11, o10);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.G5.NetworkerCommonPart) o0).IPV6_COMPRESSED_ZEROES;
                        i1 = api.N8.o.K(o7, o1, i9, i11, o10);
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.G5.NetworkerCommonPart) o0).IPV6_SEGMENT_DELIMITER;
                        i1 = api.N8.o.w(o7, o1, i9, i11, o10);
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.G5.NetworkerCommonPart) o0).IPV6_COMPRESSED_ZEROES;
                        i1 = api.N8.o.w(o7, o1, i9, i11, o10);
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 8:
                    try {
                        return i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 9:
                    try {
                        o13 = api.kotlin.jvm.internal.Ref$G.$allocate();
                        ((api.kotlin.jvm.internal.Ref$G) o13).$init();
                        o1 = ((api.G5.NetworkerCommonPart) o0).IPV6_SEGMENT_DELIMITER;
                        o2 = new api.java.lang.String[] {(api.java.lang.String) o1};
                        i5 = 6;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = inet6Address;
                        o1 = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                        i2 = ((api.java.util.List) o1).isEmpty();
                        i3 = 1;
                        if (i2 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 10:
                    try {
                        i2 = ((api.java.util.List) o1).size();
                        o2 = ((api.java.util.List) o1).listIterator(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 11:
                    try {
                        i4 = ((api.java.util.ListIterator) o2).hasPrevious();
                        if (i4 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.java.util.ListIterator) o2).previous();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        i4 = ((api.java.lang.CharSequence) o4).length();
                        if (i4 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 13:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 14:
                    try {
                        i2 = ((api.java.util.ListIterator) o2).nextIndex();
                        i2 = i2 + i3;
                        o1 = api.f7.q.U0(o1, i2);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 15:
                    try {
                        o1 = api.f7.q.m();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 16:
                    try {
                        ((api.kotlin.jvm.internal.Ref$G) o13).e = o1;
                        if (i12 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 17:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        o2 = ((api.kotlin.jvm.internal.Ref$G) o13).e;
                        o2 = bridge.Runtime.cast(o2, api.java.util.Collection.class);
                        ((api.java.util.ArrayList) o1).$init(o2);
                        o2 = ((api.G5.NetworkerCommonPart) o0).IPV6_COMPRESSED_ZEROES;
                        i2 = api.N8.o.w(o7, o2, i9, i11, o10);
                        if (i2 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 18:
                    try {
                        o2 = "";
                        ((api.java.util.List) o1).add(o2);
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 19:
                    try {
                        o2 = ((api.G5.NetworkerCommonPart) o0).IPV6_COMPRESSED_ZEROES;
                        i2 = api.N8.o.K(o7, o2, i9, i11, o10);
                        if (i2 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 20:
                    try {
                        i2 = ((api.java.util.Collection) o1).isEmpty();
                        i2 = i2 ^ i3;
                        if (i2 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 21:
                    try {
                        ((api.java.util.List) o1).remove(i9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 22:
                    try {
                        ((api.kotlin.jvm.internal.Ref$G) o13).e = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 23:
                    try {
                        o1 = ((api.kotlin.jvm.internal.Ref$G) o13).e;
                        o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                        i1 = ((api.java.util.List) o1).size();
                        i2 = ((api.G5.NetworkerCommonPart) o0).IPV6_MAX_HEX_GROUPS;
                        if (i1 <= i2) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 24:
                    try {
                        return i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 25:
                    try {
                        o1 = ((api.kotlin.jvm.internal.Ref$G) o13).e;
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Iterable.class);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                        i2 = i9;
                        i4 = i2;
                        i5 = i4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 26:
                    try {
                        i6 = ((api.java.util.Iterator) o1).hasNext();
                        if (i6 == 0) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 27:
                    try {
                        o6 = ((api.java.util.Iterator) o1).next();
                        i14 = i4 + 1;
                        if (i4 >= 0) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 28:
                    try {
                        api.f7.q.w();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 29:
                    try {
                        o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                        i15 = ((api.java.lang.CharSequence) o6).length();
                        if (i15 != 0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 30:
                    try {
                        i5 = i5 + i3;
                        if (i5 <= i3) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 31:
                    try {
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 32:
                    try {
                        o5 = ((api.kotlin.jvm.internal.Ref$G) o13).e;
                        o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                        i5 = ((api.java.util.List) o5).size();
                        i5 = i5 - i3;
                        if (i4 != i5) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 33:
                    try {
                        o4 = ((api.G5.NetworkerCommonPart) o0).IPV4_EMBEDDED_DELIMITER;
                        i4 = api.N8.o.P(o6, o4, i9, i11, o10);
                        if (i4 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 34:
                    try {
                        i4 = ((api.G5.NetworkerCommonPart) o0).e(o6, i3);
                        if (i4 != 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 35:
                    try {
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 36:
                    try {
                        i2 = i2 + 2;
                        i5 = i9;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 37:
                    try {
                        i4 = ((api.java.lang.String) o6).length();
                        i5 = ((api.G5.NetworkerCommonPart) o0).IPV6_MAX_HEX_DIGITS_PER_GROUP;
                        if (i4 <= i5) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 38:
                    try {
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 39:
                    try {
                        i4 = 16;
                        api.N8.UStrings.e(o6, i4);
                        i5 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 40:
                    try {
                        i2 = i2 + 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 41:
                    try {
                        i4 = i14;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 42:
                    try {
                        i1 = ((api.G5.NetworkerCommonPart) o0).IPV6_MAX_HEX_GROUPS;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 43:
                    if (i2 > i1) { block = 47; continue; }
                case 44:
                    if (i2 >= i1) { block = 46; continue; }
                case 45:
                    if (i12 == 0) { block = 47; continue; }
                case 46:
                    i9 = i3;
                case 47:
                    return i9;
                case 48:
                    if (logErrors == 0) { block = 50; continue; }
                case 49:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o7);
                    o2 = " is not a valid IPv6 address";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o8).error(o1);
                case 50:
                    return i9;
            }
        }
    }

    /** n(Ljava/lang/String;Z)Z */
    public static int n(Object self, Object addressWithMask, int logErrors) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "addressWithMask";
                    api.kotlin.jvm.internal.Intrinsics.g(addressWithMask, o0);
                    o0 = ((api.G5.NetworkerCommonPart) self).ADDRESS_MASK_DELIMITER;
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = addressWithMask;
                    addressWithMask = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                    i0 = ((api.java.util.List) addressWithMask).size();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = ((api.java.util.List) addressWithMask).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 1;
                    addressWithMask = ((api.java.util.List) addressWithMask).get(i1);
                    addressWithMask = bridge.Runtime.cast(addressWithMask, api.java.lang.String.class);
                    logErrors = ((api.G5.NetworkerCommonPart) self).m(o0, logErrors);
                    if (logErrors == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.G5.NetworkerCommonPart) self).p(addressWithMask);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i2 = i1;
                case 5:
                    return i2;
            }
        }
    }

    /** p(Ljava/lang/String;)Z */
    public static int p(Object self, Object mask) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    mask = api.N8.UStrings.c(mask);
                    i0 = 0;
                    o0 = null;
                    if (mask == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.e7.UInt) mask).j();
                    i1 = api.e7.UnsignedUtils.a(iA1, i0);
                    if (i1 < 0) { block = 4; continue; }
                case 2:
                    i1 = 128;
                    iA1 = api.e7.UnsignedUtils.a(iA1, i1);
                    if (iA1 > 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    return i0;
            }
        }
    }

    /** q(Ljava/lang/String;)Z */
    public static int q(Object self, Object port) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "port";
                    api.kotlin.jvm.internal.Intrinsics.g(port, o0);
                    port = api.N8.UStrings.f(port);
                    if (port == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    port = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** r(Ljava/lang/String;ZZ)Z */
    public static int r(Object self, Object inet4Address, int usePortAsPartOfAddress, int logErrors) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G5.NetworkerCommonPart) self).IPV4_ADDRESS_DELIMITER;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i0 = api.N8.o.P(inet4Address, o0, i2, i3, o1);
                    if (usePortAsPartOfAddress != 0) { block = 3; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.G5.NetworkerCommonPart) self).g(inet4Address, logErrors);
                    return iA1;
                case 5:
                    oA2 = ((api.G5.NetworkerCommonPart) self).IPV4_ADDRESS_DELIMITER;
                    o5 = new api.java.lang.String[] {(api.java.lang.String) oA2};
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = inet4Address;
                    inet4Address = api.N8.o.D0(o4, o5, i6, i7, i8, o9);
                    usePortAsPartOfAddress = ((api.java.util.List) inet4Address).size();
                    if (usePortAsPartOfAddress != i3) { block = 9; continue; }
                case 6:
                    oA2 = ((api.java.util.List) inet4Address).get(i2);
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.String.class);
                    usePortAsPartOfAddress = ((api.G5.NetworkerCommonPart) self).g(oA2, logErrors);
                    if (usePortAsPartOfAddress == 0) { block = 9; continue; }
                case 7:
                    usePortAsPartOfAddress = 1;
                    inet4Address = ((api.java.util.List) inet4Address).get(usePortAsPartOfAddress);
                    inet4Address = bridge.Runtime.cast(inet4Address, api.java.lang.String.class);
                    iA1 = ((api.G5.NetworkerCommonPart) self).q(inet4Address);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i2 = usePortAsPartOfAddress;
                case 9:
                    return i2;
            }
        }
    }

    /** s(Ljava/lang/String;ZZ)Z */
    public static int s(Object self, Object inet6Address, int usePortAsPartOfAddress, int logErrors) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_DELIMITER;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i0 = api.N8.o.P(inet6Address, o0, i1, i2, o3);
                    if (usePortAsPartOfAddress != 0) { block = 3; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    if (i0 != 0) { block = 9; continue; }
                case 4:
                    oA2 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_START_BRACKET;
                    usePortAsPartOfAddress = api.N8.o.K(inet6Address, oA2, i1, i2, o3);
                    if (usePortAsPartOfAddress == 0) { block = 7; continue; }
                case 5:
                    oA2 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_END_BRACKET;
                    usePortAsPartOfAddress = api.N8.o.w(inet6Address, oA2, i1, i2, o3);
                    if (usePortAsPartOfAddress == 0) { block = 7; continue; }
                case 6:
                    oA2 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_START_BRACKET;
                    o0 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_END_BRACKET;
                    inet6Address = api.x3.CharSequenceExtensions.f(inet6Address, oA2, o0);
                case 7:
                    if (inet6Address == null) { block = 14; continue; }
                case 8:
                    i1 = ((api.G5.NetworkerCommonPart) self).m(inet6Address, logErrors);
                    block = 14; continue;
                case 9:
                    oA2 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_START_BRACKET;
                    o0 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_END_BRACKET;
                    oA2 = api.x3.CharSequenceExtensions.f(inet6Address, oA2, o0);
                    o0 = ((api.G5.NetworkerCommonPart) self).IPV6_ADDRESS_DELIMITER;
                    inet6Address = api.N8.o.Q0(inet6Address, o0, o3, i2, o3);
                    if (oA2 != null) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    usePortAsPartOfAddress = ((api.G5.NetworkerCommonPart) self).m(oA2, logErrors);
                    if (usePortAsPartOfAddress == 0) { block = 14; continue; }
                case 12:
                    iA1 = ((api.G5.NetworkerCommonPart) self).q(inet6Address);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    i1 = 1;
                case 14:
                    return i1;
            }
        }
    }
}
