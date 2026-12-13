package p066G5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Regex4;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8.UStrings;
import p323e7.UInt;
import p323e7.UnsignedUtils;
import p334f7.Collections4;
import p334f7._Collections;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G5.f, reason: use source file name */
/* JADX INFO: compiled from: NetworkerCommonPart.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0010J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0010J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0010J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0010J\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0010J\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010\bR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010!R\u0014\u0010)\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010+\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010!R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u001a\u00106\u001a\u0002028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b#\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00108¨\u0006:"}, m34209d2 = {"LG5/f;", "", "<init>", "()V", "", "mask", "", "j", "(Ljava/lang/String;)Z", "p", "inet4Address", "usePortAsPartOfAddress", "logErrors", "r", "(Ljava/lang/String;ZZ)Z", "g", "(Ljava/lang/String;Z)Z", "inet6Address", "s", "m", "", "ipAddress", "a", "(I)Ljava/lang/String;", "address", "c", "addressWithMask", "h", "n", "e", "k", "port", "q", "Ljava/lang/String;", "ADDRESS_MASK_DELIMITER", "b", "IPV4_REGEX", "IPV4_ADDRESS_DELIMITER", DateTokenConverter.CONVERTER_KEY, "IPV4_EMBEDDED_DELIMITER", "I", "IPV6_MAX_HEX_GROUPS", "f", "IPV6_MAX_HEX_DIGITS_PER_GROUP", "IPV6_ADDRESS_START_BRACKET", "IPV6_ADDRESS_END_BRACKET", IntegerTokenConverter.CONVERTER_KEY, "IPV6_ADDRESS_DELIMITER", "IPV6_COMPRESSED_ZEROES", "IPV6_SEGMENT_DELIMITER", "LC3/n;", "l", "LC3/n;", "()LC3/n;", "LOG", "LN8/k;", "LN8/k;", "ipv4Validator", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class NetworkerCommonPart {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String ADDRESS_MASK_DELIMITER = "/";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String IPV4_REGEX = "^((25[0-5]|(2[0-4]|1[0-9]|[1-9]|)[0-9])(\\.(?!$)|$)){4}$";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String IPV4_ADDRESS_DELIMITER = ":";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String IPV4_EMBEDDED_DELIMITER = ".";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int IPV6_MAX_HEX_GROUPS = 8;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int IPV6_MAX_HEX_DIGITS_PER_GROUP = 4;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String IPV6_ADDRESS_START_BRACKET = "[";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String IPV6_ADDRESS_END_BRACKET = "]";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String IPV6_ADDRESS_DELIMITER = "]:";

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String IPV6_COMPRESSED_ZEROES = "::";

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String IPV6_SEGMENT_DELIMITER = ":";

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(C0661e.class));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Regex4 ipv4Validator = new Regex4("^((25[0-5]|(2[0-4]|1[0-9]|[1-9]|)[0-9])(\\.(?!$)|$)){4}$");

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m3784d(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPAddress");
        }
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m3791c(str, z9);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m3785f(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPv4Address");
        }
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m3792e(str, z9);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ boolean m3786i(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPv4AddressWithMask");
        }
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m3794h(str, z9);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ boolean m3787l(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPv6Address");
        }
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m3796k(str, z9);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ boolean m3788o(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPv6AddressWithMask");
        }
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m3798n(str, z9);
    }

    /* JADX INFO: renamed from: a */
    public final String m3789a(int ipAddress) {
        return (ipAddress & 255) + "." + ((ipAddress >> 8) & 255) + "." + ((ipAddress >> 16) & 255) + "." + ((ipAddress >> 24) & 255);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Logger2 getLOG() {
        return this.LOG;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3791c(String address, boolean logErrors) {
        Intrinsics3.m34267g(address, "address");
        return m3792e(address, logErrors) || m3796k(address, logErrors);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3792e(String inet4Address, boolean logErrors) {
        Intrinsics3.m34267g(inet4Address, "inet4Address");
        return m3801r(inet4Address, true, logErrors);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3793g(String inet4Address, boolean logErrors) {
        Logger2 logger2 = this.LOG;
        try {
            return this.ipv4Validator.m8868a(inet4Address);
        } catch (Throwable unused) {
            if (!logErrors) {
                return false;
            }
            logger2.error(inet4Address + " is not a valid IPv4");
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m3794h(String addressWithMask, boolean logErrors) {
        Intrinsics3.m34267g(addressWithMask, "addressWithMask");
        List listM9002D0 = Strings2.m9002D0(addressWithMask, new String[]{this.ADDRESS_MASK_DELIMITER}, false, 0, 6, null);
        if (listM9002D0.size() != 2) {
            return false;
        }
        return m3793g((String) listM9002D0.get(0), logErrors) && m3795j((String) listM9002D0.get(1));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3795j(String mask) {
        UInt uIntM8833c = UStrings.m8833c(mask);
        if (uIntM8833c == null) {
            return false;
        }
        int data = uIntM8833c.getData();
        return UnsignedUtils.m27647a(data, 0) >= 0 && UnsignedUtils.m27647a(data, 32) <= 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3796k(String inet6Address, boolean logErrors) {
        Intrinsics3.m34267g(inet6Address, "inet6Address");
        return m3802s(inet6Address, true, logErrors);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [T, java.util.ArrayList, java.util.Collection, java.util.List] */
    /* JADX INFO: renamed from: m */
    public final boolean m3797m(String inet6Address, boolean logErrors) {
        T tM28624m;
        Logger2 logger2 = this.LOG;
        try {
            boolean zM9018P = Strings2.m9018P(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null);
            if (zM9018P && Strings2.m9044c0(inet6Address, this.IPV6_COMPRESSED_ZEROES, 0, false, 6, null) != Strings2.m9054h0(inet6Address, this.IPV6_COMPRESSED_ZEROES, 0, false, 6, null)) {
                return false;
            }
            if ((StringsJVM.m8988K(inet6Address, this.IPV6_SEGMENT_DELIMITER, false, 2, null) && !StringsJVM.m8988K(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null)) || (StringsJVM.m8995w(inet6Address, this.IPV6_SEGMENT_DELIMITER, false, 2, null) && !StringsJVM.m8995w(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null))) {
                return false;
            }
            Ref4 ref4 = new Ref4();
            List listM9002D0 = Strings2.m9002D0(inet6Address, new String[]{this.IPV6_SEGMENT_DELIMITER}, false, 0, 6, null);
            if (listM9002D0.isEmpty()) {
                tM28624m = Collections4.m28624m();
                break;
            }
            ListIterator listIterator = listM9002D0.listIterator(listM9002D0.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    tM28624m = Collections4.m28624m();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    tM28624m = _Collections.m28187U0(listM9002D0, listIterator.nextIndex() + 1);
                    break;
                }
            }
            ref4.f36707e = tM28624m;
            if (zM9018P) {
                ?? arrayList = new ArrayList((Collection) ref4.f36707e);
                if (StringsJVM.m8995w(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null)) {
                    arrayList.add("");
                } else if (StringsJVM.m8988K(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null) && (!arrayList.isEmpty())) {
                    arrayList.remove(0);
                }
                ref4.f36707e = arrayList;
            }
            if (((List) ref4.f36707e).size() > this.IPV6_MAX_HEX_GROUPS) {
                return false;
            }
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            for (Object obj : (Iterable) ref4.f36707e) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    Collections4.m28634w();
                }
                String str = (String) obj;
                if (str.length() == 0) {
                    i12++;
                    if (i12 > 1) {
                    }
                    i10++;
                } else if (i11 == ((List) ref4.f36707e).size() - 1 && Strings2.m9018P(str, this.IPV4_EMBEDDED_DELIMITER, false, 2, null)) {
                    if (m3792e(str, true)) {
                        i10 += 2;
                        i12 = 0;
                    }
                } else if (str.length() <= this.IPV6_MAX_HEX_DIGITS_PER_GROUP) {
                    UStrings.m8835e(str, 16);
                    i12 = 0;
                    i10++;
                }
                i11 = i13;
            }
            int i14 = this.IPV6_MAX_HEX_GROUPS;
            if (i10 <= i14) {
                return i10 >= i14 || zM9018P;
            }
            return false;
        } catch (Throwable unused) {
            if (logErrors) {
                logger2.error(inet6Address + " is not a valid IPv6 address");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m3798n(String addressWithMask, boolean logErrors) {
        Intrinsics3.m34267g(addressWithMask, "addressWithMask");
        List listM9002D0 = Strings2.m9002D0(addressWithMask, new String[]{this.ADDRESS_MASK_DELIMITER}, false, 0, 6, null);
        if (listM9002D0.size() != 2) {
            return false;
        }
        return m3797m((String) listM9002D0.get(0), logErrors) && m3799p((String) listM9002D0.get(1));
    }

    /* JADX INFO: renamed from: p */
    public final boolean m3799p(String mask) {
        UInt uIntM8833c = UStrings.m8833c(mask);
        if (uIntM8833c == null) {
            return false;
        }
        int data = uIntM8833c.getData();
        return UnsignedUtils.m27647a(data, 0) >= 0 && UnsignedUtils.m27647a(data, 128) <= 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m3800q(String port) {
        Intrinsics3.m34267g(port, "port");
        return UStrings.m8836f(port) != null;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m3801r(String inet4Address, boolean usePortAsPartOfAddress, boolean logErrors) {
        boolean zM9018P = Strings2.m9018P(inet4Address, this.IPV4_ADDRESS_DELIMITER, false, 2, null);
        if (!usePortAsPartOfAddress && zM9018P) {
            return false;
        }
        if (!zM9018P) {
            return m3793g(inet4Address, logErrors);
        }
        List listM9002D0 = Strings2.m9002D0(inet4Address, new String[]{this.IPV4_ADDRESS_DELIMITER}, false, 0, 6, null);
        return listM9002D0.size() == 2 && m3793g((String) listM9002D0.get(0), logErrors) && m3800q((String) listM9002D0.get(1));
    }

    /* JADX INFO: renamed from: s */
    public final boolean m3802s(String inet6Address, boolean usePortAsPartOfAddress, boolean logErrors) {
        boolean zM9018P = Strings2.m9018P(inet6Address, this.IPV6_ADDRESS_DELIMITER, false, 2, null);
        if (!usePortAsPartOfAddress && zM9018P) {
            return false;
        }
        if (zM9018P) {
            String strM39812f = CharSequenceExtensions3.m39812f(inet6Address, this.IPV6_ADDRESS_START_BRACKET, this.IPV6_ADDRESS_END_BRACKET);
            return strM39812f != null && m3797m(strM39812f, logErrors) && m3800q(Strings2.m9021Q0(inet6Address, this.IPV6_ADDRESS_DELIMITER, null, 2, null));
        }
        if (StringsJVM.m8988K(inet6Address, this.IPV6_ADDRESS_START_BRACKET, false, 2, null) && StringsJVM.m8995w(inet6Address, this.IPV6_ADDRESS_END_BRACKET, false, 2, null)) {
            inet6Address = CharSequenceExtensions3.m39812f(inet6Address, this.IPV6_ADDRESS_START_BRACKET, this.IPV6_ADDRESS_END_BRACKET);
        }
        if (inet6Address != null) {
            return m3797m(inet6Address, logErrors);
        }
        return false;
    }
}
