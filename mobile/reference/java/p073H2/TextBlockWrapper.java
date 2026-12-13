package p073H2;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p225W4.ApplyConfigExtensions;
import p225W4.FontStyleExtensions;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H2.l, reason: use source file name */
/* JADX INFO: compiled from: TextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\b&\u0018\u00002\u00020\u0001B©\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001c0\u0014¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0004¢\u0006\u0004\b#\u0010\u001eJ\u0019\u0010$\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0004¢\u0006\u0004\b$\u0010\u001eJ\u0017\u0010%\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u000fH\u0004¢\u0006\u0004\b'\u0010&J%\u0010(\u001a\u00020\u001c2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0002¢\u0006\u0004\b(\u0010!J%\u0010)\u001a\u00020\u001c2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0002¢\u0006\u0004\b)\u0010!J#\u0010*\u001a\u00020\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001c0\u0014H\u0002¢\u0006\u0004\b*\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010.R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010/R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00102R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00103R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00103R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010.R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0018\u0010=\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<¨\u0006A"}, m34209d2 = {"LH2/l;", "", "", "titleId", "summaryId", "Landroid/content/res/ColorStateList;", "titleColor", "summaryColor", "", "titleTextSize", "summaryTextSize", "summaryMarginTop", "", "titleAllCaps", "summaryAllCaps", "", "titleText", "summaryText", "unselectedTitleTextColor", "unselectedSummaryTextColor", "Lkotlin/Function1;", "Landroid/widget/TextView;", "findTextViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(IILandroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "selected", "Le7/E;", "m", "(Ljava/lang/Boolean;)V", "listener", "f", "(Lkotlin/jvm/functions/Function1;)V", "enabled", "l", "j", "k", "(Ljava/lang/CharSequence;)V", IntegerTokenConverter.CONVERTER_KEY, "e", DateTokenConverter.CONVERTER_KEY, "c", "a", "I", "b", "Landroid/content/res/ColorStateList;", "F", "g", "h", "Z", "Ljava/lang/CharSequence;", "n", "Lt7/a;", "o", "Landroid/widget/TextView;", "titleTextView", "p", "summaryTextView", "q", "Ljava/lang/Boolean;", "titleViewCustomEnabled", "r", "summaryViewCustomEnabled", "s", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class TextBlockWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int titleId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int summaryId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ColorStateList titleColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ColorStateList summaryColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float titleTextSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final float summaryTextSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int summaryMarginTop;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean titleAllCaps;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final boolean summaryAllCaps;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public CharSequence titleText;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public CharSequence summaryText;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ColorStateList unselectedTitleTextColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ColorStateList unselectedSummaryTextColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TextView titleTextView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TextView summaryTextView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Boolean titleViewCustomEnabled;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Boolean summaryViewCustomEnabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Boolean selected;

    public TextBlockWrapper(@IdRes int i10, @IdRes int i11, ColorStateList colorStateList, ColorStateList colorStateList2, @Px float f10, @Px float f11, @DimenRes int i12, boolean z9, boolean z10, CharSequence charSequence, CharSequence charSequence2, ColorStateList colorStateList3, ColorStateList colorStateList4, Function1<? super Integer, ? extends TextView> findTextViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        Intrinsics3.m34267g(findTextViewById, "findTextViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.titleId = i10;
        this.summaryId = i11;
        this.titleColor = colorStateList;
        this.summaryColor = colorStateList2;
        this.titleTextSize = f10;
        this.summaryTextSize = f11;
        this.summaryMarginTop = i12;
        this.titleAllCaps = z9;
        this.summaryAllCaps = z10;
        this.titleText = charSequence;
        this.summaryText = charSequence2;
        this.unselectedTitleTextColor = colorStateList3;
        this.unselectedSummaryTextColor = colorStateList4;
        this.getParentEnabled = getParentEnabled;
        m4308e(findTextViewById);
        m4307d(findTextViewById);
    }

    /* JADX INFO: renamed from: g */
    public static final void m4304g(TextBlockWrapper this$0, Function1 listener, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(listener, "$listener");
        this$0.m4306c(listener);
    }

    /* JADX INFO: renamed from: h */
    public static final void m4305h(TextBlockWrapper this$0, Function1 listener, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(listener, "$listener");
        this$0.m4306c(listener);
    }

    /* JADX INFO: renamed from: c */
    public final void m4306c(Function1<? super Boolean, Unit> listener) {
        Boolean bool = this.selected;
        if (bool != null) {
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics3.m34262b(bool, bool2)) {
                if (Intrinsics3.m34262b(this.selected, Boolean.TRUE)) {
                    this.selected = null;
                    listener.invoke(bool2);
                    return;
                }
                return;
            }
        }
        Boolean bool3 = Boolean.TRUE;
        this.selected = bool3;
        listener.invoke(bool3);
    }

    /* JADX INFO: renamed from: d */
    public final void m4307d(Function1<? super Integer, ? extends TextView> findTextViewById) {
        TextView textViewInvoke = findTextViewById.invoke(Integer.valueOf(this.summaryId));
        if (textViewInvoke != null) {
            FontStyleExtensions.m12997b(textViewInvoke, 0, this.summaryColor, this.summaryTextSize, this.summaryAllCaps, 1, null);
            ApplyConfigExtensions.m12976e(textViewInvoke, 0, this.summaryMarginTop, 0, 0, 0, 0, 0, 0, 253, null);
        } else {
            textViewInvoke = null;
        }
        this.summaryTextView = textViewInvoke;
        CharSequence charSequence = this.summaryText;
        if (charSequence != null) {
            m4310i(charSequence);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4308e(Function1<? super Integer, ? extends TextView> findTextViewById) {
        TextView textViewInvoke = findTextViewById.invoke(Integer.valueOf(this.titleId));
        if (textViewInvoke != null) {
            FontStyleExtensions.m12997b(textViewInvoke, 0, this.titleColor, this.titleTextSize, this.titleAllCaps, 1, null);
        } else {
            textViewInvoke = null;
        }
        this.titleTextView = textViewInvoke;
        CharSequence charSequence = this.titleText;
        if (charSequence != null) {
            m4312k(charSequence);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4309f(final Function1<? super Boolean, Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: H2.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextBlockWrapper.m4304g(this.f3117e, listener, view);
                }
            });
        }
        TextView textView2 = this.summaryTextView;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: H2.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextBlockWrapper.m4305h(this.f3119e, listener, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4310i(CharSequence summaryText) {
        Intrinsics3.m34267g(summaryText, "summaryText");
        TextView textView = this.summaryTextView;
        if (textView == null) {
            return;
        }
        textView.setText(summaryText);
    }

    /* JADX INFO: renamed from: j */
    public final void m4311j(Boolean enabled) {
        this.summaryViewCustomEnabled = enabled;
        TextView textView = this.summaryTextView;
        if (textView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        textView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: k */
    public final void m4312k(CharSequence titleText) {
        Intrinsics3.m34267g(titleText, "titleText");
        TextView textView = this.titleTextView;
        if (textView == null) {
            return;
        }
        textView.setText(titleText);
    }

    /* JADX INFO: renamed from: l */
    public final void m4313l(Boolean enabled) {
        this.titleViewCustomEnabled = enabled;
        TextView textView = this.titleTextView;
        if (textView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        textView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: m */
    public final void m4314m(Boolean selected) {
        this.selected = selected;
        if (selected == null || Intrinsics3.m34262b(selected, Boolean.TRUE)) {
            TextView textView = this.titleTextView;
            if (textView != null) {
                FontStyleExtensions.m12997b(textView, 0, this.titleColor, 0.0f, false, 13, null);
            }
            TextView textView2 = this.summaryTextView;
            if (textView2 != null) {
                FontStyleExtensions.m12997b(textView2, 0, this.summaryColor, 0.0f, false, 13, null);
                return;
            }
            return;
        }
        if (Intrinsics3.m34262b(selected, Boolean.FALSE)) {
            TextView textView3 = this.titleTextView;
            if (textView3 != null) {
                FontStyleExtensions.m12997b(textView3, 0, this.unselectedTitleTextColor, 0.0f, false, 13, null);
            }
            TextView textView4 = this.summaryTextView;
            if (textView4 != null) {
                FontStyleExtensions.m12997b(textView4, 0, this.unselectedSummaryTextColor, 0.0f, false, 13, null);
            }
        }
    }
}
