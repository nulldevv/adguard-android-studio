package com.adguard.android.p269ui.activity;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.p515activity.ComponentActivity;
import androidx.p515activity.OnBackPressedCallback;
import androidx.p515activity.OnBackPressedDispatcher;
import androidx.p515activity.OnBackPressedDispatcher4;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.activity.ChangeThemeSupportActivity;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import java.io.Serializable;
import java.util.HashSet;
import p016B6.InterfaceC0107a;
import p020C1.ChangeThemeSupportActivity2;
import p052F6.Random;
import p164S1.ThemeChangePhases;
import p164S1.ThemeChangePhases2;
import p164S1.ThemeChangePhases3;
import p175T3.ListenerExtensions;
import p284d4.Animation;
import p289e.C5308c;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.Sets2;
import p386n6._Collections;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Threading;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0014\u001a\u00020\u0006*\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\"\u0010#¨\u0006&"}, m19802d2 = {"Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "p", "LS1/c;", NotificationCompat.CATEGORY_EVENT, "j", "(LS1/c;)V", "k", "l", "Landroid/view/View;", "Lkotlin/Function1;", "block", "m", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "", "yValue", "Landroid/animation/ObjectAnimator;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/View;I)Landroid/animation/ObjectAnimator;", "Lp2/e;", "e", "Lm6/g;", "n", "()Lp2/e;", "bus", "Lp2/M;", "o", "()Lp2/M;", "threading", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ChangeThemeSupportActivity extends ComponentActivity {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$b */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3697b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9638a;

        static {
            int[] iArr = new int[ChangeThemeSupportActivity2.values().length];
            try {
                iArr[ChangeThemeSupportActivity2.FadeOut.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChangeThemeSupportActivity2.Slide.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChangeThemeSupportActivity2.SlideWithLine.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9638a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$c */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3698c extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f9639e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChangeThemeSupportActivity f9640i;

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$c$a */
        /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ChangeThemeSupportActivity f9641e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ChangeThemeSupportActivity changeThemeSupportActivity) {
                super(0);
                this.f9641e = changeThemeSupportActivity;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f9641e.finish();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3698c(ImageView imageView, ChangeThemeSupportActivity changeThemeSupportActivity) {
            super(1);
            this.f9639e = imageView;
            this.f9640i = changeThemeSupportActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m11011a(View it) {
            Intrinsics.m19859f(it, "it");
            Animation.m14337k(this.f9639e, false, 600L, 0L, new a(this.f9640i), 10, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11011a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$f */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3701f extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<View, Unit> f9653i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f9654j;

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a */
        /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ChangeThemeSupportActivity f9655e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<View, Unit> f9656i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f9657j;

            /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
            @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7778a extends Lambda implements InterfaceC0107a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ChangeThemeSupportActivity f9658e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7778a(ChangeThemeSupportActivity changeThemeSupportActivity) {
                    super(0);
                    this.f9658e = changeThemeSupportActivity;
                }

                @Override // p016B6.InterfaceC0107a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f9658e.m11003n().mo23020b(Reflection.m19809b(ThemeChangePhases2.class), ThemeChangePhases2.f5205a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(ChangeThemeSupportActivity changeThemeSupportActivity, Function1<? super View, Unit> function1, View view) {
                super(0);
                this.f9655e = changeThemeSupportActivity;
                this.f9656i = function1;
                this.f9657j = view;
            }

            /* JADX INFO: renamed from: b */
            public static final void m11016b(Function1 block, View this_doWhenViewDrawn) {
                Intrinsics.m19859f(block, "$block");
                Intrinsics.m19859f(this_doWhenViewDrawn, "$this_doWhenViewDrawn");
                block.invoke(this_doWhenViewDrawn);
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ChannelExtensions.m23033a(this.f9655e.m11003n(), this.f9655e.m11004o().getBackground(), 1000L, new KClass[]{Reflection.m19809b(ThemeChangePhases3.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C7778a(this.f9655e));
                ChangeThemeSupportActivity changeThemeSupportActivity = this.f9655e;
                final Function1<View, Unit> function1 = this.f9656i;
                final View view = this.f9657j;
                changeThemeSupportActivity.runOnUiThread(new Runnable() { // from class: C1.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChangeThemeSupportActivity.C3701f.a.m11016b(function1, view);
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3701f(Function1<? super View, Unit> function1, View view) {
            super(1);
            this.f9653i = function1;
            this.f9654j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m11014a(View it) {
            Intrinsics.m19859f(it, "it");
            ChangeThemeSupportActivity.this.m11004o().getBackground().mo22949a(new a(ChangeThemeSupportActivity.this, this.f9653i, this.f9654j));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11014a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3702g extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9659e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3702g(String str) {
            super(0);
            this.f9659e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f9659e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3703h extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9660e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3703h(String str) {
            super(0);
            this.f9660e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9660e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$i */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/activity/OnBackPressedCallback;", "Lm6/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3704i extends Lambda implements Function1<OnBackPressedCallback, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C3704i f9661e = new C3704i();

        public C3704i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11017a(OnBackPressedCallback addCallback) {
            Intrinsics.m19859f(addCallback, "$this$addCallback");
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
            m11017a(onBackPressedCallback);
            return Unit.f18551a;
        }
    }

    public ChangeThemeSupportActivity() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new C3702g(null));
        this.threading = LazyJVM.m21605a(new C3703h(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final Bus m11003n() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final Threading m11004o() {
        return (Threading) this.threading.getValue();
    }

    @Override // android.app.Activity
    public void finish() {
        overridePendingTransition(0, 0);
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: renamed from: i */
    public final ObjectAnimator m11005i(View view, int i9) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "y", i9).setDuration(600L);
        Intrinsics.m19858e(duration, "setDuration(...)");
        duration.setInterpolator(new FastOutSlowInInterpolator());
        return duration;
    }

    /* JADX INFO: renamed from: j */
    public final void m11006j(ThemeChangePhases event) {
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(event.getBitmap());
        View decorView = getWindow().getDecorView();
        Intrinsics.m19857d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        m11009m(imageView, new C3698c(imageView, this));
    }

    /* JADX INFO: renamed from: k */
    public final void m11007k(ThemeChangePhases event) {
        LinearLayout linearLayout = new LinearLayout(this);
        View decorView = getWindow().getDecorView();
        Intrinsics.m19857d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(event.getBitmap());
        linearLayout.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        m11009m(linearLayout, new C3699d(imageView));
    }

    /* JADX INFO: renamed from: l */
    public final void m11008l(ThemeChangePhases event) {
        ConstraintLayout constraintLayout = new ConstraintLayout(this);
        View decorView = getWindow().getDecorView();
        Intrinsics.m19857d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(constraintLayout, new ConstraintLayout.LayoutParams(-1, -1));
        AnimationView animationView = new AnimationView(this, null, 0, 6, null);
        animationView.setBackgroundColor(ContextCompat.getColor(this, C5308c.f12206a));
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(event.getBitmap());
        constraintLayout.addView(imageView, new ConstraintLayout.LayoutParams(-1, -1));
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, 12);
        layoutParams.topToTop = 0;
        Unit unit = Unit.f18551a;
        constraintLayout.addView(animationView, layoutParams);
        m11009m(constraintLayout, new C3700e(imageView));
    }

    /* JADX INFO: renamed from: m */
    public final void m11009m(View view, Function1<? super View, Unit> function1) {
        ListenerExtensions.m6314b(view, new C3701f(function1, view));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    @Override // androidx.p515activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        HashSet hashSetM22030e;
        super.onCreate(savedInstanceState);
        m11010p();
        Window window = getWindow();
        if (window != null) {
            window.setFlags(512, 512);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setNavigationBarColor(0);
        }
        ThemeChangePhases themeChangePhases = (ThemeChangePhases) ChannelExtensions.m23033a(m11003n(), m11004o().getBackground(), 10L, new KClass[]{Reflection.m19809b(ThemeChangePhases.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : true, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : null);
        if (themeChangePhases == null) {
            m11003n().mo23020b(Reflection.m19809b(ThemeChangePhases2.class), ThemeChangePhases2.f5205a);
            finish();
            return;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("animations");
        if (serializableExtra == null) {
            hashSetM22030e = Sets2.m22030e(ChangeThemeSupportActivity2.FadeOut, ChangeThemeSupportActivity2.Slide);
        } else {
            hashSetM22030e = serializableExtra instanceof HashSet ? (HashSet) serializableExtra : null;
            if (hashSetM22030e == null) {
                hashSetM22030e = Sets2.m22030e(ChangeThemeSupportActivity2.FadeOut, ChangeThemeSupportActivity2.Slide);
            }
        }
        int i9 = C3697b.f9638a[((ChangeThemeSupportActivity2) _Collections.m21884J0(hashSetM22030e, Random.INSTANCE)).ordinal()];
        if (i9 == 1) {
            m11006j(themeChangePhases);
        } else if (i9 == 2) {
            m11007k(themeChangePhases);
        } else {
            if (i9 != 3) {
                return;
            }
            m11008l(themeChangePhases);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m11010p() {
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.m19858e(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, this, false, C3704i.f9661e, 2, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$d */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "view", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3699d extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f9643i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3699d(ImageView imageView) {
            super(1);
            this.f9643i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m11012a(View view) {
            Intrinsics.m19859f(view, "view");
            ObjectAnimator objectAnimatorM11005i = ChangeThemeSupportActivity.this.m11005i(this.f9643i, -view.getHeight());
            objectAnimatorM11005i.addListener(new a(ChangeThemeSupportActivity.this, view));
            objectAnimatorM11005i.addListener(new b(ChangeThemeSupportActivity.this));
            objectAnimatorM11005i.start();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11012a(view);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$d$a */
        /* JADX INFO: compiled from: Animator.kt */
        @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f9644a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f9645b;

            public a(ChangeThemeSupportActivity changeThemeSupportActivity, View view) {
                this.f9644a = changeThemeSupportActivity;
                this.f9645b = view;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ChangeThemeSupportActivity changeThemeSupportActivity = this.f9644a;
                View view = this.f9645b;
                changeThemeSupportActivity.m11005i(view, view.getHeight()).start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$d$b */
        /* JADX INFO: compiled from: Animator.kt */
        @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f9646a;

            public b(ChangeThemeSupportActivity changeThemeSupportActivity) {
                this.f9646a = changeThemeSupportActivity;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.f9646a.finish();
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

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$e */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "view", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3700e extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f9648i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3700e(ImageView imageView) {
            super(1);
            this.f9648i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m11013a(View view) {
            Intrinsics.m19859f(view, "view");
            ObjectAnimator objectAnimatorM11005i = ChangeThemeSupportActivity.this.m11005i(this.f9648i, -view.getHeight());
            objectAnimatorM11005i.addListener(new a(ChangeThemeSupportActivity.this, view));
            objectAnimatorM11005i.addListener(new b(ChangeThemeSupportActivity.this));
            objectAnimatorM11005i.start();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11013a(view);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$e$a */
        /* JADX INFO: compiled from: Animator.kt */
        @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f9649a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f9650b;

            public a(ChangeThemeSupportActivity changeThemeSupportActivity, View view) {
                this.f9649a = changeThemeSupportActivity;
                this.f9650b = view;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ChangeThemeSupportActivity changeThemeSupportActivity = this.f9649a;
                View view = this.f9650b;
                changeThemeSupportActivity.m11005i(view, view.getHeight()).start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$e$b */
        /* JADX INFO: compiled from: Animator.kt */
        @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f9651a;

            public b(ChangeThemeSupportActivity changeThemeSupportActivity) {
                this.f9651a = changeThemeSupportActivity;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.f9651a.finish();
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
}
