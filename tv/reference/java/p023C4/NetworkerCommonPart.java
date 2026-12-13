package p023C4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import p003A2.CharSequenceExtensions;
import p197V7.Regex4;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p197V7.UStrings;
import p386n6.Collections5;
import p386n6._Collections;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C4.f, reason: use source file name */
/* JADX INFO: compiled from: NetworkerCommonPart.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\fJ\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\fJ\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010%\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010\u001bR\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001a\u0010/\u001a\u00020,8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b\u001d\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00101¨\u00063"}, m19802d2 = {"LC4/f;", "", "<init>", "()V", "", "inet4Address", "", "usePortAsPartOfAddress", "logErrors", "l", "(Ljava/lang/String;ZZ)Z", "g", "(Ljava/lang/String;Z)Z", "inet6Address", "m", "j", "", "ipAddress", "a", "(I)Ljava/lang/String;", "address", "c", "e", "h", "port", "k", "(Ljava/lang/String;)Z", "Ljava/lang/String;", "ADDRESS_MASK_DELIMITER", "b", "IPV4_REGEX", "IPV4_ADDRESS_DELIMITER", DateTokenConverter.CONVERTER_KEY, "IPV4_EMBEDDED_DELIMITER", "I", "IPV6_MAX_HEX_GROUPS", "f", "IPV6_MAX_HEX_DIGITS_PER_GROUP", "IPV6_ADDRESS_START_BRACKET", "IPV6_ADDRESS_END_BRACKET", IntegerTokenConverter.CONVERTER_KEY, "IPV6_ADDRESS_DELIMITER", "IPV6_COMPRESSED_ZEROES", "IPV6_SEGMENT_DELIMITER", "LF2/n;", "LF2/n;", "()LF2/n;", "LOG", "LV7/k;", "LV7/k;", "ipv4Validator", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(C0173e.class));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Regex4 ipv4Validator = new Regex4("^((25[0-5]|(2[0-4]|1[0-9]|[1-9]|)[0-9])(\\.(?!$)|$)){4}$");

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m658d(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPAddress");
        }
        if ((i9 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m663c(str, z9);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m659f(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPv4Address");
        }
        if ((i9 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m664e(str, z9);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ boolean m660i(NetworkerCommonPart networkerCommonPart, String str, boolean z9, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidIPv6Address");
        }
        if ((i9 & 2) != 0) {
            z9 = true;
        }
        return networkerCommonPart.m666h(str, z9);
    }

    /* JADX INFO: renamed from: a */
    public final String m661a(int ipAddress) {
        return (ipAddress & 255) + "." + ((ipAddress >> 8) & 255) + "." + ((ipAddress >> 16) & 255) + "." + ((ipAddress >> 24) & 255);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Logger2 getLOG() {
        return this.LOG;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m663c(String address, boolean logErrors) {
        Intrinsics.m19859f(address, "address");
        return m664e(address, logErrors) || m666h(address, logErrors);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m664e(String inet4Address, boolean logErrors) {
        Intrinsics.m19859f(inet4Address, "inet4Address");
        return m669l(inet4Address, true, logErrors);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m665g(String inet4Address, boolean logErrors) {
        Logger2 logger2 = this.LOG;
        try {
            return this.ipv4Validator.m7018a(inet4Address);
        } catch (Throwable unused) {
            if (!logErrors) {
                return false;
            }
            logger2.error(inet4Address + " is not a valid IPv4");
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m666h(String inet6Address, boolean logErrors) {
        Intrinsics.m19859f(inet6Address, "inet6Address");
        return m670m(inet6Address, true, logErrors);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [T, java.util.ArrayList, java.util.Collection, java.util.List] */
    /* JADX INFO: renamed from: j */
    public final boolean m667j(String inet6Address, boolean logErrors) {
        T tM22325m;
        Logger2 logger2 = this.LOG;
        try {
            boolean zM7164P = Strings2.m7164P(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null);
            if (zM7164P && Strings2.m7190c0(inet6Address, this.IPV6_COMPRESSED_ZEROES, 0, false, 6, null) != Strings2.m7200h0(inet6Address, this.IPV6_COMPRESSED_ZEROES, 0, false, 6, null)) {
                return false;
            }
            if ((StringsJVM.m7134K(inet6Address, this.IPV6_SEGMENT_DELIMITER, false, 2, null) && !StringsJVM.m7134K(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null)) || (StringsJVM.m7141w(inet6Address, this.IPV6_SEGMENT_DELIMITER, false, 2, null) && !StringsJVM.m7141w(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null))) {
                return false;
            }
            Ref3 ref3 = new Ref3();
            List listM7148D0 = Strings2.m7148D0(inet6Address, new String[]{this.IPV6_SEGMENT_DELIMITER}, false, 0, 6, null);
            if (listM7148D0.isEmpty()) {
                tM22325m = Collections5.m22325m();
                break;
            }
            ListIterator listIterator = listM7148D0.listIterator(listM7148D0.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    tM22325m = Collections5.m22325m();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    tM22325m = _Collections.m21895U0(listM7148D0, listIterator.nextIndex() + 1);
                    break;
                }
            }
            ref3.f16745e = tM22325m;
            if (zM7164P) {
                ?? arrayList = new ArrayList((Collection) ref3.f16745e);
                if (StringsJVM.m7141w(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null)) {
                    arrayList.add("");
                } else if (StringsJVM.m7134K(inet6Address, this.IPV6_COMPRESSED_ZEROES, false, 2, null) && (!arrayList.isEmpty())) {
                    arrayList.remove(0);
                }
                ref3.f16745e = arrayList;
            }
            if (((List) ref3.f16745e).size() > this.IPV6_MAX_HEX_GROUPS) {
                return false;
            }
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            for (Object obj : (Iterable) ref3.f16745e) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    Collections5.m22335w();
                }
                String str = (String) obj;
                if (str.length() == 0) {
                    i11++;
                    if (i11 > 1) {
                    }
                    i9++;
                } else if (i10 == ((List) ref3.f16745e).size() - 1 && Strings2.m7164P(str, this.IPV4_EMBEDDED_DELIMITER, false, 2, null)) {
                    if (m664e(str, true)) {
                        i9 += 2;
                        i11 = 0;
                    }
                } else if (str.length() <= this.IPV6_MAX_HEX_DIGITS_PER_GROUP) {
                    UStrings.m6986d(str, 16);
                    i11 = 0;
                    i9++;
                }
                i10 = i12;
            }
            int i13 = this.IPV6_MAX_HEX_GROUPS;
            if (i9 <= i13) {
                return i9 >= i13 || zM7164P;
            }
            return false;
        } catch (Throwable unused) {
            if (logErrors) {
                logger2.error(inet6Address + " is not a valid IPv6 address");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m668k(String port) {
        Intrinsics.m19859f(port, "port");
        return UStrings.m6987e(port) != null;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m669l(String inet4Address, boolean usePortAsPartOfAddress, boolean logErrors) {
        boolean zM7164P = Strings2.m7164P(inet4Address, this.IPV4_ADDRESS_DELIMITER, false, 2, null);
        if (!usePortAsPartOfAddress && zM7164P) {
            return false;
        }
        if (!zM7164P) {
            return m665g(inet4Address, logErrors);
        }
        List listM7148D0 = Strings2.m7148D0(inet4Address, new String[]{this.IPV4_ADDRESS_DELIMITER}, false, 0, 6, null);
        return listM7148D0.size() == 2 && m665g((String) listM7148D0.get(0), logErrors) && m668k((String) listM7148D0.get(1));
    }

    /* JADX INFO: renamed from: m */
    public final boolean m670m(String inet6Address, boolean usePortAsPartOfAddress, boolean logErrors) {
        boolean zM7164P = Strings2.m7164P(inet6Address, this.IPV6_ADDRESS_DELIMITER, false, 2, null);
        if (!usePortAsPartOfAddress && zM7164P) {
            return false;
        }
        if (zM7164P) {
            String strM83f = CharSequenceExtensions.m83f(inet6Address, this.IPV6_ADDRESS_START_BRACKET, this.IPV6_ADDRESS_END_BRACKET);
            return strM83f != null && m667j(strM83f, logErrors) && m668k(Strings2.m7167Q0(inet6Address, this.IPV6_ADDRESS_DELIMITER, null, 2, null));
        }
        if (StringsJVM.m7134K(inet6Address, this.IPV6_ADDRESS_START_BRACKET, false, 2, null) && StringsJVM.m7141w(inet6Address, this.IPV6_ADDRESS_END_BRACKET, false, 2, null)) {
            inet6Address = CharSequenceExtensions.m83f(inet6Address, this.IPV6_ADDRESS_START_BRACKET, this.IPV6_ADDRESS_END_BRACKET);
        }
        if (inet6Address != null) {
            return m667j(inet6Address, logErrors);
        }
        return false;
    }
}
