package N4;

/** TextView.kt */
public final class i$a implements android.text.TextWatcher {
    public final kotlin.jvm.functions.Function1 e;

    public i$a(kotlin.jvm.functions.Function1 function1) {
        this.e = function1;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        function1.invoke((Object) charSequence);
    }
}
