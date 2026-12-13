package p073H2;

import android.content.res.ColorStateList;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.Px;
import p315e.C7990f;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H2.b, reason: use source file name */
/* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b#\u0010\"¨\u0006$"}, m34209d2 = {"LH2/b;", "LH2/l;", "", "Landroid/content/res/ColorStateList;", "titleColor", "summaryColor", "", "titleTextSize", "summaryTextSize", "", "summaryMarginTop", "", "titleAllCaps", "summaryAllCaps", "", "titleText", "summaryText", "disabledTitleTextColor", "disabledSummaryTextColor", "Lkotlin/Function1;", "Landroid/widget/TextView;", "findTextViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "title", "Le7/E;", "p", "(Ljava/lang/CharSequence;)V", "summary", "n", "enabled", "q", "(Ljava/lang/Boolean;)V", "o", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MiddleTextBlockWrapper extends TextBlockWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiddleTextBlockWrapper(ColorStateList colorStateList, ColorStateList colorStateList2, @Px float f10, @Px float f11, @DimenRes int i10, boolean z9, boolean z10, CharSequence charSequence, CharSequence charSequence2, ColorStateList colorStateList3, ColorStateList colorStateList4, Function1<? super Integer, ? extends TextView> findTextViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        super(C7990f.f27677K6, C7990f.f27655I6, colorStateList, colorStateList2, f10, f11, i10, z9, z10, charSequence, charSequence2, colorStateList3, colorStateList4, findTextViewById, getParentEnabled);
        Intrinsics3.m34267g(findTextViewById, "findTextViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
    }

    /* JADX INFO: renamed from: n */
    public void m4265n(CharSequence summary) {
        Intrinsics3.m34267g(summary, "summary");
        m4310i(summary);
    }

    /* JADX INFO: renamed from: o */
    public void m4266o(Boolean enabled) {
        m4311j(enabled);
    }

    /* JADX INFO: renamed from: p */
    public void m4267p(CharSequence title) {
        Intrinsics3.m34267g(title, "title");
        m4312k(title);
    }

    /* JADX INFO: renamed from: q */
    public void m4268q(Boolean enabled) {
        m4313l(enabled);
    }
}
