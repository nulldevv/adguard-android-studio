package com.adguard.android.ui.fragment.assistant;

/** AssistantTabsFragment.kt */
public final class AssistantTabsFragment$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public AssistantTabsFragment$e(Object object) {
        super(1, object, com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.class, "resolveMode", "resolveMode(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", 0);
    }

    public final com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.fragment.assistant.AssistantTabsFragment assistantTabsFragment = (com.adguard.android.ui.fragment.assistant.AssistantTabsFragment) object;
        return com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.z(assistantTabsFragment, value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode mode = this.b(value);
        return mode;
    }
}
