package Q1;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment e;
    public final int i;
    public final com.adguard.android.ui.activity.MainActivity$b j;

    public d(com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment assistantAppActionsFragment, int value, com.adguard.android.ui.activity.MainActivity$b item) {
        this.e = assistantAppActionsFragment;
        this.i = value;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment assistantAppActionsFragment = this.e;
        int value = this.i;
        com.adguard.android.ui.activity.MainActivity$b item = this.j;
        com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a.a(assistantAppActionsFragment, value, item, view);
    }
}
