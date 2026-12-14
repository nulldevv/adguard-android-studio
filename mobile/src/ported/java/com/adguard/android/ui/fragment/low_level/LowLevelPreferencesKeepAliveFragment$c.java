package com.adguard.android.ui.fragment.low_level;

/** InputExtensions.kt */
public final class LowLevelPreferencesKeepAliveFragment$c implements android.text.TextWatcher {
    public final kotlin.jvm.functions.Function1 e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT i;

    public LowLevelPreferencesKeepAliveFragment$c(kotlin.jvm.functions.Function1 function1, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        this.e = function1;
        this.i = constructLEIT;
    }

    public void afterTextChanged(android.text.Editable editable) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.i;
        kotlin.jvm.internal.p.d((Object) constructLEIT);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.i;
        function1.invoke((Object) constructLEIT2);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
