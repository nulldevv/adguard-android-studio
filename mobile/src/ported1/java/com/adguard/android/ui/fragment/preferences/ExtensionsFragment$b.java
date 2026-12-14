package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$b extends N4.y {
    public final kotlin.jvm.functions.Function1 g;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d h;

    public ExtensionsFragment$b(String title, kotlin.jvm.functions.Function1 isSelected, com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d type, kotlin.jvm.functions.Function1 onSelection) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b$a(title, isSelected, type, onSelection), (t7.a) null, (kotlin.jvm.functions.Function1) null, (kotlin.jvm.functions.Function1) null, false, 30, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) title, "title");
        kotlin.jvm.internal.p.g((Object) isSelected, "isSelected");
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) onSelection, "onSelection");
        this.g = isSelected;
        this.h = type;
    }
}
