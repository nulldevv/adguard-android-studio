package p013B3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.extension.ContextExtensions2;
import p012B2.BooleanExtensions2;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p040E3.Buttons;
import p175T3.ApplyConfigExtensions;
import p175T3.ShadowExtensions2;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6506f;
import p362l2.C6508h;
import p376m6.Unit;
import p386n6._Collections;
import p503z3.Dialog;
import p503z3.DialogType;
import p503z3.DialogViewExtensions;
import p503z3.LandscapePreviewIds;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref2;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B3.m, reason: use source file name */
/* JADX INFO: compiled from: DefaultDialogInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\u00020\u001a*\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001e\u001a\u00020\f*\u00020\u001d2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010!\u001a\u00020\f*\u00020 2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\u00020\f*\u00020#2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\u0012*\u00020\u001aH\u0003¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0018\u00105\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010:R\u0014\u0010>\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006A"}, m19802d2 = {"LB3/m;", "LB3/n;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "rootView", "Lz3/b;", "dialogInterface", "Lkotlin/Function0;", "Lm6/E;", "dismissWithAnimation", "dismissImmediately", "o", "(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V", "parent", "", "containerId", "LE3/c;", "config", "Landroid/widget/Button;", "r", "(Landroid/view/ViewGroup;ILE3/c;Lz3/b;)Landroid/widget/Button;", "LB3/r;", "Landroid/view/View;", "t", "(LB3/r;Landroid/view/ViewGroup;ILz3/b;)Landroid/view/View;", "LB3/l;", "v", "(LB3/l;Landroid/view/ViewGroup;ILz3/b;)V", "LB3/k;", "u", "(LB3/k;Landroid/view/ViewGroup;ILz3/b;)V", "LB3/o;", "w", "(LB3/o;Landroid/view/ViewGroup;I)V", "s", "(Landroid/view/View;)I", "dialogLayout", "x", "(Landroid/view/ViewGroup;I)V", "", "j", "Z", "compactScrollButtons", "k", "compactRearrangePreview", "l", "buttonsAbove", "m", "LB3/r;", "previewInfo", "n", "LB3/l;", "customViewInfo", "LB3/p;", "LB3/p;", "inflaterHolder", "f", "()I", "layoutId", "p", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultDialogInflater extends DialogInflater<Object> {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f230q = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DefaultDialogInflater.class));

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean compactScrollButtons;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean compactRearrangePreview;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean buttonsAbove;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public C0090r previewInfo;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public C0084l customViewInfo;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public LayoutInflaterHolder inflaterHolder;

    /* JADX INFO: renamed from: B3.m$b */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<TypedArray, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f237e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref2 ref2) {
            super(1);
            this.f237e = ref2;
        }

        /* JADX INFO: renamed from: a */
        public final void m317a(TypedArray useStyledAttributes) {
            Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
            this.f237e.f16744e = useStyledAttributes.getDimensionPixelSize(0, -2);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m317a(typedArray);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: B3.m$c */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f239i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0090r f240j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup viewGroup, C0090r c0090r) {
            super(0);
            this.f239i = viewGroup;
            this.f240j = c0090r;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultDialogInflater.this.inflaterHolder;
            Context context = this.f239i.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            layoutInflaterHolder.m335a(context);
            this.f240j.m338c();
            throw null;
        }
    }

    /* JADX INFO: renamed from: B3.m$d */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f242i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0084l f243j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ViewGroup viewGroup, C0084l c0084l) {
            super(0);
            this.f242i = viewGroup;
            this.f243j = c0084l;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultDialogInflater.this.inflaterHolder;
            Context context = this.f242i.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            layoutInflaterHolder.m335a(context);
            this.f243j.m306c();
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDialogInflater(Context context) {
        super(DialogType.Default, context);
        Intrinsics.m19859f(context, "context");
        this.compactScrollButtons = BooleanExtensions2.m274b(context, C6502b.f16968l0, false, 2, null);
        this.compactRearrangePreview = BooleanExtensions2.m274b(context, C6502b.f16966k0, false, 2, null);
        this.inflaterHolder = new LayoutInflaterHolder();
    }

    @Override // p013B3.DialogInflater
    /* JADX INFO: renamed from: f */
    public int getLayoutId() {
        C0084l c0084l = this.customViewInfo;
        if (c0084l != null) {
            c0084l.m306c();
        }
        return this.buttonsAbove ? C6506f.f17078f : C6506f.f17077e;
    }

    @Override // p013B3.DialogInflater
    /* JADX INFO: renamed from: o */
    public void mo309o(ViewGroup rootView, Dialog dialogInterface, InterfaceC0107a<Unit> dismissWithAnimation, InterfaceC0107a<Unit> dismissImmediately) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialogInterface, "dialogInterface");
        Intrinsics.m19859f(dismissWithAnimation, "dismissWithAnimation");
        Intrinsics.m19859f(dismissImmediately, "dismissImmediately");
        Context context = rootView.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        LandscapePreviewIds landscapePreviewIdsM26357l = (ContextExtensions2.m12039a(context) && this.compactRearrangePreview && this.previewInfo != null) ? DialogViewExtensions.m26357l(rootView) : null;
        for (ViewContainers2 viewContainers2 : m323c()) {
            for (AbstractC0096x abstractC0096x : viewContainers2.m357b()) {
                if (abstractC0096x instanceof C0090r) {
                    m312t((C0090r) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getPreviewContainerId() : viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0096x instanceof C0094v) {
                    m332n((C0094v) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getContentContainerId() : viewContainers2.getContainerId());
                } else if (abstractC0096x instanceof C0089q) {
                    m331m((C0089q) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getContentContainerId() : viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0096x instanceof C0084l) {
                    m314v((C0084l) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getContentContainerId() : viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0096x instanceof C0083k) {
                    m313u((C0083k) abstractC0096x, rootView, viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0096x instanceof C0087o) {
                    m315w((C0087o) abstractC0096x, rootView, viewContainers2.getContainerId());
                } else {
                    f230q.warn("Unknown element type " + abstractC0096x.getType());
                }
            }
        }
        DialogViewExtensions.m26358m(rootView);
        DialogViewExtensions.m26348c(rootView, dismissImmediately);
        View viewFindViewById = rootView.findViewById(C6505e.f17005A);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        DialogViewExtensions.m26356k((ViewGroup) viewFindViewById, getRounded());
        ViewParent parent = rootView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            DialogViewExtensions.m26359n(rootView, viewGroup);
        }
        if (viewGroup != null) {
            DialogViewExtensions.m26354i(viewGroup, getCancelableOnTouchOutside(), dismissWithAnimation);
        }
        if (this.buttonsAbove) {
            m316x(rootView, ((ViewContainers2) _Collections.m21923m0(m323c())).getContainerId());
        }
    }

    /* JADX INFO: renamed from: r */
    public final Button m310r(ViewGroup parent, @IdRes int containerId, Buttons config, Dialog dialogInterface) {
        throw null;
    }

    @Px
    /* JADX INFO: renamed from: s */
    public final int m311s(View view) throws Throwable {
        Ref2 ref2 = new Ref2();
        Context context = view.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        ResourceExtensions.m290c(context, null, new int[]{R.attr.layout_height}, 0, C6508h.f17105d, new b(ref2));
        return ref2.f16744e;
    }

    /* JADX INFO: renamed from: t */
    public final View m312t(C0090r c0090r, ViewGroup viewGroup, @IdRes int i9, Dialog dialog) {
        DialogViewExtensions.m26351f(viewGroup, i9, new c(viewGroup, c0090r));
        c0090r.m338c();
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public final void m313u(C0083k c0083k, ViewGroup viewGroup, @IdRes int i9, Dialog dialog) {
        c0083k.m305c();
        Button buttonM310r = m310r(viewGroup, i9, null, dialog);
        if (buttonM310r != null) {
            DialogViewExtensions.m26352g(buttonM310r, c0083k.getTopMargin());
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m314v(C0084l c0084l, ViewGroup viewGroup, @IdRes int i9, Dialog dialog) {
        DialogViewExtensions.m26351f(viewGroup, i9, new d(viewGroup, c0084l));
        c0084l.m306c();
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public final void m315w(C0087o c0087o, ViewGroup viewGroup, @IdRes int i9) {
        View view = new View(viewGroup.getContext(), null, 0, C6508h.f17105d);
        ((LinearLayout) viewGroup.findViewById(i9)).addView(view, new ViewGroup.LayoutParams(-1, m311s(viewGroup)));
        ApplyConfigExtensions.m6294f(view, C6508h.f17105d);
        DialogViewExtensions.m26352g(view, c0087o.getTopMargin());
    }

    /* JADX INFO: renamed from: x */
    public final void m316x(ViewGroup dialogLayout, int containerId) {
        View viewFindViewById = dialogLayout.findViewById(containerId);
        ViewParent parent = viewFindViewById != null ? viewFindViewById.getParent() : null;
        ScrollView scrollView = parent instanceof ScrollView ? (ScrollView) parent : null;
        if (scrollView != null) {
            ShadowExtensions2.m6335f(scrollView, new View[0], null, 2, null);
        }
    }
}
