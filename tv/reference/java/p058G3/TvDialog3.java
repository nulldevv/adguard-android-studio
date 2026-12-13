package p058G3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.NavigationRes;
import androidx.p516lifecycle.Lifecycle;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.mobile.multikit.common.p274ui.dsl.dialog.p275tv.DialogLiquidator;
import com.adguard.mobile.multikit.common.p274ui.dsl.dialog.p275tv.TvDialogActivity;
import com.adguard.mobile.multikit.common.p274ui.dsl.dialog.p275tv.TvDialogBackgroundActivity;
import p016B6.InterfaceC0107a;
import p067H3.TvDialogCloseEvent;
import p067H3.TvDialogCreatedEvent;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.SerialWorkExecutor;
import p402p2.SerialWorkExecutor2;
import p402p2.Threading;
import p432s2.Subscription2;
import p492y2.DI;
import p503z3.DialogLaunchGuard;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: G3.d, reason: use source file name */
/* JADX INFO: compiled from: TvDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aO\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"", Action.NAME_ATTRIBUTE, "Landroid/app/Activity;", "activity", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "", "navGraphId", "startDestinationId", "Landroid/os/Bundle;", "startDestinationArgs", "Landroid/view/View;", "sourceView", "LG3/c;", "c", "(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;)LG3/c;", "LF2/n;", "a", "LF2/n;", "LOG", "Lp2/K;", "b", "Lm6/g;", "()Lp2/K;", "serialForDialogs", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TvDialog3 {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f1460a = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvDialogActivity.class));

    /* JADX INFO: renamed from: b */
    public static final Lazy5 f1461b = LazyJVM.m21605a(a.f1462e);

    /* JADX INFO: renamed from: G3.d$a */
    /* JADX INFO: compiled from: TvDialog.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/K;", "a", "()Lp2/K;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final a f1462e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22973b("tv-dialog");
        }
    }

    /* JADX INFO: renamed from: G3.d$b */
    /* JADX INFO: compiled from: TvDialog.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lifecycle f1463e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DialogLiquidator f1464i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Lifecycle lifecycle, DialogLiquidator dialogLiquidator) {
            super(0);
            this.f1463e = lifecycle;
            this.f1464i = dialogLiquidator;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f1463e.addObserver(this.f1464i);
        }
    }

    /* JADX INFO: renamed from: G3.d$c */
    /* JADX INFO: compiled from: TvDialog.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f1465e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Activity f1466i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f1467j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f1468k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Bundle f1469l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f1470m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TvDialog2 f1471n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Lifecycle f1472o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ DialogLiquidator f1473p;

        /* JADX INFO: renamed from: G3.d$c$a */
        /* JADX INFO: compiled from: TvDialog.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LH3/a;", "it", "Lm6/E;", "a", "(LH3/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TvDialogCloseEvent, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ long f1474e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Bus f1475i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref3<Subscription2> f1476j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Lifecycle f1477k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ DialogLiquidator f1478l;

            /* JADX INFO: renamed from: G3.d$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvDialog.kt */
            @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7674a extends Lambda implements InterfaceC0107a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Lifecycle f1479e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DialogLiquidator f1480i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7674a(Lifecycle lifecycle, DialogLiquidator dialogLiquidator) {
                    super(0);
                    this.f1479e = lifecycle;
                    this.f1480i = dialogLiquidator;
                }

                @Override // p016B6.InterfaceC0107a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f1479e.removeObserver(this.f1480i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j9, Bus bus, Ref3<Subscription2> ref3, Lifecycle lifecycle, DialogLiquidator dialogLiquidator) {
                super(1);
                this.f1474e = j9;
                this.f1475i = bus;
                this.f1476j = ref3;
                this.f1477k = lifecycle;
                this.f1478l = dialogLiquidator;
            }

            /* JADX INFO: renamed from: a */
            public final void m1734a(TvDialogCloseEvent it) {
                Intrinsics.m19859f(it, "it");
                if (it.getConfirmationCode() == this.f1474e) {
                    Bus.a.m23024a(this.f1475i, this.f1476j.f16745e, false, 2, null);
                    SerialWorkExecutor2.m22971a(((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22972a(), new C7674a(this.f1477k, this.f1478l));
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TvDialogCloseEvent tvDialogCloseEvent) {
                m1734a(tvDialogCloseEvent);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: G3.d$c$b */
        /* JADX INFO: compiled from: TvDialog.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f1481e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Intent f1482i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Bus f1483j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f1484k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Activity activity, Intent intent, Bus bus, long j9) {
                super(0);
                this.f1481e = activity;
                this.f1482i = intent;
                this.f1483j = bus;
                this.f1484k = j9;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    this.f1481e.startActivity(this.f1482i, null);
                } catch (Throwable th) {
                    TvDialog3.f1460a.error("Failed to execute the 'startActivity' function", th);
                    this.f1483j.mo23020b(Reflection.m19809b(TvDialogCloseEvent.class), new TvDialogCloseEvent(this.f1484k));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view, Activity activity, int i9, int i10, Bundle bundle, String str, TvDialog2 tvDialog2, Lifecycle lifecycle, DialogLiquidator dialogLiquidator) {
            super(0);
            this.f1465e = view;
            this.f1466i = activity;
            this.f1467j = i9;
            this.f1468k = i10;
            this.f1469l = bundle;
            this.f1470m = str;
            this.f1471n = tvDialog2;
            this.f1472o = lifecycle;
            this.f1473p = dialogLiquidator;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX WARN: Type inference failed for: r6v9, types: [T, s2.a] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DI di = DI.f21784a;
            DialogLaunchGuard dialogLaunchGuard = (DialogLaunchGuard) di.m26163f(Reflection.m19809b(DialogLaunchGuard.class), null);
            View view = this.f1465e;
            Integer numValueOf = view != null ? Integer.valueOf(System.identityHashCode(view)) : null;
            if (dialogLaunchGuard.m26345c(numValueOf)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intent intentPutExtra = new Intent(this.f1466i, (Class<?>) TvDialogBackgroundActivity.class).putExtra("timestamp", jCurrentTimeMillis);
                Intrinsics.m19858e(intentPutExtra, "putExtra(...)");
                this.f1466i.startActivity(intentPutExtra, null);
                Intent intentPutExtra2 = new Intent(this.f1466i, (Class<?>) TvDialogActivity.class).putExtra("timestamp", jCurrentTimeMillis).putExtra("graph", this.f1467j).putExtra("start_destination_id", this.f1468k).putExtra("start_destination_args", this.f1469l);
                Intrinsics.m19858e(intentPutExtra2, "putExtra(...)");
                if (numValueOf != null) {
                    intentPutExtra2.putExtra("dialog_source_view_hash", numValueOf.intValue());
                }
                Bus bus = (Bus) di.m26163f(Reflection.m19809b(Bus.class), null);
                Ref3 ref3 = new Ref3();
                ref3.f16745e = bus.mo23021c(Reflection.m19809b(TvDialogCloseEvent.class), false, false, true, new a(jCurrentTimeMillis, bus, ref3, this.f1472o, this.f1473p));
                TvDialogCreatedEvent tvDialogCreatedEvent = (TvDialogCreatedEvent) ChannelExtensions.m23033a(bus, ((Threading) di.m26163f(Reflection.m19809b(Threading.class), null)).getBackground(), 200L, new KClass[]{Reflection.m19809b(TvDialogCreatedEvent.class)}, (496 & 16) != 0 ? null : "Start creating the '" + this.f1470m + "' tvDialog", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new b(this.f1466i, intentPutExtra2, bus, jCurrentTimeMillis));
                if (tvDialogCreatedEvent != null && tvDialogCreatedEvent.getConfirmationCode() == jCurrentTimeMillis) {
                    this.f1471n.m1728c(tvDialogCreatedEvent.m2196b());
                    return;
                }
                if ((tvDialogCreatedEvent != null ? Long.valueOf(tvDialogCreatedEvent.getConfirmationCode()) : null) == null) {
                    dialogLaunchGuard.m26344b(numValueOf);
                    bus.mo23020b(Reflection.m19809b(TvDialogCloseEvent.class), new TvDialogCloseEvent(jCurrentTimeMillis));
                    TvDialog3.f1460a.warn("Failed to start " + this.f1470m + " tvDialog: dialog created event is null");
                    return;
                }
                InterfaceC0107a<Unit> interfaceC0107aM2196b = tvDialogCreatedEvent.m2196b();
                if (interfaceC0107aM2196b != null) {
                    interfaceC0107aM2196b.invoke();
                }
                dialogLaunchGuard.m26344b(numValueOf);
                bus.mo23020b(Reflection.m19809b(TvDialogCloseEvent.class), new TvDialogCloseEvent(jCurrentTimeMillis));
                TvDialog3.f1460a.error("Failed to start " + this.f1470m + " tvDialog since confirmation code is not valid. Expected: " + jCurrentTimeMillis + ", actual: " + tvDialogCreatedEvent.getConfirmationCode());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final SerialWorkExecutor m1730b() {
        return (SerialWorkExecutor) f1461b.getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final TvDialog2 m1731c(String name, Activity activity, Lifecycle lifecycle, @NavigationRes int i9, @IdRes int i10, Bundle bundle, View view) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(lifecycle, "lifecycle");
        TvDialog2 tvDialog2 = new TvDialog2();
        DialogLiquidator dialogLiquidator = new DialogLiquidator(tvDialog2);
        SerialWorkExecutor2.m22971a(((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22972a(), new b(lifecycle, dialogLiquidator));
        m1730b().mo22949a(new c(view, activity, i9, i10, bundle, name, tvDialog2, lifecycle, dialogLiquidator));
        return tvDialog2;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ TvDialog2 m1732d(String str, Activity activity, Lifecycle lifecycle, int i9, int i10, Bundle bundle, View view, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            i10 = 0;
        }
        int i12 = i10;
        if ((i11 & 32) != 0) {
            bundle = null;
        }
        return m1731c(str, activity, lifecycle, i9, i12, bundle, view);
    }
}
