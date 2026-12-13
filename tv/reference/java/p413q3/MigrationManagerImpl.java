package p413q3;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p197V7.Indent;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Unit;
import p386n6.Collections5;
import p402p2.Bus;
import p402p2.ReportedFailures;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p403p3.IpcLocker;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p513X2.TablePrinterPackager;
import p513X2.TablePrinterPackager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q3.i, reason: use source file name */
/* JADX INFO: compiled from: MigrationManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001b\u0018\u0000 O2\u00020\u0001:\u0002\u0019\u0016BA\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011BA\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010(J3\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0)2\u001a\u0010,\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010+0*0)H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020#H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000200H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b:\u0010&J/\u0010>\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010;\u001a\u0002052\u0006\u0010<\u001a\u0002052\u0006\u0010=\u001a\u000205H\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, m19802d2 = {"Lq3/i;", "Lq3/h;", "Lp2/e;", "bus", "Lp3/a;", "ipcLocker", "Lq3/j;", "migrationRequisite", "Lq3/m;", "timeline", "Lq3/f;", "hansel", "Lq3/e;", "cleanSlateExecutor", "Lp2/K;", "serial", "<init>", "(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/K;)V", "Lp2/M;", "threading", "(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/M;)V", "Lq3/k;", "b", "()Lq3/k;", "Lq3/k$a;", "a", "()Lq3/k$a;", "Lq3/i$b;", "n", "()Lq3/i$b;", "m", "state", "Lm6/E;", "r", "(Lq3/k;)V", "Lq3/n;", "point", "s", "(Lq3/n;)V", "j", "()V", "", "Lm6/n;", "Lq3/a;", "path", "Lq3/b;", "k", "(Ljava/util/List;)Ljava/util/List;", "", "crumbId", "newestTimelinePoint", "p", "(ILq3/n;)V", "", "title", "pointId", "l", "(Ljava/lang/String;I)Ljava/lang/String;", "q", NotificationCompat.CATEGORY_STATUS, "timelinePoint", "comment", "o", "(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lp2/e;", "Lp3/a;", "c", "Lq3/j;", DateTokenConverter.CONVERTER_KEY, "Lq3/m;", "e", "Lq3/f;", "f", "Lq3/e;", "g", "Lp2/K;", "h", "Lq3/k;", "reportedState", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class MigrationManagerImpl implements MigrationManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f19674j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(MigrationManagerImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final IpcLocker ipcLocker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C6949j migrationRequisite;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Timeline timeline;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Hansel hansel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final CleanSlateExecutor cleanSlateExecutor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public volatile MigrationState reportedState;

    /* JADX INFO: renamed from: q3.i$b */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"Lq3/i$b;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lq3/i$b$a;", "Lq3/i$b$b;", "Lq3/i$b$c;", "Lq3/i$b$d;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: q3.i$b$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lq3/i$b$a;", "Lq3/i$b;", "Lq3/n;", TypedValues.Attributes.S_TARGET, "<init>", "(Lq3/n;)V", "a", "Lq3/n;", "()Lq3/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final TimelinePoint target;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelinePoint target) {
                super(null);
                Intrinsics.m19859f(target, "target");
                this.target = target;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final TimelinePoint getTarget() {
                return this.target;
            }
        }

        /* JADX INFO: renamed from: q3.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lq3/i$b$b;", "Lq3/i$b;", "Lq3/k$a;", "finished", "<init>", "(Lq3/k$a;)V", "a", "Lq3/k$a;", "()Lq3/k$a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7867b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final MigrationState.a finished;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7867b(MigrationState.a finished) {
                super(null);
                Intrinsics.m19859f(finished, "finished");
                this.finished = finished;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final MigrationState.a getFinished() {
                return this.finished;
            }
        }

        /* JADX INFO: renamed from: q3.i$b$c */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B3\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR+\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lq3/i$b$c;", "Lq3/i$b;", "", "Lm6/n;", "Lq3/n;", "Lq3/a;", "path", TypedValues.Attributes.S_TARGET, "", "crumbId", "<init>", "(Ljava/util/List;Lq3/n;I)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lq3/n;", "c", "()Lq3/n;", "I", "()I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<Tuples<TimelinePoint, Adaptation>> path;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final TimelinePoint target;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final int crumbId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends Tuples<? extends TimelinePoint, ? extends Adaptation>> path, TimelinePoint target, int i9) {
                super(null);
                Intrinsics.m19859f(path, "path");
                Intrinsics.m19859f(target, "target");
                this.path = path;
                this.target = target;
                this.crumbId = i9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getCrumbId() {
                return this.crumbId;
            }

            /* JADX INFO: renamed from: b */
            public final List<Tuples<TimelinePoint, Adaptation>> m23381b() {
                return this.path;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final TimelinePoint getTarget() {
                return this.target;
            }
        }

        /* JADX INFO: renamed from: q3.i$b$d */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lq3/i$b$d;", "Lq3/i$b;", "Lq3/n;", TypedValues.Attributes.S_TARGET, "", "crumbId", "<init>", "(Lq3/n;I)V", "a", "Lq3/n;", "b", "()Lq3/n;", "I", "()I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final TimelinePoint target;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final int crumbId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(TimelinePoint target, int i9) {
                super(null);
                Intrinsics.m19859f(target, "target");
                this.target = target;
                this.crumbId = i9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getCrumbId() {
                return this.crumbId;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final TimelinePoint getTarget() {
                return this.target;
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: q3.i$c */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3<String> f19690e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref3<String> ref3) {
            super(1);
            this.f19690e = ref3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m23385a(String it) {
            Intrinsics.m19859f(it, "it");
            this.f19690e.f16745e = it;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m23385a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: q3.i$d */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/e;", "Lm6/E;", "a", "(LX2/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19691e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f19692i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MigrationManagerImpl f19693j;

        /* JADX INFO: renamed from: q3.i$d$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19694e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9) {
                super(0);
                this.f19694e = i9;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("ID", String.valueOf(this.f19694e));
            }
        }

        /* JADX INFO: renamed from: q3.i$d$b */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MigrationManagerImpl f19695e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19696i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(MigrationManagerImpl migrationManagerImpl, int i9) {
                super(0);
                this.f19695e = migrationManagerImpl;
                this.f19696i = i9;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                String description;
                TimelinePoint timelinePointM23396c = this.f19695e.timeline.m23396c(this.f19696i);
                if (timelinePointM23396c == null || (description = timelinePointM23396c.getDescription()) == null) {
                    description = "unknown to this build";
                }
                return Collections5.m22328p("Description", description);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, int i9, MigrationManagerImpl migrationManagerImpl) {
            super(1);
            this.f19691e = str;
            this.f19692i = i9;
            this.f19693j = migrationManagerImpl;
        }

        /* JADX INFO: renamed from: a */
        public final void m23386a(TablePrinterPackager tablePrinter) {
            Intrinsics.m19859f(tablePrinter, "$this$tablePrinter");
            tablePrinter.m7507h(this.f19691e);
            tablePrinter.m7508i(new a(this.f19692i));
            tablePrinter.m7508i(new b(this.f19693j, this.f19692i));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m23386a(tablePrinterPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: q3.i$e */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lq3/k$a;", "a", "()Lq3/k$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<MigrationState.a> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MigrationState.a invoke() {
            MigrationManagerImpl.f19674j.info("Request 'migrate if required' received");
            MigrationState migrationState = MigrationManagerImpl.this.reportedState;
            MigrationState.a aVar = migrationState instanceof MigrationState.a ? (MigrationState.a) migrationState : null;
            if (aVar != null) {
                MigrationManagerImpl.f19674j.info("Request 'migrate if required' has already been processed, the result explanation: " + aVar.getExplanation());
                return aVar;
            }
            MigrationManagerImpl.this.m23376r(MigrationState.b.C7869b.f19717b);
            Integer numMo11861b = MigrationManagerImpl.this.ipcLocker.mo11861b(MigrationManagerImpl.this.migrationRequisite.m23392a().mo22546b("migration.lock"));
            try {
                MigrationState.a aVarM23371m = MigrationManagerImpl.this.m23371m();
                MigrationManagerImpl.this.m23376r(aVarM23371m);
                MigrationManagerImpl.f19674j.info("Request 'migrate if required' is processed, result explanation: " + aVarM23371m.getExplanation());
                return aVarM23371m;
            } finally {
                if (numMo11861b != null) {
                    MigrationManagerImpl.this.ipcLocker.mo11859a(numMo11861b.intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: q3.i$f */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        public f(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m23388t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23388t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).info(p9);
        }
    }

    /* JADX INFO: renamed from: q3.i$g */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/e;", "Lm6/E;", "a", "(LX2/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19698e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f19699i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f19700j;

        /* JADX INFO: renamed from: q3.i$g$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19701e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.f19701e = str;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Status", this.f19701e);
            }
        }

        /* JADX INFO: renamed from: q3.i$g$b */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19702e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.f19702e = str;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Timeline point", this.f19702e);
            }
        }

        /* JADX INFO: renamed from: q3.i$g$c */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19703e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(0);
                this.f19703e = str;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Comment", this.f19703e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, String str3) {
            super(1);
            this.f19698e = str;
            this.f19699i = str2;
            this.f19700j = str3;
        }

        /* JADX INFO: renamed from: a */
        public final void m23389a(TablePrinterPackager tablePrinter) {
            Intrinsics.m19859f(tablePrinter, "$this$tablePrinter");
            tablePrinter.m7507h("Adaptation results");
            tablePrinter.m7508i(new a(this.f19698e));
            tablePrinter.m7508i(new b(this.f19699i));
            tablePrinter.m7508i(new c(this.f19700j));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m23389a(tablePrinterPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: q3.i$h */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<String, Unit> {
        public h(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m23390t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23390t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).info(p9);
        }
    }

    /* JADX INFO: renamed from: q3.i$i */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/e;", "Lm6/E;", "a", "(LX2/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TimelinePoint f19704e;

        /* JADX INFO: renamed from: q3.i$i$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TimelinePoint f19705e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelinePoint timelinePoint) {
                super(0);
                this.f19705e = timelinePoint;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("ID", String.valueOf(this.f19705e.getId()));
            }
        }

        /* JADX INFO: renamed from: q3.i$i$b */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TimelinePoint f19706e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TimelinePoint timelinePoint) {
                super(0);
                this.f19706e = timelinePoint;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Description", this.f19706e.getDescription());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(TimelinePoint timelinePoint) {
            super(1);
            this.f19704e = timelinePoint;
        }

        /* JADX INFO: renamed from: a */
        public final void m23391a(TablePrinterPackager tablePrinter) {
            Intrinsics.m19859f(tablePrinter, "$this$tablePrinter");
            tablePrinter.m7507h("A point to go through");
            tablePrinter.m7508i(new a(this.f19704e));
            tablePrinter.m7508i(new b(this.f19704e));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m23391a(tablePrinterPackager);
            return Unit.f18551a;
        }
    }

    public MigrationManagerImpl(Bus bus, IpcLocker ipcLocker, C6949j c6949j, Timeline timeline, Hansel hansel, CleanSlateExecutor cleanSlateExecutor, SerialWorkExecutor serialWorkExecutor) {
        this.bus = bus;
        this.ipcLocker = ipcLocker;
        this.migrationRequisite = c6949j;
        this.timeline = timeline;
        this.hansel = hansel;
        this.cleanSlateExecutor = cleanSlateExecutor;
        this.serial = serialWorkExecutor;
    }

    @Override // p413q3.MigrationManager
    /* JADX INFO: renamed from: a */
    public MigrationState.a mo21185a() {
        return (MigrationState.a) ReportedFailures.m22956a(this.serial, new e());
    }

    @Override // p413q3.MigrationManager
    /* JADX INFO: renamed from: b */
    public MigrationState mo21186b() {
        MigrationState migrationState = this.reportedState;
        if (migrationState != null) {
            return migrationState;
        }
        b bVarM23372n = m23372n();
        if (bVarM23372n instanceof b.C7867b) {
            return ((b.C7867b) bVarM23372n).getFinished();
        }
        return bVarM23372n instanceof b.a ? MigrationState.a.e.f19713b : MigrationState.c.f19718b;
    }

    /* JADX INFO: renamed from: j */
    public final void m23368j() {
        Logger2 logger2 = f19674j;
        logger2.info("Request 'activate the Clean Slate protocol' received");
        this.cleanSlateExecutor.mo23355a();
        logger2.info("The Clean Slate protocol has been completed");
    }

    /* JADX INFO: renamed from: k */
    public final List<AdaptationResult> m23369k(List<? extends Tuples<? extends TimelinePoint, ? extends Adaptation>> path) {
        Logger2 logger2 = f19674j;
        logger2.info("The difference in Timeline between the point here we are and the point we should be is " + path.size() + ".");
        logger2.info("Let's apply adaptations for all Timeline points");
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        for (Object obj : path) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            Tuples tuples = (Tuples) obj;
            TimelinePoint timelinePoint = (TimelinePoint) tuples.m21608a();
            Adaptation adaptation = (Adaptation) tuples.m21609b();
            m23376r(new MigrationState.b.a(timelinePoint, i9, path.size()));
            m23375q(timelinePoint);
            AdaptationResult adaptationResultM23353b = adaptation != null ? adaptation.m23353b() : null;
            arrayList.add(adaptationResultM23353b);
            if (adaptationResultM23353b instanceof AdaptationResult.a) {
                m23373o(timelinePoint, "All Okay", "#" + timelinePoint.getId(), "Adaptation applied successfully");
            } else if (adaptationResultM23353b instanceof AdaptationResult.c) {
                m23373o(timelinePoint, "Applied with some problems", "#" + timelinePoint.getId(), "Something was wrong, but we can continue");
            } else {
                if (adaptationResultM23353b instanceof AdaptationResult.b) {
                    m23373o(timelinePoint, "Has not been applied", EnvironmentCompat.MEDIA_UNKNOWN, "'Clean State' protocol should be activated");
                    m23368j();
                    return arrayList;
                }
                if (adaptationResultM23353b == null) {
                    m23373o(timelinePoint, "No adaptation specified for this point", "#" + timelinePoint.getId(), "No adaptation, but we can continue");
                }
            }
            i9 = i10;
        }
        f19674j.info("Adaptations have been finished, Timeline is normalized");
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final String m23370l(String title, int pointId) {
        Ref3 ref3 = new Ref3();
        ref3.f16745e = "";
        TablePrinterPackager2.m7509a(Collections5.m22328p("Name", "Value"), new c(ref3), new d(title, pointId, this));
        return (String) ref3.f16745e;
    }

    /* JADX INFO: renamed from: m */
    public final MigrationState.a m23371m() {
        b bVarM23372n = m23372n();
        if (bVarM23372n instanceof b.C7867b) {
            b.C7867b c7867b = (b.C7867b) bVarM23372n;
            f19674j.info("No migration to run: " + c7867b.getFinished().getExplanation());
            return c7867b.getFinished();
        }
        if (bVarM23372n instanceof b.a) {
            f19674j.info("The point on Timeline not found, maybe application has been started just now, migration is not required");
            m23377s(((b.a) bVarM23372n).getTarget());
            return MigrationState.a.e.f19713b;
        }
        if (bVarM23372n instanceof b.d) {
            b.d dVar = (b.d) bVarM23372n;
            f19674j.info(Indent.m7111g("\n                The point #" + dVar.getCrumbId() + " the data claims to be at is not on this Timeline.\n\n                The migration of the app from unregistered point is too dangerous for entire application, the 'Clean Slate' protocol should be activated.\n                "));
            m23368j();
            m23377s(dVar.getTarget());
            return MigrationState.a.e.f19713b;
        }
        if (!(bVarM23372n instanceof b.c)) {
            throw new NoWhenBranchMatchedException();
        }
        b.c cVar = (b.c) bVarM23372n;
        m23374p(cVar.getCrumbId(), cVar.getTarget());
        List<AdaptationResult> listM23369k = m23369k(cVar.m23381b());
        m23377s(cVar.getTarget());
        if (!(listM23369k instanceof Collection) || !listM23369k.isEmpty()) {
            Iterator<T> it = listM23369k.iterator();
            while (it.hasNext()) {
                if (((AdaptationResult) it.next()) instanceof AdaptationResult.b) {
                    return MigrationState.a.C7868a.f19709b;
                }
            }
        }
        return new MigrationState.a.c(cVar.getTarget());
    }

    /* JADX INFO: renamed from: n */
    public final b m23372n() {
        TimelinePoint newestPoint = this.timeline.getNewestPoint();
        if (newestPoint == null) {
            return new b.C7867b(MigrationState.a.b.f19710b);
        }
        Integer numMo23359a = this.hansel.mo23359a();
        if (numMo23359a == null) {
            return new b.a(newestPoint);
        }
        int iIntValue = numMo23359a.intValue();
        List<Tuples<TimelinePoint, Adaptation>> listM23395b = this.timeline.m23395b(iIntValue);
        if (listM23395b == null) {
            return new b.d(newestPoint, iIntValue);
        }
        return listM23395b.isEmpty() ? new b.C7867b(MigrationState.a.d.f19712b) : new b.c(listM23395b, newestPoint, iIntValue);
    }

    /* JADX INFO: renamed from: o */
    public final void m23373o(TimelinePoint point, String status, String timelinePoint, String comment) {
        TablePrinterPackager2.m7509a(Collections5.m22328p("Point", "#" + point.getId() + " " + point.getDescription()), new f(f19674j), new g(status, timelinePoint, comment));
    }

    /* JADX INFO: renamed from: p */
    public final void m23374p(int crumbId, TimelinePoint newestTimelinePoint) {
        StringBuilder sb = new StringBuilder();
        sb.append("Migration is needed.");
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        sb.append(m23370l("The Timeline point here we are", crumbId));
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        sb.append(m23370l("The newest Timeline point we should be", newestTimelinePoint.getId()));
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        Logger2 logger2 = f19674j;
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        logger2.info(string);
    }

    /* JADX INFO: renamed from: q */
    public final void m23375q(TimelinePoint point) {
        TablePrinterPackager2.m7509a(Collections5.m22328p("Name", "Value"), new h(f19674j), new i(point));
    }

    /* JADX INFO: renamed from: r */
    public final void m23376r(MigrationState state) {
        this.reportedState = state;
        f19674j.info("Migration state: " + state.getExplanation());
        this.bus.mo23020b(Reflection.m19809b(MigrationState.class), state);
    }

    /* JADX INFO: renamed from: s */
    public final void m23377s(TimelinePoint point) {
        f19674j.info("The data has reached the point #" + point.getId() + ", let's save it as a bread crumb");
        this.hansel.mo23360b(point.getId());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MigrationManagerImpl(Bus bus, IpcLocker ipcLocker, C6949j migrationRequisite, Timeline timeline, Hansel hansel, CleanSlateExecutor cleanSlateExecutor, Threading threading) {
        this(bus, ipcLocker, migrationRequisite, timeline, hansel, cleanSlateExecutor, threading.mo22973b("migration-manager"));
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(ipcLocker, "ipcLocker");
        Intrinsics.m19859f(migrationRequisite, "migrationRequisite");
        Intrinsics.m19859f(timeline, "timeline");
        Intrinsics.m19859f(hansel, "hansel");
        Intrinsics.m19859f(cleanSlateExecutor, "cleanSlateExecutor");
        Intrinsics.m19859f(threading, "threading");
    }
}
