package com.adguard.android.ui.fragment.assistant;
import e7.E;
import e.f;

/** AssistantTabsFragment.kt */
public final class AssistantTabsFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.assistant.AssistantTabsFragment e;
    public final com.google.android.material.tabs.TabLayout i;

    public AssistantTabsFragment$d(com.adguard.android.ui.fragment.assistant.AssistantTabsFragment assistantTabsFragment, com.google.android.material.tabs.TabLayout tabLayout) {
        super(1);
        this.e = assistantTabsFragment;
        this.i = tabLayout;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof androidx.constraintlayout.widget.ConstraintLayout;
        if (!flag) {
            if (0 == 0) {
                return;
            }
            com.adguard.android.ui.fragment.assistant.AssistantTabsFragment assistantTabsFragment = this.e;
            com.google.android.material.tabs.TabLayout tabLayout = this.i;
            androidx.constraintlayout.widget.ConstraintSet constraintSet = new androidx.constraintlayout.widget.ConstraintSet();
            constraintSet.clone((androidx.constraintlayout.widget.ConstraintLayout) null);
            int value = f.T9;
            kotlin.jvm.internal.p.d((Object) tabLayout);
            int value2 = com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.y(assistantTabsFragment, tabLayout, 0.7d);
            constraintSet.constrainMaxHeight(value, value2);
            int value3 = f.T9;
            int value4 = com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.y(assistantTabsFragment, tabLayout, 0.7d);
            constraintSet.constrainMinHeight(value3, value4);
            constraintSet.applyTo((androidx.constraintlayout.widget.ConstraintLayout) null);
            return;
        }
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = (androidx.constraintlayout.widget.ConstraintLayout) it;
        if (constraintLayout == null) {
            return;
        }
        com.adguard.android.ui.fragment.assistant.AssistantTabsFragment assistantTabsFragment2 = this.e;
        com.google.android.material.tabs.TabLayout tabLayout2 = this.i;
        androidx.constraintlayout.widget.ConstraintSet constraintSet2 = new androidx.constraintlayout.widget.ConstraintSet();
        constraintSet2.clone(constraintLayout);
        int value5 = f.T9;
        kotlin.jvm.internal.p.d((Object) tabLayout2);
        int value6 = com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.y(assistantTabsFragment2, tabLayout2, 0.7d);
        constraintSet2.constrainMaxHeight(value5, value6);
        int value7 = f.T9;
        int value8 = com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.y(assistantTabsFragment2, tabLayout2, 0.7d);
        constraintSet2.constrainMinHeight(value7, value8);
        constraintSet2.applyTo(constraintLayout);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        E item = E.a;
        return item;
    }
}
