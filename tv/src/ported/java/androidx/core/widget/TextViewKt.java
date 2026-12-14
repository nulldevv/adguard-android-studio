package androidx.core.widget;

/** TextView.kt */
public final class TextViewKt {
    private TextViewKt() {}

    public static final android.text.TextWatcher addTextChangedListener(android.widget.TextView textView, B6.p item, B6.p item2, kotlin.jvm.functions.Function1 function1) {
        androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item3 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1(function1, item, item2);
        textView.addTextChangedListener((android.text.TextWatcher) item3);
        return item3;
    }

    public static android.text.TextWatcher addTextChangedListener$default(android.widget.TextView textView, B6.p item, B6.p item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                int value4 = (value & 4);
                if (value4 == 0) {
                    androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item3 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1(function1, item, item2);
                    textView.addTextChangedListener((android.text.TextWatcher) item3);
                    return item3;
                }
                androidx.core.widget.TextViewKt$addTextChangedListener$3 item4 = androidx.core.widget.TextViewKt$addTextChangedListener$3.INSTANCE;
                androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item5 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1((kotlin.jvm.functions.Function1) item4, item, item2);
                textView.addTextChangedListener((android.text.TextWatcher) item5);
                return item5;
            }
            androidx.core.widget.TextViewKt$addTextChangedListener$2 item6 = androidx.core.widget.TextViewKt$addTextChangedListener$2.INSTANCE;
            int value5 = (value & 4);
            if (value5 == 0) {
                androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item7 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1(function1, item, (B6.p) item6);
                textView.addTextChangedListener((android.text.TextWatcher) item7);
                return item7;
            }
            androidx.core.widget.TextViewKt$addTextChangedListener$3 item8 = androidx.core.widget.TextViewKt$addTextChangedListener$3.INSTANCE;
            androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item9 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1((kotlin.jvm.functions.Function1) item8, item, (B6.p) item6);
            textView.addTextChangedListener((android.text.TextWatcher) item9);
            return item9;
        }
        androidx.core.widget.TextViewKt$addTextChangedListener$1 item10 = androidx.core.widget.TextViewKt$addTextChangedListener$1.INSTANCE;
        int value6 = (value & 2);
        if (value6 == 0) {
            int value7 = (value & 4);
            if (value7 == 0) {
                androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item11 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1(function1, (B6.p) item10, item2);
                textView.addTextChangedListener((android.text.TextWatcher) item11);
                return item11;
            }
            androidx.core.widget.TextViewKt$addTextChangedListener$3 item12 = androidx.core.widget.TextViewKt$addTextChangedListener$3.INSTANCE;
            androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item13 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1((kotlin.jvm.functions.Function1) item12, (B6.p) item10, item2);
            textView.addTextChangedListener((android.text.TextWatcher) item13);
            return item13;
        }
        androidx.core.widget.TextViewKt$addTextChangedListener$2 item14 = androidx.core.widget.TextViewKt$addTextChangedListener$2.INSTANCE;
        int value8 = (value & 4);
        if (value8 == 0) {
            androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item15 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1(function1, (B6.p) item10, (B6.p) item14);
            textView.addTextChangedListener((android.text.TextWatcher) item15);
            return item15;
        }
        androidx.core.widget.TextViewKt$addTextChangedListener$3 item16 = androidx.core.widget.TextViewKt$addTextChangedListener$3.INSTANCE;
        androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1 item17 = new androidx.core.widget.TextViewKt$addTextChangedListener$textWatcher$1((kotlin.jvm.functions.Function1) item16, (B6.p) item10, (B6.p) item14);
        textView.addTextChangedListener((android.text.TextWatcher) item17);
        return item17;
    }

    public static final android.text.TextWatcher doAfterTextChanged(android.widget.TextView textView, kotlin.jvm.functions.Function1 function1) {
        androidx.core.widget.TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1 item = new androidx.core.widget.TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1(function1);
        textView.addTextChangedListener((android.text.TextWatcher) item);
        return item;
    }

    public static final android.text.TextWatcher doBeforeTextChanged(android.widget.TextView textView, B6.p item) {
        androidx.core.widget.TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1 item2 = new androidx.core.widget.TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1(item);
        textView.addTextChangedListener((android.text.TextWatcher) item2);
        return item2;
    }

    public static final android.text.TextWatcher doOnTextChanged(android.widget.TextView textView, B6.p item) {
        androidx.core.widget.TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1 item2 = new androidx.core.widget.TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1(item);
        textView.addTextChangedListener((android.text.TextWatcher) item2);
        return item2;
    }
}
