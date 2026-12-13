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

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a, reason: use source file name */
/* JADX INFO: compiled from: EndTextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001DB=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00112\b\b\u0001\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u0019\u0010 \u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0013J\u0019\u0010!\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0013J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0013J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0013J\u0019\u0010.\u001a\u00020\u00112\b\u0010-\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b.\u0010\u0019J\u0019\u0010/\u001a\u00020\u00112\b\u0010-\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b/\u0010\u001cJ\u0019\u00100\u001a\u00020\u00112\b\b\u0001\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0013J\u0019\u00101\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0013J\u0019\u00102\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0013J\u0017\u00103\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b3\u0010%J\u0017\u00104\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0013J\u0017\u00105\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b5\u0010+J\u0019\u00107\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b7\u0010\u0019J\u0019\u00108\u001a\u00020\u00112\b\b\u0001\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b8\u0010\u0013J\u0017\u00109\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b9\u0010\u0013J\u0017\u0010:\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b:\u0010+J\u0017\u0010<\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\fH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010=J\u0019\u0010@\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bB\u0010AJ\u0019\u0010C\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bC\u0010A¨\u0006E"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "Lq4/a;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V", "drawableId", "Lm6/E;", "u0", "(I)V", "visibility", "o0", "", "title", "r0", "(Ljava/lang/String;)V", "", "q0", "(Ljava/lang/CharSequence;)V", "resId", "p0", TypedValues.Custom.S_COLOR, "s0", "t0", "Landroid/text/method/MovementMethod;", "method", "y0", "(Landroid/text/method/MovementMethod;)V", "maxLines", "x0", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "w0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "A0", "summary", "g0", "f0", "e0", "h0", "i0", "m0", "l0", "k0", "noteText", "a0", "Z", "d0", "c0", "state", "z0", "(Z)V", "n0", "enabled", "v0", "(Ljava/lang/Boolean;)V", "j0", "b0", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EndTextBlockWrapper extends AbstractTextBlockWrapper {

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a$a */
    /* JADX INFO: compiled from: EndTextBlockWrapper.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<Integer, TextBlockGravity> {
        public a(Object obj) {
            super(1, obj, TextBlockGravity.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
        }

        /* JADX INFO: renamed from: a */
        public final TextBlockGravity m12338a(int i9) {
            return (TextBlockGravity) Countable.a.ofOrNull$default((TextBlockGravity.Companion) this.f16752e, i9, null, 2, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextBlockGravity invoke(Integer num) {
            return m12338a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndTextBlockWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.a$b$a */
        /* JADX INFO: compiled from: EndTextBlockWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "a", "(Landroid/content/res/TypedArray;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TypedArray, EndTextBlockWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f11181e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, View> f11182i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f11183j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Context context, Function1<? super Integer, ? extends View> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f11181e = context;
                this.f11182i = function1;
                this.f11183j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EndTextBlockWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new EndTextBlockWrapper(useStyledAttributes, this.f11181e, this.f11182i, this.f11183j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EndTextBlockWrapper m12339a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] EndTextBlock = C6509i.f17405l1;
            Intrinsics.m19858e(EndTextBlock, "EndTextBlock");
            return (EndTextBlockWrapper) ResourceExtensions.m290c(context, set, EndTextBlock, defStyleAttr, defStyleRes, new a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EndTextBlockWrapper(TypedArray typedArray, Context context, Function1 function1, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC0107a);
    }

    /* JADX INFO: renamed from: A0 */
    public void m12310A0(int visibility) {
        m23422X(visibility);
    }

    /* JADX INFO: renamed from: Z */
    public void m12311Z(@StringRes int resId) {
        m23432j(resId);
    }

    /* JADX INFO: renamed from: a0 */
    public void m12312a0(String noteText) {
        m23434l(noteText);
    }

    /* JADX INFO: renamed from: b0 */
    public void m12313b0(Boolean enabled) {
        m23439q(enabled);
    }

    /* JADX INFO: renamed from: c0 */
    public void m12314c0(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        m23440r(ellipsize);
    }

    /* JADX INFO: renamed from: d0 */
    public void m12315d0(int maxLines) {
        m23443u(maxLines);
    }

    /* JADX INFO: renamed from: e0 */
    public void m12316e0(@StringRes int resId) {
        m23446x(resId);
    }

    /* JADX INFO: renamed from: f0 */
    public void m12317f0(CharSequence summary) {
        m23447y(summary);
    }

    /* JADX INFO: renamed from: g0 */
    public void m12318g0(String summary) {
        m23448z(summary);
    }

    /* JADX INFO: renamed from: h0 */
    public void m12319h0(@ColorRes int color) {
        m23400B(color);
    }

    /* JADX INFO: renamed from: i0 */
    public void m12320i0(@AttrRes int color) {
        m23401C(color);
    }

    /* JADX INFO: renamed from: j0 */
    public void m12321j0(Boolean enabled) {
        m23402D(enabled);
    }

    /* JADX INFO: renamed from: k0 */
    public void m12322k0(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        m23403E(ellipsize);
    }

    /* JADX INFO: renamed from: l0 */
    public void m12323l0(int maxLines) {
        m23405G(maxLines);
    }

    /* JADX INFO: renamed from: m0 */
    public void m12324m0(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        m23406H(method);
    }

    /* JADX INFO: renamed from: n0 */
    public void m12325n0(boolean state) {
        m23407I(state);
    }

    /* JADX INFO: renamed from: o0 */
    public void m12326o0(int visibility) {
        m23408J(visibility);
    }

    /* JADX INFO: renamed from: p0 */
    public void m12327p0(@StringRes int resId) {
        m23409K(resId);
    }

    /* JADX INFO: renamed from: q0 */
    public void m12328q0(CharSequence title) {
        m23410L(title);
    }

    /* JADX INFO: renamed from: r0 */
    public void m12329r0(String title) {
        m23411M(title);
    }

    /* JADX INFO: renamed from: s0 */
    public void m12330s0(@ColorRes int color) {
        m23413O(color);
    }

    /* JADX INFO: renamed from: t0 */
    public void m12331t0(@AttrRes int color) {
        m23414P(color);
    }

    /* JADX INFO: renamed from: u0 */
    public void m12332u0(@DrawableRes int drawableId) {
        m23415Q(drawableId);
    }

    /* JADX INFO: renamed from: v0 */
    public void m12333v0(Boolean enabled) {
        m23416R(enabled);
    }

    /* JADX INFO: renamed from: w0 */
    public void m12334w0(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        m23417S(ellipsize);
    }

    /* JADX INFO: renamed from: x0 */
    public void m12335x0(int maxLines) {
        m23419U(maxLines);
    }

    /* JADX INFO: renamed from: y0 */
    public void m12336y0(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        m23420V(method);
    }

    /* JADX INFO: renamed from: z0 */
    public void m12337z0(boolean state) {
        m23421W(state);
    }

    public EndTextBlockWrapper(TypedArray typedArray, Context context, Function1<? super Integer, ? extends View> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(context, C6505e.f17049o, C6505e.f17050p, C6505e.f17048n, C6505e.f17047m, typedArray.getString(C6509i.f17270U1), typedArray.getColorStateList(C6509i.f17222O1), 0, TypedArrayExtensions.m12075c(typedArray, C6509i.f17262T1, context, C6502b.f16938T, 0, 8, null), typedArray.getResourceId(C6509i.f17246R1, 0), (int) TypedArrayExtensions.m12075c(typedArray, C6509i.f17230P1, context, 0, 0, 8, null), (int) TypedArrayExtensions.m12075c(typedArray, C6509i.f17429o1, context, 0, 0, 8, null), typedArray.getBoolean(C6509i.f17214N1, false), typedArray.getBoolean(C6509i.f17254S1, false), typedArray.getInt(C6509i.f17278V1, Integer.MAX_VALUE), TypedArrayExtensions.m12078f(typedArray, C6509i.f17238Q1), typedArray.getString(C6509i.f17134D1), typedArray.getColorStateList(C6509i.f17501x1), typedArray.getColorStateList(C6509i.f17517z1), TypedArrayExtensions.m12075c(typedArray, C6509i.f17126C1, context, C6502b.f16939U, 0, 8, null), typedArray.getResourceId(C6509i.f17110A1, 0), typedArray.getBoolean(C6509i.f17493w1, false), typedArray.getBoolean(C6509i.f17118B1, false), typedArray.getInt(C6509i.f17142E1, Integer.MAX_VALUE), TypedArrayExtensions.m12078f(typedArray, C6509i.f17509y1), typedArray.getString(C6509i.f17469t1), typedArray.getColorStateList(C6509i.f17421n1), typedArray.getColorStateList(C6509i.f17445q1), TypedArrayExtensions.m12075c(typedArray, C6509i.f17461s1, context, C6502b.f16939U, 0, 8, null), typedArray.getResourceId(C6509i.f17453r1, 0), typedArray.getInt(C6509i.f17485v1, 8), typedArray.getBoolean(C6509i.f17413m1, false), typedArray.getInt(C6509i.f17477u1, Integer.MAX_VALUE), TypedArrayExtensions.m12078f(typedArray, C6509i.f17437p1), typedArray.getResourceId(C6509i.f17198L1, 0), typedArray.getResourceId(C6509i.f17190K1, 0), typedArray.getResourceId(C6509i.f17206M1, 0), typedArray.getResourceId(C6509i.f17182J1, 0), typedArray.getResourceId(C6509i.f17174I1, 0), typedArray.getResourceId(C6509i.f17150F1, 0), typedArray.getResourceId(C6509i.f17166H1, 0), typedArray.getResourceId(C6509i.f17158G1, 0), (TextBlockGravity) TypedArrayExtensions.m12079g(typedArray, C6509i.f17286W1, TextBlockGravity.Top, new a(TextBlockGravity.INSTANCE)), function1, interfaceC0107a, 128, 0, null);
    }
}
