package p413q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.k, reason: use source file name */
/* JADX INFO: compiled from: MigrationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m19802d2 = {"Lq3/k;", "", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", "Lq3/k$a;", "Lq3/k$b;", "Lq3/k$c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class MigrationState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String explanation;

    /* JADX INFO: renamed from: q3.k$a */
    /* JADX INFO: compiled from: MigrationState.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m19802d2 = {"Lq3/k$a;", "Lq3/k;", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Lq3/k$a$a;", "Lq3/k$a$b;", "Lq3/k$a$c;", "Lq3/k$a$d;", "Lq3/k$a$e;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a extends MigrationState {

        /* JADX INFO: renamed from: q3.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/k$a$a;", "Lq3/k$a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7868a extends a {

            /* JADX INFO: renamed from: b */
            public static final C7868a f19709b = new C7868a();

            public C7868a() {
                super("The migration is failed", null);
            }
        }

        /* JADX INFO: renamed from: q3.k$a$b */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/k$a$b;", "Lq3/k$a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends a {

            /* JADX INFO: renamed from: b */
            public static final b f19710b = new b();

            public b() {
                super("There is no Timeline", null);
            }
        }

        /* JADX INFO: renamed from: q3.k$a$c */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Lq3/k$a$c;", "Lq3/k$a;", "Lq3/n;", "timelinePoint", "<init>", "(Lq3/n;)V", "b", "Lq3/n;", "getTimelinePoint", "()Lq3/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c extends a {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final TimelinePoint timelinePoint;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(TimelinePoint timelinePoint) {
                super("The migration is passed successfully, the actual Timeline point ID: " + timelinePoint.getId(), null);
                Intrinsics.m19859f(timelinePoint, "timelinePoint");
                this.timelinePoint = timelinePoint;
            }
        }

        /* JADX INFO: renamed from: q3.k$a$d */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/k$a$d;", "Lq3/k$a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d extends a {

            /* JADX INFO: renamed from: b */
            public static final d f19712b = new d();

            public d() {
                super("Timeline is actual", null);
            }
        }

        /* JADX INFO: renamed from: q3.k$a$e */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/k$a$e;", "Lq3/k$a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class e extends a {

            /* JADX INFO: renamed from: b */
            public static final e f19713b = new e();

            public e() {
                super("Timeline point is not found", null);
            }
        }

        public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public a(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: renamed from: q3.k$b */
    /* JADX INFO: compiled from: MigrationState.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, m19802d2 = {"Lq3/k$b;", "Lq3/k;", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "b", "Lq3/k$b$a;", "Lq3/k$b$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class b extends MigrationState {

        /* JADX INFO: renamed from: q3.k$b$a */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m19802d2 = {"Lq3/k$b$a;", "Lq3/k$b;", "Lq3/n;", "point", "", "passed", "total", "<init>", "(Lq3/n;II)V", "b", "Lq3/n;", "getPoint", "()Lq3/n;", "c", "I", "getPassed", "()I", DateTokenConverter.CONVERTER_KEY, "getTotal", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends b {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final TimelinePoint point;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final int passed;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final int total;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelinePoint point, int i9, int i10) {
                super("Migration is in progress: passing the point #" + point.getId() + ", " + i9 + " of " + i10 + " done", null);
                Intrinsics.m19859f(point, "point");
                this.point = point;
                this.passed = i9;
                this.total = i10;
            }
        }

        /* JADX INFO: renamed from: q3.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/k$b$b;", "Lq3/k$b;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7869b extends b {

            /* JADX INFO: renamed from: b */
            public static final C7869b f19717b = new C7869b();

            public C7869b() {
                super("Migration is in progress: the lock is not ours yet", null);
            }
        }

        public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public b(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: renamed from: q3.k$c */
    /* JADX INFO: compiled from: MigrationState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/k$c;", "Lq3/k;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends MigrationState {

        /* JADX INFO: renamed from: b */
        public static final c f19718b = new c();

        public c() {
            super("Migration is required and has not started yet", null);
        }
    }

    public /* synthetic */ MigrationState(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    public MigrationState(String str) {
        this.explanation = str;
    }
}
