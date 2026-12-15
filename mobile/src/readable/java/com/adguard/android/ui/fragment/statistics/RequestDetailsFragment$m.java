package com.adguard.android.ui.fragment.statistics;

import T2.k;
import com.adguard.corelibs.proxy.RequestStatus;

/** RequestDetailsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class RequestDetailsFragment$m {
    private RequestDetailsFragment$m() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[RequestStatus.values().length];

        try {
            caseByOrdinal[RequestStatus.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[RequestStatus.MODIFIED_META.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[RequestStatus.MODIFIED_CONTENT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[RequestStatus.ALLOWED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[RequestStatus.BLOCKED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[RequestStatus.FAILED.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[k.values().length];

        try {
            caseByOrdinal[k.Whitelist.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[k.Block.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        b = caseByOrdinal;
    }
}
