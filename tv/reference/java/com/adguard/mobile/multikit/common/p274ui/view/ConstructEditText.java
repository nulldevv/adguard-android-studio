package com.adguard.mobile.multikit.common.p274ui.view;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AttrRes;
import androidx.appcompat.widget.AppCompatEditText;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.C4606R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstructEditText.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010&R\u001c\u0010+\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R(\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010,j\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "Lm6/E;", "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "Landroid/text/TextWatcher;", "watcher", "addTextChangedListener", "(Landroid/text/TextWatcher;)V", "removeTextChangedListener", "a", "", "text", "setTextQuietly", "(Ljava/lang/CharSequence;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "selStart", "selEnd", "onSelectionChanged", "(II)V", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;", "listener", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;)V", "c", "", "e", "Ljava/util/List;", "listeners", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/LinkedHashSet;", "externalTextWatchers", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConstructEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<InterfaceC4310a> listeners;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final LinkedHashSet<TextWatcher> externalTextWatchers;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructEditText$a */
    /* JADX INFO: compiled from: ConstructEditText.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;", "", "", "selStart", "selEnd", "Lm6/E;", "c", "(II)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface InterfaceC4310a {
        /* JADX INFO: renamed from: c */
        void mo12139c(int selStart, int selEnd);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public final void m12136a(TextWatcher watcher) {
        Intrinsics.m19859f(watcher, "watcher");
        super.addTextChangedListener(watcher);
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher watcher) {
        if (watcher == null) {
            return;
        }
        LinkedHashSet<TextWatcher> linkedHashSet = this.externalTextWatchers;
        if (linkedHashSet != null) {
            linkedHashSet.add(watcher);
        }
        super.addTextChangedListener(watcher);
    }

    /* JADX INFO: renamed from: b */
    public final void m12137b(InterfaceC4310a listener) {
        Intrinsics.m19859f(listener, "listener");
        List<InterfaceC4310a> list = this.listeners;
        if (list != null) {
            list.add(listener);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12138c(InterfaceC4310a listener) {
        Intrinsics.m19859f(listener, "listener");
        List<InterfaceC4310a> list = this.listeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        if (container != null) {
            container.remove(getId());
        }
        super.dispatchRestoreInstanceState(container);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.m19859f(outAttrs, "outAttrs");
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        outAttrs.imeOptions |= 33554432;
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int selStart, int selEnd) {
        super.onSelectionChanged(selStart, selEnd);
        List<InterfaceC4310a> list = this.listeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC4310a) it.next()).mo12139c(selStart, selEnd);
            }
        }
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher watcher) {
        if (watcher == null) {
            return;
        }
        LinkedHashSet<TextWatcher> linkedHashSet = this.externalTextWatchers;
        if (linkedHashSet != null) {
            linkedHashSet.remove(watcher);
        }
        super.removeTextChangedListener(watcher);
    }

    public final void setTextQuietly(CharSequence text) {
        List listM21902Z0;
        Intrinsics.m19859f(text, "text");
        LinkedHashSet<TextWatcher> linkedHashSet = this.externalTextWatchers;
        if (linkedHashSet == null || (listM21902Z0 = _Collections.m21902Z0(linkedHashSet)) == null) {
            return;
        }
        Iterator it = listM21902Z0.iterator();
        while (it.hasNext()) {
            removeTextChangedListener((TextWatcher) it.next());
        }
        setText(text);
        Iterator it2 = listM21902Z0.iterator();
        while (it2.hasNext()) {
            addTextChangedListener((TextWatcher) it2.next());
        }
    }

    public /* synthetic */ ConstructEditText(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? C4606R.attr.editTextStyle : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructEditText(Context context, AttributeSet attributeSet, @AttrRes int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        this.listeners = new ArrayList();
        this.externalTextWatchers = new LinkedHashSet<>();
    }
}
