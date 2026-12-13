package p463v3;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.splashscreen.SplashScreen;
import p016B6.InterfaceC0107a;
import p148Q3.SymbioticActivity;
import p263c4.SplashPreDrawListener;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p402p2.AtomicHolder;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v3.a, reason: use source file name */
/* JADX INFO: compiled from: RoutingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0011R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\u00020\u001f8\u0014X\u0094D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, m19802d2 = {"Lv3/a;", "LQ3/d;", "", "threadName", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "layoutIdLambda", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "onCreate", "(Landroid/os/Bundle;)V", "k", "E", "()V", "D", "F", "q", "Lkotlin/jvm/functions/Function1;", "getLayoutIdLambda", "()Lkotlin/jvm/functions/Function1;", "Lp2/K;", "r", "Lm6/g;", "C", "()Lp2/K;", "serial", "Lp2/b;", "", "s", "Lp2/b;", "shouldCloseSpashScreenHolder", "Lc4/i;", "t", "x", "()Lc4/i;", "splashPreDrawListener", "u", "Z", "B", "()Z", "needInstallSplash", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: v3.a$a */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RoutingActivity2.this.mo596D();
            RoutingActivity2.this.shouldCloseSpashScreenHolder.m23013b(Boolean.TRUE);
            RoutingActivity2.this.mo10976F();
        }
    }

    /* JADX INFO: renamed from: v3.a$b */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/K;", "a", "()Lp2/K;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21083e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f21083e = str;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22973b(this.f21083e);
        }
    }

    /* JADX INFO: renamed from: v3.a$c */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lc4/i;", "a", "()Lc4/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<SplashPreDrawListener> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplashPreDrawListener invoke() {
            View viewFindViewById = RoutingActivity2.this.findViewById(R.id.content);
            Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
            return new SplashPreDrawListener(viewFindViewById, RoutingActivity2.this.shouldCloseSpashScreenHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoutingActivity2(String threadName, Function1<? super Activity, Integer> layoutIdLambda) {
        Intrinsics.m19859f(threadName, "threadName");
        Intrinsics.m19859f(layoutIdLambda, "layoutIdLambda");
        this.layoutIdLambda = layoutIdLambda;
        this.serial = LazyJVM.m21605a(new b(threadName));
        this.shouldCloseSpashScreenHolder = new AtomicHolder<>(Boolean.FALSE);
        this.splashPreDrawListener = LazyJVM.m21605a(new c());
        this.needInstallSplash = true;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public boolean getNeedInstallSplash() {
        return this.needInstallSplash;
    }

    /* JADX INFO: renamed from: C */
    public final SerialWorkExecutor m25426C() {
        return (SerialWorkExecutor) this.serial.getValue();
    }

    /* JADX INFO: renamed from: D */
    public abstract void mo596D();

    /* JADX INFO: renamed from: E */
    public abstract void mo597E();

    /* JADX INFO: renamed from: F */
    public abstract void mo10976F();

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        super.mo5421k(savedInstanceState);
        if (AndroidVersion.f18740a.m21835h() && getNeedInstallSplash()) {
            m25427x().m10281c();
        } else {
            setContentView(this.layoutIdLambda.invoke(this).intValue());
        }
        m25426C().mo22949a(new a());
    }

    @Override // p148Q3.SymbioticActivity, androidx.fragment.app.FragmentActivity, androidx.p515activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (AndroidVersion.f18740a.m21835h() && getNeedInstallSplash()) {
            SplashScreen.INSTANCE.installSplashScreen(this);
        }
        mo597E();
        super.onCreate(savedInstanceState);
    }

    /* JADX INFO: renamed from: x */
    public final SplashPreDrawListener m25427x() {
        return (SplashPreDrawListener) this.splashPreDrawListener.getValue();
    }
}
