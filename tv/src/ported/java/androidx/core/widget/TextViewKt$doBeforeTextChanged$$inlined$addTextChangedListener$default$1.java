package androidx.core.widget;

/** TextView.kt */
public final class TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1 implements android.text.TextWatcher {
    final B6.p $beforeTextChanged;

    public TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1(B6.p item) {
        this.$beforeTextChanged = item;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        B6.p item = this.$beforeTextChanged;
        Integer integer = Integer.valueOf(value);
        Integer integer2 = Integer.valueOf(value2);
        Integer integer3 = Integer.valueOf(value3);
        item.invoke((Object) charSequence, (Object) integer, (Object) integer2, (Object) integer3);
    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
