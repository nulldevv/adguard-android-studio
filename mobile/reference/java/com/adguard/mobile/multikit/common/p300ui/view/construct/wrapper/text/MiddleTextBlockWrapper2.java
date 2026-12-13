package com.adguard.mobile.multikit.common.p300ui.view.construct.wrapper.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8503j;
import p442p5.MiddleTextBlock;
import p488t7.InterfaceC10177a;
import p508v5.AbstractTextBlockWrapper;
import p530x5.Countable;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b, reason: use source file name */
/* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001XB=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J#\u0010\u001b\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u00142\b\b\u0001\u0010\u001d\u001a\u00020\b2\b\b\u0001\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010\"\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\"\u0010$J\u0019\u0010\"\u001a\u00020\u00142\b\b\u0001\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0016J\u0019\u0010'\u001a\u00020\u00142\b\b\u0001\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0016J\u0019\u0010(\u001a\u00020\u00142\b\b\u0001\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0016J\u0017\u0010+\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0016J\u0017\u00101\u001a\u00020\u00142\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b3\u0010#J\u0019\u00104\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b4\u0010$J\u0019\u00105\u001a\u00020\u00142\b\b\u0001\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\u0016J\u0019\u00106\u001a\u00020\u00142\b\b\u0001\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010\u0016J\u0019\u00107\u001a\u00020\u00142\b\b\u0001\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0016J\u0019\u00108\u001a\u00020\u00142\b\b\u0001\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b8\u0010\u0016J\u0017\u00109\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b9\u0010,J\u0017\u0010:\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010\u0016J\u0017\u0010;\u001a\u00020\u00142\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b;\u00102J\u0019\u0010=\u001a\u00020\u00142\b\u0010<\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b=\u0010#J\u0019\u0010>\u001a\u00020\u00142\b\b\u0001\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0016J\u0019\u0010?\u001a\u00020\u00142\b\u0010<\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b?\u0010$J\u0017\u0010@\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\u0016J\u0017\u0010A\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010\u0016J\u0017\u0010B\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010\u0016J\u0019\u0010D\u001a\u00020\u00142\b\b\u0001\u0010C\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u0010\u0016J\u0017\u0010E\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bE\u0010,J\u0017\u0010F\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\u0016J\u0017\u0010G\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\u0016J\u0017\u0010H\u001a\u00020\u00142\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\bH\u00102J\u0017\u0010J\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bL\u0010KJ\u0017\u0010N\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\fH\u0016¢\u0006\u0004\bN\u0010KJ\u0017\u0010O\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u0010KJ\u0017\u0010P\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\fH\u0016¢\u0006\u0004\bP\u0010KJ\u000f\u0010Q\u001a\u00020\u0014H\u0016¢\u0006\u0004\bQ\u0010RJ\u0019\u0010T\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bT\u0010UJ\u0019\u0010V\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bV\u0010UJ\u0019\u0010W\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bW\u0010U¨\u0006Y"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "Lv5/a;", "Lp5/j;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "", "c0", "()Ljava/lang/CharSequence;", "drawableId", "Le7/E;", "z0", "(I)V", "visibility", "v0", "title", "summary", "x0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "titleId", "summaryId", "w0", "(II)V", "", "setMiddleTitle", "(Ljava/lang/String;)V", "(Ljava/lang/CharSequence;)V", "resId", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "y0", "Landroid/text/method/MovementMethod;", "method", "C0", "(Landroid/text/method/MovementMethod;)V", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "B0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "o0", "setMiddleSummary", "n0", "q0", "setMiddleSummaryColorByAttr", "s0", "t0", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "e0", "d0", "setMiddleNote", "g0", "setMiddleNoteColorByAttr", "k0", "colorAttr", "l0", "setMiddleNoteMovementMethod", "h0", "m0", "j0", "state", "D0", "(Z)V", "u0", "allCaps", "setMiddleTitleAllCaps", "p0", "f0", "l", "()V", "enabled", "A0", "(Ljava/lang/Boolean;)V", "r0", "i0", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MiddleTextBlockWrapper2 extends AbstractTextBlockWrapper implements MiddleTextBlock {

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b$a */
    /* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<Integer, TextBlockGravity> {
        public a(Object obj) {
            super(1, obj, TextBlockGravity.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
        }

        /* JADX INFO: renamed from: a */
        public final TextBlockGravity m24451a(int i10) {
            return (TextBlockGravity) Countable.a.ofOrNull$default((TextBlockGravity.Companion) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextBlockGravity invoke(Integer num) {
            return m24451a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b$b$a */
        /* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "a", "(Landroid/content/res/TypedArray;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TypedArray, MiddleTextBlockWrapper2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f25642e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, View> f25643i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f25644j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Context context, Function1<? super Integer, ? extends View> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f25642e = context;
                this.f25643i = function1;
                this.f25644j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MiddleTextBlockWrapper2 invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new MiddleTextBlockWrapper2(useStyledAttributes, this.f25642e, this.f25643i, this.f25644j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final MiddleTextBlockWrapper2 m24452a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] MiddleTextBlock = C8503j.f33358F3;
            Intrinsics3.m34266f(MiddleTextBlock, "MiddleTextBlock");
            return (MiddleTextBlockWrapper2) ResourceExtensions.m40385d(context, set, MiddleTextBlock, defStyleAttr, defStyleRes, new a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MiddleTextBlockWrapper2(TypedArray typedArray, Context context, Function1 function1, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC10177a);
    }

    /* JADX INFO: renamed from: A0 */
    public void m24423A0(Boolean enabled) {
        m39329U(enabled);
    }

    /* JADX INFO: renamed from: B0 */
    public void m24424B0(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        m39330V(ellipsize);
    }

    /* JADX INFO: renamed from: C0 */
    public void m24425C0(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        m39333Y(method);
    }

    /* JADX INFO: renamed from: D0 */
    public void m24426D0(boolean state) {
        m39334Z(state);
    }

    /* JADX INFO: renamed from: c0 */
    public final CharSequence m24427c0() {
        return getTitleText();
    }

    /* JADX INFO: renamed from: d0 */
    public void m24428d0(@StringRes int resId) {
        m39345j(resId);
    }

    /* JADX INFO: renamed from: e0 */
    public void m24429e0(String noteText) {
        m39347m(noteText);
    }

    /* JADX INFO: renamed from: f0 */
    public void m24430f0(boolean allCaps) {
        m39348n(allCaps);
    }

    /* JADX INFO: renamed from: g0 */
    public void m24431g0(int color) {
        m39349o(color);
    }

    /* JADX INFO: renamed from: h0 */
    public void m24432h0(int drawableId) {
        m39351q(drawableId);
    }

    /* JADX INFO: renamed from: i0 */
    public void m24433i0(Boolean enabled) {
        m39352r(enabled);
    }

    /* JADX INFO: renamed from: j0 */
    public void m24434j0(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        m39353s(ellipsize);
    }

    /* JADX INFO: renamed from: k0 */
    public void m24435k0(int color) {
        m39354t(color);
    }

    @Override // p442p5.MiddleTextBlock
    /* JADX INFO: renamed from: l */
    public void mo24175l() {
        m39331W();
    }

    /* JADX INFO: renamed from: l0 */
    public void m24436l0(@AttrRes int colorAttr) {
        m39355u(colorAttr);
    }

    /* JADX INFO: renamed from: m0 */
    public void m24437m0(int maxLines) {
        m39356v(maxLines);
    }

    /* JADX INFO: renamed from: n0 */
    public void m24438n0(@StringRes int resId) {
        m39359y(resId);
    }

    /* JADX INFO: renamed from: o0 */
    public void m24439o0(String summary) {
        m39309A(summary);
    }

    /* JADX INFO: renamed from: p0 */
    public void m24440p0(boolean allCaps) {
        m39310B(allCaps);
    }

    /* JADX INFO: renamed from: q0 */
    public void m24441q0(@ColorRes int color) {
        m39311C(color);
    }

    /* JADX INFO: renamed from: r0 */
    public void m24442r0(Boolean enabled) {
        m39313E(enabled);
    }

    /* JADX INFO: renamed from: s0 */
    public void m24443s0(@AttrRes int color) {
        m39315G(color);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNote(CharSequence noteText) {
        m39346k(noteText);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNoteColorByAttr(int color) {
        m39350p(color);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNoteMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        m39357w(method);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummary(CharSequence summary) {
        m39360z(summary);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryColorByAttr(@AttrRes int color) {
        m39312D(color);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        m39314F(ellipsize);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryMaxLines(int maxLines) {
        m39316H(maxLines);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(String title) {
        m39324P(title);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleAllCaps(boolean allCaps) {
        m39325Q(allCaps);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleColor(@ColorRes int color) {
        m39326R(color);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleMaxLines(int maxLines) {
        m39332X(maxLines);
    }

    /* JADX INFO: renamed from: t0 */
    public void m24444t0(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        m39317I(method);
    }

    /* JADX INFO: renamed from: u0 */
    public void m24445u0(boolean state) {
        m39318J(state);
    }

    /* JADX INFO: renamed from: v0 */
    public void m24446v0(int visibility) {
        m39319K(visibility);
    }

    /* JADX INFO: renamed from: w0 */
    public void m24447w0(@StringRes int titleId, @StringRes int summaryId) {
        m39320L(titleId, summaryId);
    }

    /* JADX INFO: renamed from: x0 */
    public void m24448x0(CharSequence title, CharSequence summary) {
        m39321M(title, summary);
    }

    /* JADX INFO: renamed from: y0 */
    public void m24449y0(@AttrRes int color) {
        m39327S(color);
    }

    /* JADX INFO: renamed from: z0 */
    public void m24450z0(@DrawableRes int drawableId) {
        m39328T(drawableId);
    }

    public MiddleTextBlockWrapper2(TypedArray typedArray, Context context, Function1<? super Integer, ? extends View> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(context, C8499f.f33198I, C8499f.f33199J, C8499f.f33197H, C8499f.f33196G, typedArray.getString(C8503j.f33634q4), typedArray.getColorStateList(C8503j.f33570i4), typedArray.getResourceId(C8503j.f33594l4, 0), TypedArrayExtensions.m24010c(typedArray, C8503j.f33626p4, context, C8495b.f33124f0, 0, 8, null), typedArray.getResourceId(C8503j.f33602m4, 0), (int) TypedArrayExtensions.m24010c(typedArray, C8503j.f33578j4, context, 0, 0, 8, null), (int) TypedArrayExtensions.m24010c(typedArray, C8503j.f33379I3, context, 0, 0, 8, null), typedArray.getBoolean(C8503j.f33562h4, false), typedArray.getBoolean(C8503j.f33618o4, false), typedArray.getInt(C8503j.f33610n4, Integer.MAX_VALUE), TypedArrayExtensions.m24012e(typedArray, C8503j.f33586k4), typedArray.getString(C8503j.f33491Y3), typedArray.getColorStateList(C8503j.f33442R3), typedArray.getColorStateList(C8503j.f33456T3), TypedArrayExtensions.m24010c(typedArray, C8503j.f33484X3, context, C8495b.f33130h0, 0, 8, null), typedArray.getResourceId(C8503j.f33463U3, 0), typedArray.getBoolean(C8503j.f33435Q3, false), typedArray.getBoolean(C8503j.f33477W3, false), typedArray.getInt(C8503j.f33470V3, Integer.MAX_VALUE), TypedArrayExtensions.m24012e(typedArray, C8503j.f33449S3), typedArray.getString(C8503j.f33421O3), typedArray.getColorStateList(C8503j.f33372H3), typedArray.getColorStateList(C8503j.f33393K3), TypedArrayExtensions.m24010c(typedArray, C8503j.f33414N3, context, C8495b.f33130h0, 0, 8, null), typedArray.getResourceId(C8503j.f33400L3, 0), typedArray.getInt(C8503j.f33428P3, 8), typedArray.getBoolean(C8503j.f33365G3, false), typedArray.getInt(C8503j.f33407M3, Integer.MAX_VALUE), TypedArrayExtensions.m24012e(typedArray, C8503j.f33386J3), typedArray.getResourceId(C8503j.f33546f4, 0), typedArray.getResourceId(C8503j.f33538e4, 0), typedArray.getResourceId(C8503j.f33554g4, 0), typedArray.getResourceId(C8503j.f33530d4, 0), typedArray.getResourceId(C8503j.f33522c4, 0), typedArray.getResourceId(C8503j.f33498Z3, 0), typedArray.getResourceId(C8503j.f33514b4, 0), typedArray.getResourceId(C8503j.f33506a4, 0), (TextBlockGravity) TypedArrayExtensions.m24014g(typedArray, C8503j.f33642r4, TextBlockGravity.Top, new a(TextBlockGravity.INSTANCE)), function1, interfaceC10177a);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(CharSequence title) {
        m39323O(title);
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(@StringRes int resId) {
        m39322N(resId);
    }
}
