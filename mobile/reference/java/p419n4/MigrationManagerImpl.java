package p419n4;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Indent;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Collections4;
import p407m3.Bus;
import p407m3.ReportedFailures;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p408m4.IpcLocker;
import p488t7.InterfaceC10177a;
import p560U3.TablePrinterPackager;
import p560U3.TablePrinterPackager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n4.i, reason: use source file name */
/* JADX INFO: compiled from: MigrationManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001b\u0018\u0000 O2\u00020\u0001:\u0002\u0019\u0016BA\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011BA\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010(J3\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0)2\u001a\u0010,\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010+0*0)H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020#H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000200H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b:\u0010&J/\u0010>\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010;\u001a\u0002052\u0006\u0010<\u001a\u0002052\u0006\u0010=\u001a\u000205H\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, m34209d2 = {"Ln4/i;", "Ln4/h;", "Lm3/e;", "bus", "Lm4/a;", "ipcLocker", "Ln4/j;", "migrationRequisite", "Ln4/m;", "timeline", "Ln4/f;", "hansel", "Ln4/e;", "cleanSlateExecutor", "Lm3/L;", "serial", "<init>", "(Lm3/e;Lm4/a;Ln4/j;Ln4/m;Ln4/f;Ln4/e;Lm3/L;)V", "Lm3/N;", "threading", "(Lm3/e;Lm4/a;Ln4/j;Ln4/m;Ln4/f;Ln4/e;Lm3/N;)V", "Ln4/k;", "b", "()Ln4/k;", "Ln4/k$a;", "a", "()Ln4/k$a;", "Ln4/i$b;", "n", "()Ln4/i$b;", "m", "state", "Le7/E;", "r", "(Ln4/k;)V", "Ln4/n;", "point", "s", "(Ln4/n;)V", "j", "()V", "", "Le7/n;", "Ln4/a;", "path", "Ln4/b;", "k", "(Ljava/util/List;)Ljava/util/List;", "", "crumbId", "newestTimelinePoint", "p", "(ILn4/n;)V", "", "title", "pointId", "l", "(Ljava/lang/String;I)Ljava/lang/String;", "q", NotificationCompat.CATEGORY_STATUS, "timelinePoint", "comment", "o", "(Ln4/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lm3/e;", "Lm4/a;", "c", "Ln4/j;", DateTokenConverter.CONVERTER_KEY, "Ln4/m;", "e", "Ln4/f;", "f", "Ln4/e;", "g", "Lm3/L;", "h", "Ln4/k;", "reportedState", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MigrationManagerImpl implements MigrationManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f37576j = LoggerFactory.f756a.m1215b(Reflection.m34216b(MigrationManagerImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final IpcLocker ipcLocker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C9679j migrationRequisite;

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

    /* JADX INFO: renamed from: n4.i$b */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"Ln4/i$b;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Ln4/i$b$a;", "Ln4/i$b$b;", "Ln4/i$b$c;", "Ln4/i$b$d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: n4.i$b$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Ln4/i$b$a;", "Ln4/i$b;", "Ln4/n;", TypedValues.Attributes.S_TARGET, "<init>", "(Ln4/n;)V", "a", "Ln4/n;", "()Ln4/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final TimelinePoint target;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelinePoint target) {
                super(null);
                Intrinsics3.m34267g(target, "target");
                this.target = target;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final TimelinePoint getTarget() {
                return this.target;
            }
        }

        /* JADX INFO: renamed from: n4.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Ln4/i$b$b;", "Ln4/i$b;", "Ln4/k$a;", "finished", "<init>", "(Ln4/k$a;)V", "a", "Ln4/k$a;", "()Ln4/k$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11615b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final MigrationState.a finished;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11615b(MigrationState.a finished) {
                super(null);
                Intrinsics3.m34267g(finished, "finished");
                this.finished = finished;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final MigrationState.a getFinished() {
                return this.finished;
            }
        }

        /* JADX INFO: renamed from: n4.i$b$c */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B3\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR+\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Ln4/i$b$c;", "Ln4/i$b;", "", "Le7/n;", "Ln4/n;", "Ln4/a;", "path", TypedValues.Attributes.S_TARGET, "", "crumbId", "<init>", "(Ljava/util/List;Ln4/n;I)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ln4/n;", "c", "()Ln4/n;", "I", "()I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<Tuples<TimelinePoint, Adaptation>> path;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final TimelinePoint target;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final int crumbId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends Tuples<? extends TimelinePoint, ? extends Adaptation>> path, TimelinePoint target, int i10) {
                super(null);
                Intrinsics3.m34267g(path, "path");
                Intrinsics3.m34267g(target, "target");
                this.path = path;
                this.target = target;
                this.crumbId = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getCrumbId() {
                return this.crumbId;
            }

            /* JADX INFO: renamed from: b */
            public final List<Tuples<TimelinePoint, Adaptation>> m35415b() {
                return this.path;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final TimelinePoint getTarget() {
                return this.target;
            }
        }

        /* JADX INFO: renamed from: n4.i$b$d */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m34209d2 = {"Ln4/i$b$d;", "Ln4/i$b;", "Ln4/n;", TypedValues.Attributes.S_TARGET, "", "crumbId", "<init>", "(Ln4/n;I)V", "a", "Ln4/n;", "b", "()Ln4/n;", "I", "()I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final TimelinePoint target;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final int crumbId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(TimelinePoint target, int i10) {
                super(null);
                Intrinsics3.m34267g(target, "target");
                this.target = target;
                this.crumbId = i10;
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

    /* JADX INFO: renamed from: n4.i$c */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref4<String> f37592e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref4<String> ref4) {
            super(1);
            this.f37592e = ref4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m35419a(String it) {
            Intrinsics3.m34267g(it, "it");
            this.f37592e.f36707e = it;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m35419a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n4.i$d */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f37593e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f37594i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MigrationManagerImpl f37595j;

        /* JADX INFO: renamed from: n4.i$d$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f37596e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(0);
                this.f37596e = i10;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("ID", String.valueOf(this.f37596e));
            }
        }

        /* JADX INFO: renamed from: n4.i$d$b */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MigrationManagerImpl f37597e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f37598i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(MigrationManagerImpl migrationManagerImpl, int i10) {
                super(0);
                this.f37597e = migrationManagerImpl;
                this.f37598i = i10;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                String description;
                TimelinePoint timelinePointM35430c = this.f37597e.timeline.m35430c(this.f37598i);
                if (timelinePointM35430c == null || (description = timelinePointM35430c.getDescription()) == null) {
                    description = "unknown to this build";
                }
                return Collections4.m28627p("Description", description);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, int i10, MigrationManagerImpl migrationManagerImpl) {
            super(1);
            this.f37593e = str;
            this.f37594i = i10;
            this.f37595j = migrationManagerImpl;
        }

        /* JADX INFO: renamed from: a */
        public final void m35420a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h(this.f37593e);
            tablePrinter.m11788i(new a(this.f37594i));
            tablePrinter.m11788i(new b(this.f37595j, this.f37594i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m35420a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n4.i$e */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ln4/k$a;", "a", "()Ln4/k$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<MigrationState.a> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MigrationState.a invoke() {
            MigrationManagerImpl.f37576j.info("Request 'migrate if required' received");
            MigrationState migrationState = MigrationManagerImpl.this.reportedState;
            MigrationState.a aVar = migrationState instanceof MigrationState.a ? (MigrationState.a) migrationState : null;
            if (aVar != null) {
                MigrationManagerImpl.f37576j.info("Request 'migrate if required' has already been processed, the result explanation: " + aVar.getExplanation());
                return aVar;
            }
            MigrationManagerImpl.this.m35410r(MigrationState.b.C11617b.f37619b);
            Integer numMo23784a = MigrationManagerImpl.this.ipcLocker.mo23784a(MigrationManagerImpl.this.migrationRequisite.m35426a().mo34367b("migration.lock"));
            try {
                MigrationState.a aVarM35405m = MigrationManagerImpl.this.m35405m();
                MigrationManagerImpl.this.m35410r(aVarM35405m);
                MigrationManagerImpl.f37576j.info("Request 'migrate if required' is processed, result explanation: " + aVarM35405m.getExplanation());
                return aVarM35405m;
            } finally {
                if (numMo23784a != null) {
                    MigrationManagerImpl.this.ipcLocker.mo23782b(numMo23784a.intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: n4.i$f */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        public f(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35422b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m35422b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n4.i$g */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f37600e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f37601i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f37602j;

        /* JADX INFO: renamed from: n4.i$g$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f37603e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.f37603e = str;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Status", this.f37603e);
            }
        }

        /* JADX INFO: renamed from: n4.i$g$b */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f37604e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.f37604e = str;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Timeline point", this.f37604e);
            }
        }

        /* JADX INFO: renamed from: n4.i$g$c */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f37605e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(0);
                this.f37605e = str;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Comment", this.f37605e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, String str3) {
            super(1);
            this.f37600e = str;
            this.f37601i = str2;
            this.f37602j = str3;
        }

        /* JADX INFO: renamed from: a */
        public final void m35423a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("Adaptation results");
            tablePrinter.m11788i(new a(this.f37600e));
            tablePrinter.m11788i(new b(this.f37601i));
            tablePrinter.m11788i(new c(this.f37602j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m35423a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n4.i$h */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<String, Unit> {
        public h(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35424b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m35424b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n4.i$i */
    /* JADX INFO: compiled from: MigrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TimelinePoint f37606e;

        /* JADX INFO: renamed from: n4.i$i$a */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TimelinePoint f37607e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelinePoint timelinePoint) {
                super(0);
                this.f37607e = timelinePoint;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("ID", String.valueOf(this.f37607e.getId()));
            }
        }

        /* JADX INFO: renamed from: n4.i$i$b */
        /* JADX INFO: compiled from: MigrationManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TimelinePoint f37608e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TimelinePoint timelinePoint) {
                super(0);
                this.f37608e = timelinePoint;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Description", this.f37608e.getDescription());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(TimelinePoint timelinePoint) {
            super(1);
            this.f37606e = timelinePoint;
        }

        /* JADX INFO: renamed from: a */
        public final void m35425a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("A point to go through");
            tablePrinter.m11788i(new a(this.f37606e));
            tablePrinter.m11788i(new b(this.f37606e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m35425a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    public MigrationManagerImpl(Bus bus, IpcLocker ipcLocker, C9679j c9679j, Timeline timeline, Hansel hansel, CleanSlateExecutor cleanSlateExecutor, SerialWorkExecutor serialWorkExecutor) {
        this.bus = bus;
        this.ipcLocker = ipcLocker;
        this.migrationRequisite = c9679j;
        this.timeline = timeline;
        this.hansel = hansel;
        this.cleanSlateExecutor = cleanSlateExecutor;
        this.serial = serialWorkExecutor;
    }

    @Override // p419n4.MigrationManager
    /* JADX INFO: renamed from: a */
    public MigrationState.a mo35393a() {
        return (MigrationState.a) ReportedFailures.m34937a(this.serial, new e());
    }

    @Override // p419n4.MigrationManager
    /* JADX INFO: renamed from: b */
    public MigrationState mo35394b() {
        MigrationState migrationState = this.reportedState;
        if (migrationState != null) {
            return migrationState;
        }
        b bVarM35406n = m35406n();
        if (bVarM35406n instanceof b.C11615b) {
            return ((b.C11615b) bVarM35406n).getFinished();
        }
        return bVarM35406n instanceof b.a ? MigrationState.a.e.f37615b : MigrationState.c.f37620b;
    }

    /* JADX INFO: renamed from: j */
    public final void m35402j() {
        Logger2 logger2 = f37576j;
        logger2.info("Request 'activate the Clean Slate protocol' received");
        this.cleanSlateExecutor.mo35387a();
        logger2.info("The Clean Slate protocol has been completed");
    }

    /* JADX INFO: renamed from: k */
    public final List<AdaptationResult> m35403k(List<? extends Tuples<? extends TimelinePoint, ? extends Adaptation>> path) {
        Logger2 logger2 = f37576j;
        logger2.info("The difference in Timeline between the point here we are and the point we should be is " + path.size() + ".");
        logger2.info("Let's apply adaptations for all Timeline points");
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : path) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            Tuples tuples = (Tuples) obj;
            TimelinePoint timelinePoint = (TimelinePoint) tuples.m27664a();
            Adaptation adaptation = (Adaptation) tuples.m27665b();
            m35410r(new MigrationState.b.a(timelinePoint, i10, path.size()));
            m35409q(timelinePoint);
            AdaptationResult adaptationResultM35385b = adaptation != null ? adaptation.m35385b() : null;
            arrayList.add(adaptationResultM35385b);
            if (adaptationResultM35385b instanceof AdaptationResult.a) {
                m35407o(timelinePoint, "All Okay", "#" + timelinePoint.getId(), "Adaptation applied successfully");
            } else if (adaptationResultM35385b instanceof AdaptationResult.c) {
                m35407o(timelinePoint, "Applied with some problems", "#" + timelinePoint.getId(), "Something was wrong, but we can continue");
            } else {
                if (adaptationResultM35385b instanceof AdaptationResult.b) {
                    m35407o(timelinePoint, "Has not been applied", EnvironmentCompat.MEDIA_UNKNOWN, "'Clean State' protocol should be activated");
                    m35402j();
                    return arrayList;
                }
                if (adaptationResultM35385b == null) {
                    m35407o(timelinePoint, "No adaptation specified for this point", "#" + timelinePoint.getId(), "No adaptation, but we can continue");
                }
            }
            i10 = i11;
        }
        f37576j.info("Adaptations have been finished, Timeline is normalized");
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final String m35404l(String title, int pointId) {
        Ref4 ref4 = new Ref4();
        ref4.f36707e = "";
        TablePrinterPackager2.m11789a(Collections4.m28627p("Name", "Value"), new c(ref4), new d(title, pointId, this));
        return (String) ref4.f36707e;
    }

    /* JADX INFO: renamed from: m */
    public final MigrationState.a m35405m() {
        b bVarM35406n = m35406n();
        if (bVarM35406n instanceof b.C11615b) {
            b.C11615b c11615b = (b.C11615b) bVarM35406n;
            f37576j.info("No migration to run: " + c11615b.getFinished().getExplanation());
            return c11615b.getFinished();
        }
        if (bVarM35406n instanceof b.a) {
            f37576j.info("The point on Timeline not found, maybe application has been started just now, migration is not required");
            m35411s(((b.a) bVarM35406n).getTarget());
            return MigrationState.a.e.f37615b;
        }
        if (bVarM35406n instanceof b.d) {
            b.d dVar = (b.d) bVarM35406n;
            f37576j.info(Indent.m8965g("\n                The point #" + dVar.getCrumbId() + " the data claims to be at is not on this Timeline.\n\n                The migration of the app from unregistered point is too dangerous for entire application, the 'Clean Slate' protocol should be activated.\n                "));
            m35402j();
            m35411s(dVar.getTarget());
            return MigrationState.a.e.f37615b;
        }
        if (!(bVarM35406n instanceof b.c)) {
            throw new NoWhenBranchMatchedException();
        }
        b.c cVar = (b.c) bVarM35406n;
        m35408p(cVar.getCrumbId(), cVar.getTarget());
        List<AdaptationResult> listM35403k = m35403k(cVar.m35415b());
        m35411s(cVar.getTarget());
        if (!(listM35403k instanceof Collection) || !listM35403k.isEmpty()) {
            Iterator<T> it = listM35403k.iterator();
            while (it.hasNext()) {
                if (((AdaptationResult) it.next()) instanceof AdaptationResult.b) {
                    return MigrationState.a.C11616a.f37611b;
                }
            }
        }
        return new MigrationState.a.c(cVar.getTarget());
    }

    /* JADX INFO: renamed from: n */
    public final b m35406n() {
        TimelinePoint newestPoint = this.timeline.getNewestPoint();
        if (newestPoint == null) {
            return new b.C11615b(MigrationState.a.b.f37612b);
        }
        Integer numMo35391a = this.hansel.mo35391a();
        if (numMo35391a == null) {
            return new b.a(newestPoint);
        }
        int iIntValue = numMo35391a.intValue();
        List<Tuples<TimelinePoint, Adaptation>> listM35429b = this.timeline.m35429b(iIntValue);
        if (listM35429b == null) {
            return new b.d(newestPoint, iIntValue);
        }
        return listM35429b.isEmpty() ? new b.C11615b(MigrationState.a.d.f37614b) : new b.c(listM35429b, newestPoint, iIntValue);
    }

    /* JADX INFO: renamed from: o */
    public final void m35407o(TimelinePoint point, String status, String timelinePoint, String comment) {
        TablePrinterPackager2.m11789a(Collections4.m28627p("Point", "#" + point.getId() + " " + point.getDescription()), new f(f37576j), new g(status, timelinePoint, comment));
    }

    /* JADX INFO: renamed from: p */
    public final void m35408p(int crumbId, TimelinePoint newestTimelinePoint) {
        StringBuilder sb = new StringBuilder();
        sb.append("Migration is needed.");
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append(m35404l("The Timeline point here we are", crumbId));
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append(m35404l("The newest Timeline point we should be", newestTimelinePoint.getId()));
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
        Logger2 logger2 = f37576j;
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        logger2.info(string);
    }

    /* JADX INFO: renamed from: q */
    public final void m35409q(TimelinePoint point) {
        TablePrinterPackager2.m11789a(Collections4.m28627p("Name", "Value"), new h(f37576j), new i(point));
    }

    /* JADX INFO: renamed from: r */
    public final void m35410r(MigrationState state) {
        this.reportedState = state;
        f37576j.info("Migration state: " + state.getExplanation());
        this.bus.mo35001a(Reflection.m34216b(MigrationState.class), state);
    }

    /* JADX INFO: renamed from: s */
    public final void m35411s(TimelinePoint point) {
        f37576j.info("The data has reached the point #" + point.getId() + ", let's save it as a bread crumb");
        this.hansel.mo35392b(point.getId());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MigrationManagerImpl(Bus bus, IpcLocker ipcLocker, C9679j migrationRequisite, Timeline timeline, Hansel hansel, CleanSlateExecutor cleanSlateExecutor, Threading threading) {
        this(bus, ipcLocker, migrationRequisite, timeline, hansel, cleanSlateExecutor, threading.mo34954b("migration-manager"));
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(ipcLocker, "ipcLocker");
        Intrinsics3.m34267g(migrationRequisite, "migrationRequisite");
        Intrinsics3.m34267g(timeline, "timeline");
        Intrinsics3.m34267g(hansel, "hansel");
        Intrinsics3.m34267g(cleanSlateExecutor, "cleanSlateExecutor");
        Intrinsics3.m34267g(threading, "threading");
    }
}
