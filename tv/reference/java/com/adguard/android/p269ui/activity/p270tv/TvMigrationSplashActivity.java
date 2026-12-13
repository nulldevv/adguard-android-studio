package com.adguard.android.p269ui.activity.p270tv;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.p516lifecycle.Observer;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.activity.p270tv.TvMigrationSplashActivity;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import java.util.Arrays;
import p012B2.ColorExtensions;
import p016B6.InterfaceC0107a;
import p029D1.StartupRedirector;
import p029D1.ThemedActivity;
import p050F4.StateBox;
import p050F4.StateBoxBuilder;
import p175T3.VisibilityExtensions;
import p227Z1.StartupStep;
import p227Z1.StartupViewModel;
import p284d4.Animation;
import p289e.C5307b;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p289e.C5316k;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Threading;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p482x2.DataHashable;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 E2\u00020\u0001:\u0002FGB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J+\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J+\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u0010\u000e\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020B8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b!\u0010C¨\u0006H"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;", "LD1/c;", "<init>", "()V", "LZ1/a;", "step", "Lm6/E;", "z", "(LZ1/a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "LZ1/b;", "viewModel", "y", "(LZ1/b;)V", "A", "E", "LF4/b;", "", "Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b;", "w", "(LF4/b;)LF4/b;", "v", "x", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "title", IntegerTokenConverter.CONVERTER_KEY, "summary", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "image", "Landroid/widget/Button;", "k", "Landroid/widget/Button;", "button", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "l", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "LF4/a;", "m", "LF4/a;", "stateBox", "n", "Lm6/g;", "D", "()LZ1/b;", "LD1/b;", "o", "B", "()LD1/b;", "redirector", "Lp2/M;", "p", "C", "()Lp2/M;", "threading", "", "q", "Z", "redirected", "", "()I", "themeId", "r", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvMigrationSplashActivity extends ThemedActivity {

    /* JADX INFO: renamed from: s */
    public static final AsyncLoggerDecorator f9702s = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvMigrationSplashActivity.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public TextView summary;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ImageView image;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Button button;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public StateBox<Object, EnumC3730b> stateBox;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 viewModel;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 redirector;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean redirected;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$b;", "", "Lx2/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Processing", "Error", "Success", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC3730b implements DataHashable {
        Processing,
        Error,
        Success;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC3730b> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$c */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3731c extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$c$a */
        /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvMigrationSplashActivity f9714e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvMigrationSplashActivity tvMigrationSplashActivity) {
                super(0);
                this.f9714e = tvMigrationSplashActivity;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f9714e.progress;
                if (animationView != null) {
                    VisibilityExtensions.m6345b(animationView, false, 1, null);
                }
            }
        }

        public C3731c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            ImageView imageView = TvMigrationSplashActivity.this.image;
            if (imageView != null) {
                imageView.setImageResource(C5309d.f12222p);
            }
            TextView textView = TvMigrationSplashActivity.this.title;
            if (textView != null) {
                textView.setText(TvMigrationSplashActivity.this.getString(C5315j.f12523B2));
            }
            String strM277c = ColorExtensions.m277c(ColorExtensions.m275a(TvMigrationSplashActivity.this, C5307b.f12199h), false);
            TextView textView2 = TvMigrationSplashActivity.this.summary;
            if (textView2 != null) {
                TvMigrationSplashActivity tvMigrationSplashActivity = TvMigrationSplashActivity.this;
                int i9 = C5315j.f12517A2;
                textView2.setText(i9 == 0 ? null : HtmlCompat.fromHtml(tvMigrationSplashActivity.getString(i9, Arrays.copyOf(new Object[]{strM277c}, 1)), 63));
            }
            Animation.m14340p(Animation.f12118a, new View[]{TvMigrationSplashActivity.this.progress}, false, new View[]{TvMigrationSplashActivity.this.button}, false, new a(TvMigrationSplashActivity.this), 10, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$d */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3732d extends Lambda implements Function1<Object, Unit> {
        public C3732d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            ImageView imageView = TvMigrationSplashActivity.this.image;
            if (imageView != null) {
                imageView.setImageResource(C5309d.f12221o);
            }
            TextView textView = TvMigrationSplashActivity.this.title;
            if (textView != null) {
                textView.setText(TvMigrationSplashActivity.this.getString(C5315j.f12535D2));
            }
            TextView textView2 = TvMigrationSplashActivity.this.summary;
            if (textView2 != null) {
                textView2.setText(TvMigrationSplashActivity.this.getString(C5315j.f12529C2));
            }
            AnimationView animationView = TvMigrationSplashActivity.this.progress;
            if (animationView != null) {
                animationView.m12131d();
            }
            Animation.m14340p(Animation.f12118a, new View[]{TvMigrationSplashActivity.this.button}, false, new View[]{TvMigrationSplashActivity.this.progress}, false, null, 26, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$e */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3733e extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$e$a */
        /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvMigrationSplashActivity f9717e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvMigrationSplashActivity tvMigrationSplashActivity) {
                super(0);
                this.f9717e = tvMigrationSplashActivity;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f9717e.progress;
                if (animationView != null) {
                    VisibilityExtensions.m6345b(animationView, false, 1, null);
                }
            }
        }

        public C3733e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            ImageView imageView = TvMigrationSplashActivity.this.image;
            if (imageView != null) {
                imageView.setImageResource(C5309d.f12223q);
            }
            TextView textView = TvMigrationSplashActivity.this.title;
            if (textView != null) {
                textView.setText(TvMigrationSplashActivity.this.getString(C5315j.f12547F2));
            }
            TextView textView2 = TvMigrationSplashActivity.this.summary;
            if (textView2 != null) {
                textView2.setText(TvMigrationSplashActivity.this.getString(C5315j.f12541E2));
            }
            Animation.m14340p(Animation.f12118a, new View[]{TvMigrationSplashActivity.this.progress}, false, new View[]{TvMigrationSplashActivity.this.button}, false, new a(TvMigrationSplashActivity.this), 10, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$f */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LZ1/a;", "step", "Lm6/E;", "a", "(LZ1/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3734f extends Lambda implements Function1<StartupStep, Unit> {
        public C3734f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11082a(StartupStep step) {
            Intrinsics.m19859f(step, "step");
            TvMigrationSplashActivity.this.m11075z(step);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StartupStep startupStep) {
            m11082a(startupStep);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$g */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3735g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StartupStep f9719e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvMigrationSplashActivity f9720i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3735g(StartupStep startupStep, TvMigrationSplashActivity tvMigrationSplashActivity) {
            super(0);
            this.f9719e = startupStep;
            this.f9720i = tvMigrationSplashActivity;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvMigrationSplashActivity.f9702s.info("App is initialized, the step after the migration: " + this.f9719e);
            StartupRedirector.m748g(this.f9720i.m11060B(), this.f9720i, this.f9719e, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$h */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3736h extends Lambda implements InterfaceC0107a<Unit> {
        public C3736h() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public static final void m11084b(TvMigrationSplashActivity this$0, StartupViewModel viewModel) {
            Intrinsics.m19859f(this$0, "this$0");
            Intrinsics.m19859f(viewModel, "$viewModel");
            this$0.m11081y(viewModel);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final StartupViewModel startupViewModelM11062D = TvMigrationSplashActivity.this.m11062D();
            final TvMigrationSplashActivity tvMigrationSplashActivity = TvMigrationSplashActivity.this;
            tvMigrationSplashActivity.runOnUiThread(new Runnable() { // from class: E1.g
                @Override // java.lang.Runnable
                public final void run() {
                    TvMigrationSplashActivity.C3736h.m11084b(tvMigrationSplashActivity, startupViewModelM11062D);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$i */
    /* JADX INFO: compiled from: TvMigrationSplashActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3737i implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f9722a;

        public C3737i(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f9722a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f9722a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f9722a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3738j extends Lambda implements InterfaceC0107a<StartupViewModel> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9723e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3738j(String str) {
            super(0);
            this.f9723e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Z1.b, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final StartupViewModel invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(StartupViewModel.class), this.f9723e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3739k extends Lambda implements InterfaceC0107a<StartupRedirector> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9724e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3739k(String str) {
            super(0);
            this.f9724e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.b, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final StartupRedirector invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(StartupRedirector.class), this.f9724e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3740l extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9725e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3740l(String str) {
            super(0);
            this.f9725e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9725e);
        }
    }

    public TvMigrationSplashActivity() {
        DI di = DI.f21784a;
        this.viewModel = LazyJVM.m21605a(new C3738j(null));
        this.redirector = LazyJVM.m21605a(new C3739k(null));
        this.threading = LazyJVM.m21605a(new C3740l(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final StartupRedirector m11060B() {
        return (StartupRedirector) this.redirector.getValue();
    }

    /* JADX INFO: renamed from: C */
    private final Threading m11061C() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final StartupViewModel m11062D() {
        return (StartupViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: F */
    public static final void m11063F(Button this_apply, TvMigrationSplashActivity this$0, View view) {
        Intrinsics.m19859f(this_apply, "$this_apply");
        Intrinsics.m19859f(this$0, "this$0");
        Animation.m14338l(Animation.f12118a, new View[]{this_apply}, true, 0L, null, 12, null);
        this$0.m11062D().m8347v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m11075z(StartupStep step) {
        if (Intrinsics.m19854a(step, StartupStep.b.f6686a)) {
            f9702s.info("The migration is in progress, let's show the processing state");
            StateBox<Object, EnumC3730b> stateBox = this.stateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3730b.Processing);
                return;
            }
            return;
        }
        if (!(step instanceof StartupStep.MigrationOutcome)) {
            if (Intrinsics.m19854a(step, StartupStep.d.f6688a) || Intrinsics.m19854a(step, StartupStep.e.f6689a) || Intrinsics.m19854a(step, StartupStep.a.f6685a)) {
                m11076A(step);
                return;
            }
            return;
        }
        StartupStep.MigrationOutcome migrationOutcome = (StartupStep.MigrationOutcome) step;
        f9702s.info("The migration outcome is known, succeeded: " + migrationOutcome.getSucceeded());
        StateBox<Object, EnumC3730b> stateBox2 = this.stateBox;
        if (stateBox2 != null) {
            stateBox2.m1634a(migrationOutcome.getSucceeded() ? EnumC3730b.Success : EnumC3730b.Error);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m11076A(StartupStep step) {
        if (this.redirected) {
            return;
        }
        this.redirected = true;
        Button button = this.button;
        if (button != null) {
            Animation.m14338l(Animation.f12118a, new View[]{button}, true, 0L, null, 12, null);
        }
        m11061C().getBackground().mo22949a(new C3735g(step, this));
    }

    /* JADX INFO: renamed from: E */
    public final void m11077E() {
        this.title = (TextView) findViewById(C5310e.f12250F1);
        this.summary = (TextView) findViewById(C5310e.f12389z1);
        this.image = (ImageView) findViewById(C5310e.f12240C0);
        final Button button = (Button) findViewById(C5310e.f12272N);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: E1.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvMigrationSplashActivity.m11063F(button, this, view);
                }
            });
        } else {
            button = null;
        }
        this.button = button;
        AnimationView animationView = (AnimationView) findViewById(C5310e.f12326e1);
        animationView.m12131d();
        this.progress = animationView;
    }

    @Override // p029D1.ThemedActivity
    /* JADX INFO: renamed from: j */
    public int mo755j() {
        return C5316k.f12818b;
    }

    @Override // p029D1.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.p515activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C5311f.f12391A0);
        m11077E();
        StateBox stateBoxM1637b = m11080x(m11078v(m11079w(new StateBoxBuilder<>(new Object())))).m1637b();
        this.stateBox = stateBoxM1637b;
        if (stateBoxM1637b != null) {
            stateBoxM1637b.m1634a(EnumC3730b.Processing);
        }
        m11061C().getBackground().mo22949a(new C3736h());
    }

    /* JADX INFO: renamed from: v */
    public final StateBoxBuilder<Object, EnumC3730b> m11078v(StateBoxBuilder<Object, EnumC3730b> stateBoxBuilder) {
        return stateBoxBuilder.m1636a(EnumC3730b.Error, new C3731c());
    }

    /* JADX INFO: renamed from: w */
    public final StateBoxBuilder<Object, EnumC3730b> m11079w(StateBoxBuilder<Object, EnumC3730b> stateBoxBuilder) {
        return stateBoxBuilder.m1636a(EnumC3730b.Processing, new C3732d());
    }

    /* JADX INFO: renamed from: x */
    public final StateBoxBuilder<Object, EnumC3730b> m11080x(StateBoxBuilder<Object, EnumC3730b> stateBoxBuilder) {
        return stateBoxBuilder.m1636a(EnumC3730b.Success, new C3733e());
    }

    /* JADX INFO: renamed from: y */
    public final void m11081y(StartupViewModel viewModel) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        StartupStep lastStep = viewModel.getLastStep();
        if (lastStep != null) {
            m11075z(lastStep);
        }
        viewModel.m8340o().observe(this, new C3737i(new C3734f()));
        if (viewModel.getFlowStarted()) {
            return;
        }
        viewModel.m8346u();
    }
}
