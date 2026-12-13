package p020C1;

import android.animation.Animator;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.splashscreen.SplashScreenViewProvider;
import androidx.core.view.WindowCompat;
import androidx.p516lifecycle.Observer;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.animation.LottieAnimationView;
import p016B6.InterfaceC0107a;
import p029D1.StartupRedirector;
import p227Z1.StartupStep;
import p227Z1.StartupViewModel;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5314i;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p402p2.Threading;
import p492y2.DI;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C1.c, reason: use source file name */
/* JADX INFO: compiled from: BaseSplashActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\r\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u000e8$X¤\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, m19802d2 = {"LC1/c;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "w", "()Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "LZ1/b;", "viewModel", "", "recreated", "q", "(LZ1/b;Z)V", "LZ1/a;", "step", "r", "(LZ1/a;)V", "e", "Lm6/g;", "v", "()LZ1/b;", "LD1/b;", IntegerTokenConverter.CONVERTER_KEY, "s", "()LD1/b;", "redirector", "Lp2/M;", "j", "u", "()Lp2/M;", "threading", "k", "Z", "stepExecuted", "t", "()Z", "systemSplashShown", "l", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class BaseSplashActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f444m = LoggerFactory.f1319a.m1581a("SplashActivity");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 viewModel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 redirector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean stepExecuted;

    /* JADX INFO: renamed from: C1.c$b */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LZ1/a;", "step", "Lm6/E;", "a", "(LZ1/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<StartupStep, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m593a(StartupStep step) {
            Intrinsics.m19859f(step, "step");
            BaseSplashActivity.this.m587r(step);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StartupStep startupStep) {
            m593a(startupStep);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: C1.c$c */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StartupStep f450e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseSplashActivity f451i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StartupStep startupStep, BaseSplashActivity baseSplashActivity) {
            super(0);
            this.f450e = startupStep;
            this.f451i = baseSplashActivity;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseSplashActivity.f444m.info("App is initialized, the first start-up step: " + this.f450e);
            StartupRedirector startupRedirectorM588s = this.f451i.m588s();
            BaseSplashActivity baseSplashActivity = this.f451i;
            startupRedirectorM588s.m754f(baseSplashActivity, this.f450e, baseSplashActivity.m592w());
        }
    }

    /* JADX INFO: renamed from: C1.c$d */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m19802d2 = {"C1/c$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lm6/E;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref3<View> f452a;

        public d(Ref3<View> ref3) {
            this.f452a = ref3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            View view = this.f452a.f16745e;
            if (view == null) {
                return;
            }
            view.setAlpha(0.0f);
        }
    }

    /* JADX INFO: renamed from: C1.c$e */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Bundle f454i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Bundle bundle) {
            super(0);
            this.f454i = bundle;
        }

        /* JADX INFO: renamed from: b */
        public static final void m595b(BaseSplashActivity this$0, StartupViewModel viewModel, Bundle bundle) {
            Intrinsics.m19859f(this$0, "this$0");
            Intrinsics.m19859f(viewModel, "$viewModel");
            this$0.m586q(viewModel, bundle != null);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final StartupViewModel startupViewModelM591v = BaseSplashActivity.this.m591v();
            final BaseSplashActivity baseSplashActivity = BaseSplashActivity.this;
            final Bundle bundle = this.f454i;
            baseSplashActivity.runOnUiThread(new Runnable() { // from class: C1.d
                @Override // java.lang.Runnable
                public final void run() {
                    BaseSplashActivity.e.m595b(baseSplashActivity, startupViewModelM591v, bundle);
                }
            });
        }
    }

    /* JADX INFO: renamed from: C1.c$f */
    /* JADX INFO: compiled from: BaseSplashActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f455a;

        public f(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f455a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f455a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f455a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: C1.c$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<StartupViewModel> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f456e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f456e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Z1.b, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final StartupViewModel invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(StartupViewModel.class), this.f456e);
        }
    }

    /* JADX INFO: renamed from: C1.c$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<StartupRedirector> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f457e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f457e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.b, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final StartupRedirector invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(StartupRedirector.class), this.f457e);
        }
    }

    /* JADX INFO: renamed from: C1.c$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f458e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f458e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f458e);
        }
    }

    public BaseSplashActivity() {
        DI di = DI.f21784a;
        this.viewModel = LazyJVM.m21605a(new g(null));
        this.redirector = LazyJVM.m21605a(new h(null));
        this.threading = LazyJVM.m21605a(new i(null));
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m584x(LottieAnimationView lottieAnimationView) {
        return lottieAnimationView.getComposition() == null;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, android.view.View] */
    /* JADX INFO: renamed from: y */
    public static final void m585y(Ref3 splashScreenView, LottieAnimationView lottieAnimationView, SplashScreenViewProvider it) {
        Intrinsics.m19859f(splashScreenView, "$splashScreenView");
        Intrinsics.m19859f(it, "it");
        splashScreenView.f16745e = it.getView();
        lottieAnimationView.m12155G();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p515activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        AndroidVersion androidVersion = AndroidVersion.f18740a;
        SplashScreen splashScreenInstallSplashScreen = androidVersion.m21835h() ? SplashScreen.INSTANCE.installSplashScreen(this) : null;
        super.onCreate(savedInstanceState);
        setContentView(C5311f.f12419a);
        final Ref3 ref3 = new Ref3();
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(C5310e.f12291T0);
        lottieAnimationView.setAnimation(C5314i.f12508b);
        lottieAnimationView.m12609g(new d(ref3));
        if (!mo589t() || splashScreenInstallSplashScreen == null) {
            lottieAnimationView.m12155G();
        } else if (androidVersion.m21836i()) {
            splashScreenInstallSplashScreen.setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: C1.b
                @Override // androidx.core.splashscreen.SplashScreen.OnExitAnimationListener
                public final void onSplashScreenExit(SplashScreenViewProvider splashScreenViewProvider) {
                    BaseSplashActivity.m585y(ref3, lottieAnimationView, splashScreenViewProvider);
                }
            });
        } else {
            splashScreenInstallSplashScreen.setKeepOnScreenCondition(new SplashScreen.KeepOnScreenCondition() { // from class: C1.a
                @Override // androidx.core.splashscreen.SplashScreen.KeepOnScreenCondition
                public final boolean shouldKeepOnScreen() {
                    return BaseSplashActivity.m584x(lottieAnimationView);
                }
            });
            lottieAnimationView.m12155G();
        }
        m590u().getBackground().mo22949a(new e(savedInstanceState));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
    }

    /* JADX INFO: renamed from: q */
    public final void m586q(StartupViewModel viewModel, boolean recreated) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        viewModel.m8340o().observe(this, new f(new b()));
        if (!recreated || !viewModel.getFlowStarted()) {
            viewModel.m8346u();
            return;
        }
        StartupStep lastStep = viewModel.getLastStep();
        if (lastStep != null) {
            m587r(lastStep);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m587r(StartupStep step) {
        if (this.stepExecuted) {
            return;
        }
        this.stepExecuted = true;
        m590u().getBackground().mo22949a(new c(step, this));
    }

    /* JADX INFO: renamed from: s */
    public final StartupRedirector m588s() {
        return (StartupRedirector) this.redirector.getValue();
    }

    /* JADX INFO: renamed from: t */
    public abstract boolean mo589t();

    /* JADX INFO: renamed from: u */
    public final Threading m590u() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final StartupViewModel m591v() {
        return (StartupViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: w */
    public Bundle m592w() {
        return null;
    }
}
