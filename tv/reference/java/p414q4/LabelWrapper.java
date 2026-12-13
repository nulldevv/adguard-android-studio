package p414q4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import p012B2.ColorStateListExtensions;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p175T3.ApplyConfigExtensions;
import p175T3.FontStyleExtensions;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6509i;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q4.e, reason: use source file name */
/* JADX INFO: compiled from: LabelWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b.\u0018\u0000 F2\u00020\u00012\u00020\u0001:\u0001&B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\f\u0012\b\b\u0001\u0010\u0010\u001a\u00020\f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00192\b\b\u0001\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010 J\u0019\u0010%\u001a\u00020\u00192\b\b\u0001\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010 J%\u0010&\u001a\u00020\u00192\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u001bR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010;R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010;R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006G"}, m19802d2 = {"Lq4/e;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "labelText", "Landroid/content/res/ColorStateList;", "labelTextColor", "", "labelTextSize", "", "labelTextAllCaps", "", "labelTextMarginStart", "labelTextMarginTop", "labelTextMarginEnd", "labelTextMarginBottom", "Lkotlin/Function1;", "Landroid/widget/TextView;", "findTextViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(Landroid/content/Context;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;FZIIIILkotlin/jvm/functions/Function1;LB6/a;)V", "enabled", "Lm6/E;", "b", "(Z)V", "c", "(Ljava/lang/Boolean;)V", "labelTextId", DateTokenConverter.CONVERTER_KEY, "(I)V", "e", "(Ljava/lang/CharSequence;)V", TypedValues.Custom.S_COLOR, "g", "f", "a", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "Ljava/lang/CharSequence;", "getLabelText$common_release", "()Ljava/lang/CharSequence;", "setLabelText$common_release", "Landroid/content/res/ColorStateList;", "getLabelTextColor$common_release", "()Landroid/content/res/ColorStateList;", "setLabelTextColor$common_release", "(Landroid/content/res/ColorStateList;)V", "F", "getLabelTextSize$common_release", "()F", "setLabelTextSize$common_release", "(F)V", "Z", "getLabelTextAllCaps$common_release", "()Z", "setLabelTextAllCaps$common_release", "I", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "LB6/a;", "k", "Landroid/widget/TextView;", "labelTextView", "l", "Ljava/lang/Boolean;", "labelTextViewCustomEnabled", "m", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LabelWrapper {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public CharSequence labelText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ColorStateList labelTextColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float labelTextSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean labelTextAllCaps;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int labelTextMarginStart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int labelTextMarginTop;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int labelTextMarginEnd;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int labelTextMarginBottom;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TextView labelTextView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Boolean labelTextViewCustomEnabled;

    /* JADX INFO: renamed from: q4.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LabelWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lq4/e$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/widget/TextView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lq4/e;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lq4/e;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: q4.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LabelWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lq4/e;", "a", "(Landroid/content/res/TypedArray;)Lq4/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7871a extends Lambda implements Function1<TypedArray, LabelWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f19855e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, TextView> f19856i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19857j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7871a(Context context, Function1<? super Integer, ? extends TextView> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19855e = context;
                this.f19856i = function1;
                this.f19857j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LabelWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new LabelWrapper(this.f19855e, useStyledAttributes.getString(C6509i.f17367g3), useStyledAttributes.getColorStateList(C6509i.f17319a3), TypedArrayExtensions.m12075c(useStyledAttributes, C6509i.f17359f3, this.f19855e, C6502b.f16938T, 0, 8, null), useStyledAttributes.getBoolean(C6509i.f17311Z2, false), useStyledAttributes.getResourceId(C6509i.f17343d3, 0), useStyledAttributes.getResourceId(C6509i.f17351e3, 0), useStyledAttributes.getResourceId(C6509i.f17335c3, 0), useStyledAttributes.getResourceId(C6509i.f17327b3, 0), this.f19856i, this.f19857j);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final LabelWrapper m23496a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends TextView> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] Label = C6509i.f17303Y2;
            Intrinsics.m19858e(Label, "Label");
            return (LabelWrapper) ResourceExtensions.m290c(context, set, Label, defStyleAttr, defStyleRes, new C7871a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LabelWrapper(Context context, CharSequence charSequence, ColorStateList colorStateList, @Px float f9, boolean z9, @DimenRes int i9, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, Function1<? super Integer, ? extends TextView> findTextViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(findTextViewById, "findTextViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
        this.context = context;
        this.labelText = charSequence;
        this.labelTextColor = colorStateList;
        this.labelTextSize = f9;
        this.labelTextAllCaps = z9;
        this.labelTextMarginStart = i9;
        this.labelTextMarginTop = i10;
        this.labelTextMarginEnd = i11;
        this.labelTextMarginBottom = i12;
        this.getParentEnabled = getParentEnabled;
        m23489a(findTextViewById);
    }

    /* JADX INFO: renamed from: a */
    public final void m23489a(Function1<? super Integer, ? extends TextView> findTextViewById) {
        TextView textViewInvoke = findTextViewById.invoke(Integer.valueOf(C6505e.f17007C));
        if (textViewInvoke != null) {
            FontStyleExtensions.m6311b(textViewInvoke, 0, this.labelTextColor, this.labelTextSize, this.labelTextAllCaps, 1, null);
            ApplyConfigExtensions.m6293e(textViewInvoke, this.labelTextMarginStart, this.labelTextMarginTop, this.labelTextMarginEnd, this.labelTextMarginBottom, 0, 0, 0, 0, 240, null);
            CharSequence charSequence = this.labelText;
            if (charSequence == null) {
                textViewInvoke.setVisibility(8);
            } else {
                textViewInvoke.setText(charSequence);
            }
        } else {
            textViewInvoke = null;
        }
        this.labelTextView = textViewInvoke;
    }

    /* JADX INFO: renamed from: b */
    public void m23490b(boolean enabled) {
        TextView textView;
        if (this.labelTextViewCustomEnabled != null || (textView = this.labelTextView) == null) {
            return;
        }
        textView.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: c */
    public void m23491c(Boolean enabled) {
        this.labelTextViewCustomEnabled = enabled;
        TextView textView = this.labelTextView;
        if (textView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        textView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: d */
    public void m23492d(@StringRes int labelTextId) {
        CharSequence text = this.context.getText(labelTextId);
        this.labelText = text;
        TextView textView = this.labelTextView;
        if (textView != null) {
            textView.setText(text);
        }
        TextView textView2 = this.labelTextView;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    /* JADX INFO: renamed from: e */
    public void m23493e(CharSequence labelText) {
        Intrinsics.m19859f(labelText, "labelText");
        this.labelText = labelText;
        TextView textView = this.labelTextView;
        if (textView != null) {
            textView.setText(labelText);
        }
        TextView textView2 = this.labelTextView;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    /* JADX INFO: renamed from: f */
    public void m23494f(@AttrRes int color) {
        ColorStateList colorStateListM278a = ColorStateListExtensions.m278a(this.context, color);
        this.labelTextColor = colorStateListM278a;
        TextView textView = this.labelTextView;
        if (textView != null) {
            textView.setTextColor(colorStateListM278a);
        }
        TextView textView2 = this.labelTextView;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    /* JADX INFO: renamed from: g */
    public void m23495g(@ColorRes int color) {
        ColorStateList colorStateList = this.context.getColorStateList(color);
        this.labelTextColor = colorStateList;
        TextView textView = this.labelTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.labelTextView;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }
}
