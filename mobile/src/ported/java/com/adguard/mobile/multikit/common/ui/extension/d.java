package com.adguard.mobile.multikit.common.ui.extension;

/** CompoundButtonExtensions.kt */
public final class d {
    private d() {}

    public static void a(android.widget.CompoundButton compoundButton, boolean flag, boolean flag2, android.widget.CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        com.adguard.mobile.multikit.common.ui.extension.d.d(compoundButton, flag, flag2, onCheckedChangeListener);
    }

    public static final void b(android.widget.CompoundButton compoundButton, boolean flag, boolean flag2, android.widget.CompoundButton.OnCheckedChangeListener listener) {
        kotlin.jvm.internal.p.g((Object) compoundButton, "<this>");
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        compoundButton.setOnCheckedChangeListener((android.widget.CompoundButton.OnCheckedChangeListener) null);
        com.adguard.mobile.multikit.common.ui.extension.c item = new com.adguard.mobile.multikit.common.ui.extension.c(compoundButton, flag, flag2, listener);
        ((android.view.View) compoundButton).post((Runnable) item);
    }

    public static void c(android.widget.CompoundButton compoundButton, boolean flag, boolean flag2, android.widget.CompoundButton.OnCheckedChangeListener onCheckedChangeListener, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            com.adguard.mobile.multikit.common.ui.extension.d.b(compoundButton, flag, flag2, onCheckedChangeListener);
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.d.b(compoundButton, flag, true, onCheckedChangeListener);
    }

    public static final void d(android.widget.CompoundButton compoundButton, boolean flag, boolean flag2, android.widget.CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        kotlin.jvm.internal.p.g((Object) compoundButton, "$this_setCheckedQuietly");
        kotlin.jvm.internal.p.g((Object) onCheckedChangeListener, "$listener");
        compoundButton.setChecked(flag);
        if (!flag2) {
            compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
            return;
        }
        compoundButton.jumpDrawablesToCurrentState();
        compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
    }
}
