package g2;

/** InputExtensions.kt */
public final class b$f$d$a implements android.text.TextWatcher {
    public final kotlin.jvm.internal.G e;

    public b$f$d$a(kotlin.jvm.internal.G item) {
        this.e = item;
    }

    public void afterTextChanged(android.text.Editable editable) {
        kotlin.jvm.internal.G item = this.e;
        if (editable == null) {
            item.e = "";
            return;
        }
        String text = editable.toString();
        if (text != null) {
            item.e = text;
            return;
        }
        item.e = "";
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
