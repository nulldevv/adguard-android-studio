package Q1;

/** R8$$SyntheticClass */
public final class m implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment e;
    public final String i;
    public final com.adguard.android.ui.activity.MainActivity$b j;

    public m(com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String text, com.adguard.android.ui.activity.MainActivity$b item) {
        this.e = assistantWebsiteActionsFragment;
        this.i = text;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.e;
        String text = this.i;
        com.adguard.android.ui.activity.MainActivity$b item = this.j;
        com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$c$a.a(assistantWebsiteActionsFragment, text, item, view);
    }
}
