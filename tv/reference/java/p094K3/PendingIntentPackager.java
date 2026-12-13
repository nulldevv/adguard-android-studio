package p094K3;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p003A2.PendingIntentExtensions;
import p016B6.InterfaceC0122p;
import p376m6.NoWhenBranchMatchedException;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K3.b, reason: use source file name */
/* JADX INFO: compiled from: PendingIntentPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00192\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"LK3/b;", "", "LK3/c;", "pendingIntentReceiver", "", "requestCode", "<init>", "(LK3/c;I)V", "Lkotlin/Function1;", "Landroid/content/Context;", "Landroid/app/PendingIntent;", "f", "()Lkotlin/jvm/functions/Function1;", "a", "LK3/c;", "b", "I", "c", DateTokenConverter.CONVERTER_KEY, "()I", "g", "(I)V", "flags", "Landroid/content/Intent;", "Landroid/content/Intent;", "e", "()Landroid/content/Intent;", "h", "(Landroid/content/Intent;)V", "intent", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class PendingIntentPackager {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f2613f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PendingIntentPackager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PendingIntentReceiver pendingIntentReceiver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int requestCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int flags;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Intent intent;

    /* JADX INFO: renamed from: K3.b$b */
    /* JADX INFO: compiled from: PendingIntentPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/app/PendingIntent;", "a", "(Landroid/content/Context;)Landroid/app/PendingIntent;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Context, PendingIntent> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f2619i;

        /* JADX INFO: renamed from: K3.b$b$a */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2620a;

            static {
                int[] iArr = new int[PendingIntentReceiver.values().length];
                try {
                    iArr[PendingIntentReceiver.Activity.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PendingIntentReceiver.BroadcastReceiver.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PendingIntentReceiver.Service.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2620a = iArr;
            }
        }

        /* JADX INFO: renamed from: K3.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7691b extends FunctionReferenceImpl implements InterfaceC0122p<Context, Integer, Intent, Integer, PendingIntent> {

            /* JADX INFO: renamed from: e */
            public static final C7691b f2621e = new C7691b();

            public C7691b() {
                super(4, PendingIntent.class, "getActivity", "getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;", 0);
            }

            @Override // p016B6.InterfaceC0122p
            public /* bridge */ /* synthetic */ PendingIntent invoke(Context context, Integer num, Intent intent, Integer num2) {
                return m3321t(context, num.intValue(), intent, num2.intValue());
            }

            /* JADX INFO: renamed from: t */
            public final PendingIntent m3321t(Context context, int i9, Intent intent, int i10) {
                return PendingIntent.getActivity(context, i9, intent, i10);
            }
        }

        /* JADX INFO: renamed from: K3.b$b$c */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC0122p<Context, Integer, Intent, Integer, PendingIntent> {

            /* JADX INFO: renamed from: e */
            public static final c f2622e = new c();

            public c() {
                super(4, PendingIntent.class, "getBroadcast", "getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;", 0);
            }

            @Override // p016B6.InterfaceC0122p
            public /* bridge */ /* synthetic */ PendingIntent invoke(Context context, Integer num, Intent intent, Integer num2) {
                return m3322t(context, num.intValue(), intent, num2.intValue());
            }

            /* JADX INFO: renamed from: t */
            public final PendingIntent m3322t(Context context, int i9, Intent p9, int i10) {
                Intrinsics.m19859f(p9, "p2");
                return PendingIntent.getBroadcast(context, i9, p9, i10);
            }
        }

        /* JADX INFO: renamed from: K3.b$b$d */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class d extends FunctionReferenceImpl implements InterfaceC0122p<Context, Integer, Intent, Integer, PendingIntent> {

            /* JADX INFO: renamed from: e */
            public static final d f2623e = new d();

            public d() {
                super(4, PendingIntent.class, "getService", "getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;", 0);
            }

            @Override // p016B6.InterfaceC0122p
            public /* bridge */ /* synthetic */ PendingIntent invoke(Context context, Integer num, Intent intent, Integer num2) {
                return m3323t(context, num.intValue(), intent, num2.intValue());
            }

            /* JADX INFO: renamed from: t */
            public final PendingIntent m3323t(Context context, int i9, Intent p9, int i10) {
                Intrinsics.m19859f(p9, "p2");
                return PendingIntent.getService(context, i9, p9, i10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent) {
            super(1);
            this.f2619i = intent;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PendingIntent invoke(Context context) {
            InterfaceC0122p interfaceC0122p;
            Intrinsics.m19859f(context, "context");
            int i9 = a.f2620a[PendingIntentPackager.this.pendingIntentReceiver.ordinal()];
            if (i9 == 1) {
                interfaceC0122p = C7691b.f2621e;
            } else if (i9 == 2) {
                interfaceC0122p = c.f2622e;
            } else {
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC0122p = d.f2623e;
            }
            try {
                return (PendingIntent) interfaceC0122p.invoke(context, Integer.valueOf(PendingIntentPackager.this.requestCode), this.f2619i, Integer.valueOf(PendingIntentExtensions.m102a(PendingIntentPackager.this.getFlags())));
            } catch (Throwable th) {
                PendingIntentPackager.f2613f.debug("PendingIntent count exceeded", th);
                return null;
            }
        }
    }

    public PendingIntentPackager(PendingIntentReceiver pendingIntentReceiver, int i9) {
        Intrinsics.m19859f(pendingIntentReceiver, "pendingIntentReceiver");
        this.pendingIntentReceiver = pendingIntentReceiver;
        this.requestCode = i9;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getFlags() {
        return this.flags;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Intent getIntent() {
        return this.intent;
    }

    /* JADX INFO: renamed from: f */
    public final Function1<Context, PendingIntent> m3317f() {
        Intent intent = this.intent;
        if (intent != null) {
            return new b(intent);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m3318g(int i9) {
        this.flags = i9;
    }

    /* JADX INFO: renamed from: h */
    public final void m3319h(Intent intent) {
        this.intent = intent;
    }
}
