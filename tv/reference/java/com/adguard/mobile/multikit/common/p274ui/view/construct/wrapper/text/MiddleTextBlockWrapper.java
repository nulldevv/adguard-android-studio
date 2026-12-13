package com.adguard.mobile.multikit.common.p274ui.view.construct.wrapper.text;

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
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.construct.support.Ellipsize;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p344j4.MiddleTextBlock;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6509i;
import p414q4.AbstractTextBlockWrapper;
import p444t4.Countable;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.AdaptedFunctionReference;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b, reason: use source file name */
/* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001TB=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u0019\u0010\u001b\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00142\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0016J\u0019\u0010\"\u001a\u00020\u00142\b\b\u0001\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0016J\u0019\u0010#\u001a\u00020\u00142\b\b\u0001\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0016J\u0017\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0016J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b/\u0010\u001cJ\u0019\u00100\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b0\u0010\u001eJ\u0019\u00101\u001a\u00020\u00142\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0016J\u0019\u00102\u001a\u00020\u00142\b\b\u0001\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0016J\u0019\u00103\u001a\u00020\u00142\b\b\u0001\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0016J\u0019\u00104\u001a\u00020\u00142\b\b\u0001\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0016J\u0017\u00105\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b5\u0010'J\u0017\u00106\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010\u0016J\u0017\u00107\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b7\u0010-J\u0019\u00109\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b9\u0010\u001cJ\u0019\u0010:\u001a\u00020\u00142\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010\u0016J\u0019\u0010;\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b;\u0010\u001eJ\u0017\u0010<\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\u0016J\u0017\u0010=\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\u0016J\u0017\u0010>\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0016J\u0019\u0010@\u001a\u00020\u00142\b\b\u0001\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\u0016J\u0017\u0010A\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bA\u0010'J\u0017\u0010B\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010\u0016J\u0017\u0010C\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\bC\u0010\u0016J\u0017\u0010D\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\bD\u0010-J\u0017\u0010F\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\fH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\fH\u0016¢\u0006\u0004\bH\u0010GJ\u0017\u0010J\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bJ\u0010GJ\u0017\u0010K\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bK\u0010GJ\u0017\u0010L\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bL\u0010GJ\u000f\u0010M\u001a\u00020\u0014H\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\u00142\b\u0010O\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u00020\u00142\b\u0010O\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bR\u0010QJ\u0019\u0010S\u001a\u00020\u00142\b\u0010O\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bS\u0010Q¨\u0006U"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "Lq4/a;", "Lj4/c;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V", "", "Z", "()Ljava/lang/CharSequence;", "drawableId", "Lm6/E;", "D0", "(I)V", "visibility", "z0", "", "title", "B0", "(Ljava/lang/String;)V", "setMiddleTitle", "(Ljava/lang/CharSequence;)V", "resId", "A0", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "C0", "Landroid/text/method/MovementMethod;", "method", "G0", "(Landroid/text/method/MovementMethod;)V", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "F0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "p0", "o0", "n0", "r0", "s0", "v0", "x0", "w0", "u0", "noteText", "c0", "a0", "b0", "e0", "f0", "j0", "colorAttr", "k0", "m0", "g0", "l0", "i0", "state", "H0", "(Z)V", "y0", "allCaps", "setMiddleTitleAllCaps", "q0", "d0", "f", "()V", "enabled", "E0", "(Ljava/lang/Boolean;)V", "t0", "h0", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class MiddleTextBlockWrapper extends AbstractTextBlockWrapper implements MiddleTextBlock {

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b$a */
    /* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<Integer, TextBlockGravity> {
        public a(Object obj) {
            super(1, obj, TextBlockGravity.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
        }

        /* JADX INFO: renamed from: a */
        public final TextBlockGravity m12376a(int i9) {
            return (TextBlockGravity) Countable.a.ofOrNull$default((TextBlockGravity.Companion) this.f16752e, i9, null, 2, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextBlockGravity invoke(Integer num) {
            return m12376a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b$b$a */
        /* JADX INFO: compiled from: MiddleTextBlockWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "a", "(Landroid/content/res/TypedArray;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TypedArray, MiddleTextBlockWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f11185e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, View> f11186i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f11187j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Context context, Function1<? super Integer, ? extends View> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f11185e = context;
                this.f11186i = function1;
                this.f11187j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MiddleTextBlockWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new MiddleTextBlockWrapper(useStyledAttributes, this.f11185e, this.f11186i, this.f11187j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final MiddleTextBlockWrapper m12377a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] MiddleTextBlock = C6509i.f17463s3;
            Intrinsics.m19858e(MiddleTextBlock, "MiddleTextBlock");
            return (MiddleTextBlockWrapper) ResourceExtensions.m290c(context, set, MiddleTextBlock, defStyleAttr, defStyleRes, new a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MiddleTextBlockWrapper(TypedArray typedArray, Context context, Function1 function1, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC0107a);
    }

    /* JADX INFO: renamed from: A0 */
    public void m12341A0(@StringRes int resId) {
        m23409K(resId);
    }

    /* JADX INFO: renamed from: B0 */
    public void m12342B0(String title) {
        m23411M(title);
    }

    /* JADX INFO: renamed from: C0 */
    public void m12343C0(@AttrRes int color) {
        m23414P(color);
    }

    /* JADX INFO: renamed from: D0 */
    public void m12344D0(@DrawableRes int drawableId) {
        m23415Q(drawableId);
    }

    /* JADX INFO: renamed from: E0 */
    public void m12345E0(Boolean enabled) {
        m23416R(enabled);
    }

    /* JADX INFO: renamed from: F0 */
    public void m12346F0(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        m23417S(ellipsize);
    }

    /* JADX INFO: renamed from: G0 */
    public void m12347G0(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        m23420V(method);
    }

    /* JADX INFO: renamed from: H0 */
    public void m12348H0(boolean state) {
        m23421W(state);
    }

    /* JADX INFO: renamed from: Z */
    public final CharSequence m12349Z() {
        return getTitleText();
    }

    /* JADX INFO: renamed from: a0 */
    public void m12350a0(@StringRes int resId) {
        m23432j(resId);
    }

    /* JADX INFO: renamed from: b0 */
    public void m12351b0(CharSequence noteText) {
        m23433k(noteText);
    }

    /* JADX INFO: renamed from: c0 */
    public void m12352c0(String noteText) {
        m23434l(noteText);
    }

    /* JADX INFO: renamed from: d0 */
    public void m12353d0(boolean allCaps) {
        m23435m(allCaps);
    }

    /* JADX INFO: renamed from: e0 */
    public void m12354e0(int color) {
        m23436n(color);
    }

    @Override // p344j4.MiddleTextBlock
    /* JADX INFO: renamed from: f */
    public void mo12179f() {
        m23418T();
    }

    /* JADX INFO: renamed from: f0 */
    public void m12355f0(int color) {
        m23437o(color);
    }

    /* JADX INFO: renamed from: g0 */
    public void m12356g0(int drawableId) {
        m23438p(drawableId);
    }

    /* JADX INFO: renamed from: h0 */
    public void m12357h0(Boolean enabled) {
        m23439q(enabled);
    }

    /* JADX INFO: renamed from: i0 */
    public void m12358i0(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        m23440r(ellipsize);
    }

    /* JADX INFO: renamed from: j0 */
    public void m12359j0(int color) {
        m23441s(color);
    }

    /* JADX INFO: renamed from: k0 */
    public void m12360k0(@AttrRes int colorAttr) {
        m23442t(colorAttr);
    }

    /* JADX INFO: renamed from: l0 */
    public void m12361l0(int maxLines) {
        m23443u(maxLines);
    }

    /* JADX INFO: renamed from: m0 */
    public void m12362m0(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        m23444v(method);
    }

    /* JADX INFO: renamed from: n0 */
    public void m12363n0(@StringRes int resId) {
        m23446x(resId);
    }

    /* JADX INFO: renamed from: o0 */
    public void m12364o0(CharSequence summary) {
        m23447y(summary);
    }

    /* JADX INFO: renamed from: p0 */
    public void m12365p0(String summary) {
        m23448z(summary);
    }

    /* JADX INFO: renamed from: q0 */
    public void m12366q0(boolean allCaps) {
        m23399A(allCaps);
    }

    /* JADX INFO: renamed from: r0 */
    public void m12367r0(@ColorRes int color) {
        m23400B(color);
    }

    /* JADX INFO: renamed from: s0 */
    public void m12368s0(@AttrRes int color) {
        m23401C(color);
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitle(CharSequence title) {
        m23410L(title);
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleAllCaps(boolean allCaps) {
        m23412N(allCaps);
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleColor(@ColorRes int color) {
        m23413O(color);
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleMaxLines(int maxLines) {
        m23419U(maxLines);
    }

    /* JADX INFO: renamed from: t0 */
    public void m12369t0(Boolean enabled) {
        m23402D(enabled);
    }

    /* JADX INFO: renamed from: u0 */
    public void m12370u0(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        m23403E(ellipsize);
    }

    /* JADX INFO: renamed from: v0 */
    public void m12371v0(@AttrRes int color) {
        m23404F(color);
    }

    /* JADX INFO: renamed from: w0 */
    public void m12372w0(int maxLines) {
        m23405G(maxLines);
    }

    /* JADX INFO: renamed from: x0 */
    public void m12373x0(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        m23406H(method);
    }

    /* JADX INFO: renamed from: y0 */
    public void m12374y0(boolean state) {
        m23407I(state);
    }

    /* JADX INFO: renamed from: z0 */
    public void m12375z0(int visibility) {
        m23408J(visibility);
    }

    public MiddleTextBlockWrapper(TypedArray typedArray, Context context, Function1<? super Integer, ? extends View> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(context, C6505e.f17015K, C6505e.f17016L, C6505e.f17014J, C6505e.f17013I, typedArray.getString(C6509i.f17344d4), typedArray.getColorStateList(C6509i.f17280V3), typedArray.getResourceId(C6509i.f17304Y3, 0), TypedArrayExtensions.m12075c(typedArray, C6509i.f17336c4, context, C6502b.f16938T, 0, 8, null), typedArray.getResourceId(C6509i.f17312Z3, 0), (int) TypedArrayExtensions.m12075c(typedArray, C6509i.f17288W3, context, 0, 0, 8, null), (int) TypedArrayExtensions.m12075c(typedArray, C6509i.f17487v3, context, 0, 0, 8, null), typedArray.getBoolean(C6509i.f17272U3, false), typedArray.getBoolean(C6509i.f17328b4, false), typedArray.getInt(C6509i.f17320a4, Integer.MAX_VALUE), TypedArrayExtensions.m12077e(typedArray, C6509i.f17296X3), typedArray.getString(C6509i.f17200L3), typedArray.getColorStateList(C6509i.f17144E3), typedArray.getColorStateList(C6509i.f17160G3), TypedArrayExtensions.m12075c(typedArray, C6509i.f17192K3, context, C6502b.f16939U, 0, 8, null), typedArray.getResourceId(C6509i.f17168H3, 0), typedArray.getBoolean(C6509i.f17136D3, false), typedArray.getBoolean(C6509i.f17184J3, false), typedArray.getInt(C6509i.f17176I3, Integer.MAX_VALUE), TypedArrayExtensions.m12077e(typedArray, C6509i.f17152F3), typedArray.getString(C6509i.f17120B3), typedArray.getColorStateList(C6509i.f17479u3), typedArray.getColorStateList(C6509i.f17503x3), TypedArrayExtensions.m12075c(typedArray, C6509i.f17112A3, context, C6502b.f16939U, 0, 8, null), typedArray.getResourceId(C6509i.f17511y3, 0), typedArray.getInt(C6509i.f17128C3, 8), typedArray.getBoolean(C6509i.f17471t3, false), typedArray.getInt(C6509i.f17519z3, Integer.MAX_VALUE), TypedArrayExtensions.m12077e(typedArray, C6509i.f17495w3), typedArray.getResourceId(C6509i.f17256S3, 0), typedArray.getResourceId(C6509i.f17248R3, 0), typedArray.getResourceId(C6509i.f17264T3, 0), typedArray.getResourceId(C6509i.f17240Q3, 0), typedArray.getResourceId(C6509i.f17232P3, 0), typedArray.getResourceId(C6509i.f17208M3, 0), typedArray.getResourceId(C6509i.f17224O3, 0), typedArray.getResourceId(C6509i.f17216N3, 0), (TextBlockGravity) TypedArrayExtensions.m12079g(typedArray, C6509i.f17352e4, TextBlockGravity.Top, new a(TextBlockGravity.INSTANCE)), function1, interfaceC0107a);
    }
}
