package w2;

/** InputExtensions.kt */
public final class i$a$b$b$b implements android.text.TextWatcher {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.mobile.multikit.common.ui.view.ConstructButton i;

    public i$a$b$b$b(kotlin.jvm.internal.G item, com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton) {
        this.e = item;
        this.i = constructButton;
    }

    public void afterTextChanged(android.text.Editable editable) {
        kotlin.jvm.internal.G item = this.e;
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton = this.i;
            if (constructButton == null) {
                return;
            }
            constructButton.setEnabled(true);
            return;
        }
        constructLEIT.v();
        com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton2 = this.i;
        if (constructButton2 == null) {
            return;
        }
        constructButton2.setEnabled(true);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
