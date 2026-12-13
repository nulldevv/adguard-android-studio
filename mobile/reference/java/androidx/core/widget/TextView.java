package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import p323e7.Unit;
import p488t7.InterfaceC10192p;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.core.widget.TextViewKt, reason: use source file name */
/* JADX INFO: compiled from: TextView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0007\u001a\u00020\u0006*\u00020\u00002(\b\u0004\u0010\u0005\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a>\u0010\t\u001a\u00020\u0006*\u00020\u00002(\b\u0004\u0010\u0005\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001H\u0086\b¢\u0006\u0004\b\t\u0010\b\u001a,\u0010\f\u001a\u00020\u0006*\u00020\u00002\u0016\b\u0004\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00040\nH\u0086\b¢\u0006\u0004\b\f\u0010\r\u001a\u0080\u0001\u0010\u0011\u001a\u00020\u0006*\u00020\u00002(\b\u0006\u0010\u000e\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012(\b\u0006\u0010\u000f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u0016\b\u0006\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00040\nH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Landroid/widget/TextView;", "Lkotlin/Function4;", "", "", "Le7/E;", "action", "Landroid/text/TextWatcher;", "doBeforeTextChanged", "(Landroid/widget/TextView;Lt7/p;)Landroid/text/TextWatcher;", "doOnTextChanged", "Lkotlin/Function1;", "Landroid/text/Editable;", "doAfterTextChanged", "(Landroid/widget/TextView;Lkotlin/jvm/functions/Function1;)Landroid/text/TextWatcher;", "beforeTextChanged", "onTextChanged", "afterTextChanged", "addTextChangedListener", "(Landroid/widget/TextView;Lt7/p;Lt7/p;Lkotlin/jvm/functions/Function1;)Landroid/text/TextWatcher;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class TextView {

    /* JADX INFO: renamed from: androidx.core.widget.TextViewKt$addTextChangedListener$1 */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Le7/E;", "invoke", "(Ljava/lang/CharSequence;III)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C33841 extends Lambda implements InterfaceC10192p<CharSequence, Integer, Integer, Integer, Unit> {
        public static final C33841 INSTANCE = new C33841();

        public C33841() {
            super(4);
        }

        public final void invoke(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // p488t7.InterfaceC10192p
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.TextViewKt$addTextChangedListener$2 */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Le7/E;", "invoke", "(Ljava/lang/CharSequence;III)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C33852 extends Lambda implements InterfaceC10192p<CharSequence, Integer, Integer, Integer, Unit> {
        public static final C33852 INSTANCE = new C33852();

        public C33852() {
            super(4);
        }

        public final void invoke(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // p488t7.InterfaceC10192p
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.TextViewKt$addTextChangedListener$3 */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/text/Editable;", "it", "Le7/E;", "invoke", "(Landroid/text/Editable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C33863 extends Lambda implements Function1<Editable, Unit> {
        public static final C33863 INSTANCE = new C33863();

        public C33863() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Editable editable) {
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Editable editable) {
            invoke2(editable);
            return Unit.f31232a;
        }
    }

    public static final TextWatcher addTextChangedListener(android.widget.TextView textView, InterfaceC10192p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC10192p, InterfaceC10192p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC10192p2, Function1<? super Editable, Unit> function1) {
        TextView2 textView2 = new TextView2(function1, interfaceC10192p, interfaceC10192p2);
        textView.addTextChangedListener(textView2);
        return textView2;
    }

    public static /* synthetic */ TextWatcher addTextChangedListener$default(android.widget.TextView textView, InterfaceC10192p interfaceC10192p, InterfaceC10192p interfaceC10192p2, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC10192p = C33841.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            interfaceC10192p2 = C33852.INSTANCE;
        }
        if ((i10 & 4) != 0) {
            function1 = C33863.INSTANCE;
        }
        TextView2 textView2 = new TextView2(function1, interfaceC10192p, interfaceC10192p2);
        textView.addTextChangedListener(textView2);
        return textView2;
    }

    public static final TextWatcher doAfterTextChanged(android.widget.TextView textView, final Function1<? super Editable, Unit> function1) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
                function1.invoke(s10);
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

    public static final TextWatcher doBeforeTextChanged(android.widget.TextView textView, final InterfaceC10192p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC10192p) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                interfaceC10192p.invoke(text, Integer.valueOf(start), Integer.valueOf(count), Integer.valueOf(after));
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }

    public static final TextWatcher doOnTextChanged(android.widget.TextView textView, final InterfaceC10192p<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> interfaceC10192p) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                interfaceC10192p.invoke(text, Integer.valueOf(start), Integer.valueOf(before), Integer.valueOf(count));
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }
}
