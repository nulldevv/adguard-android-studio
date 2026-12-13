package p558S4;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p095J4.NotificationBuilderPackager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p407m3.C9591k;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p528x3.PendingIntentExtensions;
import p530x5.Threader;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S4.b, reason: use source file name */
/* JADX INFO: compiled from: BaseNotificationManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 32\u00020\u0001:\u0002*.B;\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013Jk\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0019j\u0002`\u001a0\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162 \b\u0002\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u00182\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J+\u0010#\u001a\u00060\u0019j\u0002`\u001a*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH$¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH$¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\nH\u0004¢\u0006\u0004\b(\u0010&J]\u0010*\u001a\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00112\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u001e\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b*\u0010+JQ\u0010,\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u001e\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b,\u0010-JY\u0010.\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00112\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u001e\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\nH\u0004¢\u0006\u0004\b7\u0010&J#\u00109\u001a\u00028\u0000\"\u0004\b\u0000\u001082\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0004¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0014¢\u0006\u0004\b>\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010CR&\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\"\u0010P\u001a\u00020\u00028\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bL\u0010?\u001a\u0004\bM\u0010A\"\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SRP\u0010X\u001a>\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0019j\u0002`\u001a0\b0Uj\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0019j\u0002`\u001a0\b`V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010WRp\u0010^\u001a^\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00160Yj\u0002`[\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00160\\j\b\u0012\u0004\u0012\u00020\u0016`]0Uj.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00160Yj\u0002`[\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00160\\j\b\u0012\u0004\u0012\u00020\u0016`]`V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010WR\u0014\u0010a\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010`R\u0014\u0010d\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010c¨\u0006g"}, m34209d2 = {"LS4/b;", "LS4/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lx5/u;", "threader", "Lm3/L;", "serialToUpdateNotifications", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runInflation", "<init>", "(Landroid/content/Context;Lx5/u;Lm3/L;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Landroid/content/Context;Lx5/u;Lm3/N;)V", "LS4/e;", "n", "()LS4/e;", "LS4/c;", "info", "", "notificationId", "Lkotlin/Function2;", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "onBuilderInflated", "LJ4/a;", "block", "m", "(LS4/c;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1;", "notificationIdInsideGroup", "l", "(LS4/c;I)V", "x", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;I)Landroidx/core/app/NotificationCompat$Builder;", IntegerTokenConverter.CONVERTER_KEY, "()V", "z", "t", "id", "b", "(LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Landroidx/core/app/NotificationCompat$Builder;", "a", "(LS4/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)LS4/e;", "c", "(LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "", "A", "(LS4/e;)Z", "k", "(LS4/e;)V", "v", "(I)V", "w", "T", "j", "(Lt7/a;)Ljava/lang/Object;", "packager", "h", "(LJ4/a;LS4/c;)V", "u", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "Lx5/u;", "Lm3/L;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "Landroidx/core/app/NotificationManagerCompat;", "e", "Le7/g;", "s", "()Landroidx/core/app/NotificationManagerCompat;", "notificationManager", "f", "p", "y", "(Landroid/content/Context;)V", "localContext", "Lm3/k;", "g", "Lm3/k;", "inflationLatch", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "builders", "Le7/n;", "", "Lcom/adguard/mobile/multikit/common/ui/embryo/notification/GroupNotificationParams;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "groupNotificationsParamsWithNotificationIds", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "idFactory", "q", "()Ljava/lang/String;", "notificationCancelledAction", "r", "notificationCancelledExtra", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BaseNotificationManager implements NotificationManager2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Threader threader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor serialToUpdateNotifications;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runInflation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 notificationManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Context localContext;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final C9591k inflationLatch;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<Integer, Function1<Context, NotificationCompat.Builder>> builders;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashMap<Tuples<String, Integer>, ArrayList<Integer>> groupNotificationsParamsWithNotificationIds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final AtomicInteger idFactory;

    /* JADX INFO: renamed from: S4.b$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "it", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f9347e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f9347e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m10804a(InterfaceC10177a<Unit> it) {
            Intrinsics3.m34267g(it, "it");
            this.f9347e.getBackground().mo34931d(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m10804a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S4.b$c */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LS4/b$c;", "LS4/e;", "", "value", "<init>", "(I)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends NotificationId {
        public c(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: S4.b$d */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationId f9349i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f9350j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(NotificationId notificationId, Function1<? super Context, ? extends NotificationCompat.Builder> function1) {
            super(0);
            this.f9349i = notificationId;
            this.f9350j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.m10797s().notify(this.f9349i.getValue(), this.f9350j.invoke(BaseNotificationManager.this.getLocalContext()).build());
        }
    }

    /* JADX INFO: renamed from: S4.b$e */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "Landroid/content/Context;", "<anonymous parameter 0>", "Le7/E;", "a", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<NotificationCompat.Builder, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f9351e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m10805a(NotificationCompat.Builder generateBlockToCreateNotificationBuilder, Context context) {
            Intrinsics3.m34267g(generateBlockToCreateNotificationBuilder, "$this$generateBlockToCreateNotificationBuilder");
            Intrinsics3.m34267g(context, "<anonymous parameter 0>");
            generateBlockToCreateNotificationBuilder.setGroupSummary(true);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationCompat.Builder builder, Context context) {
            m10805a(builder, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S4.b$f */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Group2 f9352e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Group2 group2) {
            super(2);
            this.f9352e = group2;
        }

        /* JADX INFO: renamed from: a */
        public final void m10806a(NotificationBuilderPackager generateBlockToCreateNotificationBuilder, Context it) {
            Intrinsics3.m34267g(generateBlockToCreateNotificationBuilder, "$this$generateBlockToCreateNotificationBuilder");
            Intrinsics3.m34267g(it, "it");
            generateBlockToCreateNotificationBuilder.getTitle().m29801g(this.f9352e.getGroupTitle());
            generateBlockToCreateNotificationBuilder.getMessage().m29801g(this.f9352e.getGroupMessage());
            Integer groupSubText = this.f9352e.getGroupSubText();
            if (groupSubText != null) {
                generateBlockToCreateNotificationBuilder.getSubText().m29801g(groupSubText.intValue());
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m10806a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S4.b$g */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroid/content/Context;", "localContext", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "a", "(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$Builder;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Context, NotificationCompat.Builder> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChannelInfo2 f9354i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f9355j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function2<NotificationBuilderPackager, Context, Unit> f9356k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function2<NotificationCompat.Builder, Context, Unit> f9357l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(ChannelInfo2 channelInfo2, int i10, Function2<? super NotificationBuilderPackager, ? super Context, Unit> function2, Function2<? super NotificationCompat.Builder, ? super Context, Unit> function3) {
            super(1);
            this.f9354i = channelInfo2;
            this.f9355j = i10;
            this.f9356k = function2;
            this.f9357l = function3;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationCompat.Builder invoke(Context localContext) {
            Intrinsics3.m34267g(localContext, "localContext");
            BaseNotificationManager baseNotificationManager = BaseNotificationManager.this;
            NotificationBuilderPackager notificationBuilderPackager = new NotificationBuilderPackager(localContext, this.f9354i);
            BaseNotificationManager baseNotificationManager2 = BaseNotificationManager.this;
            ChannelInfo2 channelInfo2 = this.f9354i;
            Function2<NotificationBuilderPackager, Context, Unit> function2 = this.f9356k;
            baseNotificationManager2.mo3676h(notificationBuilderPackager, channelInfo2);
            function2.mo40893invoke(notificationBuilderPackager, localContext);
            NotificationCompat.Builder builderInvoke = notificationBuilderPackager.m6845r(Tuples3.m27680a(BaseNotificationManager.this.mo3679r(), Integer.valueOf(this.f9355j))).invoke(localContext);
            Group2 group = this.f9354i.getGroup();
            NotificationCompat.Builder group2 = builderInvoke.setGroup(group != null ? group.getGroup() : null);
            Function2<NotificationCompat.Builder, Context, Unit> function3 = this.f9357l;
            if (function3 != null) {
                Intrinsics3.m34264d(group2);
                function3.mo40893invoke(group2, localContext);
            }
            Intrinsics3.m34266f(group2, "also(...)");
            return baseNotificationManager.m10802x(group2, localContext, this.f9355j);
        }
    }

    /* JADX INFO: renamed from: S4.b$h */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.mo3677i();
            BaseNotificationManager.this.inflationLatch.m35028c();
        }
    }

    /* JADX INFO: renamed from: S4.b$i */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroidx/core/app/NotificationManagerCompat;", "a", "()Landroidx/core/app/NotificationManagerCompat;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<NotificationManagerCompat> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationManagerCompat invoke() {
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(BaseNotificationManager.this.getContext());
            Intrinsics3.m34266f(notificationManagerCompatFrom, "from(...)");
            return notificationManagerCompatFrom;
        }
    }

    /* JADX INFO: renamed from: S4.b$j */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "a", "()Landroidx/core/app/NotificationCompat$Builder;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<NotificationCompat.Builder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f9360e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationManager f9361i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super Context, ? extends NotificationCompat.Builder> function1, BaseNotificationManager baseNotificationManager) {
            super(0);
            this.f9360e = function1;
            this.f9361i = baseNotificationManager;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationCompat.Builder invoke() {
            return this.f9360e.invoke(this.f9361i.getLocalContext());
        }
    }

    /* JADX INFO: renamed from: S4.b$k */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Integer> f9362e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationManager f9363i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<Integer> list, BaseNotificationManager baseNotificationManager) {
            super(0);
            this.f9362e = list;
            this.f9363i = baseNotificationManager;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<Integer> list = this.f9362e;
            BaseNotificationManager baseNotificationManager = this.f9363i;
            for (Integer num : list) {
                synchronized (baseNotificationManager.builders) {
                    Function1 function1 = (Function1) baseNotificationManager.builders.get(num);
                    if (function1 != null) {
                        NotificationManagerCompat notificationManagerCompatM10797s = baseNotificationManager.m10797s();
                        Intrinsics3.m34264d(num);
                        notificationManagerCompatM10797s.notify(num.intValue(), ((NotificationCompat.Builder) function1.invoke(baseNotificationManager.getLocalContext())).build());
                    }
                }
                baseNotificationManager.threader.mo39895b(250L);
            }
        }
    }

    /* JADX INFO: renamed from: S4.b$l */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationId f9365i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f9366j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(NotificationId notificationId, Function1<? super Context, ? extends NotificationCompat.Builder> function1) {
            super(0);
            this.f9365i = notificationId;
            this.f9366j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.m10797s().notify(this.f9365i.getValue(), this.f9366j.invoke(BaseNotificationManager.this.getLocalContext()).build());
        }
    }

    /* JADX INFO: renamed from: S4.b$m */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationId f9368i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f9369j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(NotificationId notificationId, Function1<? super Context, ? extends NotificationCompat.Builder> function1) {
            super(0);
            this.f9368i = notificationId;
            this.f9369j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.m10797s().notify(this.f9368i.getValue(), this.f9369j.invoke(BaseNotificationManager.this.getLocalContext()).build());
        }
    }

    /* JADX INFO: renamed from: S4.b$n */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "a", "()Landroidx/core/app/NotificationCompat$Builder;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<NotificationCompat.Builder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f9370e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationManager f9371i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(Function1<? super Context, ? extends NotificationCompat.Builder> function1, BaseNotificationManager baseNotificationManager) {
            super(0);
            this.f9370e = function1;
            this.f9371i = baseNotificationManager;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationCompat.Builder invoke() {
            return this.f9370e.invoke(this.f9371i.getLocalContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseNotificationManager(Context context, Threader threader, SerialWorkExecutor serialWorkExecutor, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this.context = context;
        this.threader = threader;
        this.serialToUpdateNotifications = serialWorkExecutor;
        this.runInflation = function1;
        this.notificationManager = LazyJVM.m27662b(new i());
        this.localContext = context;
        this.inflationLatch = new C9591k(1);
        this.builders = new HashMap<>();
        this.groupNotificationsParamsWithNotificationIds = new HashMap<>();
        this.idFactory = new AtomicInteger(10000);
    }

    /* JADX INFO: renamed from: A */
    public boolean m10786A(NotificationId id) {
        boolean z9;
        NotificationCompat.Builder builder;
        Notification notificationBuild;
        Intrinsics3.m34267g(id, "id");
        synchronized (this.builders) {
            Function1<Context, NotificationCompat.Builder> function1 = this.builders.get(Integer.valueOf(id.getValue()));
            if (function1 == null || (builder = (NotificationCompat.Builder) m10790j(new n(function1, this))) == null || (notificationBuild = builder.build()) == null) {
                z9 = false;
            } else {
                m10797s().notify(id.getValue(), notificationBuild);
                z9 = true;
            }
        }
        return z9;
    }

    @Override // p558S4.NotificationManager2
    /* JADX INFO: renamed from: a */
    public NotificationId mo10787a(ChannelInfo2 info, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated) {
        NotificationId notificationIdM10794n;
        String group;
        Object next;
        Intrinsics3.m34267g(info, "info");
        Intrinsics3.m34267g(block, "block");
        synchronized (this.builders) {
            try {
                notificationIdM10794n = m10794n();
                Function1<Context, NotificationCompat.Builder> function1M10793m = m10793m(info, notificationIdM10794n.getValue(), onBuilderInflated, block);
                this.builders.put(Integer.valueOf(notificationIdM10794n.getValue()), function1M10793m);
                m10790j(new l(notificationIdM10794n, function1M10793m));
                Group2 group2 = info.getGroup();
                if (group2 != null && (group = group2.getGroup()) != null) {
                    Set<Tuples<String, Integer>> setKeySet = this.groupNotificationsParamsWithNotificationIds.keySet();
                    Intrinsics3.m34266f(setKeySet, "<get-keys>(...)");
                    Iterator<T> it = setKeySet.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics3.m34262b(((Tuples) next).m27666c(), group));
                    ArrayList<Integer> arrayList = this.groupNotificationsParamsWithNotificationIds.get((Tuples) next);
                    if (arrayList != null) {
                        arrayList.add(Integer.valueOf(notificationIdM10794n.getValue()));
                    } else {
                        m10792l(info, notificationIdM10794n.getValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return notificationIdM10794n;
    }

    @Override // p558S4.NotificationManager2
    /* JADX INFO: renamed from: b */
    public NotificationCompat.Builder mo10788b(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated) {
        NotificationCompat.Builder builder;
        Intrinsics3.m34267g(info, "info");
        Intrinsics3.m34267g(id, "id");
        Intrinsics3.m34267g(block, "block");
        synchronized (this.builders) {
            Function1<Context, NotificationCompat.Builder> function1M10793m = m10793m(info, id.getValue(), onBuilderInflated, block);
            this.builders.put(Integer.valueOf(id.getValue()), function1M10793m);
            builder = (NotificationCompat.Builder) m10790j(new j(function1M10793m, this));
        }
        return builder;
    }

    @Override // p558S4.NotificationManager2
    /* JADX INFO: renamed from: c */
    public void mo10789c(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated) {
        Intrinsics3.m34267g(info, "info");
        Intrinsics3.m34267g(id, "id");
        Intrinsics3.m34267g(block, "block");
        synchronized (this.builders) {
            Function1<Context, NotificationCompat.Builder> function1M10793m = m10793m(info, id.getValue(), onBuilderInflated, block);
            this.builders.put(Integer.valueOf(id.getValue()), function1M10793m);
            m10790j(new m(id, function1M10793m));
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo3676h(NotificationBuilderPackager packager, ChannelInfo2 info);

    /* JADX INFO: renamed from: i */
    public abstract void mo3677i();

    /* JADX INFO: renamed from: j */
    public final <T> T m10790j(InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(block, "block");
        this.inflationLatch.m35026a();
        return block.invoke();
    }

    /* JADX INFO: renamed from: k */
    public void m10791k(NotificationId notificationId) {
        Intrinsics3.m34267g(notificationId, "notificationId");
        synchronized (this.builders) {
            m10797s().cancel(notificationId.getValue());
            m10800v(notificationId.getValue());
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10792l(ChannelInfo2 info, int notificationIdInsideGroup) {
        synchronized (this.builders) {
            Group2 group = info.getGroup();
            if (group == null) {
                return;
            }
            NotificationId notificationIdM10794n = m10794n();
            Function1<Context, NotificationCompat.Builder> function1M10793m = m10793m(info, notificationIdM10794n.getValue(), e.f9351e, new f(group));
            this.builders.put(Integer.valueOf(notificationIdM10794n.getValue()), function1M10793m);
            this.groupNotificationsParamsWithNotificationIds.put(Tuples3.m27680a(group.getGroup(), Integer.valueOf(notificationIdM10794n.getValue())), Collections4.m28619h(Integer.valueOf(notificationIdInsideGroup)));
            m10790j(new d(notificationIdM10794n, function1M10793m));
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Function1<Context, NotificationCompat.Builder> m10793m(ChannelInfo2 info, int notificationId, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block) {
        return new g(info, notificationId, block, onBuilderInflated);
    }

    /* JADX INFO: renamed from: n */
    public final NotificationId m10794n() {
        return new c(this.idFactory.getAndIncrement());
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public Context getLocalContext() {
        return this.localContext;
    }

    /* JADX INFO: renamed from: q */
    public abstract String mo3678q();

    /* JADX INFO: renamed from: r */
    public abstract String mo3679r();

    /* JADX INFO: renamed from: s */
    public final NotificationManagerCompat m10797s() {
        return (NotificationManagerCompat) this.notificationManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m10798t() {
        this.runInflation.invoke(new h());
        mo3680z();
    }

    /* JADX INFO: renamed from: u */
    public void m10799u(NotificationId notificationId) {
        Intrinsics3.m34267g(notificationId, "notificationId");
    }

    /* JADX INFO: renamed from: v */
    public void m10800v(int id) {
        synchronized (this.builders) {
            try {
                this.builders.remove(Integer.valueOf(id));
                HashMap<Tuples<String, Integer>, ArrayList<Integer>> map = this.groupNotificationsParamsWithNotificationIds;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Tuples<String, Integer>, ArrayList<Integer>> entry : map.entrySet()) {
                    if (entry.getValue().contains(Integer.valueOf(id))) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Tuples tuples = (Tuples) ((Map.Entry) it.next()).getKey();
                    ArrayList<Integer> arrayList = this.groupNotificationsParamsWithNotificationIds.get(tuples);
                    if (arrayList != null) {
                        arrayList.remove(Integer.valueOf(id));
                    }
                    ArrayList<Integer> arrayList2 = this.groupNotificationsParamsWithNotificationIds.get(tuples);
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        m10797s().cancel(((Number) tuples.m27667d()).intValue());
                        this.groupNotificationsParamsWithNotificationIds.remove(tuples);
                        this.builders.remove(tuples.m27667d());
                    }
                }
                m10799u(new c(id));
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m10801w() {
        List listM28194Z0;
        synchronized (this.builders) {
            Set<Integer> setKeySet = this.builders.keySet();
            Intrinsics3.m34266f(setKeySet, "<get-keys>(...)");
            listM28194Z0 = _Collections.m28194Z0(setKeySet);
        }
        this.serialToUpdateNotifications.mo34931d(new k(listM28194Z0, this));
    }

    /* JADX INFO: renamed from: x */
    public final NotificationCompat.Builder m10802x(NotificationCompat.Builder builder, Context context, int i10) {
        builder.setDeleteIntent(PendingIntent.getBroadcast(context, i10, new Intent(mo3678q()).putExtra(mo3679r(), i10).setPackage(context.getPackageName()), PendingIntentExtensions.m39833a(BasicMeasure.EXACTLY)));
        return builder;
    }

    /* JADX INFO: renamed from: y */
    public void m10803y(Context context) {
        Intrinsics3.m34267g(context, "<set-?>");
        this.localContext = context;
    }

    /* JADX INFO: renamed from: z */
    public abstract void mo3680z();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseNotificationManager(Context context, Threader threader, Threading threading) {
        this(context, threader, threading.mo34954b("base-notification-manager-updates"), new Function0(threading));
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(threader, "threader");
        Intrinsics3.m34267g(threading, "threading");
    }
}
