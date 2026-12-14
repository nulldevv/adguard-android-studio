package Q1;

/** R8$$SyntheticClass */
public final class e implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment e;
    public final String i;
    public final com.adguard.android.ui.activity.MainActivity$b j;

    public e(com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment assistantAppActionsFragment, String text, com.adguard.android.ui.activity.MainActivity$b item) {
        this.e = assistantAppActionsFragment;
        this.i = text;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment assistantAppActionsFragment = this.e;
        String text = this.i;
        com.adguard.android.ui.activity.MainActivity$b item = this.j;
        com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$e$a.a(assistantAppActionsFragment, text, item, view);
    }
}
