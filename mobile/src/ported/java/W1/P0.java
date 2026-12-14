package W1;

/** R8$$SyntheticClass */
public final class P0 implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.preferences.FeedbackFragment e;
    public final com.adguard.android.management.SupportManager$FeedbackType i;

    public P0(com.adguard.android.ui.fragment.preferences.FeedbackFragment feedbackFragment, com.adguard.android.management.SupportManager$FeedbackType feedbackType) {
        this.e = feedbackFragment;
        this.i = feedbackType;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.FeedbackFragment feedbackFragment = this.e;
        com.adguard.android.management.SupportManager$FeedbackType feedbackType = this.i;
        com.adguard.android.ui.fragment.preferences.FeedbackFragment.B(feedbackFragment, feedbackType, view);
    }
}
