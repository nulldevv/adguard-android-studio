package io.sentry.android.replay.viewhierarchy;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ModifierExtensions;
import io.sentry.android.replay.util.Nodes;
import io.sentry.android.replay.util.Nodes2;
import io.sentry.android.replay.util.TextAttributes;
import io.sentry.android.replay.util.Views2;
import java.util.ArrayList;
import java.util.List;
import p197V7.Strings2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.a, reason: use source file name */
/* JADX INFO: compiled from: ComposeViewHierarchyNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\n*\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u001b*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006!"}, m19802d2 = {"Lio/sentry/android/replay/viewhierarchy/a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lio/sentry/android/replay/viewhierarchy/b;", "parent", "Lio/sentry/q2;", "options", "", "b", "(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;Lio/sentry/q2;)Z", "Landroidx/compose/ui/node/LayoutNode;", "isImage", "", "c", "(Landroidx/compose/ui/node/LayoutNode;Z)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Landroidx/compose/ui/node/LayoutNode;ZLio/sentry/q2;)Z", "node", "", "distance", "isComposeRoot", "a", "(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;IZLio/sentry/q2;)Lio/sentry/android/replay/viewhierarchy/b;", "parentNode", "Lm6/E;", "e", "(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;ZLio/sentry/q2;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "_rootCoordinates", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
@TargetApi(26)
public final class ComposeViewHierarchyNode {

    /* JADX INFO: renamed from: a */
    public static final ComposeViewHierarchyNode f15224a = new ComposeViewHierarchyNode();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static LayoutCoordinates _rootCoordinates;

    /* JADX INFO: renamed from: a */
    public final ViewHierarchyNode m17294a(LayoutNode node, ViewHierarchyNode parent, int distance, boolean isComposeRoot, SentryOptions options) {
        TextLayoutInput layoutInput;
        TextStyle style;
        AccessibilityAction accessibilityAction;
        Function1 function1;
        if (!node.isPlaced() || !node.isAttached()) {
            return null;
        }
        if (isComposeRoot) {
            _rootCoordinates = LayoutCoordinatesKt.findRootCoordinates(node.getCoordinates());
        }
        SemanticsConfiguration collapsedSemantics$ui_release = node.getCollapsedSemantics$ui_release();
        Rect rectM17249a = Nodes2.m17249a(node.getCoordinates(), _rootCoordinates);
        boolean z9 = !node.getOuterCoordinator$ui_release().isTransparent() && (collapsedSemantics$ui_release == null || !collapsedSemantics$ui_release.contains(SemanticsProperties.INSTANCE.getInvisibleToUser())) && rectM17249a.height() > 0 && rectM17249a.width() > 0;
        boolean z10 = collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.contains(SemanticsActions.INSTANCE.getSetText());
        if ((collapsedSemantics$ui_release == null || !collapsedSemantics$ui_release.contains(SemanticsProperties.INSTANCE.getText())) && !z10) {
            Painter painterM17250b = Nodes2.m17250b(node);
            if (painterM17250b == null) {
                return new ViewHierarchyNode.b(rectM17249a.left, rectM17249a.top, node.getWidth(), node.getHeight(), parent != null ? parent.getElevation() : 0.0f, distance, parent, z9 && m17297d(node, false, options), false, z9, rectM17249a);
            }
            boolean z11 = z9 && m17297d(node, true, options);
            if (parent != null) {
                parent.m17305g(true);
            }
            return new ViewHierarchyNode.c(rectM17249a.left, rectM17249a.top, node.getWidth(), node.getHeight(), parent != null ? parent.getElevation() : 0.0f, distance, parent, z11 && Nodes2.m17252d(painterM17250b), true, z9, rectM17249a);
        }
        boolean z12 = z9 && m17297d(node, false, options);
        if (parent != null) {
            parent.m17305g(true);
        }
        ArrayList arrayList = new ArrayList();
        if (collapsedSemantics$ui_release != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(collapsedSemantics$ui_release, SemanticsActions.INSTANCE.getGetTextLayoutResult())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
        }
        TextAttributes textAttributesM17251c = Nodes2.m17251c(node);
        Color color = textAttributesM17251c.getColor();
        boolean hasFillModifier = textAttributesM17251c.getHasFillModifier();
        TextLayoutResult textLayoutResult = (TextLayoutResult) _Collections.m21925o0(arrayList);
        Color color2 = (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null) ? null : Color.box-impl(style.getColor-0d7_KjU());
        if (color2 == null || color2.unbox-impl() != Color.Companion.getUnspecified-0d7_KjU()) {
            color = color2;
        }
        return new ViewHierarchyNode.d((!(true ^ arrayList.isEmpty()) || z10) ? null : new Nodes((TextLayoutResult) _Collections.m21923m0(arrayList), hasFillModifier), color != null ? Integer.valueOf(Views2.m17270e(ColorKt.toArgb-8_81llA(color.unbox-impl()))) : null, 0, 0, rectM17249a.left, rectM17249a.top, node.getWidth(), node.getHeight(), parent != null ? parent.getElevation() : 0.0f, distance, parent, z12, true, z9, rectM17249a, 12, null);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m17295b(View view, ViewHierarchyNode parent, SentryOptions options) {
        LayoutNode root;
        Intrinsics.m19859f(view, "view");
        Intrinsics.m19859f(options, "options");
        String name = view.getClass().getName();
        Intrinsics.m19858e(name, "view::class.java.name");
        if (!Strings2.m7164P(name, "AndroidComposeView", false, 2, null) || parent == null) {
            return false;
        }
        try {
            Owner owner = view instanceof Owner ? (Owner) view : null;
            if (owner != null && (root = owner.getRoot()) != null) {
                m17298e(root, parent, true, options);
                return true;
            }
            return false;
        } catch (Throwable th) {
            options.getLogger().mo15855a(SentryLevel.ERROR, th, "Error traversing Compose tree. Most likely you're using an unsupported version of\nandroidx.compose.ui:ui. The minimum supported version is 1.5.0. If it's a newer\nversion, please open a github issue with the version you're using, so we can add\nsupport for it.", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m17296c(LayoutNode layoutNode, boolean z9) {
        SemanticsConfiguration collapsedSemantics$ui_release;
        if (z9) {
            return "android.widget.ImageView";
        }
        SemanticsConfiguration collapsedSemantics$ui_release2 = layoutNode.getCollapsedSemantics$ui_release();
        return ((collapsedSemantics$ui_release2 == null || !collapsedSemantics$ui_release2.contains(SemanticsProperties.INSTANCE.getText())) && ((collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release()) == null || !collapsedSemantics$ui_release.contains(SemanticsActions.INSTANCE.getSetText()))) ? "android.view.View" : "android.widget.TextView";
    }

    /* JADX INFO: renamed from: d */
    public final boolean m17297d(LayoutNode layoutNode, boolean z9, SentryOptions sentryOptions) {
        SemanticsConfiguration collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release();
        String str = collapsedSemantics$ui_release != null ? (String) SemanticsConfigurationKt.getOrNull(collapsedSemantics$ui_release, ModifierExtensions.f15166a.m17219a()) : null;
        if (Intrinsics.m19854a(str, "unmask")) {
            return false;
        }
        if (Intrinsics.m19854a(str, "mask")) {
            return true;
        }
        String strM17296c = m17296c(layoutNode, z9);
        if (sentryOptions.getExperimental().m18736a().m18345l().contains(strM17296c)) {
            return false;
        }
        return sentryOptions.getExperimental().m18736a().m18338e().contains(strM17296c);
    }

    /* JADX INFO: renamed from: e */
    public final void m17298e(LayoutNode layoutNode, ViewHierarchyNode viewHierarchyNode, boolean z9, SentryOptions sentryOptions) {
        List children$ui_release = layoutNode.getChildren$ui_release();
        if (children$ui_release.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(children$ui_release.size());
        int size = children$ui_release.size();
        for (int i9 = 0; i9 < size; i9++) {
            LayoutNode layoutNode2 = (LayoutNode) children$ui_release.get(i9);
            ViewHierarchyNode viewHierarchyNodeM17294a = m17294a(layoutNode2, viewHierarchyNode, i9, z9, sentryOptions);
            if (viewHierarchyNodeM17294a != null) {
                arrayList.add(viewHierarchyNodeM17294a);
                m17298e(layoutNode2, viewHierarchyNodeM17294a, false, sentryOptions);
            }
        }
        viewHierarchyNode.m17304f(arrayList);
    }
}
