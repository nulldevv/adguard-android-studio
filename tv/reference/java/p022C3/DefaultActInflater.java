package p022C3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.ContextExtensions2;
import java.util.ArrayList;
import p012B2.BooleanExtensions2;
import p013B3.AbstractC0096x;
import p013B3.C0074b;
import p013B3.C0075c;
import p013B3.C0076d;
import p013B3.C0077e;
import p013B3.C0078f;
import p013B3.C0079g;
import p013B3.LayoutInflaterHolder;
import p013B3.ViewContainers;
import p016B6.InterfaceC0107a;
import p049F3.ActButtons;
import p175T3.ApplyConfigExtensions;
import p175T3.ShadowExtensions2;
import p362l2.C6502b;
import p362l2.C6506f;
import p362l2.C6508h;
import p386n6._Collections;
import p503z3.DialogViewExtensions;
import p503z3.LandscapePreviewIds;
import p503z3.SceneDialog;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: C3.c, reason: use source file name */
/* JADX INFO: compiled from: DefaultActInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\r*\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0015\u001a\u00020\r*\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\r*\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u00020\r*\u00020 2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\u00020\r*\u00020#2\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010%J-\u0010'\u001a\u00020\r*\u00020&2\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0002H\u0003¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R$\u00106\u001a\u0004\u0018\u0001008\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010>R\u0016\u0010@\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00109R$\u0010E\u001a\u0012\u0012\u0004\u0012\u00020B0Aj\b\u0012\u0004\u0012\u00020B`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010GR\"\u0010L\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010I\u001a\u0004\b.\u0010-\"\u0004\bJ\u0010K¨\u0006M"}, m19802d2 = {"LC3/c;", "LC3/a;", "", "id", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(ILandroid/content/Context;)V", "Landroid/view/ViewGroup;", "rootView", "Lz3/n;", "dialog", "minHeight", "Lm6/E;", "e", "(Landroid/view/ViewGroup;Lz3/n;I)V", "LB3/f;", "containerId", "n", "(LB3/f;Landroid/view/ViewGroup;ILz3/n;)V", "LB3/c;", "k", "(LB3/c;Landroid/view/ViewGroup;ILz3/n;)V", "LB3/b;", "j", "(LB3/b;Landroid/view/ViewGroup;ILz3/n;)V", "parent", "LF3/b;", "config", "Landroid/widget/Button;", "g", "(Landroid/view/ViewGroup;ILF3/b;Lz3/n;)Landroid/widget/Button;", "LB3/d;", "l", "(LB3/d;Landroid/view/ViewGroup;I)V", "LB3/g;", "o", "(LB3/g;Landroid/view/ViewGroup;I)V", "LB3/e;", "m", "(LB3/e;Landroid/view/ViewGroup;ILz3/n;)V", "dialogLayout", "p", "(Landroid/view/ViewGroup;I)V", IntegerTokenConverter.CONVERTER_KEY, "()I", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", Action.NAME_ATTRIBUTE, "", "f", "Z", "compactScrollButtons", "compactRearrangePreview", "LB3/f;", "preview", "LB3/c;", "customView", "buttonsAbove", "Ljava/util/ArrayList;", "LB3/h;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "containers", "LB3/p;", "LB3/p;", "inflaterHolder", "I", "setLayoutId", "(I)V", "layoutId", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultActInflater extends ActInflater {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean compactScrollButtons;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean compactRearrangePreview;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public C0078f preview;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public C0075c customView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean buttonsAbove;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<ViewContainers> containers;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public LayoutInflaterHolder inflaterHolder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int layoutId;

    /* JADX INFO: renamed from: C3.c$a */
    /* JADX INFO: compiled from: DefaultActInflater.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f488i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0078f f489j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup viewGroup, C0078f c0078f) {
            super(0);
            this.f488i = viewGroup;
            this.f489j = c0078f;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultActInflater.this.inflaterHolder;
            Context context = this.f488i.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            layoutInflaterHolder.m335a(context);
            this.f489j.m302c();
            throw null;
        }
    }

    /* JADX INFO: renamed from: C3.c$b */
    /* JADX INFO: compiled from: DefaultActInflater.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f491i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0075c f492j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup viewGroup, C0075c c0075c) {
            super(0);
            this.f491i = viewGroup;
            this.f492j = c0075c;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultActInflater.this.inflaterHolder;
            Context context = this.f491i.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            layoutInflaterHolder.m335a(context);
            this.f492j.m299c();
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultActInflater(int i9, Context context) {
        super(i9);
        Intrinsics.m19859f(context, "context");
        this.context = context;
        this.compactScrollButtons = BooleanExtensions2.m274b(context, C6502b.f16968l0, false, 2, null);
        this.compactRearrangePreview = BooleanExtensions2.m274b(context, C6502b.f16966k0, false, 2, null);
        this.containers = new ArrayList<>();
        this.inflaterHolder = new LayoutInflaterHolder();
        this.layoutId = m624i();
    }

    @Override // p022C3.ActInflater
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // p022C3.ActInflater
    /* JADX INFO: renamed from: e */
    public void mo618e(ViewGroup rootView, SceneDialog dialog, int minHeight) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialog, "dialog");
        ActInflater.m615c().debug("Starting default " + getName() + " act inflating");
        rootView.addView(LayoutInflater.from(rootView.getContext()).inflate(m624i(), rootView, false));
        Context context = rootView.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        LandscapePreviewIds landscapePreviewIdsM26357l = (ContextExtensions2.m12039a(context) && this.compactRearrangePreview && this.preview != null) ? DialogViewExtensions.m26357l(rootView) : null;
        for (ViewContainers viewContainers : this.containers) {
            for (AbstractC0096x abstractC0096x : viewContainers.m357b()) {
                if (abstractC0096x instanceof C0078f) {
                    m629n((C0078f) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getPreviewContainerId() : viewContainers.getContainerId(), dialog);
                } else if (abstractC0096x instanceof C0079g) {
                    m630o((C0079g) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getContentContainerId() : viewContainers.getContainerId());
                } else if (abstractC0096x instanceof C0077e) {
                    m628m((C0077e) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getContentContainerId() : viewContainers.getContainerId(), dialog);
                } else if (abstractC0096x instanceof C0075c) {
                    m626k((C0075c) abstractC0096x, rootView, landscapePreviewIdsM26357l != null ? landscapePreviewIdsM26357l.getContentContainerId() : viewContainers.getContainerId(), dialog);
                } else if (abstractC0096x instanceof C0074b) {
                    m625j((C0074b) abstractC0096x, rootView, viewContainers.getContainerId(), dialog);
                } else if (abstractC0096x instanceof C0076d) {
                    m627l((C0076d) abstractC0096x, rootView, viewContainers.getContainerId());
                } else {
                    ActInflater.m615c().warn("Unknown element type " + abstractC0096x.getType());
                }
            }
        }
        if (this.buttonsAbove) {
            m631p(rootView, ((ViewContainers) _Collections.m21923m0(this.containers)).getContainerId());
        }
        ActInflater.m615c().debug("Default " + getName() + " act has been inflated successfully");
    }

    /* JADX INFO: renamed from: g */
    public final Button m622g(ViewGroup parent, @IdRes int containerId, ActButtons config, SceneDialog dialog) {
        throw null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public String getName() {
        return this.name;
    }

    @LayoutRes
    /* JADX INFO: renamed from: i */
    public final int m624i() {
        C0075c c0075c = this.customView;
        if (c0075c != null) {
            c0075c.m299c();
        }
        return this.buttonsAbove ? C6506f.f17083k : C6506f.f17084l;
    }

    /* JADX INFO: renamed from: j */
    public final void m625j(C0074b c0074b, ViewGroup viewGroup, int i9, SceneDialog sceneDialog) {
        c0074b.m298c();
        Button buttonM622g = m622g(viewGroup, i9, null, sceneDialog);
        if (buttonM622g != null) {
            DialogViewExtensions.m26352g(buttonM622g, c0074b.getTopMargin());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m626k(C0075c c0075c, ViewGroup viewGroup, int i9, SceneDialog sceneDialog) {
        DialogViewExtensions.m26352g(DialogViewExtensions.m26351f(viewGroup, i9, new b(viewGroup, c0075c)), c0075c.getTopMargin());
        c0075c.m299c();
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final void m627l(C0076d c0076d, ViewGroup viewGroup, int i9) {
        View view = new View(viewGroup.getContext(), null, 0, C6508h.f17105d);
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(i9);
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes(C6508h.f17105d, new int[]{R.attr.layout_height});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        typedArrayObtainStyledAttributes.recycle();
        linearLayout.addView(view, new ViewGroup.LayoutParams(-1, dimensionPixelSize));
        ApplyConfigExtensions.m6294f(view, C6508h.f17105d);
        DialogViewExtensions.m26352g(view, c0076d.getTopMargin());
    }

    /* JADX INFO: renamed from: m */
    public final void m628m(C0077e c0077e, ViewGroup viewGroup, @IdRes int i9, SceneDialog sceneDialog) {
        c0077e.getStyleId();
        c0077e.m301d();
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final void m629n(C0078f c0078f, ViewGroup viewGroup, int i9, SceneDialog sceneDialog) {
        DialogViewExtensions.m26352g(DialogViewExtensions.m26351f(viewGroup, i9, new a(viewGroup, c0078f)), c0078f.getTopMargin());
        c0078f.m302c();
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final void m630o(C0079g c0079g, ViewGroup viewGroup, @IdRes int i9) {
        TextView textViewM26350e = DialogViewExtensions.m26350e(viewGroup, i9, c0079g.getStyleId(), c0079g.getTextLambda().m14503f(), false, 16, null);
        if (textViewM26350e != null) {
            DialogViewExtensions.m26352g(textViewM26350e, c0079g.getTopMargin());
            ApplyConfigExtensions.m6291c(textViewM26350e, c0079g.getStyleId());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m631p(ViewGroup dialogLayout, int containerId) {
        View viewFindViewById = dialogLayout.findViewById(containerId);
        if (viewFindViewById != null) {
            ShadowExtensions2.m6335f(viewFindViewById, new View[0], null, 2, null);
        }
    }
}
