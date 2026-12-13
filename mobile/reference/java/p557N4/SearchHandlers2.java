package p557N4;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.List;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.i, reason: use source file name */
/* JADX INFO: compiled from: SearchHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R'\u0010\u0016\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00130\u00118F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R)\u0010\u001e\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\"\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R)\u0010$\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b#\u0010\u001d¨\u0006%"}, m34209d2 = {"LN4/i;", "LN4/U;", "Landroid/widget/EditText;", "searchView", "<init>", "(Landroid/widget/EditText;)V", "Lkotlin/Function1;", "", "Le7/E;", "filterAction", "j", "(Lkotlin/jvm/functions/Function1;)V", "", "l", "()Ljava/lang/String;", "f", "Landroid/widget/EditText;", "Lkotlin/Function2;", "LN4/S;", "", "m", "()Lkotlin/jvm/functions/Function2;", "filter", "LN4/h;", "n", "()LN4/h;", "placeholder", "", "o", "()Lkotlin/jvm/functions/Function1;", "postProcessing", "LN4/j;", "p", "()LN4/j;", "transform", "k", "beforeStockSaving", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SearchHandlers2 extends SearchHandlers {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final EditText searchView;

    public SearchHandlers2(EditText searchView) {
        Intrinsics3.m34267g(searchView, "searchView");
        this.searchView = searchView;
    }

    /* JADX INFO: renamed from: j */
    public final void m8790j(Function1<? super CharSequence, Unit> filterAction) {
        Intrinsics3.m34267g(filterAction, "filterAction");
        this.searchView.addTextChangedListener(new a(filterAction));
    }

    /* JADX INFO: renamed from: k */
    public final Function1<List<AbstractC1350S<?>>, Unit> m8791k() {
        return m8667c();
    }

    /* JADX INFO: renamed from: l */
    public final String m8792l() {
        Editable text = this.searchView.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final Function2<AbstractC1350S<?>, String, Boolean> m8793m() {
        return m8668d();
    }

    /* JADX INFO: renamed from: n */
    public final PlaceholderHandler2 m8794n() {
        return getPlaceholderHandler();
    }

    /* JADX INFO: renamed from: o */
    public final Function1<List<AbstractC1350S<?>>, Unit> m8795o() {
        return m8670f();
    }

    /* JADX INFO: renamed from: p */
    public final SearchTransformHandlers2 m8796p() {
        return getTransformHandler();
    }

    /* JADX INFO: renamed from: N4.i$a */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011¸\u0006\u0000"}, m34209d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements TextWatcher {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1 f7577e;

        public a(Function1 function1) {
            this.f7577e = function1;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
            this.f7577e.invoke(text);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }
    }
}
