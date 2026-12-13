package p243a8;

import p233Z7.Channel7;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.i, reason: use source file name */
/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a1\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m19802d2 = {"T", "La8/f;", "LZ7/t;", "channel", "Lm6/E;", "b", "(La8/f;LZ7/t;Lr6/d;)Ljava/lang/Object;", "", "consume", "c", "(La8/f;LZ7/t;ZLr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Channels {

    /* JADX INFO: renamed from: a8.i$a */
    /* JADX INFO: compiled from: Channels.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m24785f = "Channels.kt", m24786l = {36, 37}, m24787m = "emitAllImpl$FlowKt__ChannelsKt")
    public static final class a<T> extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f7137e;

        /* JADX INFO: renamed from: i */
        public Object f7138i;

        /* JADX INFO: renamed from: j */
        public Object f7139j;

        /* JADX INFO: renamed from: k */
        public boolean f7140k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f7141l;

        /* JADX INFO: renamed from: m */
        public int f7142m;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f7141l = obj;
            this.f7142m |= Integer.MIN_VALUE;
            return Channels.m8919c(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m8918b(FlowCollector<? super T> flowCollector, Channel7<? extends T> channel7, Continuation<? super Unit> continuation) throws Throwable {
        Object objM8919c = m8919c(flowCollector, channel7, true, continuation);
        return objM8919c == Intrinsics3.m23916d() ? objM8919c : Unit.f18551a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public static final <T> java.lang.Object m8919c(p243a8.FlowCollector<? super T> r6, p233Z7.Channel7<? extends T> r7, boolean r8, p426r6.Continuation<? super p376m6.Unit> r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof p243a8.Channels.a
            if (r0 == 0) goto L13
            r0 = r9
            a8.i$a r0 = (p243a8.Channels.a) r0
            int r1 = r0.f7142m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7142m = r1
            goto L18
        L13:
            a8.i$a r0 = new a8.i$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f7141l
            java.lang.Object r1 = p436s6.C7078b.m23912d()
            int r2 = r0.f7142m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f7140k
            java.lang.Object r6 = r0.f7139j
            Z7.f r6 = (p233Z7.Channel2) r6
            java.lang.Object r7 = r0.f7138i
            Z7.t r7 = (p233Z7.Channel7) r7
            java.lang.Object r2 = r0.f7137e
            a8.f r2 = (p243a8.FlowCollector) r2
            p376m6.Result3.m21617b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f7140k
            java.lang.Object r6 = r0.f7139j
            Z7.f r6 = (p233Z7.Channel2) r6
            java.lang.Object r7 = r0.f7138i
            Z7.t r7 = (p233Z7.Channel7) r7
            java.lang.Object r2 = r0.f7137e
            a8.f r2 = (p243a8.FlowCollector) r2
            p376m6.Result3.m21617b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            p376m6.Result3.m21617b(r9)
            p243a8.C2057g.m8912f(r6)
            Z7.f r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f7137e = r6     // Catch: java.lang.Throwable -> L3c
            r0.f7138i = r7     // Catch: java.lang.Throwable -> L3c
            r0.f7139j = r9     // Catch: java.lang.Throwable -> L3c
            r0.f7140k = r8     // Catch: java.lang.Throwable -> L3c
            r0.f7142m = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.mo8575a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            return r1
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f7137e = r2     // Catch: java.lang.Throwable -> L3c
            r0.f7138i = r7     // Catch: java.lang.Throwable -> L3c
            r0.f7139j = r6     // Catch: java.lang.Throwable -> L3c
            r0.f7140k = r8     // Catch: java.lang.Throwable -> L3c
            r0.f7142m = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            p233Z7.C1978k.m8646a(r7, r6)
        L9a:
            m6.E r6 = p376m6.Unit.f18551a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            p233Z7.C1978k.m8646a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p243a8.Channels.m8919c(a8.f, Z7.t, boolean, r6.d):java.lang.Object");
    }
}
