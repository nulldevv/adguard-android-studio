package p132N1;

import android.animation.Animator;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.splashscreen.SplashScreenViewProvider;
import androidx.core.view.WindowCompat;
import androidx.p562lifecycle.Observer;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.animation.LottieAnimationView;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p142O1.StartupRedirector;
import p203U2.StartupStep;
import p203U2.StartupViewModel;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p385k3.AndroidVersion;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N1.c, reason: use source file name */
/* JADX INFO: compiled from: BaseSplashActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\r\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u000e8$X¤\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, m34209d2 = {"LN1/c;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "D", "()Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "LU2/b;", "viewModel", "", "recreated", "x", "(LU2/b;Z)V", "LU2/a;", "step", "y", "(LU2/a;)V", "e", "Le7/g;", "C", "()LU2/b;", "LO1/c;", IntegerTokenConverter.CONVERTER_KEY, "z", "()LO1/c;", "redirector", "Lm3/N;", "j", "B", "()Lm3/N;", "threading", "k", "Z", "stepExecuted", "A", "()Z", "systemSplashShown", "l", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BaseSplashActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f7281m = LoggerFactory.f756a.m1214a("SplashActivity");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 viewModel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 redirector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean stepExecuted;

    /* JADX INFO: renamed from: N1.c$b */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LU2/a;", "step", "Le7/E;", "a", "(LU2/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<StartupStep, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m8435a(StartupStep step) {
            Intrinsics3.m34267g(step, "step");
            BaseSplashActivity.this.m8433y(step);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StartupStep startupStep) {
            m8435a(startupStep);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N1.c$c */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StartupStep f7287e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseSplashActivity f7288i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StartupStep startupStep, BaseSplashActivity baseSplashActivity) {
            super(0);
            this.f7287e = startupStep;
            this.f7288i = baseSplashActivity;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseSplashActivity.f7281m.info("App is initialized, the first start-up step: " + this.f7287e);
            StartupRedirector startupRedirectorM8434z = this.f7288i.m8434z();
            BaseSplashActivity baseSplashActivity = this.f7288i;
            startupRedirectorM8434z.m9122f(baseSplashActivity, this.f7287e, baseSplashActivity.mo8431D());
        }
    }

    /* JADX INFO: renamed from: N1.c$d */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m34209d2 = {"N1/c$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref4<View> f7289a;

        public d(Ref4<View> ref4) {
            this.f7289a = ref4;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            View view = this.f7289a.f36707e;
            if (view == null) {
                return;
            }
            view.setAlpha(0.0f);
        }
    }

    /* JADX INFO: renamed from: N1.c$e */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Bundle f7291i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Bundle bundle) {
            super(0);
            this.f7291i = bundle;
        }

        /* JADX INFO: renamed from: b */
        public static final void m8437b(BaseSplashActivity this$0, StartupViewModel viewModel, Bundle bundle) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(viewModel, "$viewModel");
            this$0.m8432x(viewModel, bundle != null);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final StartupViewModel startupViewModelM8430C = BaseSplashActivity.this.m8430C();
            final BaseSplashActivity baseSplashActivity = BaseSplashActivity.this;
            final Bundle bundle = this.f7291i;
            baseSplashActivity.runOnUiThread(new Runnable() { // from class: N1.d
                @Override // java.lang.Runnable
                public final void run() {
                    BaseSplashActivity.e.m8437b(baseSplashActivity, startupViewModelM8430C, bundle);
                }
            });
        }
    }

    /* JADX INFO: renamed from: N1.c$f */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f7292a;

        public f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f7292a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f7292a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f7292a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: N1.c$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<StartupViewModel> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f7293e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f7293e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U2.b, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final StartupViewModel invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(StartupViewModel.class), this.f7293e);
        }
    }

    /* JADX INFO: renamed from: N1.c$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<StartupRedirector> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f7294e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f7294e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [O1.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final StartupRedirector invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(StartupRedirector.class), this.f7294e);
        }
    }

    /* JADX INFO: renamed from: N1.c$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f7295e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f7295e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f7295e);
        }
    }

    public BaseSplashActivity() {
        DI di = DI.f41138a;
        this.viewModel = LazyJVM.m27662b(new g(null));
        this.redirector = LazyJVM.m27662b(new h(null));
        this.threading = LazyJVM.m27662b(new i(null));
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m8419E(LottieAnimationView lottieAnimationView) {
        return lottieAnimationView.getComposition() == null;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, android.view.View] */
    /* JADX INFO: renamed from: F */
    public static final void m8420F(Ref4 splashScreenView, LottieAnimationView lottieAnimationView, SplashScreenViewProvider it) {
        Intrinsics3.m34267g(splashScreenView, "$splashScreenView");
        Intrinsics3.m34267g(it, "it");
        splashScreenView.f36707e = it.getView();
        lottieAnimationView.m24196H();
    }

    /* JADX INFO: renamed from: A */
    public abstract boolean getSystemSplashShown();

    /* JADX INFO: renamed from: B */
    public final Threading m8429B() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final StartupViewModel m8430C() {
        return (StartupViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: D */
    public Bundle mo8431D() {
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        AndroidVersion androidVersion = AndroidVersion.f36465a;
        SplashScreen splashScreenInstallSplashScreen = androidVersion.m33751h() ? SplashScreen.INSTANCE.installSplashScreen(this) : null;
        super.onCreate(savedInstanceState);
        setContentView(C7991g.f28343h);
        final Ref4 ref4 = new Ref4();
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(C7990f.f28119y6);
        lottieAnimationView.setAnimation(C7995k.f28532o);
        lottieAnimationView.m24587g(new d(ref4));
        if (!getSystemSplashShown() || splashScreenInstallSplashScreen == null) {
            lottieAnimationView.m24196H();
        } else if (androidVersion.m33752i()) {
            splashScreenInstallSplashScreen.setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: N1.b
                @Override // androidx.core.splashscreen.SplashScreen.OnExitAnimationListener
                public final void onSplashScreenExit(SplashScreenViewProvider splashScreenViewProvider) {
                    BaseSplashActivity.m8420F(ref4, lottieAnimationView, splashScreenViewProvider);
                }
            });
        } else {
            splashScreenInstallSplashScreen.setKeepOnScreenCondition(new SplashScreen.KeepOnScreenCondition() { // from class: N1.a
                @Override // androidx.core.splashscreen.SplashScreen.KeepOnScreenCondition
                public final boolean shouldKeepOnScreen() {
                    return BaseSplashActivity.m8419E(lottieAnimationView);
                }
            });
            lottieAnimationView.m24196H();
        }
        m8429B().getBackground().mo34931d(new e(savedInstanceState));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
    }

    /* JADX INFO: renamed from: x */
    public final void m8432x(StartupViewModel viewModel, boolean recreated) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        viewModel.m11757o().observe(this, new f(new b()));
        if (!recreated || !viewModel.getFlowStarted()) {
            viewModel.m11763u();
            return;
        }
        StartupStep lastStep = viewModel.getLastStep();
        if (lastStep != null) {
            m8433y(lastStep);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m8433y(StartupStep step) {
        if (this.stepExecuted) {
            return;
        }
        this.stepExecuted = true;
        m8429B().getBackground().mo34931d(new c(step, this));
    }

    /* JADX INFO: renamed from: z */
    public final StartupRedirector m8434z() {
        return (StartupRedirector) this.redirector.getValue();
    }
}
