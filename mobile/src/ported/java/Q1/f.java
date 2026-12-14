package Q1;

/** R8$$SyntheticClass */
public final class f implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment e;
    public final String i;
    public final com.adguard.android.ui.activity.MainActivity$b j;

    public f(com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment assistantAppActionsFragment, String text, com.adguard.android.ui.activity.MainActivity$b item) {
        this.e = assistantAppActionsFragment;
        this.i = text;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment assistantAppActionsFragment = this.e;
        String text = this.i;
        com.adguard.android.ui.activity.MainActivity$b item = this.j;
        com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$f$a.a(assistantAppActionsFragment, text, item, view);
    }
}
