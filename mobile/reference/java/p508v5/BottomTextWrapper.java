package p508v5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import java.util.HashMap;
import p139N8.StringsJVM;
import p225W4.ApplyConfigExtensions;
import p225W4.FontStyleExtensions;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8503j;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v5.b, reason: use source file name */
/* JADX INFO: compiled from: BottomTextWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 i2\u00020\u00012\u00020\u0001:\u0002:<BÓ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0014\u0012\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0014\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\u00122\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020\u00122\b\b\u0001\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0012H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u0010\"J\u0019\u00106\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00122\u0006\u00105\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010=\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\n\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\"R\"\u0010\u000b\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010J\u001a\u0004\bN\u0010L\"\u0004\bO\u0010\"R\"\u0010\f\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010\"R\"\u0010\u000e\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u00109R&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010VR \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010WR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001c\u0010`\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b^\u0010J\u0012\u0004\b_\u00102R\u001c\u0010c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\ba\u0010J\u0012\u0004\bb\u00102R0\u0010h\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001b0dj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001b`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006j"}, m34209d2 = {"Lv5/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/res/ColorStateList;", "bottomTextColor", "mistakeTextColor", "", "bottomTextSize", "", "bottomTextMarginTop", "bottomTextMarginStart", "bottomTextMarginEnd", "", "bottomTextAllCaps", "initialBottomTextType", "initialHideStrategy", "Lkotlin/Function2;", "Le7/E;", "onBottomTextTypeChanged", "Lkotlin/Function1;", "Landroid/text/TextWatcher;", "onBottomTextConfigured", "Landroid/widget/TextView;", "findTextViewById", "Lkotlin/Function0;", "getParentEnabled", "", "regularText", "mistakeText", "<init>", "(Landroid/content/Context;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIIZIILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "visibility", DateTokenConverter.CONVERTER_KEY, "(I)V", "g", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "e", "(Landroid/view/View;)Landroid/view/ViewGroup;", "textId", "type", "k", "(II)V", "text", "l", "(Ljava/lang/CharSequence;I)V", "f", "()V", "strategy", "j", "enabled", "h", "(Ljava/lang/Boolean;)V", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "a", "Landroid/content/Context;", "b", "Landroid/content/res/ColorStateList;", "getBottomTextColor$common_release", "()Landroid/content/res/ColorStateList;", "setBottomTextColor$common_release", "(Landroid/content/res/ColorStateList;)V", "c", "getMistakeTextColor$common_release", "setMistakeTextColor$common_release", "F", "getBottomTextSize$common_release", "()F", "setBottomTextSize$common_release", "(F)V", "I", "getBottomTextMarginTop$common_release", "()I", "setBottomTextMarginTop$common_release", "getBottomTextMarginStart$common_release", "setBottomTextMarginStart$common_release", "getBottomTextMarginEnd$common_release", "setBottomTextMarginEnd$common_release", "Z", "getBottomTextAllCaps$common_release", "()Z", "setBottomTextAllCaps$common_release", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function1;", "Lt7/a;", "Landroid/widget/TextView;", "bottomTextView", "m", "Ljava/lang/Boolean;", "bottomTextCustomEnabled", "n", "getCurrentBottomTextType$annotations", "currentBottomTextType", "o", "getCurrentHideStrategy$annotations", "currentHideStrategy", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "p", "Ljava/util/HashMap;", "bottomTextStrings", "q", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BottomTextWrapper {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ColorStateList bottomTextColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ColorStateList mistakeTextColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float bottomTextSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int bottomTextMarginTop;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int bottomTextMarginStart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int bottomTextMarginEnd;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean bottomTextAllCaps;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function2<Integer, Integer, Unit> onBottomTextTypeChanged;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Function1<TextWatcher, Unit> onBottomTextConfigured;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TextView bottomTextView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Boolean bottomTextCustomEnabled;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int currentBottomTextType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int currentHideStrategy;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final HashMap<Integer, CharSequence> bottomTextStrings;

    /* JADX INFO: renamed from: v5.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BottomTextWrapper.kt */
    @Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0089\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lv5/b$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function2;", "Le7/E;", "onBottomTextTypeChanged", "Lkotlin/Function1;", "Landroid/text/TextWatcher;", "onBottomTextConfigured", "Landroid/widget/TextView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lv5/b;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lv5/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: v5.b$b$a */
        /* JADX INFO: compiled from: BottomTextWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lv5/b;", "a", "(Landroid/content/res/TypedArray;)Lv5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TypedArray, BottomTextWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f41259e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function2<Integer, Integer, Unit> f41260i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<TextWatcher, Unit> f41261j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<Integer, TextView> f41262k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10177a<Boolean> f41263l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Context context, Function2<? super Integer, ? super Integer, Unit> function2, Function1<? super TextWatcher, Unit> function1, Function1<? super Integer, ? extends TextView> function3, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f41259e = context;
                this.f41260i = function2;
                this.f41261j = function1;
                this.f41262k = function3;
                this.f41263l = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BottomTextWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                Context context = this.f41259e;
                ColorStateList colorStateList = useStyledAttributes.getColorStateList(C8503j.f33679x);
                ColorStateList colorStateList2 = useStyledAttributes.getColorStateList(C8503j.f33665v);
                float fM24010c = TypedArrayExtensions.m24010c(useStyledAttributes, C8503j.f33693z, this.f41259e, C8495b.f33130h0, 0, 8, null);
                int resourceId = useStyledAttributes.getResourceId(C8503j.f33658u, 0);
                int resourceId2 = useStyledAttributes.getResourceId(C8503j.f33651t, 0);
                int resourceId3 = useStyledAttributes.getResourceId(C8503j.f33644s, 0);
                boolean z9 = useStyledAttributes.getBoolean(C8503j.f33629q, false);
                int i10 = useStyledAttributes.getInt(C8503j.f33319A, 0);
                int i11 = useStyledAttributes.getInt(C8503j.f33637r, 0);
                Function2<Integer, Integer, Unit> function2 = this.f41260i;
                Function1<TextWatcher, Unit> function1 = this.f41261j;
                Function1<Integer, TextView> function3 = this.f41262k;
                InterfaceC10177a<Boolean> interfaceC10177a = this.f41263l;
                Integer numValueOf = Integer.valueOf(useStyledAttributes.getResourceId(C8503j.f33686y, 0));
                if (numValueOf.intValue() == 0) {
                    numValueOf = null;
                }
                String string = numValueOf != null ? this.f41259e.getString(numValueOf.intValue()) : null;
                Integer numValueOf2 = Integer.valueOf(useStyledAttributes.getResourceId(C8503j.f33672w, 0));
                if (numValueOf2.intValue() == 0) {
                    numValueOf2 = null;
                }
                return new BottomTextWrapper(context, colorStateList, colorStateList2, fM24010c, resourceId, resourceId2, resourceId3, z9, i10, i11, function2, function1, function3, interfaceC10177a, string, numValueOf2 != null ? this.f41259e.getString(numValueOf2.intValue()) : null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final BottomTextWrapper m39373a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function2<? super Integer, ? super Integer, Unit> onBottomTextTypeChanged, Function1<? super TextWatcher, Unit> onBottomTextConfigured, Function1<? super Integer, ? extends TextView> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(onBottomTextTypeChanged, "onBottomTextTypeChanged");
            Intrinsics3.m34267g(onBottomTextConfigured, "onBottomTextConfigured");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] BottomText = C8503j.f33621p;
            Intrinsics3.m34266f(BottomText, "BottomText");
            return (BottomTextWrapper) ResourceExtensions.m40385d(context, set, BottomText, defStyleAttr, defStyleRes, new a(context, onBottomTextTypeChanged, onBottomTextConfigured, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BottomTextWrapper(Context context, ColorStateList colorStateList, ColorStateList colorStateList2, @Px float f10, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, boolean z9, int i13, int i14, Function2<? super Integer, ? super Integer, Unit> onBottomTextTypeChanged, Function1<? super TextWatcher, Unit> onBottomTextConfigured, Function1<? super Integer, ? extends TextView> findTextViewById, InterfaceC10177a<Boolean> getParentEnabled, CharSequence charSequence, CharSequence charSequence2) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(onBottomTextTypeChanged, "onBottomTextTypeChanged");
        Intrinsics3.m34267g(onBottomTextConfigured, "onBottomTextConfigured");
        Intrinsics3.m34267g(findTextViewById, "findTextViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.context = context;
        this.bottomTextColor = colorStateList;
        this.mistakeTextColor = colorStateList2;
        this.bottomTextSize = f10;
        this.bottomTextMarginTop = i10;
        this.bottomTextMarginStart = i11;
        this.bottomTextMarginEnd = i12;
        this.bottomTextAllCaps = z9;
        this.onBottomTextTypeChanged = onBottomTextTypeChanged;
        this.onBottomTextConfigured = onBottomTextConfigured;
        this.getParentEnabled = getParentEnabled;
        this.currentBottomTextType = i13;
        this.currentHideStrategy = i14;
        HashMap<Integer, CharSequence> map = new HashMap<>();
        this.bottomTextStrings = map;
        if (charSequence != null) {
            map.put(0, charSequence);
        }
        if (charSequence2 != null) {
            map.put(1, charSequence2);
        }
        m39367g(findTextViewById);
    }

    /* JADX INFO: renamed from: d */
    public final void m39364d(int visibility) {
        ViewGroup viewGroupM39365e = m39365e(this.bottomTextView);
        if (viewGroupM39365e == null) {
            TextView textView = this.bottomTextView;
            if (textView == null) {
                return;
            }
            textView.setVisibility(visibility);
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(1);
        TransitionManager.beginDelayedTransition(viewGroupM39365e, transitionSet);
        TextView textView2 = this.bottomTextView;
        if (textView2 != null) {
            textView2.setVisibility(visibility);
        }
        viewGroupM39365e.requestLayout();
    }

    /* JADX INFO: renamed from: e */
    public final ViewGroup m39365e(View view) {
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        while (parent != null && !(parent instanceof ViewGroup)) {
            parent = parent.getParent();
        }
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public void m39366f() {
        int i10 = this.currentBottomTextType;
        this.currentBottomTextType = 0;
        TextView textView = this.bottomTextView;
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        m39364d(8);
        if (i10 != 0) {
            this.onBottomTextTypeChanged.mo40893invoke(Integer.valueOf(i10), 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m39367g(Function1<? super Integer, ? extends TextView> findTextViewById) {
        ColorStateList colorStateList;
        TextView textViewInvoke = findTextViewById.invoke(Integer.valueOf(C8499f.f33216a));
        if (textViewInvoke != null) {
            float f10 = this.bottomTextSize;
            if (this.currentBottomTextType != 1 || (colorStateList = this.mistakeTextColor) == null) {
                colorStateList = this.bottomTextColor;
            }
            FontStyleExtensions.m12997b(textViewInvoke, 0, colorStateList, f10, this.bottomTextAllCaps, 1, null);
            ApplyConfigExtensions.m12976e(textViewInvoke, this.bottomTextMarginStart, this.bottomTextMarginTop, this.bottomTextMarginEnd, 0, 0, 0, 0, 0, 248, null);
            textViewInvoke.setVisibility(8);
        } else {
            textViewInvoke = null;
        }
        this.bottomTextView = textViewInvoke;
        this.onBottomTextConfigured.invoke(new a());
    }

    /* JADX INFO: renamed from: h */
    public void m39368h(Boolean enabled) {
        this.bottomTextCustomEnabled = enabled;
        TextView textView = this.bottomTextView;
        if (textView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        textView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: i */
    public void m39369i(boolean enabled) {
        TextView textView;
        if (this.bottomTextCustomEnabled != null || (textView = this.bottomTextView) == null) {
            return;
        }
        textView.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: j */
    public void m39370j(int strategy) {
        this.currentHideStrategy = strategy;
    }

    /* JADX INFO: renamed from: k */
    public void m39371k(@StringRes int textId, int type) {
        CharSequence text = this.context.getText(textId);
        Intrinsics3.m34266f(text, "getText(...)");
        m39372l(text, type);
    }

    /* JADX INFO: renamed from: l */
    public void m39372l(CharSequence text, int type) {
        ColorStateList colorStateList;
        Intrinsics3.m34267g(text, "text");
        int i10 = this.currentBottomTextType;
        this.bottomTextStrings.put(Integer.valueOf(type), text);
        this.currentBottomTextType = type;
        if (type != 1 || (colorStateList = this.mistakeTextColor) == null) {
            colorStateList = this.bottomTextColor;
        }
        TextView textView = this.bottomTextView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.bottomTextView;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
        TextView textView3 = this.bottomTextView;
        if (textView3 != null) {
            textView3.setText(text);
        }
        m39364d(0);
        this.onBottomTextTypeChanged.mo40893invoke(Integer.valueOf(i10), Integer.valueOf(type));
    }

    /* JADX INFO: renamed from: v5.b$a */
    /* JADX INFO: compiled from: BottomTextWrapper.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000e\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lv5/b$a;", "Landroid/text/TextWatcher;", "<init>", "(Lv5/b;)V", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
            int i10 = BottomTextWrapper.this.currentHideStrategy;
            if (i10 == 1) {
                if (BottomTextWrapper.this.currentBottomTextType != 1) {
                    return;
                }
                CharSequence charSequence = (CharSequence) BottomTextWrapper.this.bottomTextStrings.get(0);
                if (charSequence != null) {
                    BottomTextWrapper.this.m39372l(charSequence, 0);
                    return;
                } else {
                    BottomTextWrapper.this.m39366f();
                    return;
                }
            }
            if (i10 != 2) {
                return;
            }
            if (s10 == null || StringsJVM.m8997y(s10)) {
                CharSequence charSequence2 = (CharSequence) BottomTextWrapper.this.bottomTextStrings.get(0);
                if (charSequence2 != null) {
                    BottomTextWrapper.this.m39372l(charSequence2, 0);
                } else {
                    BottomTextWrapper.this.m39366f();
                }
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        }
    }
}
