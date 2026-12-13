package p418n3;

import androidx.annotation.CallSuper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p312d7.PublishSubject;
import p312d7.ReplaySubject;
import p312d7.Subject;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n3.b, reason: use source file name */
/* JADX INFO: compiled from: BusWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\f\u0010\bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR0\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u0016\u0010\u001f¨\u0006!"}, m34209d2 = {"Ln3/b;", "", "Ln3/a;", "type", "<init>", "(Ln3/a;)V", "Le7/E;", "e", "()V", "", "a", "()Z", "f", "busType", "Ld7/c;", "c", "(Ln3/a;)Ld7/c;", "Ln3/a;", "getType", "()Ln3/a;", "Ln3/e;", "value", "b", "Ln3/e;", DateTokenConverter.CONVERTER_KEY, "()Ln3/e;", "g", "(Ln3/e;)V", "state", "<set-?>", "Ld7/c;", "()Ld7/c;", "bus", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class BusWrapper {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f37541e = LoggerFactory.f756a.m1215b(Reflection.m34216b(BusWrapper.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BusType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public State4 state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Subject<Object> bus;

    /* JADX INFO: renamed from: n3.b$b */
    /* JADX INFO: compiled from: BusWrapper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37545a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37546b;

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
            f37545a = iArr;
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
            f37546b = iArr2;
        }
    }

    public BusWrapper(BusType type) {
        Intrinsics3.m34267g(type, "type");
        this.type = type;
        this.state = State4.Initialized;
        this.bus = m35367c(type);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m35365a() {
        boolean z9;
        synchronized (this) {
            try {
                int i10 = b.f37545a[m35368d().ordinal()];
                z9 = true;
                if (i10 != 1) {
                    if (i10 != 2 && i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f37541e.warn("Can't capture the bus wrapper to post, current state: " + m35368d());
                    z9 = false;
                } else {
                    m35371g(State4.InProcess);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public final Subject<Object> m35366b() {
        return this.bus;
    }

    /* JADX INFO: renamed from: c */
    public final Subject<Object> m35367c(BusType busType) {
        int i10 = b.f37546b[busType.ordinal()];
        if (i10 == 1) {
            ReplaySubject replaySubjectM26427l = ReplaySubject.m26427l();
            Intrinsics3.m34266f(replaySubjectM26427l, "create(...)");
            return replaySubjectM26427l;
        }
        if (i10 == 2) {
            ReplaySubject replaySubjectM26428m = ReplaySubject.m26428m(2);
            Intrinsics3.m34266f(replaySubjectM26428m, "createWithSize(...)");
            return replaySubjectM26428m;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        PublishSubject publishSubjectM26420l = PublishSubject.m26420l();
        Intrinsics3.m34266f(publishSubjectM26420l, "create(...)");
        return publishSubjectM26420l;
    }

    /* JADX INFO: renamed from: d */
    public final State4 m35368d() {
        State4 state4;
        synchronized (this) {
            state4 = this.state;
        }
        return state4;
    }

    /* JADX INFO: renamed from: e */
    public final void m35369e() {
        synchronized (this) {
            m35370f();
            Unit unit = Unit.f31232a;
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: f */
    public void m35370f() {
        this.bus = m35367c(this.type);
        m35371g(State4.Initialized);
    }

    /* JADX INFO: renamed from: g */
    public final void m35371g(State4 value) {
        Intrinsics3.m34267g(value, "value");
        synchronized (this) {
            this.state = value;
            Unit unit = Unit.f31232a;
        }
    }
}
