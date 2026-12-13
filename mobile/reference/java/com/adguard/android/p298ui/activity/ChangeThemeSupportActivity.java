package com.adguard.android.p298ui.activity;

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
import androidx.p561activity.ComponentActivity;
import androidx.p561activity.OnBackPressedCallback;
import androidx.p561activity.OnBackPressedDispatcher;
import androidx.p561activity.OnBackPressedDispatcher4;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.ChangeThemeSupportActivity;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import java.io.Serializable;
import java.util.HashSet;
import p033D2.ThemeChangePhases;
import p033D2.ThemeChangePhases2;
import p033D2.ThemeChangePhases3;
import p132N1.ChangeThemeSupportActivity2;
import p225W4.ListenerExtensions;
import p315e.C7987c;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Sets2;
import p334f7._Collections;
import p354h5.Animation;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p532x7.Random3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0014\u001a\u00020\u0006*\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$¨\u0006("}, m34209d2 = {"Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "w", "LD2/g;", NotificationCompat.CATEGORY_EVENT, "q", "(LD2/g;)V", "r", "s", "Landroid/view/View;", "Lkotlin/Function1;", "block", "t", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "", "yValue", "Landroid/animation/ObjectAnimator;", "p", "(Landroid/view/View;I)Landroid/animation/ObjectAnimator;", "Lm3/e;", "e", "Le7/g;", "u", "()Lm3/e;", "bus", "Lm3/N;", IntegerTokenConverter.CONVERTER_KEY, "v", "()Lm3/N;", "threading", "j", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ChangeThemeSupportActivity extends ComponentActivity {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$b */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4539b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16127a;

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
            f16127a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$c */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4540c extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f16128e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChangeThemeSupportActivity f16129i;

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$c$a */
        /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ChangeThemeSupportActivity f16130e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ChangeThemeSupportActivity changeThemeSupportActivity) {
                super(0);
                this.f16130e = changeThemeSupportActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16130e.finish();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4540c(ImageView imageView, ChangeThemeSupportActivity changeThemeSupportActivity) {
            super(1);
            this.f16128e = imageView;
            this.f16129i = changeThemeSupportActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m17209a(View it) {
            Intrinsics3.m34267g(it, "it");
            Animation.m29561k(this.f16128e, false, 600L, 0L, new a(this.f16129i), 10, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m17209a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$f */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4543f extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<View, Unit> f16142i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f16143j;

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a */
        /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ChangeThemeSupportActivity f16144e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<View, Unit> f16145i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f16146j;

            /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11104a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ChangeThemeSupportActivity f16147e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11104a(ChangeThemeSupportActivity changeThemeSupportActivity) {
                    super(0);
                    this.f16147e = changeThemeSupportActivity;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16147e.m17201u().mo35001a(Reflection.m34216b(ThemeChangePhases2.class), ThemeChangePhases2.f1011a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(ChangeThemeSupportActivity changeThemeSupportActivity, Function1<? super View, Unit> function1, View view) {
                super(0);
                this.f16144e = changeThemeSupportActivity;
                this.f16145i = function1;
                this.f16146j = view;
            }

            /* JADX INFO: renamed from: b */
            public static final void m17214b(Function1 block, View this_doWhenViewDrawn) {
                Intrinsics3.m34267g(block, "$block");
                Intrinsics3.m34267g(this_doWhenViewDrawn, "$this_doWhenViewDrawn");
                block.invoke(this_doWhenViewDrawn);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ChannelExtensions.m35016a(this.f16144e.m17201u(), this.f16144e.m17202v().getBackground(), 1000L, new KClass[]{Reflection.m34216b(ThemeChangePhases3.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C11104a(this.f16144e));
                ChangeThemeSupportActivity changeThemeSupportActivity = this.f16144e;
                final Function1<View, Unit> function1 = this.f16145i;
                final View view = this.f16146j;
                changeThemeSupportActivity.runOnUiThread(new Runnable() { // from class: N1.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChangeThemeSupportActivity.C4543f.a.m17214b(function1, view);
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4543f(Function1<? super View, Unit> function1, View view) {
            super(1);
            this.f16142i = function1;
            this.f16143j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m17212a(View it) {
            Intrinsics3.m34267g(it, "it");
            ChangeThemeSupportActivity.this.m17202v().getBackground().mo34931d(new a(ChangeThemeSupportActivity.this, this.f16142i, this.f16143j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m17212a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4544g extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16148e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4544g(String str) {
            super(0);
            this.f16148e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16148e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4545h extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16149e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4545h(String str) {
            super(0);
            this.f16149e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f16149e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$i */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4546i extends Lambda implements Function1<OnBackPressedCallback, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4546i f16150e = new C4546i();

        public C4546i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17215a(OnBackPressedCallback addCallback) {
            Intrinsics3.m34267g(addCallback, "$this$addCallback");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
            m17215a(onBackPressedCallback);
            return Unit.f31232a;
        }
    }

    public ChangeThemeSupportActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4544g(null));
        this.threading = LazyJVM.m27662b(new C4545h(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final Bus m17201u() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final Threading m17202v() {
        return (Threading) this.threading.getValue();
    }

    @Override // android.app.Activity
    public void finish() {
        overridePendingTransition(0, 0);
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    @Override // androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        HashSet hashSetM28322e;
        super.onCreate(savedInstanceState);
        m17208w();
        Window window = getWindow();
        if (window != null) {
            window.setFlags(512, 512);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setNavigationBarColor(0);
        }
        ThemeChangePhases themeChangePhases = (ThemeChangePhases) ChannelExtensions.m35016a(m17201u(), m17202v().getBackground(), 10L, new KClass[]{Reflection.m34216b(ThemeChangePhases.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : true, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : null);
        if (themeChangePhases == null) {
            m17201u().mo35001a(Reflection.m34216b(ThemeChangePhases2.class), ThemeChangePhases2.f1011a);
            finish();
            return;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("animations");
        if (serializableExtra == null) {
            hashSetM28322e = Sets2.m28322e(ChangeThemeSupportActivity2.FadeOut, ChangeThemeSupportActivity2.Slide);
        } else {
            hashSetM28322e = serializableExtra instanceof HashSet ? (HashSet) serializableExtra : null;
            if (hashSetM28322e == null) {
                hashSetM28322e = Sets2.m28322e(ChangeThemeSupportActivity2.FadeOut, ChangeThemeSupportActivity2.Slide);
            }
        }
        int i10 = C4539b.f16127a[((ChangeThemeSupportActivity2) _Collections.m28176J0(hashSetM28322e, Random3.INSTANCE)).ordinal()];
        if (i10 == 1) {
            m17204q(themeChangePhases);
        } else if (i10 == 2) {
            m17205r(themeChangePhases);
        } else {
            if (i10 != 3) {
                return;
            }
            m17206s(themeChangePhases);
        }
    }

    /* JADX INFO: renamed from: p */
    public final ObjectAnimator m17203p(View view, int i10) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "y", i10).setDuration(600L);
        Intrinsics3.m34266f(duration, "setDuration(...)");
        duration.setInterpolator(new FastOutSlowInInterpolator());
        return duration;
    }

    /* JADX INFO: renamed from: q */
    public final void m17204q(ThemeChangePhases event) {
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(event.getBitmap());
        View decorView = getWindow().getDecorView();
        Intrinsics3.m34265e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        m17207t(imageView, new C4540c(imageView, this));
    }

    /* JADX INFO: renamed from: r */
    public final void m17205r(ThemeChangePhases event) {
        LinearLayout linearLayout = new LinearLayout(this);
        View decorView = getWindow().getDecorView();
        Intrinsics3.m34265e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(event.getBitmap());
        linearLayout.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        m17207t(linearLayout, new C4541d(imageView));
    }

    /* JADX INFO: renamed from: s */
    public final void m17206s(ThemeChangePhases event) {
        ConstraintLayout constraintLayout = new ConstraintLayout(this);
        View decorView = getWindow().getDecorView();
        Intrinsics3.m34265e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(constraintLayout, new ConstraintLayout.LayoutParams(-1, -1));
        AnimationView animationView = new AnimationView(this, null, 0, 6, null);
        animationView.setBackgroundColor(ContextCompat.getColor(this, C7987c.f27306a));
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(event.getBitmap());
        constraintLayout.addView(imageView, new ConstraintLayout.LayoutParams(-1, -1));
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, 12);
        layoutParams.topToTop = 0;
        Unit unit = Unit.f31232a;
        constraintLayout.addView(animationView, layoutParams);
        m17207t(constraintLayout, new C4542e(imageView));
    }

    /* JADX INFO: renamed from: t */
    public final void m17207t(View view, Function1<? super View, Unit> function1) {
        ListenerExtensions.m13000b(view, new C4543f(function1, view));
    }

    /* JADX INFO: renamed from: w */
    public final void m17208w() {
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics3.m34266f(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, this, false, C4546i.f16150e, 2, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$d */
    /* JADX INFO: compiled from: ChangeThemeSupportActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4541d extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f16132i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4541d(ImageView imageView) {
            super(1);
            this.f16132i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m17210a(View view) {
            Intrinsics3.m34267g(view, "view");
            ObjectAnimator objectAnimatorM17203p = ChangeThemeSupportActivity.this.m17203p(this.f16132i, -view.getHeight());
            objectAnimatorM17203p.addListener(new a(ChangeThemeSupportActivity.this, view));
            objectAnimatorM17203p.addListener(new b(ChangeThemeSupportActivity.this));
            objectAnimatorM17203p.start();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m17210a(view);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$d$a */
        /* JADX INFO: compiled from: Animator.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f16133a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f16134b;

            public a(ChangeThemeSupportActivity changeThemeSupportActivity, View view) {
                this.f16133a = changeThemeSupportActivity;
                this.f16134b = view;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ChangeThemeSupportActivity changeThemeSupportActivity = this.f16133a;
                View view = this.f16134b;
                changeThemeSupportActivity.m17203p(view, view.getHeight()).start();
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
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f16135a;

            public b(ChangeThemeSupportActivity changeThemeSupportActivity) {
                this.f16135a = changeThemeSupportActivity;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.f16135a.finish();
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
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4542e extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f16137i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4542e(ImageView imageView) {
            super(1);
            this.f16137i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m17211a(View view) {
            Intrinsics3.m34267g(view, "view");
            ObjectAnimator objectAnimatorM17203p = ChangeThemeSupportActivity.this.m17203p(this.f16137i, -view.getHeight());
            objectAnimatorM17203p.addListener(new a(ChangeThemeSupportActivity.this, view));
            objectAnimatorM17203p.addListener(new b(ChangeThemeSupportActivity.this));
            objectAnimatorM17203p.start();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m17211a(view);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.ChangeThemeSupportActivity$e$a */
        /* JADX INFO: compiled from: Animator.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f16138a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f16139b;

            public a(ChangeThemeSupportActivity changeThemeSupportActivity, View view) {
                this.f16138a = changeThemeSupportActivity;
                this.f16139b = view;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ChangeThemeSupportActivity changeThemeSupportActivity = this.f16138a;
                View view = this.f16139b;
                changeThemeSupportActivity.m17203p(view, view.getHeight()).start();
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
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChangeThemeSupportActivity f16140a;

            public b(ChangeThemeSupportActivity changeThemeSupportActivity) {
                this.f16140a = changeThemeSupportActivity;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.f16140a.finish();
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
