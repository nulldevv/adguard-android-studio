package p105K4;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.NoWhenBranchMatchedException;
import p488t7.InterfaceC10192p;
import p528x3.PendingIntentExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K4.b, reason: use source file name */
/* JADX INFO: compiled from: PendingIntentPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00192\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LK4/b;", "", "LK4/c;", "pendingIntentReceiver", "", "requestCode", "<init>", "(LK4/c;I)V", "Lkotlin/Function1;", "Landroid/content/Context;", "Landroid/app/PendingIntent;", "f", "()Lkotlin/jvm/functions/Function1;", "a", "LK4/c;", "b", "I", "c", DateTokenConverter.CONVERTER_KEY, "()I", "g", "(I)V", "flags", "Landroid/content/Intent;", "Landroid/content/Intent;", "e", "()Landroid/content/Intent;", "h", "(Landroid/content/Intent;)V", "intent", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PendingIntentPackager {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f6110f = LoggerFactory.f756a.m1215b(Reflection.m34216b(PendingIntentPackager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PendingIntentReceiver pendingIntentReceiver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int requestCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int flags;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Intent intent;

    /* JADX INFO: renamed from: K4.b$b */
    /* JADX INFO: compiled from: PendingIntentPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/app/PendingIntent;", "a", "(Landroid/content/Context;)Landroid/app/PendingIntent;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Context, PendingIntent> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f6116i;

        /* JADX INFO: renamed from: K4.b$b$a */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f6117a;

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
                f6117a = iArr;
            }
        }

        /* JADX INFO: renamed from: K4.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C10943b extends FunctionReferenceImpl implements InterfaceC10192p<Context, Integer, Intent, Integer, PendingIntent> {

            /* JADX INFO: renamed from: e */
            public static final C10943b f6118e = new C10943b();

            public C10943b() {
                super(4, PendingIntent.class, "getActivity", "getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final PendingIntent m7193b(Context context, int i10, Intent intent, int i11) {
                return PendingIntent.getActivity(context, i10, intent, i11);
            }

            @Override // p488t7.InterfaceC10192p
            public /* bridge */ /* synthetic */ PendingIntent invoke(Context context, Integer num, Intent intent, Integer num2) {
                return m7193b(context, num.intValue(), intent, num2.intValue());
            }
        }

        /* JADX INFO: renamed from: K4.b$b$c */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC10192p<Context, Integer, Intent, Integer, PendingIntent> {

            /* JADX INFO: renamed from: e */
            public static final c f6119e = new c();

            public c() {
                super(4, PendingIntent.class, "getBroadcast", "getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final PendingIntent m7194b(Context context, int i10, Intent p10, int i11) {
                Intrinsics3.m34267g(p10, "p2");
                return PendingIntent.getBroadcast(context, i10, p10, i11);
            }

            @Override // p488t7.InterfaceC10192p
            public /* bridge */ /* synthetic */ PendingIntent invoke(Context context, Integer num, Intent intent, Integer num2) {
                return m7194b(context, num.intValue(), intent, num2.intValue());
            }
        }

        /* JADX INFO: renamed from: K4.b$b$d */
        /* JADX INFO: compiled from: PendingIntentPackager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class d extends FunctionReferenceImpl implements InterfaceC10192p<Context, Integer, Intent, Integer, PendingIntent> {

            /* JADX INFO: renamed from: e */
            public static final d f6120e = new d();

            public d() {
                super(4, PendingIntent.class, "getService", "getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;", 0);
            }

            /* JADX INFO: renamed from: b */
            public final PendingIntent m7195b(Context context, int i10, Intent p10, int i11) {
                Intrinsics3.m34267g(p10, "p2");
                return PendingIntent.getService(context, i10, p10, i11);
            }

            @Override // p488t7.InterfaceC10192p
            public /* bridge */ /* synthetic */ PendingIntent invoke(Context context, Integer num, Intent intent, Integer num2) {
                return m7195b(context, num.intValue(), intent, num2.intValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent) {
            super(1);
            this.f6116i = intent;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PendingIntent invoke(Context context) {
            InterfaceC10192p interfaceC10192p;
            Intrinsics3.m34267g(context, "context");
            int i10 = a.f6117a[PendingIntentPackager.this.pendingIntentReceiver.ordinal()];
            if (i10 == 1) {
                interfaceC10192p = C10943b.f6118e;
            } else if (i10 == 2) {
                interfaceC10192p = c.f6119e;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC10192p = d.f6120e;
            }
            try {
                return (PendingIntent) interfaceC10192p.invoke(context, Integer.valueOf(PendingIntentPackager.this.requestCode), this.f6116i, Integer.valueOf(PendingIntentExtensions.m39833a(PendingIntentPackager.this.getFlags())));
            } catch (Throwable th) {
                PendingIntentPackager.f6110f.debug("PendingIntent count exceeded", th);
                return null;
            }
        }
    }

    public PendingIntentPackager(PendingIntentReceiver pendingIntentReceiver, int i10) {
        Intrinsics3.m34267g(pendingIntentReceiver, "pendingIntentReceiver");
        this.pendingIntentReceiver = pendingIntentReceiver;
        this.requestCode = i10;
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
    public final Function1<Context, PendingIntent> m7189f() {
        Intent intent = this.intent;
        if (intent != null) {
            return new b(intent);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m7190g(int i10) {
        this.flags = i10;
    }

    /* JADX INFO: renamed from: h */
    public final void m7191h(Intent intent) {
        this.intent = intent;
    }
}
