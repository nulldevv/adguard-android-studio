package p025C4;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.core.app.ActivityOptionsCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.DialogActivity;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p005A4.DialogInflater;
import p025C4.SettingsBundle2;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p363i3.C8495b;
import p365i5.TextLambdaHolder;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p538y3.BooleanExtensions2;
import p538y3.StyleExtensions;
import p539y4.Dialog;
import p539y4.Dialog2;
import p539y4.DialogInterface;
import p539y4.DialogLaunchGuard;
import p539y4.DialogThemeStrategy;
import p539y4.DialogType;
import p555I4.DialogViewModel3;
import p555I4.DialogViewModel4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: C4.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDialogPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 k*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0014\b\u0002\u0010\u0006*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005*\b\b\u0003\u0010\b*\u00020\u00072\u00020\t:\u0001/BU\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012\u0012\u0006\u0010\u0014\u001a\u00028\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010!\u001a\u00020 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u00020 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0&H\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00028\u0000H$¢\u0006\u0004\b)\u0010*R\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\r\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u000f\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0014\u001a\u00028\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010AR\"\u0010H\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001e0I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010V\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bQ\u0010S\"\u0004\bT\u0010UR*\u0010[\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010\"R*\u0010a\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010%R*\u0010h\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR*\u0010o\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010i8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bd\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010r\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010R\u001a\u0004\bp\u0010S\"\u0004\bq\u0010UR\"\u0010u\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010R\u001a\u0004\b\\\u0010S\"\u0004\bt\u0010UR*\u0010w\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010v8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\bs\u0010y\"\u0004\bz\u0010{¨\u0006|"}, m34209d2 = {"LC4/a;", "LC4/j;", "S", "LA4/u;", "T", "LI4/e;", "E", "LI4/d;", "C", "", "Landroid/app/Activity;", "activity", "Lm3/e;", "bus", "Ly4/e;", "dialogLaunchGuard", "", Action.NAME_ATTRIBUTE, "Lkotlin/reflect/KClass;", "eventClass", "configEvent", "Ly4/g;", "dialogType", "Ly4/f;", "themeStrategy", "", "sourceViewHash", "<init>", "(Landroid/app/Activity;Lm3/e;Ly4/e;Ljava/lang/String;Lkotlin/reflect/KClass;LI4/d;Ly4/g;Ly4/f;Ljava/lang/Integer;)V", "Ly4/d$c;", "Ly4/b;", "listener", "Le7/E;", "w", "(Ly4/d$c;)V", "Ly4/d$f;", "x", "(Ly4/d$f;)V", "Ly4/d;", "y", "()Ly4/d;", IntegerTokenConverter.CONVERTER_KEY, "()LC4/j;", "a", "Landroid/app/Activity;", "j", "()Landroid/app/Activity;", "b", "Lm3/e;", "k", "()Lm3/e;", "c", "Ly4/e;", "m", "()Ly4/e;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "e", "Lkotlin/reflect/KClass;", "f", "LI4/d;", "g", "Ly4/g;", "h", "Ly4/f;", "Ljava/lang/Integer;", "Li5/d;", "Li5/d;", "v", "()Li5/d;", "setTitle", "(Li5/d;)V", "title", "LC4/f;", "LC4/f;", "o", "()LC4/f;", "setMessage", "(LC4/f;)V", "message", "", "l", "Z", "()Z", "setCancelableOnTouchOutside", "(Z)V", "cancelableOnTouchOutside", "Ly4/d$c;", "q", "()Ly4/d$c;", "setOnDismissListener", "onDismissListener", "n", "Ly4/d$f;", "t", "()Ly4/d$f;", "setOnShowListener", "onShowListener", "Ly4/d$a;", "Ly4/d$a;", "p", "()Ly4/d$a;", "setOnActivityResultListener", "(Ly4/d$a;)V", "onActivityResultListener", "Ly4/d$e;", "Ly4/d$e;", "s", "()Ly4/d$e;", "setOnPermissionRequestResultListener", "(Ly4/d$e;)V", "onPermissionRequestResultListener", "u", "setRounded", "rounded", "r", "setHideNotificationPanel", "hideNotificationPanel", "Ly4/d$d;", "onPauseListener", "Ly4/d$d;", "()Ly4/d$d;", "setOnPauseListener", "(Ly4/d$d;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractDialogPackager<S extends SettingsBundle2, T extends DialogInflater<S>, E extends DialogViewModel4<S, T>, C extends DialogViewModel3> {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t */
    public static final Logger2 f776t = LoggerFactory.f756a.m1215b(Reflection.m34216b(AbstractDialogPackager.class));

    /* JADX INFO: renamed from: u */
    public static final Lazy5<SerialWorkExecutor> f777u = LazyJVM.m27662b(a.f796e);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Activity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DialogLaunchGuard dialogLaunchGuard;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final KClass<?> eventClass;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final C configEvent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final DialogType dialogType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final DialogThemeStrategy themeStrategy;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Integer sourceViewHash;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TextLambdaHolder title;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MessageViewPackager2<Dialog> message;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean cancelableOnTouchOutside;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DialogInterface.c<Dialog> onDismissListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public DialogInterface.f<Dialog> onShowListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public DialogInterface.a<Dialog> onActivityResultListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public DialogInterface.e<Dialog> onPermissionRequestResultListener;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean rounded;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean hideNotificationPanel;

    /* JADX INFO: renamed from: C4.a$a */
    /* JADX INFO: compiled from: AbstractDialogPackager.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0003\u0010\u0007*\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"LC4/j;", "S", "LA4/u;", "T", "LI4/e;", "E", "LI4/d;", "C", "Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final a f796e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34954b("dialog-packager");
        }
    }

    /* JADX INFO: renamed from: C4.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AbstractDialogPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LC4/a$b;", "", "<init>", "()V", "Lm3/L;", "serialForDialogs$delegate", "Le7/g;", "b", "()Lm3/L;", "serialForDialogs", "LC3/n;", "LOG", "LC3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final SerialWorkExecutor m1294b() {
            return (SerialWorkExecutor) AbstractDialogPackager.f777u.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: C4.a$c */
    /* JADX INFO: compiled from: AbstractDialogPackager.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0003\u0010\u0007*\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"LC4/j;", "S", "LA4/u;", "T", "LI4/e;", "E", "LI4/d;", "C", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogPackager<S, T, E, C> f797e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Dialog2 f798i;

        /* JADX INFO: renamed from: C4.a$c$a */
        /* JADX INFO: compiled from: AbstractDialogPackager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f799a;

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
                f799a = iArr;
            }
        }

        /* JADX INFO: renamed from: C4.a$c$b */
        /* JADX INFO: compiled from: AbstractDialogPackager.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0003\u0010\u0007*\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"LC4/j;", "S", "LA4/u;", "T", "LI4/e;", "E", "LI4/d;", "C", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractDialogPackager<S, T, E, C> f800e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Intent f801i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Bundle f802j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractDialogPackager<S, T, E, C> abstractDialogPackager, Intent intent, Bundle bundle) {
                super(0);
                this.f800e = abstractDialogPackager;
                this.f801i = intent;
                this.f802j = bundle;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    this.f800e.getActivity().startActivity(this.f801i, this.f802j);
                } catch (Throwable th) {
                    AbstractDialogPackager.f776t.error("Failed to execute the 'startActivity' function", th);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractDialogPackager<S, T, E, C> abstractDialogPackager, Dialog2 dialog2) {
            super(0);
            this.f797e = abstractDialogPackager;
            this.f798i = dialog2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f797e.getDialogLaunchGuard().m40399c(this.f797e.sourceViewHash)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intent intentPutExtra = new Intent(this.f797e.getActivity(), (Class<?>) DialogActivity.class).putExtra("timestamp", jCurrentTimeMillis).putExtra("dialog_type", this.f797e.dialogType).putExtra("dialog_name", this.f797e.name);
                Intrinsics3.m34266f(intentPutExtra, "putExtra(...)");
                if (this.f797e.sourceViewHash != null) {
                    intentPutExtra.putExtra("dialog_source_view_hash", this.f797e.sourceViewHash.intValue());
                }
                if (a.f799a[this.f797e.themeStrategy.ordinal()] == 2) {
                    TypedValue typedValue = new TypedValue();
                    this.f797e.getActivity().getTheme().resolveAttribute(C8495b.f33086P, typedValue, true);
                    intentPutExtra.putExtra("dialog_theme", typedValue.resourceId);
                }
                Bundle bundle = ActivityOptionsCompat.makeCustomAnimation(this.f797e.getActivity(), R.anim.fade_in, R.anim.fade_out).toBundle();
                Object objM35016a = ChannelExtensions.m35016a(this.f797e.getBus(), ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).getBackground(), 5000L, new KClass[]{this.f797e.eventClass}, (496 & 16) != 0 ? null : "Start creating the '" + this.f797e.name + "' dialog", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new b(this.f797e, intentPutExtra, bundle));
                DialogViewModel4 dialogViewModel4 = objM35016a instanceof DialogViewModel4 ? (DialogViewModel4) objM35016a : null;
                if (dialogViewModel4 != null && dialogViewModel4.getConfirmationCode() == jCurrentTimeMillis) {
                    DialogInflater dialogInflaterM6286b = dialogViewModel4.m6286b();
                    if (dialogInflaterM6286b != 0) {
                        dialogInflaterM6286b.m204w(this.f797e.mo1275i());
                    }
                    this.f798i.m40396b(dialogViewModel4.m6287c());
                    this.f797e.getBus().mo35001a(Reflection.m34216b(this.f797e.configEvent.getClass()), this.f797e.configEvent);
                } else if (dialogViewModel4 != null) {
                    InterfaceC10177a<Unit> interfaceC10177aM6287c = dialogViewModel4.m6287c();
                    if (interfaceC10177aM6287c != null) {
                        interfaceC10177aM6287c.invoke();
                    }
                    this.f797e.getDialogLaunchGuard().m40398b(this.f797e.sourceViewHash);
                    AbstractDialogPackager.f776t.warn("Failed to start " + this.f797e.name + " dialog since confirmation code is not valid. Expected: " + jCurrentTimeMillis + "; actual: " + dialogViewModel4.getConfirmationCode());
                } else {
                    this.f797e.getDialogLaunchGuard().m40398b(this.f797e.sourceViewHash);
                    AbstractDialogPackager.f776t.warn("Failed to start " + this.f797e.name + " dialog: dialog created event is null");
                }
                if (dialogViewModel4 != null) {
                    dialogViewModel4.m6288d(null);
                }
                if (dialogViewModel4 != null) {
                    dialogViewModel4.m6289e(null);
                }
                this.f797e.getBus().mo35004d(Reflection.m34216b(DialogViewModel4.class));
            }
        }
    }

    public AbstractDialogPackager(Activity activity, Bus bus, DialogLaunchGuard dialogLaunchGuard, String name, KClass<?> eventClass, C configEvent, DialogType dialogType, DialogThemeStrategy themeStrategy, Integer num) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(dialogLaunchGuard, "dialogLaunchGuard");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(eventClass, "eventClass");
        Intrinsics3.m34267g(configEvent, "configEvent");
        Intrinsics3.m34267g(dialogType, "dialogType");
        Intrinsics3.m34267g(themeStrategy, "themeStrategy");
        this.activity = activity;
        this.bus = bus;
        this.dialogLaunchGuard = dialogLaunchGuard;
        this.name = name;
        this.eventClass = eventClass;
        this.configEvent = configEvent;
        this.dialogType = dialogType;
        this.themeStrategy = themeStrategy;
        this.sourceViewHash = num;
        this.title = new TextLambdaHolder(activity);
        this.message = new MessageViewPackager2<>(activity);
        this.cancelableOnTouchOutside = true;
        this.rounded = BooleanExtensions2.m40364b(ContextExtensions2.m23985e(StyleExtensions.m40395c(activity, C8495b.f33086P), activity, C8495b.f33088Q), C8495b.f33173w0, false, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public abstract S mo1275i();

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Activity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Bus getBus() {
        return this.bus;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getCancelableOnTouchOutside() {
        return this.cancelableOnTouchOutside;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final DialogLaunchGuard getDialogLaunchGuard() {
        return this.dialogLaunchGuard;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getHideNotificationPanel() {
        return this.hideNotificationPanel;
    }

    /* JADX INFO: renamed from: o */
    public final MessageViewPackager2<Dialog> m1281o() {
        return this.message;
    }

    /* JADX INFO: renamed from: p */
    public final DialogInterface.a<Dialog> m1282p() {
        return this.onActivityResultListener;
    }

    /* JADX INFO: renamed from: q */
    public final DialogInterface.c<Dialog> m1283q() {
        return this.onDismissListener;
    }

    /* JADX INFO: renamed from: r */
    public final DialogInterface.d<Dialog> m1284r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final DialogInterface.e<Dialog> m1285s() {
        return this.onPermissionRequestResultListener;
    }

    /* JADX INFO: renamed from: t */
    public final DialogInterface.f<Dialog> m1286t() {
        return this.onShowListener;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getRounded() {
        return this.rounded;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final TextLambdaHolder getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: w */
    public final void m1289w(DialogInterface.c<Dialog> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.onDismissListener = listener;
    }

    /* JADX INFO: renamed from: x */
    public final void m1290x(DialogInterface.f<Dialog> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.onShowListener = listener;
    }

    /* JADX INFO: renamed from: y */
    public final DialogInterface<Dialog> m1291y() {
        Dialog2 dialog2 = new Dialog2();
        INSTANCE.m1294b().mo34931d(new c(this, dialog2));
        return dialog2;
    }
}
