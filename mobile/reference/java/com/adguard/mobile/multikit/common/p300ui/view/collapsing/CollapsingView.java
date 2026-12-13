package com.adguard.mobile.multikit.common.p300ui.view.collapsing;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p225W4.VisibilityExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p363i3.C8496c;
import p363i3.C8499f;
import p363i3.C8500g;
import p363i3.C8503j;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CollapsingView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003STUB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u000b2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001d\u001a\u00020\u000b2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u00182\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010\rJ1\u0010'\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\nJ\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010\rJ!\u0010.\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\b\b\u0001\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\b\b\u0001\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010/R0\u00106\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020201j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000202`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010;R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010=R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010FR\u0016\u0010J\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010IR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010=R\u0016\u0010N\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010=R\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006V"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "Lcom/google/android/material/appbar/AppBarLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Le7/E;", "onAttachedToWindow", "()V", "", "expanded", "animate", "setExpanded", "(ZZ)V", "Lkotlin/Function2;", "", "listener", "j", "(Lkotlin/jvm/functions/Function2;)V", "", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;", "", "collapsingViewsStrategies", "expandedViewsStrategies", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;Ljava/util/Map;)V", "o", "()Z", "getOffset", "()I", "collapsible", "setCollapsible", "(Z)V", "p", "k", "Landroid/view/LayoutInflater;", "inflater", "n", "(Landroid/view/LayoutInflater;)V", "q", "layoutId", "m", "(Landroid/view/LayoutInflater;I)V", "l", "Ljava/util/HashMap;", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "views", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "collapsingToolbarLayout", "Landroidx/appcompat/widget/Toolbar;", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "I", "toolbarVerticalAlign", "", "F", "parallaxMultiplier", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "expandedStateWrapper", "collapsedStateWrapper", "Ljava/lang/Integer;", "scrollFlags", "defaultScrollFlags", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;", "fadeAnimationStrategy", "r", "expandedStateLayoutId", "s", "collapsedStateLayoutId", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;", "t", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;", "offsetListener", "a", "FadeStrategy", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CollapsingView extends AppBarLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HashMap<Integer, View> views;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public CollapsingToolbarLayout collapsingToolbarLayout;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int toolbarVerticalAlign;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float parallaxMultiplier;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public FrameLayout expandedStateWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FrameLayout collapsedStateWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Integer scrollFlags;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Integer defaultScrollFlags;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public FadeStrategy fadeAnimationStrategy;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int expandedStateLayoutId;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int collapsedStateLayoutId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final C6937b offsetListener;

    /* JADX INFO: compiled from: CollapsingView.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "NoFade", "FadeInFadeOut", "FadeInNotTouchableFadeOut", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum FadeStrategy implements Countable {
        NoFade(0),
        FadeInFadeOut(1),
        FadeInNotTouchableFadeOut(2);

        private final int code;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: CollapsingView.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy$Companion;", "Lx5/e$a;", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion extends Countable.a<FadeStrategy> {

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy$Companion$a */
            /* JADX INFO: compiled from: CollapsingView.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C6935a extends FunctionReferenceImpl implements InterfaceC10177a<FadeStrategy[]> {

                /* JADX INFO: renamed from: e */
                public static final C6935a f25508e = new C6935a();

                public C6935a() {
                    super(0, FadeStrategy.class, "values", "values()[Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final FadeStrategy[] invoke() {
                    return FadeStrategy.values();
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(C6935a.f25508e);
            }
        }

        FadeStrategy(int i10) {
            this.code = i10;
        }

        public static EnumEntries<FadeStrategy> getEntries() {
            return $ENTRIES;
        }

        @Override // p530x5.Countable
        public int getCode() {
            return this.code;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$a */
    /* JADX INFO: compiled from: CollapsingView.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B/\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u0004*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u0004*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;", "Lkotlin/Function2;", "", "", "Le7/E;", "", "Landroid/view/View;", "expandedViews", "collapsedViews", "", "touchable", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "percentage", "absoluteOffset", "b", "(DI)V", "offsetPercentage", DateTokenConverter.CONVERTER_KEY, "(D)V", "a", "(Landroid/view/View;)V", "c", "e", "Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "j", "Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6936a implements Function2<Double, Integer, Unit> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final List<View> expandedViews;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final List<View> collapsedViews;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean touchable;

        /* JADX WARN: Multi-variable type inference failed */
        public C6936a(List<? extends View> expandedViews, List<? extends View> collapsedViews, boolean z9) {
            Intrinsics3.m34267g(expandedViews, "expandedViews");
            Intrinsics3.m34267g(collapsedViews, "collapsedViews");
            this.expandedViews = expandedViews;
            this.collapsedViews = collapsedViews;
            this.touchable = z9;
            Iterator it = collapsedViews.iterator();
            while (it.hasNext()) {
                m24233a((View) it.next());
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m24233a(View view) {
            if (this.touchable) {
                return;
            }
            if ((view == null || view.getVisibility() != 8) && view != null) {
                VisibilityExtensions.m13035b(view, false, 1, null);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m24234b(double percentage, int absoluteOffset) {
            m24236d(percentage);
        }

        /* JADX INFO: renamed from: c */
        public final void m24235c(View view) {
            if (this.touchable) {
                return;
            }
            if ((view == null || view.getVisibility() != 0) && view != null) {
                VisibilityExtensions.m13036c(view);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m24236d(double offsetPercentage) {
            if (0.0d > offsetPercentage || offsetPercentage > 0.5d) {
                float f10 = (((float) offsetPercentage) - 0.5f) / 0.5f;
                for (View view : this.collapsedViews) {
                    if (view != null) {
                        view.setAlpha(f10);
                    }
                    m24235c(view);
                }
                for (View view2 : this.expandedViews) {
                    if (!Intrinsics3.m34261a(view2 != null ? Float.valueOf(view2.getAlpha()) : null, 0.0f)) {
                        if (view2 != null) {
                            view2.setAlpha(0.0f);
                        }
                        m24233a(view2);
                    }
                }
                return;
            }
            float f11 = ((-((float) offsetPercentage)) + 0.5f) / 0.5f;
            for (View view3 : this.expandedViews) {
                if (view3 != null) {
                    view3.setAlpha(f11);
                }
                m24235c(view3);
            }
            for (View view4 : this.collapsedViews) {
                if (!Intrinsics3.m34261a(view4 != null ? Float.valueOf(view4.getAlpha()) : null, 0.0f)) {
                    if (view4 != null) {
                        view4.setAlpha(0.0f);
                    }
                    m24233a(view4);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Double d10, Integer num) {
            m24234b(d10.doubleValue(), num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$b */
    /* JADX INFO: compiled from: CollapsingView.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014RH\u0010\u0018\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u0015j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "<init>", "()V", "Lkotlin/Function2;", "", "", "Le7/E;", "listener", "a", "(Lkotlin/jvm/functions/Function2;)V", "", "c", "()Z", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "verticalOffset", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "b", "(Lcom/google/android/material/appbar/AppBarLayout;I)D", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "offsetListeners", "Z", "isViewCollapsed", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6937b implements AppBarLayout.OnOffsetChangedListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final HashSet<Function2<Double, Integer, Unit>> offsetListeners = new HashSet<>();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean isViewCollapsed;

        /* JADX INFO: renamed from: a */
        public final void m24237a(Function2<? super Double, ? super Integer, Unit> listener) {
            Intrinsics3.m34267g(listener, "listener");
            this.offsetListeners.add(listener);
        }

        /* JADX INFO: renamed from: b */
        public final double m24238b(AppBarLayout appBarLayout, int verticalOffset) {
            Integer numValueOf = Integer.valueOf(appBarLayout.getTotalScrollRange());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return Math.abs((((double) verticalOffset) * 1.0d) / ((double) numValueOf.intValue()));
            }
            return 0.0d;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsViewCollapsed() {
            return this.isViewCollapsed;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
            Intrinsics3.m34267g(appBarLayout, "appBarLayout");
            double dM24238b = m24238b(appBarLayout, verticalOffset);
            Iterator<T> it = this.offsetListeners.iterator();
            while (it.hasNext()) {
                ((Function2) it.next()).mo40893invoke(Double.valueOf(dM24238b), Integer.valueOf(verticalOffset));
            }
            this.isViewCollapsed = dM24238b == 1.0d;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$c */
    /* JADX INFO: compiled from: CollapsingView.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6938c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25514a;

        static {
            int[] iArr = new int[FadeStrategy.values().length];
            try {
                iArr[FadeStrategy.NoFade.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FadeStrategy.FadeInFadeOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FadeStrategy.FadeInNotTouchableFadeOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25514a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$d */
    /* JADX INFO: compiled from: CollapsingView.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6939d extends Lambda implements Function1<TypedArray, Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$d$a */
        /* JADX INFO: compiled from: CollapsingView.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<Integer, FadeStrategy> {
            public a(Object obj) {
                super(1, obj, FadeStrategy.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
            }

            /* JADX INFO: renamed from: a */
            public final FadeStrategy m24241a(int i10) {
                return (FadeStrategy) Countable.a.ofOrNull$default((FadeStrategy.Companion) this.f36714e, i10, null, 2, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ FadeStrategy invoke(Integer num) {
                return m24241a(num.intValue());
            }
        }

        public C6939d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24240a(TypedArray useStyledAttributes) {
            Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
            CollapsingView.this.expandedStateLayoutId = useStyledAttributes.getResourceId(C8503j.f33403M, 0);
            CollapsingView.this.collapsedStateLayoutId = useStyledAttributes.getResourceId(C8503j.f33389K, 0);
            CollapsingView.this.fadeAnimationStrategy = (FadeStrategy) TypedArrayExtensions.m24014g(useStyledAttributes, C8503j.f33410N, FadeStrategy.FadeInFadeOut, new a(FadeStrategy.INSTANCE));
            CollapsingView.this.parallaxMultiplier = useStyledAttributes.getFloat(C8503j.f33396L, 0.0f);
            CollapsingView collapsingView = CollapsingView.this;
            int i10 = useStyledAttributes.getInt(C8503j.f33417O, 0);
            int i11 = 48;
            if (i10 != 0 && i10 == 1) {
                i11 = 80;
            }
            collapsingView.toolbarVerticalAlign = i11;
            CollapsingView collapsingView2 = CollapsingView.this;
            Integer numValueOf = Integer.valueOf(useStyledAttributes.getInt(C8503j.f33424P, -1));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            collapsingView2.scrollFlags = numValueOf;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m24240a(typedArray);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$e */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011¸\u0006\u0010"}, m34209d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Le7/E;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "androidx/core/view/ViewKt$doOnLayout$$inlined$doOnNextLayout$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class ViewOnLayoutChangeListenerC6940e implements View.OnLayoutChangeListener {
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            view.setMinimumHeight(view.getMeasuredHeight());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollapsingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    public final int getOffset() {
        FrameLayout frameLayout = this.expandedStateWrapper;
        if (frameLayout != null) {
            return (int) frameLayout.getY();
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final void m24223i(Map<FadeStrategy, ? extends List<Integer>> collapsingViewsStrategies, Map<FadeStrategy, ? extends List<Integer>> expandedViewsStrategies) {
        Intrinsics3.m34267g(collapsingViewsStrategies, "collapsingViewsStrategies");
        Intrinsics3.m34267g(expandedViewsStrategies, "expandedViewsStrategies");
        for (Map.Entry<FadeStrategy, ? extends List<Integer>> entry : collapsingViewsStrategies.entrySet()) {
            FadeStrategy key = entry.getKey();
            List<Integer> value = entry.getValue();
            int i10 = C6938c.f25514a[key.ordinal()];
            if (i10 == 2) {
                C6937b c6937b = this.offsetListener;
                List listM28624m = Collections4.m28624m();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList.add(findViewById(((Number) it.next()).intValue()));
                }
                c6937b.m24237a(new C6936a(listM28624m, arrayList, true));
            } else if (i10 == 3) {
                C6937b c6937b2 = this.offsetListener;
                List listM28624m2 = Collections4.m28624m();
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
                Iterator<T> it2 = value.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(findViewById(((Number) it2.next()).intValue()));
                }
                c6937b2.m24237a(new C6936a(listM28624m2, arrayList2, false));
            }
        }
        for (Map.Entry<FadeStrategy, ? extends List<Integer>> entry2 : expandedViewsStrategies.entrySet()) {
            FadeStrategy key2 = entry2.getKey();
            List<Integer> value2 = entry2.getValue();
            int i11 = C6938c.f25514a[key2.ordinal()];
            if (i11 == 2) {
                C6937b c6937b3 = this.offsetListener;
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(value2, 10));
                Iterator<T> it3 = value2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(findViewById(((Number) it3.next()).intValue()));
                }
                c6937b3.m24237a(new C6936a(arrayList3, Collections4.m28624m(), true));
            } else if (i11 == 3) {
                C6937b c6937b4 = this.offsetListener;
                ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(value2, 10));
                Iterator<T> it4 = value2.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(findViewById(((Number) it4.next()).intValue()));
                }
                c6937b4.m24237a(new C6936a(arrayList4, Collections4.m28624m(), false));
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m24224j(Function2<? super Double, ? super Integer, Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.offsetListener.m24237a(listener);
    }

    /* JADX INFO: renamed from: k */
    public final void m24225k(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        int[] CollapsingView = C8503j.f33382J;
        Intrinsics3.m34266f(CollapsingView, "CollapsingView");
        ResourceExtensions.m40385d(context, attrs, CollapsingView, defStyleAttr, defStyleRes, new C6939d());
    }

    /* JADX INFO: renamed from: l */
    public final void m24226l(LayoutInflater inflater, @LayoutRes int layoutId) {
        View viewInflate = inflater.inflate(layoutId, (ViewGroup) null);
        viewInflate.setLayoutParams(new AppBarLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = this.collapsedStateWrapper;
        if (frameLayout != null) {
            frameLayout.addView(viewInflate);
        }
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.requestLayout();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m24227m(LayoutInflater inflater, @LayoutRes int layoutId) {
        View viewInflate = inflater.inflate(layoutId, (ViewGroup) null);
        viewInflate.setLayoutParams(new AppBarLayout.LayoutParams(-1, -2));
        if (this.parallaxMultiplier != 0.0f) {
            FrameLayout frameLayout = this.expandedStateWrapper;
            ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
            CollapsingToolbarLayout.LayoutParams layoutParams2 = layoutParams instanceof CollapsingToolbarLayout.LayoutParams ? (CollapsingToolbarLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setParallaxMultiplier(this.parallaxMultiplier);
            }
        }
        FrameLayout frameLayout2 = this.expandedStateWrapper;
        if (frameLayout2 != null) {
            frameLayout2.addView(viewInflate);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m24228n(LayoutInflater inflater) {
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(C8499f.f33227g);
        this.collapsingToolbarLayout = collapsingToolbarLayout;
        Toolbar toolbar = null;
        ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout != null ? collapsingToolbarLayout.getLayoutParams() : null;
        AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
        this.defaultScrollFlags = layoutParams2 != null ? Integer.valueOf(layoutParams2.getScrollFlags()) : null;
        this.expandedStateWrapper = (FrameLayout) findViewById(C8499f.f33236p);
        this.collapsedStateWrapper = (FrameLayout) findViewById(C8499f.f33226f);
        Toolbar toolbar2 = (Toolbar) findViewById(C8499f.f33223d0);
        if (toolbar2 != null) {
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            CollapsingToolbarLayout.LayoutParams layoutParams4 = layoutParams3 instanceof CollapsingToolbarLayout.LayoutParams ? (CollapsingToolbarLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                ((FrameLayout.LayoutParams) layoutParams4).gravity = this.toolbarVerticalAlign;
            }
            toolbar = toolbar2;
        }
        this.toolbar = toolbar;
        m24227m(inflater, this.expandedStateLayoutId);
        m24226l(inflater, this.collapsedStateLayoutId);
        FrameLayout frameLayout = this.collapsedStateWrapper;
        if (frameLayout != null) {
            if (!frameLayout.isLaidOut() || frameLayout.isLayoutRequested()) {
                frameLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC6940e());
            } else {
                frameLayout.setMinimumHeight(frameLayout.getMeasuredHeight());
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m24229o() {
        return this.offsetListener.getIsViewCollapsed();
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Integer num = this.scrollFlags;
        if (num != null) {
            int iIntValue = num.intValue();
            CollapsingToolbarLayout collapsingToolbarLayout = this.collapsingToolbarLayout;
            ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout != null ? collapsingToolbarLayout.getLayoutParams() : null;
            AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                return;
            }
            layoutParams2.setScrollFlags(iIntValue);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m24230p() {
        setBackgroundColor(getContext().getColor(C8496c.f33180a));
        setStateListAnimator(null);
    }

    /* JADX INFO: renamed from: q */
    public final void m24231q() {
        C6936a c6936a;
        int i10 = C6938c.f25514a[this.fadeAnimationStrategy.ordinal()];
        if (i10 == 1) {
            c6936a = null;
        } else if (i10 == 2) {
            c6936a = new C6936a(CollectionsJVM.m28616e(this.expandedStateWrapper), CollectionsJVM.m28616e(this.collapsedStateWrapper), true);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            c6936a = new C6936a(CollectionsJVM.m28616e(this.expandedStateWrapper), CollectionsJVM.m28616e(this.collapsedStateWrapper), false);
        }
        if (c6936a != null) {
            this.offsetListener.m24237a(c6936a);
        }
        addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.offsetListener);
    }

    public final void setCollapsible(boolean collapsible) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.collapsingToolbarLayout;
        ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout != null ? collapsingToolbarLayout.getLayoutParams() : null;
        AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        Integer num = this.scrollFlags;
        if (num == null && (num = this.defaultScrollFlags) == null) {
            return;
        }
        int iIntValue = num.intValue();
        int scrollFlags = layoutParams2.getScrollFlags();
        if (!collapsible) {
            iIntValue = 0;
        }
        layoutParams2.setScrollFlags(iIntValue);
        if (scrollFlags != layoutParams2.getScrollFlags()) {
            requestLayout();
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout
    public void setExpanded(boolean expanded, boolean animate) {
        if (animate) {
            requestLayout();
        }
        super.setExpanded(expanded, animate);
    }

    public /* synthetic */ CollapsingView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollapsingView(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) throws Throwable {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.views = new HashMap<>();
        this.toolbarVerticalAlign = 48;
        this.fadeAnimationStrategy = FadeStrategy.FadeInFadeOut;
        this.offsetListener = new C6937b();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.inflate(C8500g.f33255I, this);
        m24230p();
        m24225k(context, attributeSet, i10, i11);
        Intrinsics3.m34264d(layoutInflaterFrom);
        m24228n(layoutInflaterFrom);
        m24231q();
    }
}
