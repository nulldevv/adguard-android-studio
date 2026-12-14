package com.adguard.android.ui.fragment.preferences;

/** InputExtensions.kt */
public final class FeedbackFragment$h implements android.text.TextWatcher {
    public final com.adguard.android.ui.fragment.preferences.FeedbackFragment e;

    public FeedbackFragment$h(com.adguard.android.ui.fragment.preferences.FeedbackFragment feedbackFragment) {
        this.e = feedbackFragment;
    }

    public void afterTextChanged(android.text.Editable editable) {
        com.adguard.android.ui.fragment.preferences.FeedbackFragment feedbackFragment = this.e;
        com.adguard.android.management.SupportManager supportManager = com.adguard.android.ui.fragment.preferences.FeedbackFragment.F(feedbackFragment);
        String text = String.valueOf((Object) editable);
        supportManager.m(text);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
