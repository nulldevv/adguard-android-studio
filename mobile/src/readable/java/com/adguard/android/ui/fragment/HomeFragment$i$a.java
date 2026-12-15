package com.adguard.android.ui.fragment;

import T0.i$d;
import com.adguard.android.ui.fragment.HomeFragment$l;

/** HomeFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class HomeFragment$i$a {
    private HomeFragment$i$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[HomeFragment$l.values().length];

        try {
            caseByOrdinal[HomeFragment$l.Enabled.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[HomeFragment$l.EnabledTrial.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[HomeFragment$l.Initial.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[HomeFragment$l.Enabling.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[HomeFragment$l.PausedDueToSamsungPay.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[HomeFragment$l.PausedDueToThirdPartyVpn.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[HomeFragment$l.Restarting.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToAdBlockingEnabled.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToAdBlockingDisabled.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToTrackingProtectionEnabled.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToTrackingProtectionDisabled.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToAnnoyanceBlockingEnabled.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToAnnoyanceBlockingDisabled.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToDnsProtectionEnabled.ordinal()] = 14;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToDnsProtectionDisabled.ordinal()] = 15;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToFirewallEnabled.ordinal()] = 16;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        try {
            caseByOrdinal[HomeFragment$l.RestartingDueToFirewallDisabled.ordinal()] = 17;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }

        try {
            caseByOrdinal[HomeFragment$l.PausedTimer.ordinal()] = 18;
        } catch (NoSuchFieldError noSuchFieldError18) {
        }

        try {
            caseByOrdinal[HomeFragment$l.Disabled.ordinal()] = 19;
        } catch (NoSuchFieldError noSuchFieldError19) {
        }

        try {
            caseByOrdinal[HomeFragment$l.Paused.ordinal()] = 20;
        } catch (NoSuchFieldError noSuchFieldError20) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[i$d.values().length];

        try {
            caseByOrdinal[i$d.Stopped.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError21) {
        }

        try {
            caseByOrdinal[i$d.Paused.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError22) {
        }

        try {
            caseByOrdinal[i$d.Starting.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError23) {
        }

        b = caseByOrdinal;
    }
}
