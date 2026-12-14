package v5;

/** EditWrapper.kt */
public final class d$d implements android.text.TextWatcher {
    public final kotlin.jvm.functions.Function1 e;

    public d$d(kotlin.jvm.functions.Function1 function1) {
        this.e = function1;
    }

    public void afterTextChanged(android.text.Editable editable) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        if (editable == null) {
            Boolean item = Boolean.valueOf(true);
            function1.invoke((Object) item);
            return;
        }
        int value = ((CharSequence) editable).length();
        if (value != 0) {
            Boolean item2 = Boolean.valueOf(false);
            function1.invoke((Object) item2);
            return;
        }
        Boolean item3 = Boolean.valueOf(true);
        function1.invoke((Object) item3);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
