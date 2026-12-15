package b2;

import com.adguard.dnslibs.proxy.DnsStamp.ProtoType;

/** TvDnsProtectionViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class v$d$a {
    private v$d$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[ProtoType.values().length];

        try {
            caseByOrdinal[ProtoType.PLAIN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[ProtoType.DNSCRYPT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[ProtoType.DOH.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[ProtoType.TLS.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[ProtoType.DOQ.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
    }
}
