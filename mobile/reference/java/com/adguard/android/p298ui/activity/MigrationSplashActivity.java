package com.adguard.android.p298ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.p562lifecycle.Observer;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.MigrationSplashActivity;
import java.util.Arrays;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p142O1.StartupRedirector;
import p142O1.ThemedActivity;
import p203U2.StartupStep;
import p203U2.StartupViewModel;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p315e.C7997m;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.ThemeAssistant;
import p354h5.Animation;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p495u3.DataHashable;
import p506v3.DI;
import p538y3.ColorExtensions;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: MigrationSplashActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 E2\u00020\u0001:\u0002FGB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J+\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J+\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u0010\u000e\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020B8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b?\u0010C¨\u0006H"}, m34209d2 = {"Lcom/adguard/android/ui/activity/MigrationSplashActivity;", "LO1/d;", "<init>", "()V", "LU2/a;", "step", "Le7/E;", "G", "(LU2/a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "LU2/b;", "viewModel", "F", "(LU2/b;)V", "H", "L", "LJ5/b;", "", "Lcom/adguard/android/ui/activity/MigrationSplashActivity$b;", "D", "(LJ5/b;)LJ5/b;", "C", "E", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "iconImageView", "Landroid/widget/TextView;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/widget/TextView;", "titleTextView", "j", "summaryTextView", "Landroid/widget/ProgressBar;", "k", "Landroid/widget/ProgressBar;", "preloader", "Landroid/widget/Button;", "l", "Landroid/widget/Button;", "positiveButton", "LJ5/a;", "m", "LJ5/a;", "stateBox", "n", "Le7/g;", "K", "()LU2/b;", "LO1/c;", "o", "I", "()LO1/c;", "redirector", "Lm3/N;", "p", "J", "()Lm3/N;", "threading", "", "q", "Z", "redirected", "", "()I", "themeId", "r", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MigrationSplashActivity extends ThemedActivity {

    /* JADX INFO: renamed from: s */
    public static final AsyncLoggerDecorator f16203s = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(MigrationSplashActivity.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ImageView iconImageView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public TextView titleTextView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TextView summaryTextView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ProgressBar preloader;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Button positiveButton;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public StateBox<Object, EnumC4572b> stateBox;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 viewModel;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 redirector;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean redirected;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$b */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/activity/MigrationSplashActivity$b;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Processing", "Error", "Success", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4572b implements DataHashable {
        Processing,
        Error,
        Success;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4572b> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$c */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4573c extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$c$a */
        /* JADX INFO: compiled from: MigrationSplashActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MigrationSplashActivity f16215e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MigrationSplashActivity migrationSplashActivity) {
                super(0);
                this.f16215e = migrationSplashActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ProgressBar progressBar = this.f16215e.preloader;
                if (progressBar == null) {
                    return;
                }
                progressBar.setVisibility(8);
            }
        }

        public C4573c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            ImageView imageView = MigrationSplashActivity.this.iconImageView;
            if (imageView != null) {
                imageView.setImageResource(C7989e.f27410V);
            }
            TextView textView = MigrationSplashActivity.this.titleTextView;
            if (textView != null) {
                textView.setText(MigrationSplashActivity.this.getString(C7996l.f29235Qf));
            }
            String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(MigrationSplashActivity.this, C7986b.f27271E), false);
            TextView textView2 = MigrationSplashActivity.this.summaryTextView;
            if (textView2 != null) {
                MigrationSplashActivity migrationSplashActivity = MigrationSplashActivity.this;
                int i10 = C7996l.f29193Pf;
                textView2.setText(i10 == 0 ? null : HtmlCompat.fromHtml(migrationSplashActivity.getString(i10, Arrays.copyOf(new Object[]{strM40367c}, 1)), 63));
            }
            Animation.m29565r(Animation.f32811a, new View[]{MigrationSplashActivity.this.preloader}, false, new View[]{MigrationSplashActivity.this.positiveButton}, false, new a(MigrationSplashActivity.this), 10, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$d */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4574d extends Lambda implements Function1<Object, Unit> {
        public C4574d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            ImageView imageView = MigrationSplashActivity.this.iconImageView;
            if (imageView != null) {
                imageView.setImageResource(C7989e.f27414W);
            }
            TextView textView = MigrationSplashActivity.this.titleTextView;
            if (textView != null) {
                textView.setText(MigrationSplashActivity.this.getString(C7996l.f29319Sf));
            }
            TextView textView2 = MigrationSplashActivity.this.summaryTextView;
            if (textView2 != null) {
                textView2.setText(MigrationSplashActivity.this.getString(C7996l.f29277Rf));
            }
            Animation.m29565r(Animation.f32811a, new View[]{MigrationSplashActivity.this.positiveButton}, false, new View[]{MigrationSplashActivity.this.preloader}, false, null, 26, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$e */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4575e extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$e$a */
        /* JADX INFO: compiled from: MigrationSplashActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MigrationSplashActivity f16218e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MigrationSplashActivity migrationSplashActivity) {
                super(0);
                this.f16218e = migrationSplashActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ProgressBar progressBar = this.f16218e.preloader;
                if (progressBar == null) {
                    return;
                }
                progressBar.setVisibility(8);
            }
        }

        public C4575e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            ImageView imageView = MigrationSplashActivity.this.iconImageView;
            if (imageView != null) {
                imageView.setImageResource(C7989e.f27418X);
            }
            TextView textView = MigrationSplashActivity.this.titleTextView;
            if (textView != null) {
                textView.setText(MigrationSplashActivity.this.getString(C7996l.f29403Uf));
            }
            TextView textView2 = MigrationSplashActivity.this.summaryTextView;
            if (textView2 != null) {
                textView2.setText(MigrationSplashActivity.this.getString(C7996l.f29361Tf));
            }
            Animation.m29565r(Animation.f32811a, new View[]{MigrationSplashActivity.this.preloader}, false, new View[]{MigrationSplashActivity.this.positiveButton}, false, new a(MigrationSplashActivity.this), 10, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$f */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LU2/a;", "step", "Le7/E;", "a", "(LU2/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4576f extends Lambda implements Function1<StartupStep, Unit> {
        public C4576f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17306a(StartupStep step) {
            Intrinsics3.m34267g(step, "step");
            MigrationSplashActivity.this.m17286G(step);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StartupStep startupStep) {
            m17306a(startupStep);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$g */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4577g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StartupStep f16220e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MigrationSplashActivity f16221i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4577g(StartupStep startupStep, MigrationSplashActivity migrationSplashActivity) {
            super(0);
            this.f16220e = startupStep;
            this.f16221i = migrationSplashActivity;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MigrationSplashActivity.f16203s.info("App is initialized, the step after the migration: " + this.f16220e);
            StartupRedirector.m9120g(this.f16221i.m17287I(), this.f16221i, this.f16220e, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$h */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4578h extends Lambda implements InterfaceC10177a<Unit> {
        public C4578h() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public static final void m17308b(MigrationSplashActivity this$0, StartupViewModel viewModel) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(viewModel, "$viewModel");
            this$0.m17303F(viewModel);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final StartupViewModel startupViewModelM17289K = MigrationSplashActivity.this.m17289K();
            final MigrationSplashActivity migrationSplashActivity = MigrationSplashActivity.this;
            migrationSplashActivity.runOnUiThread(new Runnable() { // from class: N1.m
                @Override // java.lang.Runnable
                public final void run() {
                    MigrationSplashActivity.C4578h.m17308b(migrationSplashActivity, startupViewModelM17289K);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$i */
    /* JADX INFO: compiled from: MigrationSplashActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4579i implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f16223a;

        public C4579i(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f16223a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f16223a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f16223a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4580j extends Lambda implements InterfaceC10177a<StartupViewModel> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16224e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4580j(String str) {
            super(0);
            this.f16224e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U2.b, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final StartupViewModel invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(StartupViewModel.class), this.f16224e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4581k extends Lambda implements InterfaceC10177a<StartupRedirector> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16225e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4581k(String str) {
            super(0);
            this.f16225e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [O1.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final StartupRedirector invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(StartupRedirector.class), this.f16225e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MigrationSplashActivity$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4582l extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16226e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4582l(String str) {
            super(0);
            this.f16226e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f16226e);
        }
    }

    public MigrationSplashActivity() {
        DI di = DI.f41138a;
        this.viewModel = LazyJVM.m27662b(new C4580j(null));
        this.redirector = LazyJVM.m27662b(new C4581k(null));
        this.threading = LazyJVM.m27662b(new C4582l(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m17286G(StartupStep step) {
        if (Intrinsics3.m34262b(step, StartupStep.b.f10313a)) {
            f16203s.info("The migration is in progress, let's show the processing state");
            StateBox<Object, EnumC4572b> stateBox = this.stateBox;
            if (stateBox != null) {
                stateBox.m6853a(EnumC4572b.Processing);
                return;
            }
            return;
        }
        if (!(step instanceof StartupStep.MigrationOutcome)) {
            if (Intrinsics3.m34262b(step, StartupStep.d.f10315a) || Intrinsics3.m34262b(step, StartupStep.e.f10316a) || Intrinsics3.m34262b(step, StartupStep.a.f10312a)) {
                m17304H(step);
                return;
            }
            return;
        }
        StartupStep.MigrationOutcome migrationOutcome = (StartupStep.MigrationOutcome) step;
        f16203s.info("The migration outcome is known, succeeded: " + migrationOutcome.getSucceeded());
        StateBox<Object, EnumC4572b> stateBox2 = this.stateBox;
        if (stateBox2 != null) {
            stateBox2.m6853a(migrationOutcome.getSucceeded() ? EnumC4572b.Success : EnumC4572b.Error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final StartupRedirector m17287I() {
        return (StartupRedirector) this.redirector.getValue();
    }

    /* JADX INFO: renamed from: J */
    private final Threading m17288J() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final StartupViewModel m17289K() {
        return (StartupViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: M */
    public static final void m17290M(Button this_apply, MigrationSplashActivity this$0, View view) {
        Intrinsics3.m34267g(this_apply, "$this_apply");
        Intrinsics3.m34267g(this$0, "this$0");
        Animation.m29562l(Animation.f32811a, new View[]{this_apply}, true, 0L, null, 12, null);
        this$0.m17289K().m11764v();
    }

    /* JADX INFO: renamed from: C */
    public final StateBoxBuilder<Object, EnumC4572b> m17300C(StateBoxBuilder<Object, EnumC4572b> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC4572b.Error, new C4573c());
    }

    /* JADX INFO: renamed from: D */
    public final StateBoxBuilder<Object, EnumC4572b> m17301D(StateBoxBuilder<Object, EnumC4572b> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC4572b.Processing, new C4574d());
    }

    /* JADX INFO: renamed from: E */
    public final StateBoxBuilder<Object, EnumC4572b> m17302E(StateBoxBuilder<Object, EnumC4572b> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC4572b.Success, new C4575e());
    }

    /* JADX INFO: renamed from: F */
    public final void m17303F(StartupViewModel viewModel) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        StartupStep lastStep = viewModel.getLastStep();
        if (lastStep != null) {
            m17286G(lastStep);
        }
        viewModel.m11757o().observe(this, new C4579i(new C4576f()));
        if (viewModel.getFlowStarted()) {
            return;
        }
        viewModel.m11763u();
    }

    /* JADX INFO: renamed from: H */
    public final void m17304H(StartupStep step) {
        if (this.redirected) {
            return;
        }
        this.redirected = true;
        Button button = this.positiveButton;
        if (button != null) {
            Animation.m29562l(Animation.f32811a, new View[]{button}, true, 0L, null, 12, null);
        }
        m17288J().getBackground().mo34931d(new C4577g(step, this));
    }

    /* JADX INFO: renamed from: L */
    public final void m17305L() {
        this.iconImageView = (ImageView) findViewById(C7990f.f27797V5);
        this.titleTextView = (TextView) findViewById(C7990f.f28133z9);
        this.summaryTextView = (TextView) findViewById(C7990f.f27990m9);
        this.preloader = (ProgressBar) findViewById(C7990f.f28076u7);
        final Button button = (Button) findViewById(C7990f.f28065t7);
        if (button != null) {
            button.setText(getString(C7996l.f29151Of));
            button.setOnClickListener(new View.OnClickListener() { // from class: N1.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MigrationSplashActivity.m17290M(button, this, view);
                }
            });
        } else {
            button = null;
        }
        this.positiveButton = button;
    }

    @Override // p142O1.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C7991g.f28233P4);
        m17305L();
        StateBox stateBoxM6857b = m17302E(m17300C(m17301D(new StateBoxBuilder<>(new Object())))).m6857b();
        this.stateBox = stateBoxM6857b;
        if (stateBoxM6857b != null) {
            stateBoxM6857b.m6853a(EnumC4572b.Processing);
        }
        m17288J().getBackground().mo34931d(new C4578h());
    }

    @Override // p142O1.ThemedActivity
    /* JADX INFO: renamed from: q */
    public int mo9123q() {
        return ThemeAssistant.f32390a.m29094a() ? C7997m.f30755f : C7997m.f30758i;
    }
}
