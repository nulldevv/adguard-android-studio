package p474s4;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.splashscreen.SplashScreen;
import p195T4.SymbioticActivity;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.SplashPreDrawListener;
import p385k3.AndroidVersion;
import p407m3.AtomicHolder;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s4.a, reason: use source file name */
/* JADX INFO: compiled from: RoutingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0011R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020\u001e8\u0014X\u0094D¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m34209d2 = {"Ls4/a;", "LT4/d;", "", "threadName", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "layoutIdLambda", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onCreate", "(Landroid/os/Bundle;)V", "r", "M", "()V", "L", "N", "q", "Lkotlin/jvm/functions/Function1;", "getLayoutIdLambda", "()Lkotlin/jvm/functions/Function1;", "Lm3/L;", "Le7/g;", "K", "()Lm3/L;", "serial", "Lm3/b;", "", "s", "Lm3/b;", "shouldCloseSpashScreenHolder", "Lg5/s;", "t", "E", "()Lg5/s;", "splashPreDrawListener", "u", "Z", "J", "()Z", "needInstallSplash", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class RoutingActivity2 extends SymbioticActivity {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Function1<Activity, Integer> layoutIdLambda;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 serial;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final AtomicHolder<Boolean> shouldCloseSpashScreenHolder;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy5 splashPreDrawListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final boolean needInstallSplash;

    /* JADX INFO: renamed from: s4.a$a */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RoutingActivity2.this.mo8438L();
            RoutingActivity2.this.shouldCloseSpashScreenHolder.m34995b(Boolean.TRUE);
            RoutingActivity2.this.mo17173N();
        }
    }

    /* JADX INFO: renamed from: s4.a$b */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39767e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f39767e = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34954b(this.f39767e);
        }
    }

    /* JADX INFO: renamed from: s4.a$c */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lg5/s;", "a", "()Lg5/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<SplashPreDrawListener> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplashPreDrawListener invoke() {
            View viewFindViewById = RoutingActivity2.this.findViewById(R.id.content);
            Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
            return new SplashPreDrawListener(viewFindViewById, RoutingActivity2.this.shouldCloseSpashScreenHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoutingActivity2(String threadName, Function1<? super Activity, Integer> layoutIdLambda) {
        Intrinsics3.m34267g(threadName, "threadName");
        Intrinsics3.m34267g(layoutIdLambda, "layoutIdLambda");
        this.layoutIdLambda = layoutIdLambda;
        this.serial = LazyJVM.m27662b(new b(threadName));
        this.shouldCloseSpashScreenHolder = new AtomicHolder<>(Boolean.FALSE);
        this.splashPreDrawListener = LazyJVM.m27662b(new c());
        this.needInstallSplash = true;
    }

    /* JADX INFO: renamed from: E */
    public final SplashPreDrawListener m37947E() {
        return (SplashPreDrawListener) this.splashPreDrawListener.getValue();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public boolean getNeedInstallSplash() {
        return this.needInstallSplash;
    }

    /* JADX INFO: renamed from: K */
    public final SerialWorkExecutor m37948K() {
        return (SerialWorkExecutor) this.serial.getValue();
    }

    /* JADX INFO: renamed from: L */
    public abstract void mo8438L();

    /* JADX INFO: renamed from: M */
    public abstract void mo8439M();

    /* JADX INFO: renamed from: N */
    public abstract void mo17173N();

    @Override // p195T4.SymbioticActivity, androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (AndroidVersion.f36465a.m33751h() && getNeedInstallSplash()) {
            SplashScreen.INSTANCE.installSplashScreen(this);
        }
        mo8439M();
        super.onCreate(savedInstanceState);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        if (AndroidVersion.f36465a.m33751h() && getNeedInstallSplash()) {
            m37947E().m29093c();
        } else {
            setContentView(this.layoutIdLambda.invoke(this).intValue());
        }
        m37948K().mo34931d(new a());
    }
}
