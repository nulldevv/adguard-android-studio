package Q1;

/** R8$$SyntheticClass */
public final class j implements com.google.android.material.tabs.TabLayoutMediator$TabConfigurationStrategy {
    public final com.adguard.android.ui.fragment.assistant.AssistantTabsFragment a;

    public j(com.adguard.android.ui.fragment.assistant.AssistantTabsFragment assistantTabsFragment) {
        this.a = assistantTabsFragment;
    }

    public final void onConfigureTab(com.google.android.material.tabs.TabLayout$Tab tab, int value) {
        com.adguard.android.ui.fragment.assistant.AssistantTabsFragment assistantTabsFragment = this.a;
        com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.x(assistantTabsFragment, tab, value);
    }
}
