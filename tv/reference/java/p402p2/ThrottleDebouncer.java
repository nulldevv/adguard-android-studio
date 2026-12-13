package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.C6618b;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: p2.N, reason: use source file name */
/* JADX INFO: compiled from: ThrottleDebouncer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0003$/1B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010 J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010\u0017J\u0011\u0010%\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0018\u0010=\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, m19802d2 = {"Lp2/N;", "", "Lp2/O;", "executor", "", "throttleMillis", "debounceMillis", "<init>", "(Lp2/O;JJ)V", "Lkotlin/Function0;", "Lm6/E;", "block", "s", "(LB6/a;)V", "Lp2/N$a;", "change", IntegerTokenConverter.CONVERTER_KEY, "(Lp2/N$a;)V", "Lp2/N$c;", "launch", "", "failure", "o", "(Lp2/N$c;Ljava/lang/Throwable;)V", "Lp2/N$b;", "deadline", "", "debounce", "j", "(Lp2/N$b;Z)V", "m", "r", "(Lp2/N$c;)V", "q", "(Lp2/N$c;LB6/a;)V", "h", "a", "n", "()Lp2/N$b;", "Lp2/G;", "l", "()Lp2/G;", "p", "()V", "k", "()Lp2/N$c;", "Lp2/O;", "b", "J", "c", "Lp2/v;", DateTokenConverter.CONVERTER_KEY, "Lp2/v;", "lock", "e", "Lp2/N$b;", "window", "f", "pending", "g", "Lp2/N$c;", "flight", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ThrottleDebouncer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WorkExecutor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long throttleMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long debounceMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final C6881v lock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public b window;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public b pending;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public c flight;

    /* JADX INFO: renamed from: p2.N$a */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"Lp2/N$a;", "", "Lp2/G;", "cancelled", "Lp2/N$b;", "timer", "", "debounce", "Lp2/N$c;", "launch", "<init>", "(Lp2/G;Lp2/N$b;ZLp2/N$c;)V", "a", "Lp2/G;", "()Lp2/G;", "b", "Lp2/N$b;", DateTokenConverter.CONVERTER_KEY, "()Lp2/N$b;", "c", "Z", "()Z", "Lp2/N$c;", "()Lp2/N$c;", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ScheduledWork cancelled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b timer;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean debounce;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final c launch;

        public a() {
            this(null, null, false, null, 15, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ScheduledWork getCancelled() {
            return this.cancelled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDebounce() {
            return this.debounce;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getLaunch() {
            return this.launch;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final b getTimer() {
            return this.timer;
        }

        public a(ScheduledWork scheduledWork, b bVar, boolean z9, c cVar) {
            this.cancelled = scheduledWork;
            this.timer = bVar;
            this.debounce = z9;
            this.launch = cVar;
        }

        public /* synthetic */ a(ScheduledWork scheduledWork, b bVar, boolean z9, c cVar, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? null : scheduledWork, (i9 & 2) != 0 ? null : bVar, (i9 & 4) != 0 ? false : z9, (i9 & 8) != 0 ? null : cVar);
        }
    }

    /* JADX INFO: renamed from: p2.N$b */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u0006R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\f\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lp2/N$b;", "", "Lkotlin/Function0;", "Lm6/E;", "block", "<init>", "(LB6/a;)V", "a", "LB6/a;", "()LB6/a;", DateTokenConverter.CONVERTER_KEY, "Lp2/G;", "b", "Lp2/G;", "c", "()Lp2/G;", "f", "(Lp2/G;)V", "handle", "", "Z", "()Z", "e", "(Z)V", "due", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public InterfaceC0107a<Unit> block;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public ScheduledWork handle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean due;

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0107a<Unit> m22998a() {
            return this.block;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDue() {
            return this.due;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ScheduledWork getHandle() {
            return this.handle;
        }

        /* JADX INFO: renamed from: d */
        public final void m23001d(InterfaceC0107a<Unit> interfaceC0107a) {
            this.block = interfaceC0107a;
        }

        /* JADX INFO: renamed from: e */
        public final void m23002e(boolean z9) {
            this.due = z9;
        }

        /* JADX INFO: renamed from: f */
        public final void m23003f(ScheduledWork scheduledWork) {
            this.handle = scheduledWork;
        }

        public b(InterfaceC0107a<Unit> interfaceC0107a) {
            this.block = interfaceC0107a;
        }

        public /* synthetic */ b(InterfaceC0107a interfaceC0107a, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? null : interfaceC0107a);
        }
    }

    /* JADX INFO: renamed from: p2.N$c */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lp2/N$c;", "", "Lkotlin/Function0;", "Lm6/E;", "block", "Lp2/N$b;", "input", "window", "<init>", "(LB6/a;Lp2/N$b;Lp2/N$b;)V", "a", "LB6/a;", "()LB6/a;", "e", "(LB6/a;)V", "b", "Lp2/N$b;", "()Lp2/N$b;", "c", DateTokenConverter.CONVERTER_KEY, "", "Z", "()Z", "f", "(Z)V", "started", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public InterfaceC0107a<Unit> block;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b input;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final b window;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public boolean started;

        public c() {
            this(null, null, null, 7, null);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0107a<Unit> m23004a() {
            return this.block;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getStarted() {
            return this.started;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final b getWindow() {
            return this.window;
        }

        /* JADX INFO: renamed from: e */
        public final void m23008e(InterfaceC0107a<Unit> interfaceC0107a) {
            this.block = interfaceC0107a;
        }

        /* JADX INFO: renamed from: f */
        public final void m23009f(boolean z9) {
            this.started = z9;
        }

        public c(InterfaceC0107a<Unit> interfaceC0107a, b bVar, b bVar2) {
            this.block = interfaceC0107a;
            this.input = bVar;
            this.window = bVar2;
        }

        public /* synthetic */ c(InterfaceC0107a interfaceC0107a, b bVar, b bVar2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? null : interfaceC0107a, (i9 & 2) != 0 ? null : bVar, (i9 & 4) != 0 ? null : bVar2);
        }
    }

    /* JADX INFO: renamed from: p2.N$d */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ b f19340i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f19341j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref f19342k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b bVar, boolean z9, Ref ref) {
            super(0);
            this.f19340i = bVar;
            this.f19341j = z9;
            this.f19342k = ref;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ThrottleDebouncer throttleDebouncer = ThrottleDebouncer.this;
            Ref ref = this.f19342k;
            throttleDebouncer.lock.m23083b();
            try {
                ref.f16743e = true;
                Unit unit = Unit.f18551a;
                throttleDebouncer.lock.m23085d();
                ThrottleDebouncer.this.m22987m(this.f19340i, this.f19341j);
            } catch (Throwable th) {
                throttleDebouncer.lock.m23085d();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p2.N$e */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ c f19344i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f19345j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(c cVar, Ref ref) {
            super(0);
            this.f19344i = cVar;
            this.f19345j = ref;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ThrottleDebouncer throttleDebouncer = ThrottleDebouncer.this;
            Ref ref = this.f19345j;
            c cVar = this.f19344i;
            throttleDebouncer.lock.m23083b();
            try {
                ref.f16743e = true;
                InterfaceC0107a<Unit> interfaceC0107a = null;
                if (throttleDebouncer.flight == cVar) {
                    b input = cVar.getInput();
                    if (input == null) {
                        cVar.m23009f(true);
                        InterfaceC0107a<Unit> interfaceC0107aM23004a = cVar.m23004a();
                        cVar.m23008e(null);
                        interfaceC0107a = interfaceC0107aM23004a;
                    } else if (throttleDebouncer.pending == input && input.getDue()) {
                        throttleDebouncer.pending = null;
                        cVar.m23008e(input.m22998a());
                        input.m23001d(null);
                        cVar.m23009f(true);
                        InterfaceC0107a<Unit> interfaceC0107aM23004a2 = cVar.m23004a();
                        cVar.m23008e(null);
                        interfaceC0107a = interfaceC0107aM23004a2;
                    }
                }
                throttleDebouncer.lock.m23085d();
                if (interfaceC0107a == null) {
                    return;
                }
                ThrottleDebouncer.this.m22991q(this.f19344i, interfaceC0107a);
            } catch (Throwable th) {
                throttleDebouncer.lock.m23085d();
                throw th;
            }
        }
    }

    public ThrottleDebouncer(WorkExecutor executor, long j9, long j10) {
        Intrinsics.m19859f(executor, "executor");
        this.executor = executor;
        this.throttleMillis = j9;
        this.debounceMillis = j10;
        this.lock = new C6881v();
        if (j9 < 0) {
            throw new IllegalArgumentException(("The throttle cannot be negative: " + j9 + " ms").toString());
        }
        if (j10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("The debounce cannot be negative: " + j10 + " ms").toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m22981a(c launch, Throwable failure) {
        this.lock.m23083b();
        try {
            a aVar = null;
            aVar = null;
            ScheduledWork scheduledWork = null;
            if (this.flight == launch && !launch.getStarted()) {
                this.flight = null;
                launch.m23008e(null);
                if (launch.getInput() != null && this.pending == launch.getInput()) {
                    m22986l();
                }
                if (this.window == launch.getWindow()) {
                    b bVar = this.window;
                    ScheduledWork handle = bVar != null ? bVar.getHandle() : null;
                    this.window = null;
                    scheduledWork = handle;
                }
                aVar = new a(scheduledWork, null, false, m22985k(), 6, null);
            }
            this.lock.m23085d();
            if (aVar == null) {
                return;
            }
            try {
                m22983i(aVar);
            } catch (Throwable th) {
                if (th != failure) {
                    C6618b.m21597a(failure, th);
                }
            }
        } catch (Throwable th2) {
            this.lock.m23085d();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m22982h(c launch) {
        b bVar;
        this.lock.m23083b();
        try {
            this.flight = null;
            a aVar = new a((launch.getInput() == null || (bVar = this.window) == null) ? null : bVar.getHandle(), launch.getInput() != null ? m22988n() : null, false, m22985k(), 4, null);
            this.lock.m23085d();
            m22983i(aVar);
        } catch (Throwable th) {
            this.lock.m23085d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m22983i(a change) {
        ScheduledWork cancelled = change.getCancelled();
        if (cancelled != null) {
            cancelled.cancel();
        }
        try {
            b timer = change.getTimer();
            if (timer != null) {
                m22984j(timer, change.getDebounce());
            }
            c launch = change.getLaunch();
            if (launch != null) {
                m22992r(launch);
            }
        } catch (Throwable th) {
            c launch2 = change.getLaunch();
            if (launch2 != null) {
                m22989o(launch2, th);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m22984j(b deadline, boolean debounce) {
        Ref ref = new Ref();
        try {
            ScheduledWork scheduledWorkMo22950d = this.executor.mo22950d(debounce ? this.debounceMillis : this.throttleMillis, new d(deadline, debounce, ref));
            this.lock.m23083b();
            boolean z9 = false;
            try {
                if (debounce) {
                    if (this.pending == deadline && !deadline.getDue()) {
                        z9 = true;
                    }
                } else if (this.window == deadline) {
                    z9 = true;
                }
                if (z9) {
                    deadline.m23003f(scheduledWorkMo22950d);
                }
                this.lock.m23085d();
                if (z9) {
                    return;
                }
                scheduledWorkMo22950d.cancel();
            } catch (Throwable th) {
                this.lock.m23085d();
                throw th;
            }
        } catch (Throwable th2) {
            this.lock.m23083b();
            try {
                if (!ref.f16743e) {
                    if (debounce && this.pending == deadline) {
                        m22986l();
                    }
                    if (!debounce && this.window == deadline) {
                        this.window = null;
                    }
                }
                Unit unit = Unit.f18551a;
                throw th2;
            } finally {
                this.lock.m23085d();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final c m22985k() {
        b bVar = this.pending;
        if (bVar == null || this.flight != null || !bVar.getDue()) {
            return null;
        }
        c cVar = new c(null, bVar, null, 5, null);
        this.flight = cVar;
        return cVar;
    }

    /* JADX INFO: renamed from: l */
    public final ScheduledWork m22986l() {
        b bVar = this.pending;
        if (bVar == null) {
            return null;
        }
        this.pending = null;
        bVar.m23001d(null);
        ScheduledWork handle = bVar.getHandle();
        bVar.m23003f(null);
        return handle;
    }

    /* JADX INFO: renamed from: m */
    public final void m22987m(b deadline, boolean debounce) {
        this.lock.m23083b();
        c cVarM22985k = null;
        try {
            if (debounce) {
                if (this.pending == deadline) {
                    deadline.m23003f(null);
                    deadline.m23002e(true);
                    cVarM22985k = m22985k();
                }
            } else if (this.window == deadline) {
                deadline.m23003f(null);
                this.window = null;
            }
            this.lock.m23085d();
            if (cVarM22985k != null) {
                m22992r(cVarM22985k);
            }
        } catch (Throwable th) {
            this.lock.m23085d();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final b m22988n() {
        b bVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (this.throttleMillis != 0) {
            bVar = new b(objArr2 == true ? 1 : 0, 1, objArr == true ? 1 : 0);
        }
        this.window = bVar;
        return bVar;
    }

    /* JADX INFO: renamed from: o */
    public final void m22989o(c launch, Throwable failure) {
        if (launch.getInput() == null) {
            m22981a(launch, failure);
            return;
        }
        try {
            m22992r(launch);
        } catch (Throwable th) {
            if (th != failure) {
                C6618b.m21597a(failure, th);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m22990p() {
        c cVar = this.flight;
        if (cVar == null || cVar.getInput() == null || cVar.getStarted()) {
            return;
        }
        this.flight = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m22991q(c launch, InterfaceC0107a<Unit> block) {
        try {
            block.invoke();
            m22982h(launch);
        } catch (Throwable th) {
            try {
                m22982h(launch);
            } catch (Throwable th2) {
                if (th2 != th) {
                    C6618b.m21597a(th, th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m22992r(c launch) {
        Ref ref = new Ref();
        try {
            this.executor.mo22949a(new e(launch, ref));
        } catch (Throwable th) {
            this.lock.m23083b();
            try {
                boolean z9 = ref.f16743e;
                this.lock.m23085d();
                if (z9) {
                    throw th;
                }
                m22981a(launch, th);
                throw th;
            } catch (Throwable th2) {
                this.lock.m23085d();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m22993s(InterfaceC0107a<Unit> block) {
        a aVar;
        Intrinsics.m19859f(block, "block");
        this.lock.m23083b();
        try {
            if (this.flight == null && this.window == null) {
                ScheduledWork scheduledWorkM22986l = m22986l();
                b bVarM22988n = m22988n();
                c cVar = new c(block, null, bVarM22988n, 2, null);
                this.flight = cVar;
                aVar = new a(scheduledWorkM22986l, bVarM22988n, false, cVar, 4, null);
            } else {
                ScheduledWork scheduledWorkM22986l2 = m22986l();
                m22990p();
                b bVar = new b(block);
                this.pending = bVar;
                aVar = new a(scheduledWorkM22986l2, bVar, true, null, 8, null);
            }
            this.lock.m23085d();
            m22983i(aVar);
        } catch (Throwable th) {
            this.lock.m23085d();
            throw th;
        }
    }
}
