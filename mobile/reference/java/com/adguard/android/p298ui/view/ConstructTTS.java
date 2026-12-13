package com.adguard.android.p298ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase;
import p053F2.SelectedItem2;
import p073H2.EndTextBlockWrapper;
import p073H2.StackedBarChart2Wrapper;
import p073H2.StartTextBlockWrapper;
import p315e.C7986b;
import p315e.C7991g;
import p315e.C7998n;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p538y3.StyleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructTTS.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010\u001eJ\u0019\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b&\u0010\u001eJ\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010\u001eJ\u0019\u0010(\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b(\u0010$J\u0019\u0010)\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b)\u0010$J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J-\u00100\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b2\u0010\u0014J\u000f\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u00104R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR&\u0010F\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructTTS;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lkotlin/Function1;", "LF2/f;", "Le7/E;", "listener", "setOnItemSelectedListener", "(Lkotlin/jvm/functions/Function1;)V", "item", "setItemSelectedQuietly", "(LF2/f;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "", "title", "setStartTitle", "(Ljava/lang/CharSequence;)V", "summary", "setStartSummary", "", "enabled", "setStartTitleCustomEnabled", "(Ljava/lang/Boolean;)V", "setStartSummaryCustomEnabled", "setEndTitle", "setEndSummary", "setEndTitleCustomEnabled", "setEndSummaryCustomEnabled", "", "start", "end", "y", "(JJ)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "x", "z", "()V", "LH2/i;", "k", "LH2/i;", "startTextBlockWrapper", "LH2/a;", "l", "LH2/a;", "endTextBlockWrapper", "LH2/e;", "m", "LH2/e;", "stackedBarChartWrapper", "n", "LF2/f;", "selectedItemHandler", "o", "Lkotlin/jvm/functions/Function1;", "itemSelectedListener", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructTTS extends ConstructBase {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StartTextBlockWrapper startTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public EndTextBlockWrapper endTextBlockWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public StackedBarChart2Wrapper stackedBarChartWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public SelectedItem2 selectedItemHandler;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Function1<? super SelectedItem2, Unit> itemSelectedListener;

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a */
    /* JADX INFO: compiled from: ConstructTTS.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6645a extends Lambda implements Function1<TypedArray, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a$a */
        /* JADX INFO: compiled from: ConstructTTS.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Integer, TextView> {
            public a(Object obj) {
                super(1, obj, ConstructTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final TextView m23438b(int i10) {
                return (TextView) ((ConstructTTS) this.receiver).findViewById(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
                return m23438b(num.intValue());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a$b */
        /* JADX INFO: compiled from: ConstructTTS.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Integer, TextView> {
            public b(Object obj) {
                super(1, obj, ConstructTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final TextView m23439b(int i10) {
                return (TextView) ((ConstructTTS) this.receiver).findViewById(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
                return m23439b(num.intValue());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a$c */
        /* JADX INFO: compiled from: ConstructTTS.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Integer, View> {
            public c(Object obj) {
                super(1, obj, ConstructTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final View m23440b(int i10) {
                return ((ConstructTTS) this.receiver).findViewById(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ View invoke(Integer num) {
                return m23440b(num.intValue());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a$d */
        /* JADX INFO: compiled from: ConstructTTS.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<SelectedItem2, Boolean, Unit> f24743e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(Function2<? super SelectedItem2, ? super Boolean, Unit> function2) {
                super(1);
                this.f24743e = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m23441a(boolean z9) {
                this.f24743e.mo40893invoke(SelectedItem2.Start, Boolean.valueOf(z9));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m23441a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a$e */
        /* JADX INFO: compiled from: ConstructTTS.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<SelectedItem2, Boolean, Unit> f24744e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public e(Function2<? super SelectedItem2, ? super Boolean, Unit> function2) {
                super(1);
                this.f24744e = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m23442a(boolean z9) {
                this.f24744e.mo40893invoke(SelectedItem2.End, Boolean.valueOf(z9));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m23442a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a$f */
        /* JADX INFO: compiled from: ConstructTTS.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class f extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructTTS f24745e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstructTTS constructTTS) {
                super(0);
                this.f24745e = constructTTS;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f24745e.isEnabled());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTS$a$g */
        /* JADX INFO: compiled from: ConstructTTS.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LF2/f;", "item", "", "selected", "Le7/E;", "a", "(LF2/f;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function2<SelectedItem2, Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructTTS f24746e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(ConstructTTS constructTTS) {
                super(2);
                this.f24746e = constructTTS;
            }

            /* JADX INFO: renamed from: a */
            public final void m23443a(SelectedItem2 item, boolean z9) {
                Intrinsics3.m34267g(item, "item");
                ConstructTTS constructTTS = this.f24746e;
                if (!z9) {
                    item = null;
                }
                constructTTS.m23434x(item);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SelectedItem2 selectedItem2, Boolean bool) {
                m23443a(selectedItem2, bool.booleanValue());
                return Unit.f31232a;
            }
        }

        public C6645a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23437a(TypedArray useStyledAttributes) {
            Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
            f fVar = new f(ConstructTTS.this);
            ConstructTTS constructTTS = ConstructTTS.this;
            String string = useStyledAttributes.getString(C7998n.f30907Y0);
            ColorStateList colorStateList = useStyledAttributes.getColorStateList(C7998n.f30895W0);
            int i10 = C7998n.f30901X0;
            Context context = ConstructTTS.this.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            float fM24010c = TypedArrayExtensions.m24010c(useStyledAttributes, i10, context, C7986b.f27296q, 0, 8, null);
            boolean z9 = useStyledAttributes.getBoolean(C7998n.f30889V0, false);
            String string2 = useStyledAttributes.getString(C7998n.f30883U0);
            ColorStateList colorStateList2 = useStyledAttributes.getColorStateList(C7998n.f30865R0);
            int i11 = C7998n.f30877T0;
            Context context2 = ConstructTTS.this.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            constructTTS.startTextBlockWrapper = new StartTextBlockWrapper(colorStateList, colorStateList2, fM24010c, TypedArrayExtensions.m24010c(useStyledAttributes, i11, context2, C7986b.f27301v, 0, 8, null), useStyledAttributes.getResourceId(C7998n.f30871S0, 0), z9, useStyledAttributes.getBoolean(C7998n.f30859Q0, false), string, string2, useStyledAttributes.getColorStateList(C7998n.f30920a1), useStyledAttributes.getColorStateList(C7998n.f30913Z0), new a(ConstructTTS.this), fVar);
            ConstructTTS constructTTS2 = ConstructTTS.this;
            String string3 = useStyledAttributes.getString(C7998n.f30799G0);
            ColorStateList colorStateList3 = useStyledAttributes.getColorStateList(C7998n.f30787E0);
            int i12 = C7998n.f30793F0;
            Context context3 = ConstructTTS.this.getContext();
            Intrinsics3.m34266f(context3, "getContext(...)");
            float fM24010c2 = TypedArrayExtensions.m24010c(useStyledAttributes, i12, context3, C7986b.f27296q, 0, 8, null);
            boolean z10 = useStyledAttributes.getBoolean(C7998n.f30781D0, false);
            String string4 = useStyledAttributes.getString(C7998n.f30775C0);
            ColorStateList colorStateList4 = useStyledAttributes.getColorStateList(C7998n.f31094z0);
            int i13 = C7998n.f30768B0;
            Context context4 = ConstructTTS.this.getContext();
            Intrinsics3.m34266f(context4, "getContext(...)");
            constructTTS2.endTextBlockWrapper = new EndTextBlockWrapper(colorStateList3, colorStateList4, fM24010c2, TypedArrayExtensions.m24010c(useStyledAttributes, i13, context4, C7986b.f27301v, 0, 8, null), useStyledAttributes.getResourceId(C7998n.f30761A0, 0), z10, useStyledAttributes.getBoolean(C7998n.f31087y0, false), string3, string4, useStyledAttributes.getColorStateList(C7998n.f30811I0), useStyledAttributes.getColorStateList(C7998n.f30805H0), new b(ConstructTTS.this), fVar);
            ConstructTTS constructTTS3 = ConstructTTS.this;
            Context context5 = constructTTS3.getContext();
            Intrinsics3.m34266f(context5, "getContext(...)");
            Context contextM40395c = StyleExtensions.m40395c(context5, C7986b.f27284e);
            Context context6 = ConstructTTS.this.getContext();
            Intrinsics3.m34266f(context6, "getContext(...)");
            constructTTS3.stackedBarChartWrapper = new StackedBarChart2Wrapper(ContextExtensions2.m23985e(contextM40395c, context6, C7986b.f27295p), useStyledAttributes.getResourceId(C7998n.f30835M0, 0), useStyledAttributes.getResourceId(C7998n.f30841N0, 0), useStyledAttributes.getResourceId(C7998n.f30853P0, 0), useStyledAttributes.getInt(C7998n.f30847O0, 1), useStyledAttributes.getColor(C7998n.f30823K0, 0), useStyledAttributes.getInt(C7998n.f30829L0, 1), useStyledAttributes.getColor(C7998n.f30817J0, 0), new c(ConstructTTS.this));
            g gVar = new g(ConstructTTS.this);
            StartTextBlockWrapper startTextBlockWrapper = ConstructTTS.this.startTextBlockWrapper;
            EndTextBlockWrapper endTextBlockWrapper = null;
            if (startTextBlockWrapper == null) {
                Intrinsics3.m34284x("startTextBlockWrapper");
                startTextBlockWrapper = null;
            }
            startTextBlockWrapper.m4309f(new d(gVar));
            EndTextBlockWrapper endTextBlockWrapper2 = ConstructTTS.this.endTextBlockWrapper;
            if (endTextBlockWrapper2 == null) {
                Intrinsics3.m34284x("endTextBlockWrapper");
            } else {
                endTextBlockWrapper = endTextBlockWrapper2;
            }
            endTextBlockWrapper.m4309f(new e(gVar));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m23437a(typedArray);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructTTS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) throws Throwable {
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructTTS = C7998n.f31080x0;
        Intrinsics3.m34266f(ConstructTTS, "ConstructTTS");
        ResourceExtensions.m40385d(context, set, ConstructTTS, defStyleAttr, defStyleRes, new C6645a());
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
    }

    public void setEndSummary(CharSequence summary) {
        Intrinsics3.m34267g(summary, "summary");
        EndTextBlockWrapper endTextBlockWrapper = this.endTextBlockWrapper;
        if (endTextBlockWrapper == null) {
            Intrinsics3.m34284x("endTextBlockWrapper");
            endTextBlockWrapper = null;
        }
        endTextBlockWrapper.m4261n(summary);
    }

    public void setEndSummaryCustomEnabled(Boolean enabled) {
        EndTextBlockWrapper endTextBlockWrapper = this.endTextBlockWrapper;
        if (endTextBlockWrapper == null) {
            Intrinsics3.m34284x("endTextBlockWrapper");
            endTextBlockWrapper = null;
        }
        endTextBlockWrapper.m4262o(enabled);
    }

    public void setEndTitle(CharSequence title) {
        Intrinsics3.m34267g(title, "title");
        EndTextBlockWrapper endTextBlockWrapper = this.endTextBlockWrapper;
        if (endTextBlockWrapper == null) {
            Intrinsics3.m34284x("endTextBlockWrapper");
            endTextBlockWrapper = null;
        }
        endTextBlockWrapper.m4263p(title);
    }

    public void setEndTitleCustomEnabled(Boolean enabled) {
        EndTextBlockWrapper endTextBlockWrapper = this.endTextBlockWrapper;
        if (endTextBlockWrapper == null) {
            Intrinsics3.m34284x("endTextBlockWrapper");
            endTextBlockWrapper = null;
        }
        endTextBlockWrapper.m4264q(enabled);
    }

    public final void setItemSelectedQuietly(SelectedItem2 item) {
        Function1<? super SelectedItem2, Unit> function1 = this.itemSelectedListener;
        this.itemSelectedListener = null;
        m23434x(item);
        this.itemSelectedListener = function1;
    }

    public final void setOnItemSelectedListener(Function1<? super SelectedItem2, Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.itemSelectedListener = listener;
    }

    public void setStartSummary(CharSequence summary) {
        Intrinsics3.m34267g(summary, "summary");
        StartTextBlockWrapper startTextBlockWrapper = this.startTextBlockWrapper;
        if (startTextBlockWrapper == null) {
            Intrinsics3.m34284x("startTextBlockWrapper");
            startTextBlockWrapper = null;
        }
        startTextBlockWrapper.m4298n(summary);
    }

    public void setStartSummaryCustomEnabled(Boolean enabled) {
        StartTextBlockWrapper startTextBlockWrapper = this.startTextBlockWrapper;
        if (startTextBlockWrapper == null) {
            Intrinsics3.m34284x("startTextBlockWrapper");
            startTextBlockWrapper = null;
        }
        startTextBlockWrapper.m4299o(enabled);
    }

    public void setStartTitle(CharSequence title) {
        Intrinsics3.m34267g(title, "title");
        StartTextBlockWrapper startTextBlockWrapper = this.startTextBlockWrapper;
        if (startTextBlockWrapper == null) {
            Intrinsics3.m34284x("startTextBlockWrapper");
            startTextBlockWrapper = null;
        }
        startTextBlockWrapper.m4300p(title);
    }

    public void setStartTitleCustomEnabled(Boolean enabled) {
        StartTextBlockWrapper startTextBlockWrapper = this.startTextBlockWrapper;
        if (startTextBlockWrapper == null) {
            Intrinsics3.m34284x("startTextBlockWrapper");
            startTextBlockWrapper = null;
        }
        startTextBlockWrapper.m4301q(enabled);
    }

    /* JADX INFO: renamed from: x */
    public final void m23434x(SelectedItem2 item) {
        this.selectedItemHandler = item;
        m23436z();
        Function1<? super SelectedItem2, Unit> function1 = this.itemSelectedListener;
        if (function1 != null) {
            function1.invoke(item);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m23435y(long start, long end) {
        StackedBarChart2Wrapper stackedBarChart2Wrapper = this.stackedBarChartWrapper;
        if (stackedBarChart2Wrapper == null) {
            Intrinsics3.m34284x("stackedBarChartWrapper");
            stackedBarChart2Wrapper = null;
        }
        stackedBarChart2Wrapper.m4282h(start, end);
    }

    /* JADX INFO: renamed from: z */
    public final void m23436z() {
        Boolean boolValueOf;
        StartTextBlockWrapper startTextBlockWrapper = this.startTextBlockWrapper;
        Boolean boolValueOf2 = null;
        if (startTextBlockWrapper == null) {
            Intrinsics3.m34284x("startTextBlockWrapper");
            startTextBlockWrapper = null;
        }
        SelectedItem2 selectedItem2 = this.selectedItemHandler;
        if (selectedItem2 != null) {
            boolValueOf = Boolean.valueOf(selectedItem2 == SelectedItem2.Start);
        } else {
            boolValueOf = null;
        }
        startTextBlockWrapper.m4314m(boolValueOf);
        EndTextBlockWrapper endTextBlockWrapper = this.endTextBlockWrapper;
        if (endTextBlockWrapper == null) {
            Intrinsics3.m34284x("endTextBlockWrapper");
            endTextBlockWrapper = null;
        }
        SelectedItem2 selectedItem3 = this.selectedItemHandler;
        if (selectedItem3 != null) {
            boolValueOf2 = Boolean.valueOf(selectedItem3 == SelectedItem2.End);
        }
        endTextBlockWrapper.m4314m(boolValueOf2);
    }

    public /* synthetic */ ConstructTTS(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C7986b.f27284e : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructTTS(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C7991g.f28454w5, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
