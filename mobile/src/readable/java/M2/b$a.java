package m2;

import G.q;
import com.adguard.corelibs.proxy.AppliedStealthmodeOptions;
import com.adguard.corelibs.proxy.ModifiedContentReason;
import com.adguard.corelibs.proxy.ModifiedMetaReason;
import com.adguard.corelibs.proxy.RequestBlockedReason;
import com.adguard.corelibs.proxy.RequestFailedReason;
import com.adguard.dnslibs.proxy.DnsBlockingReason;
import d3.a;

/** RequestDetailsExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$a {
    private b$a() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;
    public static final int[] f;
    public static final int[] g;
    public static final int[] h;

    static {
        int[] caseByOrdinal = new int[AppliedStealthmodeOptions.values().length];

        try {
            caseByOrdinal[AppliedStealthmodeOptions.HIDING_IP.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.PREVENTING_WEBRTC_IP_LEAK.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.HIDING_REFERRER.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.REMOVING_XCLIENT_DATA_HEADER.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.BLOCKING_BROWSER_LOCATION_API.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.HIDING_USER_AGENT.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.SENDING_DO_NOT_TRACK_SIGNALS.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.BLOCKING_BROWSER_PUSH_API.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.DISABLING_THIRD_PARTY_CACHE.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.BLOCKING_THIRD_PARTY_AUTHORIZATION.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.BLOCKING_FIRST_PARTY_COOKIES.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.BLOCKING_THIRD_PARTY_COOKIES.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.ANTI_DPI.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.NONE.ordinal()] = 14;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.BLOCKING_BROWSER_FLASH.ordinal()] = 15;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            caseByOrdinal[AppliedStealthmodeOptions.BLOCKING_BROWSER_JAVA.ordinal()] = 16;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[q.values().length];

        try {
            caseByOrdinal[q.WebRequest.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }

        try {
            caseByOrdinal[q.TunnelRequest.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError18) {
        }

        try {
            caseByOrdinal[q.Connection.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError19) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[ModifiedContentReason.values().length];

        try {
            caseByOrdinal[ModifiedContentReason.REPLACE_RULE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError20) {
        }

        try {
            caseByOrdinal[ModifiedContentReason.HTML_ELEM_REMOVED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError21) {
        }

        try {
            caseByOrdinal[ModifiedContentReason.COSMETIC_RULE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError22) {
        }

        try {
            caseByOrdinal[ModifiedContentReason.HLS_RULE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError23) {
        }

        try {
            caseByOrdinal[ModifiedContentReason.JSONPRUNE_RULE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError24) {
        }

        try {
            caseByOrdinal[ModifiedContentReason.XMLPRUNE_RULE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError25) {
        }

        try {
            caseByOrdinal[ModifiedContentReason.SERVICE_WORKER_INJECT.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError26) {
        }

        try {
            caseByOrdinal[ModifiedContentReason.NONE.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError27) {
        }

        c = caseByOrdinal;
        caseByOrdinal = new int[ModifiedMetaReason.values().length];

        try {
            caseByOrdinal[ModifiedMetaReason.CSP_RULE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError28) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.COOKIE_RULE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError29) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.STEALTHMODE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError30) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.PARENTAL_CONTROL.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError31) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.REMOVEHEADER_RULE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError32) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.REMOVEPARAM_RULE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError33) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.PERMISSIONS_RULE.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError34) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.REFERRERPOLICY_RULE.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError35) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.URLTRANSFORM_RULE.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError36) {
        }

        try {
            caseByOrdinal[ModifiedMetaReason.NONE.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError37) {
        }

        d = caseByOrdinal;
        caseByOrdinal = new int[DnsBlockingReason.values().length];

        try {
            caseByOrdinal[DnsBlockingReason.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError38) {
        }

        try {
            caseByOrdinal[DnsBlockingReason.MOZILLA_DOH_DETECTION.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError39) {
        }

        try {
            caseByOrdinal[DnsBlockingReason.DDR.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError40) {
        }

        try {
            caseByOrdinal[DnsBlockingReason.IPV6.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError41) {
        }

        try {
            caseByOrdinal[DnsBlockingReason.QUERY_MATCHED_BY_RULE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError42) {
        }

        try {
            caseByOrdinal[DnsBlockingReason.CNAME_MATCHED_BY_RULE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError43) {
        }

        try {
            caseByOrdinal[DnsBlockingReason.IP_MATCHED_BY_RULE.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError44) {
        }

        try {
            caseByOrdinal[DnsBlockingReason.HTTPS_MATCHED_BY_RULE.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError45) {
        }

        e = caseByOrdinal;
        caseByOrdinal = new int[d3.a.values().length];

        try {
            caseByOrdinal[d3.a.OTHER.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError46) {
        }

        try {
            caseByOrdinal[d3.a.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError47) {
        }

        try {
            caseByOrdinal[d3.a.SCRIPT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError48) {
        }

        try {
            caseByOrdinal[d3.a.STYLESHEET.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError49) {
        }

        try {
            caseByOrdinal[d3.a.OBJECT.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError50) {
        }

        try {
            caseByOrdinal[d3.a.XML_HTTP_REQUEST.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError51) {
        }

        try {
            caseByOrdinal[d3.a.MEDIA.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError52) {
        }

        try {
            caseByOrdinal[d3.a.FONT.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError53) {
        }

        try {
            caseByOrdinal[d3.a.DOCUMENT.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError54) {
        }

        try {
            caseByOrdinal[d3.a.WEBSOCKET.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError55) {
        }

        try {
            caseByOrdinal[d3.a.PING.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError56) {
        }

        try {
            caseByOrdinal[d3.a.SUBDOCUMENT.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError57) {
        }

        try {
            caseByOrdinal[d3.a.ANY.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError58) {
        }

        f = caseByOrdinal;
        caseByOrdinal = new int[RequestBlockedReason.values().length];

        try {
            caseByOrdinal[RequestBlockedReason.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError59) {
        }

        try {
            caseByOrdinal[RequestBlockedReason.APP_REJECTED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError60) {
        }

        try {
            caseByOrdinal[RequestBlockedReason.RULE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError61) {
        }

        try {
            caseByOrdinal[RequestBlockedReason.NETWORK_RULE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError62) {
        }

        try {
            caseByOrdinal[RequestBlockedReason.ESTABLISHED_QUIC.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError63) {
        }

        try {
            caseByOrdinal[RequestBlockedReason.HTTP3_DISABLED.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError64) {
        }

        g = caseByOrdinal;
        caseByOrdinal = new int[RequestFailedReason.values().length];

        try {
            caseByOrdinal[RequestFailedReason.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError65) {
        }

        try {
            caseByOrdinal[RequestFailedReason.UNKNOWN_CA.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError66) {
        }

        try {
            caseByOrdinal[RequestFailedReason.CLIENT_CERT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError67) {
        }

        try {
            caseByOrdinal[RequestFailedReason.LOCAL_TLS_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError68) {
        }

        try {
            caseByOrdinal[RequestFailedReason.REMOTE_TLS_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError69) {
        }

        h = caseByOrdinal;
    }
}
