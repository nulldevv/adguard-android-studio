package com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$h implements android.text.TextWatcher {
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment e;

    public RecentActivityFragment$h(com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment) {
        this.e = recentActivityFragment;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        if (charSequence == null) {
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.e;
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment.N(recentActivityFragment);
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment2 = this.e;
            V2.l item = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.L(recentActivityFragment2);
            if (charSequence == null) {
                item.m0((String) null);
                return;
            }
            String text = charSequence.toString();
            item.m0(text);
            return;
        }
        boolean flag = N8.o.y(charSequence);
        if (!flag) {
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment3 = this.e;
            String text2 = charSequence.toString();
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment.Q(recentActivityFragment3, text2);
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment4 = this.e;
            V2.l item2 = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.L(recentActivityFragment4);
            if (charSequence == null) {
                item2.m0((String) null);
                return;
            }
            String text3 = charSequence.toString();
            item2.m0(text3);
            return;
        }
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment5 = this.e;
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment.N(recentActivityFragment5);
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment6 = this.e;
        V2.l item3 = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.L(recentActivityFragment6);
        if (charSequence == null) {
            item3.m0((String) null);
            return;
        }
        String text4 = charSequence.toString();
        item3.m0(text4);
    }
}
