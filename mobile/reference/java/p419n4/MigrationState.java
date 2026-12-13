package p419n4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n4.k, reason: use source file name */
/* JADX INFO: compiled from: MigrationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m34209d2 = {"Ln4/k;", "", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", "Ln4/k$a;", "Ln4/k$b;", "Ln4/k$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class MigrationState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String explanation;

    /* JADX INFO: renamed from: n4.k$a */
    /* JADX INFO: compiled from: MigrationState.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"Ln4/k$a;", "Ln4/k;", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Ln4/k$a$a;", "Ln4/k$a$b;", "Ln4/k$a$c;", "Ln4/k$a$d;", "Ln4/k$a$e;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a extends MigrationState {

        /* JADX INFO: renamed from: n4.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/k$a$a;", "Ln4/k$a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11616a extends a {

            /* JADX INFO: renamed from: b */
            public static final C11616a f37611b = new C11616a();

            public C11616a() {
                super("The migration is failed", null);
            }
        }

        /* JADX INFO: renamed from: n4.k$a$b */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/k$a$b;", "Ln4/k$a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends a {

            /* JADX INFO: renamed from: b */
            public static final b f37612b = new b();

            public b() {
                super("There is no Timeline", null);
            }
        }

        /* JADX INFO: renamed from: n4.k$a$c */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Ln4/k$a$c;", "Ln4/k$a;", "Ln4/n;", "timelinePoint", "<init>", "(Ln4/n;)V", "b", "Ln4/n;", "getTimelinePoint", "()Ln4/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends a {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final TimelinePoint timelinePoint;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(TimelinePoint timelinePoint) {
                super("The migration is passed successfully, the actual Timeline point ID: " + timelinePoint.getId(), null);
                Intrinsics3.m34267g(timelinePoint, "timelinePoint");
                this.timelinePoint = timelinePoint;
            }
        }

        /* JADX INFO: renamed from: n4.k$a$d */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/k$a$d;", "Ln4/k$a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends a {

            /* JADX INFO: renamed from: b */
            public static final d f37614b = new d();

            public d() {
                super("Timeline is actual", null);
            }
        }

        /* JADX INFO: renamed from: n4.k$a$e */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/k$a$e;", "Ln4/k$a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends a {

            /* JADX INFO: renamed from: b */
            public static final e f37615b = new e();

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

    /* JADX INFO: renamed from: n4.k$b */
    /* JADX INFO: compiled from: MigrationState.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, m34209d2 = {"Ln4/k$b;", "Ln4/k;", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "b", "Ln4/k$b$a;", "Ln4/k$b$b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b extends MigrationState {

        /* JADX INFO: renamed from: n4.k$b$a */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m34209d2 = {"Ln4/k$b$a;", "Ln4/k$b;", "Ln4/n;", "point", "", "passed", "total", "<init>", "(Ln4/n;II)V", "b", "Ln4/n;", "getPoint", "()Ln4/n;", "c", "I", "getPassed", "()I", DateTokenConverter.CONVERTER_KEY, "getTotal", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends b {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final TimelinePoint point;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final int passed;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final int total;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelinePoint point, int i10, int i11) {
                super("Migration is in progress: passing the point #" + point.getId() + ", " + i10 + " of " + i11 + " done", null);
                Intrinsics3.m34267g(point, "point");
                this.point = point;
                this.passed = i10;
                this.total = i11;
            }
        }

        /* JADX INFO: renamed from: n4.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MigrationState.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/k$b$b;", "Ln4/k$b;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11617b extends b {

            /* JADX INFO: renamed from: b */
            public static final C11617b f37619b = new C11617b();

            public C11617b() {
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

    /* JADX INFO: renamed from: n4.k$c */
    /* JADX INFO: compiled from: MigrationState.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/k$c;", "Ln4/k;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends MigrationState {

        /* JADX INFO: renamed from: b */
        public static final c f37620b = new c();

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
