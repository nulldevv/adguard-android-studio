package p512P3;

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
import p003A2.PendingIntentExtensions;
import p016B6.InterfaceC0107a;
import p085J3.NotificationBuilderPackager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p402p2.C6869j;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p444t4.Threader;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P3.b, reason: use source file name */
/* JADX INFO: compiled from: BaseNotificationManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 32\u00020\u0001:\u0002*.B;\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013Jk\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0019j\u0002`\u001a0\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162 \b\u0002\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u00182\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J+\u0010#\u001a\u00060\u0019j\u0002`\u001a*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH$¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH$¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\nH\u0004¢\u0006\u0004\b(\u0010&J]\u0010*\u001a\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00112\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u001e\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b*\u0010+JQ\u0010,\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u001e\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b,\u0010-JY\u0010.\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00112\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\u001e\u0010\u001b\u001a\u001a\u0012\b\u0012\u00060\u0019j\u0002`\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\nH\u0004¢\u0006\u0004\b7\u0010&J#\u00109\u001a\u00028\u0000\"\u0004\b\u0000\u001082\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0004¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0014¢\u0006\u0004\b>\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010CR&\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\"\u0010P\u001a\u00020\u00028\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bL\u0010?\u001a\u0004\bM\u0010A\"\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SRP\u0010X\u001a>\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0019j\u0002`\u001a0\b0Uj\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0019j\u0002`\u001a0\b`V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010WRp\u0010^\u001a^\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00160Yj\u0002`[\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00160\\j\b\u0012\u0004\u0012\u00020\u0016`]0Uj.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00160Yj\u0002`[\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00160\\j\b\u0012\u0004\u0012\u00020\u0016`]`V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010WR\u0014\u0010a\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010`R\u0014\u0010d\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010c¨\u0006g"}, m19802d2 = {"LP3/b;", "LP3/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt4/t;", "threader", "Lp2/K;", "serialToUpdateNotifications", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "runInflation", "<init>", "(Landroid/content/Context;Lt4/t;Lp2/K;Lkotlin/jvm/functions/Function1;)V", "Lp2/M;", "threading", "(Landroid/content/Context;Lt4/t;Lp2/M;)V", "LP3/e;", "n", "()LP3/e;", "LP3/c;", "info", "", "notificationId", "Lkotlin/Function2;", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "onBuilderInflated", "LJ3/a;", "block", "m", "(LP3/c;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1;", "notificationIdInsideGroup", "l", "(LP3/c;I)V", "x", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;I)Landroidx/core/app/NotificationCompat$Builder;", IntegerTokenConverter.CONVERTER_KEY, "()V", "z", "t", "id", "b", "(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Landroidx/core/app/NotificationCompat$Builder;", "a", "(LP3/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)LP3/e;", "c", "(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "", "A", "(LP3/e;)Z", "k", "(LP3/e;)V", "v", "(I)V", "w", "T", "j", "(LB6/a;)Ljava/lang/Object;", "packager", "h", "(LJ3/a;LP3/c;)V", "u", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "Lt4/t;", "Lp2/K;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "Landroidx/core/app/NotificationManagerCompat;", "e", "Lm6/g;", "s", "()Landroidx/core/app/NotificationManagerCompat;", "notificationManager", "f", "p", "y", "(Landroid/content/Context;)V", "localContext", "Lp2/j;", "g", "Lp2/j;", "inflationLatch", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "builders", "Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/ui/embryo/notification/GroupNotificationParams;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "groupNotificationsParamsWithNotificationIds", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "idFactory", "q", "()Ljava/lang/String;", "notificationCancelledAction", "r", "notificationCancelledExtra", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class BaseNotificationManager implements NotificationManager2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Threader threader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor serialToUpdateNotifications;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<InterfaceC0107a<Unit>, Unit> runInflation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 notificationManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Context localContext;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final C6869j inflationLatch;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<Integer, Function1<Context, NotificationCompat.Builder>> builders;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashMap<Tuples<String, Integer>, ArrayList<Integer>> groupNotificationsParamsWithNotificationIds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final AtomicInteger idFactory;

    /* JADX INFO: renamed from: P3.b$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lkotlin/Function0;", "Lm6/E;", "it", "a", "(LB6/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC0107a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f4316e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f4316e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m5108a(InterfaceC0107a<Unit> it) {
            Intrinsics.m19859f(it, "it");
            this.f4316e.getBackground().mo22949a(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m5108a(interfaceC0107a);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P3.b$c */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LP3/b$c;", "LP3/e;", "", "value", "<init>", "(I)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends NotificationId {
        public c(int i9) {
            super(i9);
        }
    }

    /* JADX INFO: renamed from: P3.b$d */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationId f4318i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f4319j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(NotificationId notificationId, Function1<? super Context, ? extends NotificationCompat.Builder> function1) {
            super(0);
            this.f4318i = notificationId;
            this.f4319j = function1;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.m5101s().notify(this.f4318i.getValue(), this.f4319j.invoke(BaseNotificationManager.this.getLocalContext()).build());
        }
    }

    /* JADX INFO: renamed from: P3.b$e */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "Landroid/content/Context;", "<anonymous parameter 0>", "Lm6/E;", "a", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<NotificationCompat.Builder, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f4320e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5109a(NotificationCompat.Builder generateBlockToCreateNotificationBuilder, Context context) {
            Intrinsics.m19859f(generateBlockToCreateNotificationBuilder, "$this$generateBlockToCreateNotificationBuilder");
            Intrinsics.m19859f(context, "<anonymous parameter 0>");
            generateBlockToCreateNotificationBuilder.setGroupSummary(true);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationCompat.Builder builder, Context context) {
            m5109a(builder, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P3.b$f */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Group2 f4321e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Group2 group2) {
            super(2);
            this.f4321e = group2;
        }

        /* JADX INFO: renamed from: a */
        public final void m5110a(NotificationBuilderPackager generateBlockToCreateNotificationBuilder, Context it) {
            Intrinsics.m19859f(generateBlockToCreateNotificationBuilder, "$this$generateBlockToCreateNotificationBuilder");
            Intrinsics.m19859f(it, "it");
            generateBlockToCreateNotificationBuilder.getTitle().m14501f(this.f4321e.getGroupTitle());
            generateBlockToCreateNotificationBuilder.getMessage().m14501f(this.f4321e.getGroupMessage());
            Integer groupSubText = this.f4321e.getGroupSubText();
            if (groupSubText != null) {
                generateBlockToCreateNotificationBuilder.getSubText().m14501f(groupSubText.intValue());
            }
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m5110a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P3.b$g */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Landroid/content/Context;", "localContext", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "a", "(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$Builder;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Context, NotificationCompat.Builder> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChannelInfo2 f4323i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f4324j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function2<NotificationBuilderPackager, Context, Unit> f4325k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function2<NotificationCompat.Builder, Context, Unit> f4326l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(ChannelInfo2 channelInfo2, int i9, Function2<? super NotificationBuilderPackager, ? super Context, Unit> function2, Function2<? super NotificationCompat.Builder, ? super Context, Unit> function3) {
            super(1);
            this.f4323i = channelInfo2;
            this.f4324j = i9;
            this.f4325k = function2;
            this.f4326l = function3;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationCompat.Builder invoke(Context localContext) {
            Intrinsics.m19859f(localContext, "localContext");
            BaseNotificationManager baseNotificationManager = BaseNotificationManager.this;
            NotificationBuilderPackager notificationBuilderPackager = new NotificationBuilderPackager(localContext, this.f4323i);
            BaseNotificationManager baseNotificationManager2 = BaseNotificationManager.this;
            ChannelInfo2 channelInfo2 = this.f4323i;
            Function2<NotificationBuilderPackager, Context, Unit> function2 = this.f4325k;
            baseNotificationManager2.mo239h(notificationBuilderPackager, channelInfo2);
            function2.mo26418invoke(notificationBuilderPackager, localContext);
            NotificationCompat.Builder builderInvoke = notificationBuilderPackager.m2936r(Tuples3.m21624a(BaseNotificationManager.this.mo242r(), Integer.valueOf(this.f4324j))).invoke(localContext);
            Group2 group = this.f4323i.getGroup();
            NotificationCompat.Builder group2 = builderInvoke.setGroup(group != null ? group.getGroup() : null);
            Function2<NotificationCompat.Builder, Context, Unit> function3 = this.f4326l;
            if (function3 != null) {
                Intrinsics.m19856c(group2);
                function3.mo26418invoke(group2, localContext);
            }
            Intrinsics.m19858e(group2, "also(...)");
            return baseNotificationManager.m5106x(group2, localContext, this.f4324j);
        }
    }

    /* JADX INFO: renamed from: P3.b$h */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.mo240i();
            BaseNotificationManager.this.inflationLatch.m23045c();
        }
    }

    /* JADX INFO: renamed from: P3.b$i */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroidx/core/app/NotificationManagerCompat;", "a", "()Landroidx/core/app/NotificationManagerCompat;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<NotificationManagerCompat> {
        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationManagerCompat invoke() {
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(BaseNotificationManager.this.getContext());
            Intrinsics.m19858e(notificationManagerCompatFrom, "from(...)");
            return notificationManagerCompatFrom;
        }
    }

    /* JADX INFO: renamed from: P3.b$j */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "a", "()Landroidx/core/app/NotificationCompat$Builder;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<NotificationCompat.Builder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f4329e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationManager f4330i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super Context, ? extends NotificationCompat.Builder> function1, BaseNotificationManager baseNotificationManager) {
            super(0);
            this.f4329e = function1;
            this.f4330i = baseNotificationManager;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationCompat.Builder invoke() {
            return this.f4329e.invoke(this.f4330i.getLocalContext());
        }
    }

    /* JADX INFO: renamed from: P3.b$k */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Integer> f4331e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationManager f4332i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<Integer> list, BaseNotificationManager baseNotificationManager) {
            super(0);
            this.f4331e = list;
            this.f4332i = baseNotificationManager;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<Integer> list = this.f4331e;
            BaseNotificationManager baseNotificationManager = this.f4332i;
            for (Integer num : list) {
                synchronized (baseNotificationManager.builders) {
                    Function1 function1 = (Function1) baseNotificationManager.builders.get(num);
                    if (function1 != null) {
                        NotificationManagerCompat notificationManagerCompatM5101s = baseNotificationManager.m5101s();
                        Intrinsics.m19856c(num);
                        notificationManagerCompatM5101s.notify(num.intValue(), ((NotificationCompat.Builder) function1.invoke(baseNotificationManager.getLocalContext())).build());
                    }
                }
                baseNotificationManager.threader.mo24719b(250L);
            }
        }
    }

    /* JADX INFO: renamed from: P3.b$l */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationId f4334i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f4335j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(NotificationId notificationId, Function1<? super Context, ? extends NotificationCompat.Builder> function1) {
            super(0);
            this.f4334i = notificationId;
            this.f4335j = function1;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.m5101s().notify(this.f4334i.getValue(), this.f4335j.invoke(BaseNotificationManager.this.getLocalContext()).build());
        }
    }

    /* JADX INFO: renamed from: P3.b$m */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationId f4337i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f4338j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(NotificationId notificationId, Function1<? super Context, ? extends NotificationCompat.Builder> function1) {
            super(0);
            this.f4337i = notificationId;
            this.f4338j = function1;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseNotificationManager.this.m5101s().notify(this.f4337i.getValue(), this.f4338j.invoke(BaseNotificationManager.this.getLocalContext()).build());
        }
    }

    /* JADX INFO: renamed from: P3.b$n */
    /* JADX INFO: compiled from: BaseNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "a", "()Landroidx/core/app/NotificationCompat$Builder;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC0107a<NotificationCompat.Builder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Context, NotificationCompat.Builder> f4339e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationManager f4340i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(Function1<? super Context, ? extends NotificationCompat.Builder> function1, BaseNotificationManager baseNotificationManager) {
            super(0);
            this.f4339e = function1;
            this.f4340i = baseNotificationManager;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationCompat.Builder invoke() {
            return this.f4339e.invoke(this.f4340i.getLocalContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseNotificationManager(Context context, Threader threader, SerialWorkExecutor serialWorkExecutor, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this.context = context;
        this.threader = threader;
        this.serialToUpdateNotifications = serialWorkExecutor;
        this.runInflation = function1;
        this.notificationManager = LazyJVM.m21605a(new i());
        this.localContext = context;
        this.inflationLatch = new C6869j(1);
        this.builders = new HashMap<>();
        this.groupNotificationsParamsWithNotificationIds = new HashMap<>();
        this.idFactory = new AtomicInteger(10000);
    }

    /* JADX INFO: renamed from: A */
    public boolean m5090A(NotificationId id) {
        boolean z9;
        NotificationCompat.Builder builder;
        Notification notificationBuild;
        Intrinsics.m19859f(id, "id");
        synchronized (this.builders) {
            Function1<Context, NotificationCompat.Builder> function1 = this.builders.get(Integer.valueOf(id.getValue()));
            if (function1 == null || (builder = (NotificationCompat.Builder) m5094j(new n(function1, this))) == null || (notificationBuild = builder.build()) == null) {
                z9 = false;
            } else {
                m5101s().notify(id.getValue(), notificationBuild);
                z9 = true;
            }
        }
        return z9;
    }

    @Override // p512P3.NotificationManager2
    /* JADX INFO: renamed from: a */
    public NotificationId mo5091a(ChannelInfo2 info, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated) {
        NotificationId notificationIdM5098n;
        String group;
        Object next;
        Intrinsics.m19859f(info, "info");
        Intrinsics.m19859f(block, "block");
        synchronized (this.builders) {
            try {
                notificationIdM5098n = m5098n();
                Function1<Context, NotificationCompat.Builder> function1M5097m = m5097m(info, notificationIdM5098n.getValue(), onBuilderInflated, block);
                this.builders.put(Integer.valueOf(notificationIdM5098n.getValue()), function1M5097m);
                m5094j(new l(notificationIdM5098n, function1M5097m));
                Group2 group2 = info.getGroup();
                if (group2 != null && (group = group2.getGroup()) != null) {
                    Set<Tuples<String, Integer>> setKeySet = this.groupNotificationsParamsWithNotificationIds.keySet();
                    Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
                    Iterator<T> it = setKeySet.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.m19854a(((Tuples) next).m21610c(), group));
                    ArrayList<Integer> arrayList = this.groupNotificationsParamsWithNotificationIds.get((Tuples) next);
                    if (arrayList != null) {
                        arrayList.add(Integer.valueOf(notificationIdM5098n.getValue()));
                    } else {
                        m5096l(info, notificationIdM5098n.getValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return notificationIdM5098n;
    }

    @Override // p512P3.NotificationManager2
    /* JADX INFO: renamed from: b */
    public NotificationCompat.Builder mo5092b(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated) {
        NotificationCompat.Builder builder;
        Intrinsics.m19859f(info, "info");
        Intrinsics.m19859f(id, "id");
        Intrinsics.m19859f(block, "block");
        synchronized (this.builders) {
            Function1<Context, NotificationCompat.Builder> function1M5097m = m5097m(info, id.getValue(), onBuilderInflated, block);
            this.builders.put(Integer.valueOf(id.getValue()), function1M5097m);
            builder = (NotificationCompat.Builder) m5094j(new j(function1M5097m, this));
        }
        return builder;
    }

    @Override // p512P3.NotificationManager2
    /* JADX INFO: renamed from: c */
    public void mo5093c(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated) {
        Intrinsics.m19859f(info, "info");
        Intrinsics.m19859f(id, "id");
        Intrinsics.m19859f(block, "block");
        synchronized (this.builders) {
            Function1<Context, NotificationCompat.Builder> function1M5097m = m5097m(info, id.getValue(), onBuilderInflated, block);
            this.builders.put(Integer.valueOf(id.getValue()), function1M5097m);
            m5094j(new m(id, function1M5097m));
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo239h(NotificationBuilderPackager packager, ChannelInfo2 info);

    /* JADX INFO: renamed from: i */
    public abstract void mo240i();

    /* JADX INFO: renamed from: j */
    public final <T> T m5094j(InterfaceC0107a<? extends T> block) {
        Intrinsics.m19859f(block, "block");
        this.inflationLatch.m23043a();
        return block.invoke();
    }

    /* JADX INFO: renamed from: k */
    public void m5095k(NotificationId notificationId) {
        Intrinsics.m19859f(notificationId, "notificationId");
        synchronized (this.builders) {
            m5101s().cancel(notificationId.getValue());
            m5104v(notificationId.getValue());
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5096l(ChannelInfo2 info, int notificationIdInsideGroup) {
        synchronized (this.builders) {
            Group2 group = info.getGroup();
            if (group == null) {
                return;
            }
            NotificationId notificationIdM5098n = m5098n();
            Function1<Context, NotificationCompat.Builder> function1M5097m = m5097m(info, notificationIdM5098n.getValue(), e.f4320e, new f(group));
            this.builders.put(Integer.valueOf(notificationIdM5098n.getValue()), function1M5097m);
            this.groupNotificationsParamsWithNotificationIds.put(Tuples3.m21624a(group.getGroup(), Integer.valueOf(notificationIdM5098n.getValue())), Collections5.m22320h(Integer.valueOf(notificationIdInsideGroup)));
            m5094j(new d(notificationIdM5098n, function1M5097m));
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Function1<Context, NotificationCompat.Builder> m5097m(ChannelInfo2 info, int notificationId, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block) {
        return new g(info, notificationId, block, onBuilderInflated);
    }

    /* JADX INFO: renamed from: n */
    public final NotificationId m5098n() {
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
    public abstract String mo241q();

    /* JADX INFO: renamed from: r */
    public abstract String mo242r();

    /* JADX INFO: renamed from: s */
    public final NotificationManagerCompat m5101s() {
        return (NotificationManagerCompat) this.notificationManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m5102t() {
        this.runInflation.invoke(new h());
        mo243z();
    }

    /* JADX INFO: renamed from: u */
    public void m5103u(NotificationId notificationId) {
        Intrinsics.m19859f(notificationId, "notificationId");
    }

    /* JADX INFO: renamed from: v */
    public void m5104v(int id) {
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
                        m5101s().cancel(((Number) tuples.m21611d()).intValue());
                        this.groupNotificationsParamsWithNotificationIds.remove(tuples);
                        this.builders.remove(tuples.m21611d());
                    }
                }
                m5103u(new c(id));
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m5105w() {
        List listM21902Z0;
        synchronized (this.builders) {
            Set<Integer> setKeySet = this.builders.keySet();
            Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
            listM21902Z0 = _Collections.m21902Z0(setKeySet);
        }
        this.serialToUpdateNotifications.mo22949a(new k(listM21902Z0, this));
    }

    /* JADX INFO: renamed from: x */
    public final NotificationCompat.Builder m5106x(NotificationCompat.Builder builder, Context context, int i9) {
        builder.setDeleteIntent(PendingIntent.getBroadcast(context, i9, new Intent(mo241q()).putExtra(mo242r(), i9).setPackage(context.getPackageName()), PendingIntentExtensions.m102a(BasicMeasure.EXACTLY)));
        return builder;
    }

    /* JADX INFO: renamed from: y */
    public void m5107y(Context context) {
        Intrinsics.m19859f(context, "<set-?>");
        this.localContext = context;
    }

    /* JADX INFO: renamed from: z */
    public abstract void mo243z();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseNotificationManager(Context context, Threader threader, Threading threading) {
        this(context, threader, threading.mo22973b("base-notification-manager-updates"), new Function0(threading));
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(threader, "threader");
        Intrinsics.m19859f(threading, "threading");
    }
}
