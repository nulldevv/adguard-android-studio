package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.C8050b;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: m3.O, reason: use source file name */
/* JADX INFO: compiled from: ThrottleDebouncer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0003&02B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010\"J\u001f\u0010&\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010\u0019J\u0011\u0010'\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010\u000fJ\u0011\u0010-\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0018\u0010>\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, m34209d2 = {"Lm3/O;", "", "Lm3/P;", "executor", "", "throttleMillis", "debounceMillis", "<init>", "(Lm3/P;JJ)V", "Lkotlin/Function0;", "Le7/E;", "block", "t", "(Lt7/a;)V", "k", "()V", "Lm3/O$a;", "change", IntegerTokenConverter.CONVERTER_KEY, "(Lm3/O$a;)V", "Lm3/O$c;", "launch", "", "failure", "p", "(Lm3/O$c;Ljava/lang/Throwable;)V", "Lm3/O$b;", "deadline", "", "debounce", "j", "(Lm3/O$b;Z)V", "n", "s", "(Lm3/O$c;)V", "r", "(Lm3/O$c;Lt7/a;)V", "h", "a", "o", "()Lm3/O$b;", "Lm3/H;", "m", "()Lm3/H;", "q", "l", "()Lm3/O$c;", "Lm3/P;", "b", "J", "c", "Lm3/w;", DateTokenConverter.CONVERTER_KEY, "Lm3/w;", "lock", "e", "Lm3/O$b;", "window", "f", "pending", "g", "Lm3/O$c;", "flight", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ThrottleDebouncer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WorkExecutor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long throttleMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long debounceMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final C9603w lock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public b window;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public b pending;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public c flight;

    /* JADX INFO: renamed from: m3.O$a */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lm3/O$a;", "", "Lm3/H;", "cancelled", "Lm3/O$b;", "timer", "", "debounce", "Lm3/O$c;", "launch", "<init>", "(Lm3/H;Lm3/O$b;ZLm3/O$c;)V", "a", "Lm3/H;", "()Lm3/H;", "b", "Lm3/O$b;", DateTokenConverter.CONVERTER_KEY, "()Lm3/O$b;", "c", "Z", "()Z", "Lm3/O$c;", "()Lm3/O$c;", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ a(ScheduledWork scheduledWork, b bVar, boolean z9, c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : scheduledWork, (i10 & 2) != 0 ? null : bVar, (i10 & 4) != 0 ? false : z9, (i10 & 8) != 0 ? null : cVar);
        }
    }

    /* JADX INFO: renamed from: m3.O$b */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u0006R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\f\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lm3/O$b;", "", "Lkotlin/Function0;", "Le7/E;", "block", "<init>", "(Lt7/a;)V", "a", "Lt7/a;", "()Lt7/a;", DateTokenConverter.CONVERTER_KEY, "Lm3/H;", "b", "Lm3/H;", "c", "()Lm3/H;", "f", "(Lm3/H;)V", "handle", "", "Z", "()Z", "e", "(Z)V", "due", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public InterfaceC10177a<Unit> block;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public ScheduledWork handle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean due;

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC10177a<Unit> m34980a() {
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
        public final void m34983d(InterfaceC10177a<Unit> interfaceC10177a) {
            this.block = interfaceC10177a;
        }

        /* JADX INFO: renamed from: e */
        public final void m34984e(boolean z9) {
            this.due = z9;
        }

        /* JADX INFO: renamed from: f */
        public final void m34985f(ScheduledWork scheduledWork) {
            this.handle = scheduledWork;
        }

        public b(InterfaceC10177a<Unit> interfaceC10177a) {
            this.block = interfaceC10177a;
        }

        public /* synthetic */ b(InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : interfaceC10177a);
        }
    }

    /* JADX INFO: renamed from: m3.O$c */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Lm3/O$c;", "", "Lkotlin/Function0;", "Le7/E;", "block", "Lm3/O$b;", "input", "window", "<init>", "(Lt7/a;Lm3/O$b;Lm3/O$b;)V", "a", "Lt7/a;", "()Lt7/a;", "e", "(Lt7/a;)V", "b", "Lm3/O$b;", "()Lm3/O$b;", "c", DateTokenConverter.CONVERTER_KEY, "", "Z", "()Z", "f", "(Z)V", "started", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public InterfaceC10177a<Unit> block;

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
        public final InterfaceC10177a<Unit> m34986a() {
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
        public final void m34990e(InterfaceC10177a<Unit> interfaceC10177a) {
            this.block = interfaceC10177a;
        }

        /* JADX INFO: renamed from: f */
        public final void m34991f(boolean z9) {
            this.started = z9;
        }

        public c(InterfaceC10177a<Unit> interfaceC10177a, b bVar, b bVar2) {
            this.block = interfaceC10177a;
            this.input = bVar;
            this.window = bVar2;
        }

        public /* synthetic */ c(InterfaceC10177a interfaceC10177a, b bVar, b bVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : interfaceC10177a, (i10 & 2) != 0 ? null : bVar, (i10 & 4) != 0 ? null : bVar2);
        }
    }

    /* JADX INFO: renamed from: m3.O$d */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ b f37275i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f37276j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref f37277k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b bVar, boolean z9, Ref ref) {
            super(0);
            this.f37275i = bVar;
            this.f37276j = z9;
            this.f37277k = ref;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ThrottleDebouncer throttleDebouncer = ThrottleDebouncer.this;
            Ref ref = this.f37277k;
            throttleDebouncer.lock.m35066b();
            try {
                ref.f36704e = true;
                Unit unit = Unit.f31232a;
                throttleDebouncer.lock.m35068d();
                ThrottleDebouncer.this.m34969n(this.f37275i, this.f37276j);
            } catch (Throwable th) {
                throttleDebouncer.lock.m35068d();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m3.O$e */
    /* JADX INFO: compiled from: ThrottleDebouncer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ c f37279i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f37280j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(c cVar, Ref ref) {
            super(0);
            this.f37279i = cVar;
            this.f37280j = ref;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ThrottleDebouncer throttleDebouncer = ThrottleDebouncer.this;
            Ref ref = this.f37280j;
            c cVar = this.f37279i;
            throttleDebouncer.lock.m35066b();
            try {
                ref.f36704e = true;
                InterfaceC10177a<Unit> interfaceC10177a = null;
                if (throttleDebouncer.flight == cVar) {
                    b input = cVar.getInput();
                    if (input == null) {
                        cVar.m34991f(true);
                        InterfaceC10177a<Unit> interfaceC10177aM34986a = cVar.m34986a();
                        cVar.m34990e(null);
                        interfaceC10177a = interfaceC10177aM34986a;
                    } else if (throttleDebouncer.pending == input && input.getDue()) {
                        throttleDebouncer.pending = null;
                        cVar.m34990e(input.m34980a());
                        input.m34983d(null);
                        cVar.m34991f(true);
                        InterfaceC10177a<Unit> interfaceC10177aM34986a2 = cVar.m34986a();
                        cVar.m34990e(null);
                        interfaceC10177a = interfaceC10177aM34986a2;
                    }
                }
                throttleDebouncer.lock.m35068d();
                if (interfaceC10177a == null) {
                    return;
                }
                ThrottleDebouncer.this.m34973r(this.f37279i, interfaceC10177a);
            } catch (Throwable th) {
                throttleDebouncer.lock.m35068d();
                throw th;
            }
        }
    }

    public ThrottleDebouncer(WorkExecutor executor, long j10, long j11) {
        Intrinsics3.m34267g(executor, "executor");
        this.executor = executor;
        this.throttleMillis = j10;
        this.debounceMillis = j11;
        this.lock = new C9603w();
        if (j10 < 0) {
            throw new IllegalArgumentException(("The throttle cannot be negative: " + j10 + " ms").toString());
        }
        if (j11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("The debounce cannot be negative: " + j11 + " ms").toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m34962a(c launch, Throwable failure) {
        this.lock.m35066b();
        try {
            a aVar = null;
            aVar = null;
            ScheduledWork scheduledWork = null;
            if (this.flight == launch && !launch.getStarted()) {
                this.flight = null;
                launch.m34990e(null);
                if (launch.getInput() != null && this.pending == launch.getInput()) {
                    m34968m();
                }
                if (this.window == launch.getWindow()) {
                    b bVar = this.window;
                    ScheduledWork handle = bVar != null ? bVar.getHandle() : null;
                    this.window = null;
                    scheduledWork = handle;
                }
                aVar = new a(scheduledWork, null, false, m34967l(), 6, null);
            }
            this.lock.m35068d();
            if (aVar == null) {
                return;
            }
            try {
                m34964i(aVar);
            } catch (Throwable th) {
                if (th != failure) {
                    C8050b.m27653a(failure, th);
                }
            }
        } catch (Throwable th2) {
            this.lock.m35068d();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m34963h(c launch) {
        b bVar;
        this.lock.m35066b();
        try {
            this.flight = null;
            a aVar = new a((launch.getInput() == null || (bVar = this.window) == null) ? null : bVar.getHandle(), launch.getInput() != null ? m34970o() : null, false, m34967l(), 4, null);
            this.lock.m35068d();
            m34964i(aVar);
        } catch (Throwable th) {
            this.lock.m35068d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m34964i(a change) {
        ScheduledWork cancelled = change.getCancelled();
        if (cancelled != null) {
            cancelled.cancel();
        }
        try {
            b timer = change.getTimer();
            if (timer != null) {
                m34965j(timer, change.getDebounce());
            }
            c launch = change.getLaunch();
            if (launch != null) {
                m34974s(launch);
            }
        } catch (Throwable th) {
            c launch2 = change.getLaunch();
            if (launch2 != null) {
                m34971p(launch2, th);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m34965j(b deadline, boolean debounce) {
        Ref ref = new Ref();
        try {
            ScheduledWork scheduledWorkMo34930a = this.executor.mo34930a(debounce ? this.debounceMillis : this.throttleMillis, new d(deadline, debounce, ref));
            this.lock.m35066b();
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
                    deadline.m34985f(scheduledWorkMo34930a);
                }
                this.lock.m35068d();
                if (z9) {
                    return;
                }
                scheduledWorkMo34930a.cancel();
            } catch (Throwable th) {
                this.lock.m35068d();
                throw th;
            }
        } catch (Throwable th2) {
            this.lock.m35066b();
            try {
                if (!ref.f36704e) {
                    if (debounce && this.pending == deadline) {
                        m34968m();
                    }
                    if (!debounce && this.window == deadline) {
                        this.window = null;
                    }
                }
                Unit unit = Unit.f31232a;
                throw th2;
            } finally {
                this.lock.m35068d();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m34966k() {
        this.lock.m35066b();
        try {
            ScheduledWork scheduledWorkM34968m = m34968m();
            m34972q();
            this.lock.m35068d();
            if (scheduledWorkM34968m != null) {
                scheduledWorkM34968m.cancel();
            }
        } catch (Throwable th) {
            this.lock.m35068d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final c m34967l() {
        b bVar = this.pending;
        if (bVar == null || this.flight != null || !bVar.getDue()) {
            return null;
        }
        c cVar = new c(null, bVar, null, 5, null);
        this.flight = cVar;
        return cVar;
    }

    /* JADX INFO: renamed from: m */
    public final ScheduledWork m34968m() {
        b bVar = this.pending;
        if (bVar == null) {
            return null;
        }
        this.pending = null;
        bVar.m34983d(null);
        ScheduledWork handle = bVar.getHandle();
        bVar.m34985f(null);
        return handle;
    }

    /* JADX INFO: renamed from: n */
    public final void m34969n(b deadline, boolean debounce) {
        this.lock.m35066b();
        c cVarM34967l = null;
        try {
            if (debounce) {
                if (this.pending == deadline) {
                    deadline.m34985f(null);
                    deadline.m34984e(true);
                    cVarM34967l = m34967l();
                }
            } else if (this.window == deadline) {
                deadline.m34985f(null);
                this.window = null;
            }
            this.lock.m35068d();
            if (cVarM34967l != null) {
                m34974s(cVarM34967l);
            }
        } catch (Throwable th) {
            this.lock.m35068d();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public final b m34970o() {
        b bVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (this.throttleMillis != 0) {
            bVar = new b(objArr2 == true ? 1 : 0, 1, objArr == true ? 1 : 0);
        }
        this.window = bVar;
        return bVar;
    }

    /* JADX INFO: renamed from: p */
    public final void m34971p(c launch, Throwable failure) {
        if (launch.getInput() == null) {
            m34962a(launch, failure);
            return;
        }
        try {
            m34974s(launch);
        } catch (Throwable th) {
            if (th != failure) {
                C8050b.m27653a(failure, th);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m34972q() {
        c cVar = this.flight;
        if (cVar == null || cVar.getInput() == null || cVar.getStarted()) {
            return;
        }
        this.flight = null;
    }

    /* JADX INFO: renamed from: r */
    public final void m34973r(c launch, InterfaceC10177a<Unit> block) {
        try {
            block.invoke();
            m34963h(launch);
        } catch (Throwable th) {
            try {
                m34963h(launch);
            } catch (Throwable th2) {
                if (th2 != th) {
                    C8050b.m27653a(th, th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m34974s(c launch) {
        Ref ref = new Ref();
        try {
            this.executor.mo34931d(new e(launch, ref));
        } catch (Throwable th) {
            this.lock.m35066b();
            try {
                boolean z9 = ref.f36704e;
                this.lock.m35068d();
                if (z9) {
                    throw th;
                }
                m34962a(launch, th);
                throw th;
            } catch (Throwable th2) {
                this.lock.m35068d();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m34975t(InterfaceC10177a<Unit> block) {
        a aVar;
        Intrinsics3.m34267g(block, "block");
        this.lock.m35066b();
        try {
            if (this.flight == null && this.window == null) {
                ScheduledWork scheduledWorkM34968m = m34968m();
                b bVarM34970o = m34970o();
                c cVar = new c(block, null, bVarM34970o, 2, null);
                this.flight = cVar;
                aVar = new a(scheduledWorkM34968m, bVarM34970o, false, cVar, 4, null);
            } else {
                ScheduledWork scheduledWorkM34968m2 = m34968m();
                m34972q();
                b bVar = new b(block);
                this.pending = bVar;
                aVar = new a(scheduledWorkM34968m2, bVar, true, null, 8, null);
            }
            this.lock.m35068d();
            m34964i(aVar);
        } catch (Throwable th) {
            this.lock.m35068d();
            throw th;
        }
    }
}
