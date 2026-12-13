package p189S8;

import p179R8.Channel7;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: S8.i, reason: use source file name */
/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a1\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m34209d2 = {"T", "LS8/f;", "LR8/t;", "channel", "Le7/E;", "b", "(LS8/f;LR8/t;Lj7/d;)Ljava/lang/Object;", "", "consume", "c", "(LS8/f;LR8/t;ZLj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Channels {

    /* JADX INFO: renamed from: S8.i$a */
    /* JADX INFO: compiled from: Channels.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m34386f = "Channels.kt", m34387l = {36, 37}, m34388m = "emitAllImpl$FlowKt__ChannelsKt")
    public static final class a<T> extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f9573e;

        /* JADX INFO: renamed from: i */
        public Object f9574i;

        /* JADX INFO: renamed from: j */
        public Object f9575j;

        /* JADX INFO: renamed from: k */
        public boolean f9576k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f9577l;

        /* JADX INFO: renamed from: m */
        public int f9578m;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f9577l = obj;
            this.f9578m |= Integer.MIN_VALUE;
            return Channels.m11048c(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m11047b(FlowCollector<? super T> flowCollector, Channel7<? extends T> channel7, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11048c = m11048c(flowCollector, channel7, true, continuation);
        return objM11048c == Intrinsics2.m33856d() ? objM11048c : Unit.f31232a;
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
    public static final <T> java.lang.Object m11048c(p189S8.FlowCollector<? super T> r6, p179R8.Channel7<? extends T> r7, boolean r8, p378j7.Continuation<? super p323e7.Unit> r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof p189S8.Channels.a
            if (r0 == 0) goto L13
            r0 = r9
            S8.i$a r0 = (p189S8.Channels.a) r0
            int r1 = r0.f9578m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9578m = r1
            goto L18
        L13:
            S8.i$a r0 = new S8.i$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f9577l
            java.lang.Object r1 = p389k7.C9271b.m33852d()
            int r2 = r0.f9578m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f9576k
            java.lang.Object r6 = r0.f9575j
            R8.f r6 = (p179R8.Channel2) r6
            java.lang.Object r7 = r0.f9574i
            R8.t r7 = (p179R8.Channel7) r7
            java.lang.Object r2 = r0.f9573e
            S8.f r2 = (p189S8.FlowCollector) r2
            p323e7.Result3.m27673b(r9)     // Catch: java.lang.Throwable -> L3c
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
            boolean r8 = r0.f9576k
            java.lang.Object r6 = r0.f9575j
            R8.f r6 = (p179R8.Channel2) r6
            java.lang.Object r7 = r0.f9574i
            R8.t r7 = (p179R8.Channel7) r7
            java.lang.Object r2 = r0.f9573e
            S8.f r2 = (p189S8.FlowCollector) r2
            p323e7.Result3.m27673b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            p323e7.Result3.m27673b(r9)
            p189S8.C2018g.m11041f(r6)
            R8.f r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f9573e = r6     // Catch: java.lang.Throwable -> L3c
            r0.f9574i = r7     // Catch: java.lang.Throwable -> L3c
            r0.f9575j = r9     // Catch: java.lang.Throwable -> L3c
            r0.f9576k = r8     // Catch: java.lang.Throwable -> L3c
            r0.f9578m = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.mo10462a(r0)     // Catch: java.lang.Throwable -> L3c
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
            r0.f9573e = r2     // Catch: java.lang.Throwable -> L3c
            r0.f9574i = r7     // Catch: java.lang.Throwable -> L3c
            r0.f9575j = r6     // Catch: java.lang.Throwable -> L3c
            r0.f9576k = r8     // Catch: java.lang.Throwable -> L3c
            r0.f9578m = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            p179R8.C1914k.m10533a(r7, r6)
        L9a:
            e7.E r6 = p323e7.Unit.f31232a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            p179R8.C1914k.m10533a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p189S8.Channels.m11048c(S8.f, R8.t, boolean, j7.d):java.lang.Object");
    }
}
