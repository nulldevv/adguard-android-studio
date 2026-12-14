package com.adguard.android.ui.fragment.assistant;

/** AssistantTabsFragment.kt */
public final class AssistantTabsFragment$b extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final java.io.Serializable a;
    public final kotlin.jvm.functions.Function1 b;

    public AssistantTabsFragment$b(java.io.Serializable serializable, androidx.fragment.app.Fragment fragment, kotlin.jvm.functions.Function1 resolveMode) {
        super(fragment);
        kotlin.jvm.internal.p.g((Object) fragment, "fragment");
        kotlin.jvm.internal.p.g((Object) resolveMode, "resolveMode");
        this.a = serializable;
        this.b = resolveMode;
    }

    public androidx.fragment.app.Fragment createFragment(int value) {
        kotlin.jvm.functions.Function1 function1 = this.b;
        Integer integer = Integer.valueOf(value);
        Object object = function1.invoke((Object) integer);
        com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode mode = (com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) object;
        int[] array = com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$b$a.a;
        int value2 = ((Enum) mode).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            Q1.h item = new Q1.h();
            android.os.Bundle bundle = new android.os.Bundle();
            java.io.Serializable serializable = this.a;
            bundle.putSerializable("navigate strategy", serializable);
            ((androidx.fragment.app.Fragment) item).setArguments(bundle);
            return item;
        }
        if (value3 != 2) {
            e7.l item2 = new e7.l();
            throw item2;
        }
        Q1.p item3 = new Q1.p();
        android.os.Bundle bundle2 = new android.os.Bundle();
        java.io.Serializable serializable2 = this.a;
        bundle2.putSerializable("navigate strategy", serializable2);
        ((androidx.fragment.app.Fragment) item3).setArguments(bundle2);
        return item3;
    }

    public int getItemCount() {
        m7.a item = com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.getEntries();
        return ((java.util.List) item).size();
    }
}
