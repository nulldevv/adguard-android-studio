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
import p053F2.SelectedItem3;
import p073H2.EndTextBlockWrapper;
import p073H2.MiddleTextBlockWrapper;
import p073H2.StackedBarChart3Wrapper;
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

/* JADX INFO: compiled from: ConstructTTTS.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u000e2\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0017\u0010\u0010J!\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010!J\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b)\u0010!J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b*\u0010!J\u0019\u0010+\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b+\u0010'J\u0019\u0010,\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b,\u0010'J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u0010!J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010!J\u0019\u0010/\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b/\u0010'J\u0019\u00100\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b0\u0010'J'\u00105\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u00104\u001a\u000201H\u0016¢\u0006\u0004\b5\u00106J-\u00108\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\b8\u00109R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR&\u0010N\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010M¨\u0006O"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructTTTS;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "LF2/g;", "item", "Le7/E;", "z", "(LF2/g;)V", "B", "()V", "Lkotlin/Function1;", "listener", "setOnItemSelectedListener", "(Lkotlin/jvm/functions/Function1;)V", "setItemSelectedQuietly", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "", "title", "setStartTitle", "(Ljava/lang/CharSequence;)V", "summary", "setStartSummary", "", "enabled", "setStartTitleCustomEnabled", "(Ljava/lang/Boolean;)V", "setStartSummaryCustomEnabled", "setMiddleTitle", "setMiddleSummary", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setEndTitle", "setEndSummary", "setEndTitleCustomEnabled", "setEndSummaryCustomEnabled", "", "start", "middle", "end", "A", "(JJJ)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "LH2/i;", "k", "LH2/i;", "startTextBlockWrapper", "LH2/b;", "l", "LH2/b;", "middleTextBlockWrapper", "LH2/a;", "m", "LH2/a;", "endTextBlockWrapper", "LH2/g;", "n", "LH2/g;", "stackedBarChartWrapper", "o", "LF2/g;", "selectedItemHandler", "Lkotlin/jvm/functions/Function1;", "itemSelectedListener", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructTTTS extends ConstructBase {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StartTextBlockWrapper startTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public MiddleTextBlockWrapper middleTextBlockWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public EndTextBlockWrapper endTextBlockWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public StackedBarChart3Wrapper stackedBarChartWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public SelectedItem3 selectedItemHandler;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Function1<? super SelectedItem3, Unit> itemSelectedListener;

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a */
    /* JADX INFO: compiled from: ConstructTTTS.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6646a extends Lambda implements Function1<TypedArray, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$a */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Integer, TextView> {
            public a(Object obj) {
                super(1, obj, ConstructTTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final TextView m23456b(int i10) {
                return (TextView) ((ConstructTTTS) this.receiver).findViewById(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
                return m23456b(num.intValue());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$b */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Integer, TextView> {
            public b(Object obj) {
                super(1, obj, ConstructTTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final TextView m23457b(int i10) {
                return (TextView) ((ConstructTTTS) this.receiver).findViewById(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
                return m23457b(num.intValue());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$c */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Integer, TextView> {
            public c(Object obj) {
                super(1, obj, ConstructTTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final TextView m23458b(int i10) {
                return (TextView) ((ConstructTTTS) this.receiver).findViewById(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
                return m23458b(num.intValue());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$d */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Integer, View> {
            public d(Object obj) {
                super(1, obj, ConstructTTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final View m23459b(int i10) {
                return ((ConstructTTTS) this.receiver).findViewById(i10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ View invoke(Integer num) {
                return m23459b(num.intValue());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$e */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<SelectedItem3, Boolean, Unit> f24754e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public e(Function2<? super SelectedItem3, ? super Boolean, Unit> function2) {
                super(1);
                this.f24754e = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m23460a(boolean z9) {
                this.f24754e.mo40893invoke(SelectedItem3.Start, Boolean.valueOf(z9));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m23460a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$f */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<SelectedItem3, Boolean, Unit> f24755e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(Function2<? super SelectedItem3, ? super Boolean, Unit> function2) {
                super(1);
                this.f24755e = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m23461a(boolean z9) {
                this.f24755e.mo40893invoke(SelectedItem3.Middle, Boolean.valueOf(z9));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m23461a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$g */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<SelectedItem3, Boolean, Unit> f24756e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public g(Function2<? super SelectedItem3, ? super Boolean, Unit> function2) {
                super(1);
                this.f24756e = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m23462a(boolean z9) {
                this.f24756e.mo40893invoke(SelectedItem3.End, Boolean.valueOf(z9));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m23462a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$h */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class h extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructTTTS f24757e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(ConstructTTTS constructTTTS) {
                super(0);
                this.f24757e = constructTTTS;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f24757e.isEnabled());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructTTTS$a$i */
        /* JADX INFO: compiled from: ConstructTTTS.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LF2/g;", "item", "", "selected", "Le7/E;", "a", "(LF2/g;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements Function2<SelectedItem3, Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructTTTS f24758e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(ConstructTTTS constructTTTS) {
                super(2);
                this.f24758e = constructTTTS;
            }

            /* JADX INFO: renamed from: a */
            public final void m23463a(SelectedItem3 item, boolean z9) {
                Intrinsics3.m34267g(item, "item");
                ConstructTTTS constructTTTS = this.f24758e;
                if (!z9) {
                    item = null;
                }
                constructTTTS.m23454z(item);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SelectedItem3 selectedItem3, Boolean bool) {
                m23463a(selectedItem3, bool.booleanValue());
                return Unit.f31232a;
            }
        }

        public C6646a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23455a(TypedArray useStyledAttributes) {
            Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
            h hVar = new h(ConstructTTTS.this);
            ConstructTTTS constructTTTS = ConstructTTTS.this;
            String string = useStyledAttributes.getString(C7998n.f30866R1);
            ColorStateList colorStateList = useStyledAttributes.getColorStateList(C7998n.f30854P1);
            int i10 = C7998n.f30860Q1;
            Context context = ConstructTTTS.this.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            float fM24010c = TypedArrayExtensions.m24010c(useStyledAttributes, i10, context, C7986b.f27296q, 0, 8, null);
            boolean z9 = useStyledAttributes.getBoolean(C7998n.f30848O1, false);
            String string2 = useStyledAttributes.getString(C7998n.f30842N1);
            ColorStateList colorStateList2 = useStyledAttributes.getColorStateList(C7998n.f30824K1);
            int i11 = C7998n.f30836M1;
            Context context2 = ConstructTTTS.this.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            constructTTTS.startTextBlockWrapper = new StartTextBlockWrapper(colorStateList, colorStateList2, fM24010c, TypedArrayExtensions.m24010c(useStyledAttributes, i11, context2, C7986b.f27301v, 0, 8, null), useStyledAttributes.getResourceId(C7998n.f30830L1, 0), z9, useStyledAttributes.getBoolean(C7998n.f30818J1, false), string, string2, useStyledAttributes.getColorStateList(C7998n.f30878T1), useStyledAttributes.getColorStateList(C7998n.f30872S1), new a(ConstructTTTS.this), hVar);
            ConstructTTTS constructTTTS2 = ConstructTTTS.this;
            String string3 = useStyledAttributes.getString(C7998n.f31081x1);
            ColorStateList colorStateList3 = useStyledAttributes.getColorStateList(C7998n.f31067v1);
            int i12 = C7998n.f31074w1;
            Context context3 = ConstructTTTS.this.getContext();
            Intrinsics3.m34266f(context3, "getContext(...)");
            float fM24010c2 = TypedArrayExtensions.m24010c(useStyledAttributes, i12, context3, C7986b.f27296q, 0, 8, null);
            boolean z10 = useStyledAttributes.getBoolean(C7998n.f31060u1, false);
            String string4 = useStyledAttributes.getString(C7998n.f31053t1);
            ColorStateList colorStateList4 = useStyledAttributes.getColorStateList(C7998n.f31032q1);
            int i13 = C7998n.f31046s1;
            Context context4 = ConstructTTTS.this.getContext();
            Intrinsics3.m34266f(context4, "getContext(...)");
            constructTTTS2.middleTextBlockWrapper = new MiddleTextBlockWrapper(colorStateList3, colorStateList4, fM24010c2, TypedArrayExtensions.m24010c(useStyledAttributes, i13, context4, C7986b.f27301v, 0, 8, null), useStyledAttributes.getResourceId(C7998n.f31039r1, 0), z10, useStyledAttributes.getBoolean(C7998n.f31025p1, false), string3, string4, useStyledAttributes.getColorStateList(C7998n.f31095z1), useStyledAttributes.getColorStateList(C7998n.f31088y1), new b(ConstructTTTS.this), hVar);
            ConstructTTTS constructTTTS3 = ConstructTTTS.this;
            String string5 = useStyledAttributes.getString(C7998n.f31004m1);
            ColorStateList colorStateList5 = useStyledAttributes.getColorStateList(C7998n.f30990k1);
            int i14 = C7998n.f30997l1;
            Context context5 = ConstructTTTS.this.getContext();
            Intrinsics3.m34266f(context5, "getContext(...)");
            float fM24010c3 = TypedArrayExtensions.m24010c(useStyledAttributes, i14, context5, C7986b.f27296q, 0, 8, null);
            boolean z11 = useStyledAttributes.getBoolean(C7998n.f30983j1, false);
            String string6 = useStyledAttributes.getString(C7998n.f30976i1);
            ColorStateList colorStateList6 = useStyledAttributes.getColorStateList(C7998n.f30955f1);
            int i15 = C7998n.f30969h1;
            Context context6 = ConstructTTTS.this.getContext();
            Intrinsics3.m34266f(context6, "getContext(...)");
            constructTTTS3.endTextBlockWrapper = new EndTextBlockWrapper(colorStateList5, colorStateList6, fM24010c3, TypedArrayExtensions.m24010c(useStyledAttributes, i15, context6, C7986b.f27301v, 0, 8, null), useStyledAttributes.getResourceId(C7998n.f30962g1, 0), z11, useStyledAttributes.getBoolean(C7998n.f30948e1, false), string5, string6, useStyledAttributes.getColorStateList(C7998n.f31018o1), useStyledAttributes.getColorStateList(C7998n.f31011n1), new c(ConstructTTTS.this), hVar);
            ConstructTTTS constructTTTS4 = ConstructTTTS.this;
            Context context7 = constructTTTS4.getContext();
            Intrinsics3.m34266f(context7, "getContext(...)");
            Context contextM40395c = StyleExtensions.m40395c(context7, C7986b.f27285f);
            Context context8 = ConstructTTTS.this.getContext();
            Intrinsics3.m34266f(context8, "getContext(...)");
            constructTTTS4.stackedBarChartWrapper = new StackedBarChart3Wrapper(ContextExtensions2.m23985e(contextM40395c, context8, C7986b.f27295p), useStyledAttributes.getResourceId(C7998n.f30788E1, 0), useStyledAttributes.getResourceId(C7998n.f30800G1, 0), useStyledAttributes.getResourceId(C7998n.f30812I1, 0), useStyledAttributes.getInt(C7998n.f30806H1, 1), useStyledAttributes.getColor(C7998n.f30776C1, 0), useStyledAttributes.getInt(C7998n.f30794F1, 1), useStyledAttributes.getColor(C7998n.f30769B1, 0), useStyledAttributes.getInt(C7998n.f30782D1, 1), useStyledAttributes.getColor(C7998n.f30762A1, 0), new d(ConstructTTTS.this));
            i iVar = new i(ConstructTTTS.this);
            StartTextBlockWrapper startTextBlockWrapper = ConstructTTTS.this.startTextBlockWrapper;
            EndTextBlockWrapper endTextBlockWrapper = null;
            if (startTextBlockWrapper == null) {
                Intrinsics3.m34284x("startTextBlockWrapper");
                startTextBlockWrapper = null;
            }
            startTextBlockWrapper.m4309f(new e(iVar));
            MiddleTextBlockWrapper middleTextBlockWrapper = ConstructTTTS.this.middleTextBlockWrapper;
            if (middleTextBlockWrapper == null) {
                Intrinsics3.m34284x("middleTextBlockWrapper");
                middleTextBlockWrapper = null;
            }
            middleTextBlockWrapper.m4309f(new f(iVar));
            EndTextBlockWrapper endTextBlockWrapper2 = ConstructTTTS.this.endTextBlockWrapper;
            if (endTextBlockWrapper2 == null) {
                Intrinsics3.m34284x("endTextBlockWrapper");
            } else {
                endTextBlockWrapper = endTextBlockWrapper2;
            }
            endTextBlockWrapper.m4309f(new g(iVar));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m23455a(typedArray);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructTTTS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: B */
    private final void m23444B() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        StartTextBlockWrapper startTextBlockWrapper = this.startTextBlockWrapper;
        Boolean boolValueOf3 = null;
        if (startTextBlockWrapper == null) {
            Intrinsics3.m34284x("startTextBlockWrapper");
            startTextBlockWrapper = null;
        }
        SelectedItem3 selectedItem3 = this.selectedItemHandler;
        if (selectedItem3 != null) {
            boolValueOf = Boolean.valueOf(selectedItem3 == SelectedItem3.Start);
        } else {
            boolValueOf = null;
        }
        startTextBlockWrapper.m4314m(boolValueOf);
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper == null) {
            Intrinsics3.m34284x("middleTextBlockWrapper");
            middleTextBlockWrapper = null;
        }
        SelectedItem3 selectedItem4 = this.selectedItemHandler;
        if (selectedItem4 != null) {
            boolValueOf2 = Boolean.valueOf(selectedItem4 == SelectedItem3.Middle);
        } else {
            boolValueOf2 = null;
        }
        middleTextBlockWrapper.m4314m(boolValueOf2);
        EndTextBlockWrapper endTextBlockWrapper = this.endTextBlockWrapper;
        if (endTextBlockWrapper == null) {
            Intrinsics3.m34284x("endTextBlockWrapper");
            endTextBlockWrapper = null;
        }
        SelectedItem3 selectedItem5 = this.selectedItemHandler;
        if (selectedItem5 != null) {
            boolValueOf3 = Boolean.valueOf(selectedItem5 == SelectedItem3.End);
        }
        endTextBlockWrapper.m4314m(boolValueOf3);
    }

    /* JADX INFO: renamed from: A */
    public void m23453A(long start, long middle, long end) {
        StackedBarChart3Wrapper stackedBarChart3Wrapper = this.stackedBarChartWrapper;
        if (stackedBarChart3Wrapper == null) {
            Intrinsics3.m34284x("stackedBarChartWrapper");
            stackedBarChart3Wrapper = null;
        }
        stackedBarChart3Wrapper.m4292j(start, middle, end);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) throws Throwable {
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructTTTS = C7998n.f30941d1;
        Intrinsics3.m34266f(ConstructTTTS, "ConstructTTTS");
        ResourceExtensions.m40385d(context, set, ConstructTTTS, defStyleAttr, defStyleRes, new C6646a());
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

    public final void setItemSelectedQuietly(SelectedItem3 item) {
        Function1<? super SelectedItem3, Unit> function1 = this.itemSelectedListener;
        this.itemSelectedListener = null;
        m23454z(item);
        this.itemSelectedListener = function1;
    }

    public void setMiddleSummary(CharSequence summary) {
        Intrinsics3.m34267g(summary, "summary");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper == null) {
            Intrinsics3.m34284x("middleTextBlockWrapper");
            middleTextBlockWrapper = null;
        }
        middleTextBlockWrapper.m4265n(summary);
    }

    public void setMiddleSummaryCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper == null) {
            Intrinsics3.m34284x("middleTextBlockWrapper");
            middleTextBlockWrapper = null;
        }
        middleTextBlockWrapper.m4266o(enabled);
    }

    public void setMiddleTitle(CharSequence title) {
        Intrinsics3.m34267g(title, "title");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper == null) {
            Intrinsics3.m34284x("middleTextBlockWrapper");
            middleTextBlockWrapper = null;
        }
        middleTextBlockWrapper.m4267p(title);
    }

    public void setMiddleTitleCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper == null) {
            Intrinsics3.m34284x("middleTextBlockWrapper");
            middleTextBlockWrapper = null;
        }
        middleTextBlockWrapper.m4268q(enabled);
    }

    public final void setOnItemSelectedListener(Function1<? super SelectedItem3, Unit> listener) {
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

    /* JADX INFO: renamed from: z */
    public final void m23454z(SelectedItem3 item) {
        this.selectedItemHandler = item;
        m23444B();
        Function1<? super SelectedItem3, Unit> function1 = this.itemSelectedListener;
        if (function1 != null) {
            function1.invoke(item);
        }
    }

    public /* synthetic */ ConstructTTTS(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C7986b.f27285f : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructTTTS(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C7991g.f28461x5, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
