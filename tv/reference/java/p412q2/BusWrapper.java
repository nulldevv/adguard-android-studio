package p412q2;

import androidx.annotation.CallSuper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p366l6.PublishSubject;
import p366l6.ReplaySubject;
import p366l6.Subject;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q2.b, reason: use source file name */
/* JADX INFO: compiled from: BusWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\f\u0010\bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR0\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u0016\u0010\u001f¨\u0006!"}, m19802d2 = {"Lq2/b;", "", "Lq2/a;", "type", "<init>", "(Lq2/a;)V", "Lm6/E;", "e", "()V", "", "a", "()Z", "f", "busType", "Ll6/c;", "c", "(Lq2/a;)Ll6/c;", "Lq2/a;", "getType", "()Lq2/a;", "Lq2/e;", "value", "b", "Lq2/e;", DateTokenConverter.CONVERTER_KEY, "()Lq2/e;", "g", "(Lq2/e;)V", "state", "<set-?>", "Ll6/c;", "()Ll6/c;", "bus", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class BusWrapper {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f19639e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BusWrapper.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BusType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public State4 state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Subject<Object> bus;

    /* JADX INFO: renamed from: q2.b$b */
    /* JADX INFO: compiled from: BusWrapper.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19643a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f19644b;

        static {
            int[] iArr = new int[State4.values().length];
            try {
                iArr[State4.Initialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State4.InProcess.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State4.Finished.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19643a = iArr;
            int[] iArr2 = new int[BusType.values().length];
            try {
                iArr2[BusType.WithReceivedAllEvents.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[BusType.WithReceivedLastEvent.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[BusType.Default.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f19644b = iArr2;
        }
    }

    public BusWrapper(BusType type) {
        Intrinsics.m19859f(type, "type");
        this.type = type;
        this.state = State4.Initialized;
        this.bus = m23335c(type);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m23333a() {
        boolean z9;
        synchronized (this) {
            try {
                int i9 = b.f19643a[m23336d().ordinal()];
                z9 = true;
                if (i9 != 1) {
                    if (i9 != 2 && i9 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f19639e.warn("Can't capture the bus wrapper to post, current state: " + m23336d());
                    z9 = false;
                } else {
                    m23339g(State4.InProcess);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public final Subject<Object> m23334b() {
        return this.bus;
    }

    /* JADX INFO: renamed from: c */
    public final Subject<Object> m23335c(BusType busType) {
        int i9 = b.f19644b[busType.ordinal()];
        if (i9 == 1) {
            ReplaySubject replaySubjectM20040l = ReplaySubject.m20040l();
            Intrinsics.m19858e(replaySubjectM20040l, "create(...)");
            return replaySubjectM20040l;
        }
        if (i9 == 2) {
            ReplaySubject replaySubjectM20041m = ReplaySubject.m20041m(2);
            Intrinsics.m19858e(replaySubjectM20041m, "createWithSize(...)");
            return replaySubjectM20041m;
        }
        if (i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        PublishSubject publishSubjectM20033l = PublishSubject.m20033l();
        Intrinsics.m19858e(publishSubjectM20033l, "create(...)");
        return publishSubjectM20033l;
    }

    /* JADX INFO: renamed from: d */
    public final State4 m23336d() {
        State4 state4;
        synchronized (this) {
            state4 = this.state;
        }
        return state4;
    }

    /* JADX INFO: renamed from: e */
    public final void m23337e() {
        synchronized (this) {
            m23338f();
            Unit unit = Unit.f18551a;
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: f */
    public void m23338f() {
        this.bus = m23335c(this.type);
        m23339g(State4.Initialized);
    }

    /* JADX INFO: renamed from: g */
    public final void m23339g(State4 value) {
        Intrinsics.m19859f(value, "value");
        synchronized (this) {
            this.state = value;
            Unit unit = Unit.f18551a;
        }
    }
}
