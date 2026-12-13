package p125M4;

import android.animation.Animator;
import android.content.Context;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.appcompat.C2886R;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p354h5.Animation;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8500g;
import p488t7.InterfaceC10177a;
import p538y3.StyleExtensions;
import p557N4.AbstractC1350S;
import p557N4.CustomSettingsHandler;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M4.e, reason: use source file name */
/* JADX INFO: compiled from: PopupRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010#\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\b\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R,\u0010/\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030,0+j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030,`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010.R\u0014\u00101\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0018\u00104\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u00107\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, m34209d2 = {"LM4/e;", "", "Landroid/view/View;", "anchor", "<init>", "(Landroid/view/View;)V", "Le7/E;", "e", "()V", "Lkotlin/Function0;", "block", "f", "(Lt7/a;)V", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "c", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", DateTokenConverter.CONVERTER_KEY, "LM4/d;", IntegerTokenConverter.CONVERTER_KEY, "()LM4/d;", "Landroid/content/Context;", "", "g", "(Landroid/content/Context;)I", "a", "Landroid/view/View;", "b", "Ljava/lang/Integer;", "getPopupGravity", "()Ljava/lang/Integer;", "setPopupGravity", "(Ljava/lang/Integer;)V", "getPopupGravity$annotations", "popupGravity", "LM4/g;", "LM4/g;", "getWidthStrategy", "()LM4/g;", "setWidthStrategy", "(LM4/g;)V", "widthStrategy", "Ljava/util/ArrayList;", "LN4/S;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "items", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/widget/PopupWindow;", "Landroid/widget/PopupWindow;", "popupWindow", "h", "()I", "width", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PopupRecyclerPackager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View anchor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Integer popupGravity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PopupWindowWidthStrategy widthStrategy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ArrayList<AbstractC1350S<?>> items;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PopupWindow popupWindow;

    /* JADX INFO: renamed from: M4.e$a */
    /* JADX INFO: compiled from: PopupRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m34209d2 = {"LM4/e$a;", "Landroid/transition/Transition;", "", "duration", "Lkotlin/Function0;", "Le7/E;", "doOnEnd", "<init>", "(JLt7/a;)V", "Landroid/transition/TransitionValues;", "transitionValues", "captureStartValues", "(Landroid/transition/TransitionValues;)V", "captureEndValues", "Landroid/view/ViewGroup;", "sceneRoot", "startValues", "endValues", "Landroid/animation/Animator;", "createAnimator", "(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;", "e", "J", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "j", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends Transition {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final long duration;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> doOnEnd;

        public a() {
            this(0L, null, 3, null);
        }

        @Override // android.transition.Transition
        public void captureEndValues(TransitionValues transitionValues) {
            Intrinsics3.m34267g(transitionValues, "transitionValues");
            Map values = transitionValues.values;
            Intrinsics3.m34266f(values, "values");
            values.put("fadeouttransition:alpha", Float.valueOf(0.0f));
        }

        @Override // android.transition.Transition
        public void captureStartValues(TransitionValues transitionValues) {
            Intrinsics3.m34267g(transitionValues, "transitionValues");
            Map values = transitionValues.values;
            Intrinsics3.m34266f(values, "values");
            values.put("fadeouttransition:alpha", Float.valueOf(transitionValues.view.getAlpha()));
        }

        @Override // android.transition.Transition
        public Animator createAnimator(ViewGroup sceneRoot, TransitionValues startValues, TransitionValues endValues) {
            View view;
            Intrinsics3.m34267g(sceneRoot, "sceneRoot");
            if (startValues == null || (view = startValues.view) == null) {
                view = endValues != null ? endValues.view : null;
                if (view == null) {
                    return null;
                }
            }
            View view2 = view;
            Long lValueOf = Long.valueOf(this.duration);
            Long l10 = lValueOf.longValue() > 0 ? lValueOf : null;
            Animator animatorM29567w = Animation.m29567w(Animation.f32811a, view2, l10 != null ? l10.longValue() : sceneRoot.getResources().getInteger(C2886R.integer.abc_config_activityShortDur), 0L, 4, null);
            animatorM29567w.addListener(new b());
            return animatorM29567w;
        }

        public a(long j10, InterfaceC10177a<Unit> interfaceC10177a) {
            this.duration = j10;
            this.doOnEnd = interfaceC10177a;
        }

        public /* synthetic */ a(long j10, InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? -1L : j10, (i10 & 2) != 0 ? null : interfaceC10177a);
        }

        /* JADX INFO: renamed from: M4.e$a$b */
        /* JADX INFO: compiled from: Animator.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements Animator.AnimatorListener {
            public b() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                InterfaceC10177a interfaceC10177a = a.this.doOnEnd;
                if (interfaceC10177a != null) {
                    interfaceC10177a.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }
    }

    /* JADX INFO: renamed from: M4.e$b */
    /* JADX INFO: compiled from: PopupRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f6802e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PopupRecyclerPackager f6803i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a, PopupRecyclerPackager popupRecyclerPackager) {
            super(0);
            this.f6802e = interfaceC10177a;
            this.f6803i = popupRecyclerPackager;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f6802e.invoke();
            PopupWindow popupWindow = this.f6803i.popupWindow;
            if (popupWindow == null) {
                return;
            }
            popupWindow.setExitTransition(null);
        }
    }

    /* JADX INFO: renamed from: M4.e$c */
    /* JADX INFO: compiled from: PopupRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: M4.e$c$a */
        /* JADX INFO: compiled from: PopupRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PopupRecyclerPackager f6805e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PopupRecyclerPackager popupRecyclerPackager) {
                super(1);
                this.f6805e = popupRecyclerPackager;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                entities.addAll(this.f6805e.items);
            }
        }

        /* JADX INFO: renamed from: M4.e$c$b */
        /* JADX INFO: compiled from: PopupRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f6806e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m7877a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m7877a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7876a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(PopupRecyclerPackager.this));
            linearRecycler.m8717p(b.f6806e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m7876a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    public PopupRecyclerPackager(View anchor) {
        Intrinsics3.m34267g(anchor, "anchor");
        this.anchor = anchor;
        this.widthStrategy = PopupWindowWidthStrategy.d.f6810a;
        this.items = new ArrayList<>();
        Context context = anchor.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Context contextM40393a = StyleExtensions.m40393a(context, C8495b.f33094T);
        Context context2 = anchor.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.context = ContextExtensions2.m23985e(contextM40393a, context2, C8495b.f33088Q);
    }

    /* JADX INFO: renamed from: c */
    public final void m7868c(Function1<? super ConstructITI, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.items.add(new PopupRecyclerEntity(block, null, null, 6, null));
    }

    /* JADX INFO: renamed from: d */
    public final void m7869d(Function1<? super ConstructITS, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.items.add(new PopupRecyclerEntity2(block, null, null, 6, null));
    }

    /* JADX INFO: renamed from: e */
    public final void m7870e() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7871f(InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.setExitTransition(new a(0L, new b(block, this), 1, null));
        }
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m7872g(Context context) {
        int iIntValue;
        Integer num = this.popupGravity;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C8495b.f33110a1, typedValue, true)) {
                typedValue = null;
            }
            Integer numValueOf = typedValue != null ? Integer.valueOf(typedValue.data) : null;
            iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        }
        return (iIntValue == 0 || iIntValue != 1) ? GravityCompat.END : GravityCompat.START;
    }

    /* JADX INFO: renamed from: h */
    public final int m7873h() {
        PopupWindowWidthStrategy popupWindowWidthStrategy = this.widthStrategy;
        if (Intrinsics3.m34262b(popupWindowWidthStrategy, PopupWindowWidthStrategy.d.f6810a)) {
            return (this.context.getResources().getDisplayMetrics().widthPixels * 3) / 4;
        }
        if (Intrinsics3.m34262b(popupWindowWidthStrategy, PopupWindowWidthStrategy.b.f6808a)) {
            return this.context.getResources().getDisplayMetrics().widthPixels / 2;
        }
        if (Intrinsics3.m34262b(popupWindowWidthStrategy, PopupWindowWidthStrategy.c.f6809a)) {
            return -1;
        }
        if (Intrinsics3.m34262b(popupWindowWidthStrategy, PopupWindowWidthStrategy.e.f6811a)) {
            return -2;
        }
        if (popupWindowWidthStrategy instanceof PopupWindowWidthStrategy.Custom) {
            return ((PopupWindowWidthStrategy.Custom) popupWindowWidthStrategy).getWidthPixels();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: i */
    public final PopupRecyclerInterface m7874i() {
        View viewInflate = LayoutInflater.from(this.context).inflate(C8500g.f33299y, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C8499f.f33203N);
        Intrinsics3.m34264d(recyclerView);
        LinearRecyclerPackager2.m8586d(recyclerView, null, new c(), 2, null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, m7873h(), -2, true);
        this.popupWindow = popupWindow;
        recyclerView.measure(View.MeasureSpec.makeMeasureSpec(m7873h(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(m7873h(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(0, 0));
        int iM7872g = m7872g(this.context);
        View view = this.anchor;
        Intrinsics3.m34264d(viewInflate);
        return new PopupRecyclerImpl(popupWindow, iM7872g, view, viewInflate);
    }
}
