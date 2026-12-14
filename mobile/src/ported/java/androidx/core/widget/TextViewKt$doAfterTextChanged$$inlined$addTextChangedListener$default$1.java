package androidx.core.widget;

/** TextView.kt */
public final class TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1 implements android.text.TextWatcher {
    final kotlin.jvm.functions.Function1 $afterTextChanged;

    public TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1(kotlin.jvm.functions.Function1 function1) {
        this.$afterTextChanged = function1;
    }

    public void afterTextChanged(android.text.Editable editable) {
        kotlin.jvm.functions.Function1 function1 = this.$afterTextChanged;
        function1.invoke((Object) editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
