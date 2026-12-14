package Q1;

/** R8$$SyntheticClass */
public final class o implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment e;
    public final String i;
    public final String j;
    public final com.adguard.android.ui.activity.MainActivity$b k;

    public o(com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String text, String text2, com.adguard.android.ui.activity.MainActivity$b item) {
        this.e = assistantWebsiteActionsFragment;
        this.i = text;
        this.j = text2;
        this.k = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.e;
        String text = this.i;
        String text2 = this.j;
        com.adguard.android.ui.activity.MainActivity$b item = this.k;
        com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a.a(assistantWebsiteActionsFragment, text, text2, item, view);
    }
}
