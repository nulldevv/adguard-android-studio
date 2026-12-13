package p025C4;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.core.app.ActivityOptionsCompat;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.SceneDialogActivity;
import java.util.ArrayList;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p035D4.ActMeta;
import p035D4.Acts2;
import p055F4.ActPackager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Iterables2;
import p363i3.C8495b;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p539y4.DialogLaunchGuard;
import p539y4.DialogThemeStrategy;
import p539y4.SceneDialog2;
import p555I4.SceneDialogViewModel;
import p555I4.SceneDialogViewModel2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: C4.g, reason: use source file name */
/* JADX INFO: compiled from: SceneDialogPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m34209d2 = {"LC4/g;", "LC4/h;", "Landroid/app/Activity;", "activity", "", Action.NAME_ATTRIBUTE, "Ly4/f;", "themeStrategy", "Lm3/e;", "bus", "Ly4/e;", "dialogLaunchGuard", "", "sourceViewHash", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V", "Ly4/q;", "v", "()Ly4/q;", "t", "Ly4/f;", "u", "Lm3/e;", "Ly4/e;", "w", "Ljava/lang/Integer;", "x", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SceneDialogPackager extends SceneDialogPackager2 {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y */
    public static final Logger2 f816y = LoggerFactory.f756a.m1215b(Reflection.m34216b(SceneDialogPackager.class));

    /* JADX INFO: renamed from: z */
    public static final Lazy5<SerialWorkExecutor> f817z = LazyJVM.m27662b(a.f822e);

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final DialogThemeStrategy themeStrategy;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final DialogLaunchGuard dialogLaunchGuard;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Integer sourceViewHash;

    /* JADX INFO: renamed from: C4.g$a */
    /* JADX INFO: compiled from: SceneDialogPackager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final a f822e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34954b("scene-dialog-creator");
        }
    }

    /* JADX INFO: renamed from: C4.g$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SceneDialogPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LC4/g$b;", "", "<init>", "()V", "Lm3/L;", "serialForSceneDialogs$delegate", "Le7/g;", "b", "()Lm3/L;", "serialForSceneDialogs", "LC3/n;", "LOG", "LC3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final SerialWorkExecutor m1328b() {
            return (SerialWorkExecutor) SceneDialogPackager.f817z.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: C4.g$c */
    /* JADX INFO: compiled from: SceneDialogPackager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SceneDialog2 f824i;

        /* JADX INFO: renamed from: C4.g$c$a */
        /* JADX INFO: compiled from: SceneDialogPackager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f825a;

            static {
                int[] iArr = new int[DialogThemeStrategy.values().length];
                try {
                    iArr[DialogThemeStrategy.Default.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DialogThemeStrategy.FollowParent.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f825a = iArr;
            }
        }

        /* JADX INFO: renamed from: C4.g$c$b */
        /* JADX INFO: compiled from: SceneDialogPackager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogPackager f826e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Intent f827i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Bundle f828j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SceneDialogPackager sceneDialogPackager, Intent intent, Bundle bundle) {
                super(0);
                this.f826e = sceneDialogPackager;
                this.f827i = intent;
                this.f828j = bundle;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    this.f826e.getActivity().startActivity(this.f827i, this.f828j);
                } catch (Throwable th) {
                    SceneDialogPackager.f816y.error("Failed to execute the 'startActivity' function", th);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SceneDialog2 sceneDialog2) {
            super(0);
            this.f824i = sceneDialog2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (SceneDialogPackager.this.dialogLaunchGuard.m40399c(SceneDialogPackager.this.sourceViewHash)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intent intentPutExtra = new Intent(SceneDialogPackager.this.getActivity(), (Class<?>) SceneDialogActivity.class).putExtra("timestamp", jCurrentTimeMillis);
                Acts2 acts2 = new Acts2(null, 1, null);
                ArrayList<ActPackager> arrayListM1330b = SceneDialogPackager.this.m1330b();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(arrayListM1330b, 10));
                for (ActPackager actPackager : arrayListM1330b) {
                    arrayList.add(new ActMeta(actPackager.getId(), actPackager.getType()));
                }
                acts2.addAll(arrayList);
                Unit unit = Unit.f31232a;
                Intent intentPutExtra2 = intentPutExtra.putExtra("scenes", acts2).putExtra("dialog_name", SceneDialogPackager.this.getName());
                Intrinsics3.m34266f(intentPutExtra2, "putExtra(...)");
                if (SceneDialogPackager.this.sourceViewHash != null) {
                    intentPutExtra2.putExtra("dialog_source_view_hash", SceneDialogPackager.this.sourceViewHash.intValue());
                }
                if (a.f825a[SceneDialogPackager.this.themeStrategy.ordinal()] == 2) {
                    TypedValue typedValue = new TypedValue();
                    SceneDialogPackager.this.getActivity().getTheme().resolveAttribute(C8495b.f33086P, typedValue, true);
                    intentPutExtra2.putExtra("dialog_theme", typedValue.resourceId);
                }
                Bundle bundle = ActivityOptionsCompat.makeCustomAnimation(SceneDialogPackager.this.getActivity(), R.anim.fade_in, R.anim.fade_out).toBundle();
                SceneDialogViewModel2 sceneDialogViewModel2 = (SceneDialogViewModel2) ChannelExtensions.m35016a(SceneDialogPackager.this.bus, ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).getBackground(), 1000L, new KClass[]{Reflection.m34216b(SceneDialogViewModel2.class)}, (496 & 16) != 0 ? null : "Start creating the '" + SceneDialogPackager.this.getName() + "' scene dialog", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new b(SceneDialogPackager.this, intentPutExtra2, bundle));
                if (sceneDialogViewModel2 != null && sceneDialogViewModel2.getConfirmationCode() == jCurrentTimeMillis) {
                    SceneDialogPackager.this.m1343o(sceneDialogViewModel2);
                    SceneDialogPackager.this.bus.mo35001a(Reflection.m34216b(SceneDialogViewModel.class), new SceneDialogViewModel());
                    this.f824i.m40421b(sceneDialogViewModel2.m6302c());
                    return;
                }
                if (sceneDialogViewModel2 == null) {
                    SceneDialogPackager.this.dialogLaunchGuard.m40398b(SceneDialogPackager.this.sourceViewHash);
                    SceneDialogPackager.f816y.warn("Failed to start " + SceneDialogPackager.this.getName() + " dialog: dialog created event is null");
                    return;
                }
                InterfaceC10177a<Unit> interfaceC10177aM6302c = sceneDialogViewModel2.m6302c();
                if (interfaceC10177aM6302c != null) {
                    interfaceC10177aM6302c.invoke();
                }
                SceneDialogPackager.this.dialogLaunchGuard.m40398b(SceneDialogPackager.this.sourceViewHash);
                SceneDialogPackager.f816y.warn("Failed to start " + SceneDialogPackager.this.getName() + " dialog since confirmation code is not valid. Expected: " + jCurrentTimeMillis + "; actual: " + sceneDialogViewModel2.getConfirmationCode());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneDialogPackager(Activity activity, String name, DialogThemeStrategy themeStrategy, Bus bus, DialogLaunchGuard dialogLaunchGuard, Integer num) {
        super(activity, name, bus);
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(themeStrategy, "themeStrategy");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(dialogLaunchGuard, "dialogLaunchGuard");
        this.themeStrategy = themeStrategy;
        this.bus = bus;
        this.dialogLaunchGuard = dialogLaunchGuard;
        this.sourceViewHash = num;
    }

    /* JADX INFO: renamed from: v */
    public final SceneDialog2 m1325v() {
        SceneDialog2 sceneDialog2 = new SceneDialog2();
        INSTANCE.m1328b().mo34931d(new c(sceneDialog2));
        return sceneDialog2;
    }
}
