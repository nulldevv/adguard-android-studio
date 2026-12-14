package androidx.core.widget;

/** TextView.kt */
public final class TextViewKt$addTextChangedListener$textWatcher$1 implements android.text.TextWatcher {
    final kotlin.jvm.functions.Function1 $afterTextChanged;
    final B6.p $beforeTextChanged;
    final B6.p $onTextChanged;

    public TextViewKt$addTextChangedListener$textWatcher$1(kotlin.jvm.functions.Function1 function1, B6.p item, B6.p item2) {
        this.$afterTextChanged = function1;
        this.$beforeTextChanged = item;
        this.$onTextChanged = item2;
    }

    public void afterTextChanged(android.text.Editable editable) {
        kotlin.jvm.functions.Function1 function1 = this.$afterTextChanged;
        function1.invoke((Object) editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        B6.p item = this.$beforeTextChanged;
        Integer integer = Integer.valueOf(value);
        Integer integer2 = Integer.valueOf(value2);
        Integer integer3 = Integer.valueOf(value3);
        item.invoke((Object) charSequence, (Object) integer, (Object) integer2, (Object) integer3);
    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        B6.p item = this.$onTextChanged;
        Integer integer = Integer.valueOf(value);
        Integer integer2 = Integer.valueOf(value2);
        Integer integer3 = Integer.valueOf(value3);
        item.invoke((Object) charSequence, (Object) integer, (Object) integer2, (Object) integer3);
    }
}
