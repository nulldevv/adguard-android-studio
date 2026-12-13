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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8503j;
import p442p5.EndTextBlock;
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

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a, reason: use source file name */
/* JADX INFO: compiled from: EndTextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001FB=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J#\u0010\u0019\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00112\b\b\u0001\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0013J\u0019\u0010#\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0013J\u0019\u0010$\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0013J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0013J\u0019\u00100\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b0\u0010\u001cJ\u0019\u00101\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b1\u0010\u001fJ\u0019\u00102\u001a\u00020\u00112\b\b\u0001\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0013J\u0019\u00103\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0013J\u0019\u00104\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0013J\u0017\u00105\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b5\u0010(J\u0017\u00106\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010\u0013J\u0017\u00107\u001a\u00020\u00112\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b7\u0010.J\u0019\u00109\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b9\u0010\u001cJ\u0019\u0010:\u001a\u00020\u00112\b\b\u0001\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010\u0013J\u0017\u0010;\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\u0013J\u0017\u0010<\u001a\u00020\u00112\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b<\u0010.J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b@\u0010?J\u0019\u0010B\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bD\u0010CJ\u0019\u0010E\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bE\u0010C¨\u0006G"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "Lv5/a;", "Lp5/e;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "drawableId", "Le7/E;", "x0", "(I)V", "visibility", "r0", "", "title", "summary", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)V", "u0", "(Ljava/lang/String;)V", "", "t0", "(Ljava/lang/CharSequence;)V", "resId", "s0", TypedValues.Custom.S_COLOR, "v0", "w0", "Landroid/text/method/MovementMethod;", "method", "B0", "(Landroid/text/method/MovementMethod;)V", "maxLines", "A0", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "z0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "D0", "j0", "i0", "h0", "k0", "l0", "p0", "o0", "n0", "noteText", "d0", "c0", "g0", "f0", "state", "C0", "(Z)V", "q0", "enabled", "y0", "(Ljava/lang/Boolean;)V", "m0", "e0", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EndTextBlockWrapper2 extends AbstractTextBlockWrapper implements EndTextBlock {

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a$a */
    /* JADX INFO: compiled from: EndTextBlockWrapper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<Integer, TextBlockGravity> {
        public a(Object obj) {
            super(1, obj, TextBlockGravity.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
        }

        /* JADX INFO: renamed from: a */
        public final TextBlockGravity m24420a(int i10) {
            return (TextBlockGravity) Countable.a.ofOrNull$default((TextBlockGravity.Companion) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextBlockGravity invoke(Integer num) {
            return m24420a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndTextBlockWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a$b$a */
        /* JADX INFO: compiled from: EndTextBlockWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "a", "(Landroid/content/res/TypedArray;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TypedArray, EndTextBlockWrapper2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f25638e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, View> f25639i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f25640j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Context context, Function1<? super Integer, ? extends View> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f25638e = context;
                this.f25639i = function1;
                this.f25640j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EndTextBlockWrapper2 invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new EndTextBlockWrapper2(useStyledAttributes, this.f25638e, this.f25639i, this.f25640j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EndTextBlockWrapper2 m24421a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] EndTextBlock = C8503j.f33688y1;
            Intrinsics3.m34266f(EndTextBlock, "EndTextBlock");
            return (EndTextBlockWrapper2) ResourceExtensions.m40385d(context, set, EndTextBlock, defStyleAttr, defStyleRes, new a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EndTextBlockWrapper2(TypedArray typedArray, Context context, Function1 function1, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC10177a);
    }

    /* JADX INFO: renamed from: A0 */
    public void m24392A0(int maxLines) {
        m39332X(maxLines);
    }

    /* JADX INFO: renamed from: B0 */
    public void m24393B0(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        m39333Y(method);
    }

    /* JADX INFO: renamed from: C0 */
    public void m24394C0(boolean state) {
        m39334Z(state);
    }

    /* JADX INFO: renamed from: D0 */
    public void m24395D0(int visibility) {
        m39336a0(visibility);
    }

    /* JADX INFO: renamed from: c0 */
    public void m24396c0(@StringRes int resId) {
        m39345j(resId);
    }

    @Override // p442p5.EndTextBlock
    /* JADX INFO: renamed from: d */
    public void mo24356d(String title, String summary) {
        m39321M(title, summary);
    }

    /* JADX INFO: renamed from: d0 */
    public void m24397d0(String noteText) {
        m39347m(noteText);
    }

    /* JADX INFO: renamed from: e0 */
    public void m24398e0(Boolean enabled) {
        m39352r(enabled);
    }

    /* JADX INFO: renamed from: f0 */
    public void m24399f0(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        m39353s(ellipsize);
    }

    /* JADX INFO: renamed from: g0 */
    public void m24400g0(int maxLines) {
        m39356v(maxLines);
    }

    /* JADX INFO: renamed from: h0 */
    public void m24401h0(@StringRes int resId) {
        m39359y(resId);
    }

    /* JADX INFO: renamed from: i0 */
    public void m24402i0(CharSequence summary) {
        m39360z(summary);
    }

    /* JADX INFO: renamed from: j0 */
    public void m24403j0(String summary) {
        m39309A(summary);
    }

    /* JADX INFO: renamed from: k0 */
    public void m24404k0(@ColorRes int color) {
        m39311C(color);
    }

    /* JADX INFO: renamed from: l0 */
    public void m24405l0(@AttrRes int color) {
        m39312D(color);
    }

    /* JADX INFO: renamed from: m0 */
    public void m24406m0(Boolean enabled) {
        m39313E(enabled);
    }

    /* JADX INFO: renamed from: n0 */
    public void m24407n0(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        m39314F(ellipsize);
    }

    /* JADX INFO: renamed from: o0 */
    public void m24408o0(int maxLines) {
        m39316H(maxLines);
    }

    /* JADX INFO: renamed from: p0 */
    public void m24409p0(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        m39317I(method);
    }

    /* JADX INFO: renamed from: q0 */
    public void m24410q0(boolean state) {
        m39318J(state);
    }

    /* JADX INFO: renamed from: r0 */
    public void m24411r0(int visibility) {
        m39319K(visibility);
    }

    /* JADX INFO: renamed from: s0 */
    public void m24412s0(@StringRes int resId) {
        m39322N(resId);
    }

    /* JADX INFO: renamed from: t0 */
    public void m24413t0(CharSequence title) {
        m39323O(title);
    }

    /* JADX INFO: renamed from: u0 */
    public void m24414u0(String title) {
        m39324P(title);
    }

    /* JADX INFO: renamed from: v0 */
    public void m24415v0(@ColorRes int color) {
        m39326R(color);
    }

    /* JADX INFO: renamed from: w0 */
    public void m24416w0(@AttrRes int color) {
        m39327S(color);
    }

    /* JADX INFO: renamed from: x0 */
    public void m24417x0(@DrawableRes int drawableId) {
        m39328T(drawableId);
    }

    /* JADX INFO: renamed from: y0 */
    public void m24418y0(Boolean enabled) {
        m39329U(enabled);
    }

    /* JADX INFO: renamed from: z0 */
    public void m24419z0(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        m39330V(ellipsize);
    }

    public EndTextBlockWrapper2(TypedArray typedArray, Context context, Function1<? super Integer, ? extends View> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(context, C8499f.f33234n, C8499f.f33235o, C8499f.f33233m, C8499f.f33232l, typedArray.getString(C8503j.f33560h2), typedArray.getColorStateList(C8503j.f33512b2), 0, TypedArrayExtensions.m24010c(typedArray, C8503j.f33552g2, context, C8495b.f33124f0, 0, 8, null), typedArray.getResourceId(C8503j.f33536e2, 0), (int) TypedArrayExtensions.m24010c(typedArray, C8503j.f33520c2, context, 0, 0, 8, null), (int) TypedArrayExtensions.m24010c(typedArray, C8503j.f33328B1, context, 0, 0, 8, null), typedArray.getBoolean(C8503j.f33504a2, false), typedArray.getBoolean(C8503j.f33544f2, false), typedArray.getInt(C8503j.f33568i2, Integer.MAX_VALUE), TypedArrayExtensions.m24013f(typedArray, C8503j.f33528d2), typedArray.getString(C8503j.f33433Q1), typedArray.getColorStateList(C8503j.f33391K1), typedArray.getColorStateList(C8503j.f33405M1), TypedArrayExtensions.m24010c(typedArray, C8503j.f33426P1, context, C8495b.f33130h0, 0, 8, null), typedArray.getResourceId(C8503j.f33412N1, 0), typedArray.getBoolean(C8503j.f33384J1, false), typedArray.getBoolean(C8503j.f33419O1, false), typedArray.getInt(C8503j.f33440R1, Integer.MAX_VALUE), TypedArrayExtensions.m24013f(typedArray, C8503j.f33398L1), typedArray.getString(C8503j.f33363G1), typedArray.getColorStateList(C8503j.f33321A1), typedArray.getColorStateList(C8503j.f33342D1), TypedArrayExtensions.m24010c(typedArray, C8503j.f33356F1, context, C8495b.f33130h0, 0, 8, null), typedArray.getResourceId(C8503j.f33349E1, 0), typedArray.getInt(C8503j.f33377I1, 8), typedArray.getBoolean(C8503j.f33695z1, false), typedArray.getInt(C8503j.f33370H1, Integer.MAX_VALUE), TypedArrayExtensions.m24013f(typedArray, C8503j.f33335C1), typedArray.getResourceId(C8503j.f33489Y1, 0), typedArray.getResourceId(C8503j.f33482X1, 0), typedArray.getResourceId(C8503j.f33496Z1, 0), typedArray.getResourceId(C8503j.f33475W1, 0), typedArray.getResourceId(C8503j.f33468V1, 0), typedArray.getResourceId(C8503j.f33447S1, 0), typedArray.getResourceId(C8503j.f33461U1, 0), typedArray.getResourceId(C8503j.f33454T1, 0), (TextBlockGravity) TypedArrayExtensions.m24014g(typedArray, C8503j.f33576j2, TextBlockGravity.Top, new a(TextBlockGravity.INSTANCE)), function1, interfaceC10177a, 128, 0, null);
    }
}
