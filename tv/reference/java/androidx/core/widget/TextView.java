package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import p016B6.InterfaceC0122p;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.core.widget.TextViewKt, reason: use source file name */
/* JADX INFO: compiled from: TextView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0007\u001a\u00020\u0006*\u00020\u00002(\b\u0004\u0010\u0005\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a>\u0010\t\u001a\u00020\u0006*\u00020\u00002(\b\u0004\u0010\u0005\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001H\u0086\b¢\u0006\u0004\b\t\u0010\b\u001a,\u0010\f\u001a\u00020\u0006*\u00020\u00002\u0016\b\u0004\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00040\nH\u0086\b¢\u0006\u0004\b\f\u0010\r\u001a\u0080\u0001\u0010\u0011\u001a\u00020\u0006*\u00020\u00002(\b\u0006\u0010\u000e\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012(\b\u0006\u0010\u000f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u0016\b\u0006\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00040\nH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Landroid/widget/TextView;", "Lkotlin/Function4;", "", "", "Lm6/E;", "action", "Landroid/text/TextWatcher;", "doBeforeTextChanged", "(Landroid/widget/TextView;LB6/p;)Landroid/text/TextWatcher;", "doOnTextChanged", "Lkotlin/Function1;", "Landroid/text/Editable;", "doAfterTextChanged", "(Landroid/widget/TextView;Lkotlin/jvm/functions/Function1;)Landroid/text/TextWatcher;", "beforeTextChanged", "onTextChanged", "afterTextChanged", "addTextChangedListener", "(Landroid/widget/TextView;LB6/p;LB6/p;Lkotlin/jvm/functions/Function1;)Landroid/text/TextWatcher;", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class TextView {

    /* JADX INFO: renamed from: androidx.core.widget.TextViewKt$addTextChangedListener$1 */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Lm6/E;", "invoke", "(Ljava/lang/CharSequence;III)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C26631 extends Lambda implements InterfaceC0122p<CharSequence, Integer, Integer, Integer, Unit> {
        public static final C26631 INSTANCE = new C26631();

        public C26631() {
            super(4);
        }

        public final void invoke(CharSequence charSequence, int i9, int i10, int i11) {
        }

        @Override // p016B6.InterfaceC0122p
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.TextViewKt$addTextChangedListener$2 */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Lm6/E;", "invoke", "(Ljava/lang/CharSequence;III)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C26642 extends Lambda implements InterfaceC0122p<CharSequence, Integer, Integer, Integer, Unit> {
        public static final C26642 INSTANCE = new C26642();

        public C26642() {
            super(4);
        }

        public final void invoke(CharSequence charSequence, int i9, int i10, int i11) {
        }

        @Override // p016B6.InterfaceC0122p
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.TextViewKt$addTextChangedListener$3 */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/text/Editable;", "it", "Lm6/E;", "invoke", "(Landroid/text/Editable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C26653 extends Lambda implements Function1<Editable, Unit> {
        public static final C26653 INSTANCE = new C26653();

        public C26653() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Editable editable) {
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Editable editable) {
            invoke2(editable);
            return Unit.f18551a;
        }
    }

    public static final TextWatcher addTextChangedListener(android.widget.TextView textView, InterfaceC0122p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC0122p, InterfaceC0122p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC0122p2, Function1<? super Editable, Unit> function1) {
        TextView2 textView2 = new TextView2(function1, interfaceC0122p, interfaceC0122p2);
        textView.addTextChangedListener(textView2);
        return textView2;
    }

    public static /* synthetic */ TextWatcher addTextChangedListener$default(android.widget.TextView textView, InterfaceC0122p interfaceC0122p, InterfaceC0122p interfaceC0122p2, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            interfaceC0122p = C26631.INSTANCE;
        }
        if ((i9 & 2) != 0) {
            interfaceC0122p2 = C26642.INSTANCE;
        }
        if ((i9 & 4) != 0) {
            function1 = C26653.INSTANCE;
        }
        TextView2 textView2 = new TextView2(function1, interfaceC0122p, interfaceC0122p2);
        textView.addTextChangedListener(textView2);
        return textView2;
    }

    public static final TextWatcher doAfterTextChanged(android.widget.TextView textView, final Function1<? super Editable, Unit> function1) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s9) {
                function1.invoke(s9);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }

    public static final TextWatcher doBeforeTextChanged(android.widget.TextView textView, final InterfaceC0122p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC0122p) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                interfaceC0122p.invoke(text, Integer.valueOf(start), Integer.valueOf(count), Integer.valueOf(after));
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s9) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }

    public static final TextWatcher doOnTextChanged(android.widget.TextView textView, final InterfaceC0122p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC0122p) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                interfaceC0122p.invoke(text, Integer.valueOf(start), Integer.valueOf(before), Integer.valueOf(count));
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s9) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }
}
