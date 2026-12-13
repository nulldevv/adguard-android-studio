package com.adguard.mobile.multikit.common.p300ui.view;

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
import com.google.android.material.C7204R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: ConstructEditText.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\"R\u001c\u0010'\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R(\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "Le7/E;", "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "Landroid/text/TextWatcher;", "watcher", "addTextChangedListener", "(Landroid/text/TextWatcher;)V", "removeTextChangedListener", "a", "", "text", "setTextQuietly", "(Ljava/lang/CharSequence;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "selStart", "selEnd", "onSelectionChanged", "(II)V", "", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;", "e", "Ljava/util/List;", "listeners", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/LinkedHashSet;", "externalTextWatchers", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<InterfaceC6922a> listeners;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final LinkedHashSet<TextWatcher> externalTextWatchers;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructEditText$a */
    /* JADX INFO: compiled from: ConstructEditText.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;", "", "", "selStart", "selEnd", "Le7/E;", "a", "(II)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC6922a {
        /* JADX INFO: renamed from: a */
        void m24180a(int selStart, int selEnd);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public final void m24179a(TextWatcher watcher) {
        Intrinsics3.m34267g(watcher, "watcher");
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

    @Override // android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        if (container != null) {
            container.remove(getId());
        }
        super.dispatchRestoreInstanceState(container);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics3.m34267g(outAttrs, "outAttrs");
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        outAttrs.imeOptions |= 33554432;
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int selStart, int selEnd) {
        super.onSelectionChanged(selStart, selEnd);
        List<InterfaceC6922a> list = this.listeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC6922a) it.next()).m24180a(selStart, selEnd);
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
        List listM28194Z0;
        Intrinsics3.m34267g(text, "text");
        LinkedHashSet<TextWatcher> linkedHashSet = this.externalTextWatchers;
        if (linkedHashSet == null || (listM28194Z0 = _Collections.m28194Z0(linkedHashSet)) == null) {
            return;
        }
        Iterator it = listM28194Z0.iterator();
        while (it.hasNext()) {
            removeTextChangedListener((TextWatcher) it.next());
        }
        setText(text);
        Iterator it2 = listM28194Z0.iterator();
        while (it2.hasNext()) {
            addTextChangedListener((TextWatcher) it2.next());
        }
    }

    public /* synthetic */ ConstructEditText(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C7204R.attr.editTextStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructEditText(Context context, AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.listeners = new ArrayList();
        this.externalTextWatchers = new LinkedHashSet<>();
    }
}
