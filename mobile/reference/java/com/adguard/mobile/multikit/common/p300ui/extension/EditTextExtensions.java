package com.adguard.mobile.multikit.common.p300ui.extension;

import android.text.Editable;
import android.widget.EditText;
import p139N8.Strings2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.h, reason: use source file name */
/* JADX INFO: compiled from: EditTextExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Landroid/widget/EditText;", "", "a", "(Landroid/widget/EditText;)Z", "", "b", "(Landroid/widget/EditText;)Ljava/lang/CharSequence;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class EditTextExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m23990a(EditText editText) {
        Intrinsics3.m34267g(editText, "<this>");
        boolean z9 = editText.getText().toString().length() > 0;
        if (z9) {
            editText.getText().clear();
            editText.clearFocus();
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public static final CharSequence m23991b(EditText editText) {
        Intrinsics3.m34267g(editText, "<this>");
        try {
            Editable text = editText.getText();
            if (text != null) {
                return Strings2.m9045c1(text);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
