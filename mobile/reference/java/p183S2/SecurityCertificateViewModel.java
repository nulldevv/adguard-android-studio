package p183S2;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p086I5.RootState;
import p086I5.Scp343;
import p090J.CertificateInfo;
import p090J.CertificateState;
import p090J.HttpsCertificateMoveResult;
import p090J.HttpsCertificateRemoveResult;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p090J.MagiskHelper;
import p090J.RootGeneration;
import p090J.SecurityCertificateType;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S2.i, reason: use source file name */
/* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0002PTB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f0\u0019¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\"¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\"¢\u0006\u0004\b&\u0010%J\u0015\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\f2\u0006\u0010,\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J7\u0010;\u001a\u00020:2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020'2\u0006\u00109\u001a\u00020'H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020'2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020:2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ5\u0010F\u001a\u00020:*\u0002042\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020:0\u00192\f\u0010E\u001a\b\u0012\u0004\u0012\u00020:0\"H\u0002¢\u0006\u0004\bF\u0010GJ5\u0010H\u001a\u00020:*\u0002042\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020:0\u00192\f\u0010E\u001a\b\u0012\u0004\u0012\u00020:0\"H\u0002¢\u0006\u0004\bH\u0010GJ;\u0010J\u001a\u00020:*\u0002042\u0018\u0010B\u001a\u0014\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020:0I2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020:0\"H\u0002¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR#\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0S0R8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020Y0R8\u0006¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010WR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020:0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR$\u0010h\u001a\u0012\u0012\u0004\u0012\u00020e0dj\b\u0012\u0004\u0012\u00020e`f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010g¨\u0006i"}, m34209d2 = {"LS2/i;", "Landroidx/lifecycle/ViewModel;", "LJ/i;", "httpsFilteringManager", "LJ/n;", "magiskHelper", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LJ/i;LJ/n;Lm3/e;Lm3/N;)V", "Le7/E;", "onCleared", "()V", "s", "", "m", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "l", "(Landroid/net/Uri;)V", "LJ/q;", "certificateType", "Lkotlin/Function1;", "LJ/g;", "onRemoved", "t", "(LJ/q;Lkotlin/jvm/functions/Function1;)V", "LJ/f;", "onMoved", "k", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "payload", "j", "(Lt7/a;)V", IntegerTokenConverter.CONVERTER_KEY, "", "enabled", "u", "(Z)V", "LJ/i$c$b;", NotificationCompat.CATEGORY_EVENT, "q", "(LJ/i$c$b;)V", "LJ/i$c$a;", "r", "(LJ/i$c$a;)V", "LI5/b;", "rootState", "LJ/l;", "httpsFilteringState", "", "magiskVersion", "httpsFilteringEnabled", "certificateInstalled", "LS2/i$d;", "n", "(LI5/b;LJ/l;IZZ)LS2/i$d;", "Ljava/util/Date;", "certDate", "h", "(Ljava/util/Date;)Z", "LJ/c;", "state", "v", "(LJ/c;)LS2/i$d;", "fallback", "y", "(LJ/l;Lkotlin/jvm/functions/Function1;Lt7/a;)LS2/i$d;", "w", "Lkotlin/Function2;", "x", "(LJ/l;Lkotlin/jvm/functions/Function2;Lt7/a;)LS2/i$d;", "a", "LJ/i;", "b", "LJ/n;", "c", "Lm3/e;", "Lg5/l;", "LC5/b;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "p", "()Lg5/l;", "liveData", "LJ/i$c;", "e", "o", "exportCertificateStateLiveData", "f", "LC5/b;", "configurationHolder", "Lm3/L;", "g", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SecurityCertificateViewModel extends ViewModel {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f9148j = LoggerFactory.f756a.m1215b(Reflection.m34216b(SecurityCertificateViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MagiskHelper magiskHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<AbstractC11805d>> liveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<HttpsFilteringManager.c> exportCertificateStateLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<AbstractC11805d> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: S2.i$A */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f9157e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9158i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(boolean z9, boolean z10) {
            super(0);
            this.f9157e = z9;
            this.f9158i = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.a.b(this.f9157e, this.f9158i);
        }
    }

    /* JADX INFO: renamed from: S2.i$B */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/Date;", "it", "LS2/i$d;", "a", "(Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements Function1<Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9159e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9160i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9161j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9162k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RootState f9163l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(RootGeneration rootGeneration, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10, RootState rootState) {
            super(1);
            this.f9159e = rootGeneration;
            this.f9160i = securityCertificateViewModel;
            this.f9161j = z9;
            this.f9162k = z10;
            this.f9163l = rootState;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke(Date it) {
            Intrinsics3.m34267g(it, "it");
            return new AbstractC11805d.b.C10975d(it, this.f9159e, this.f9160i.m10697h(it), this.f9161j, this.f9162k, ((RootState.c) this.f9163l).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$C */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9164e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9165i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9166j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RootState f9167k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(RootGeneration rootGeneration, boolean z9, boolean z10, RootState rootState) {
            super(0);
            this.f9164e = rootGeneration;
            this.f9165i = z9;
            this.f9166j = z10;
            this.f9167k = rootState;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(this.f9164e, this.f9165i, this.f9166j, ((RootState.c) this.f9167k).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$D */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/Date;", "it", "LS2/i$d;", "a", "(Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9168e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9169i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9170j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9171k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RootState f9172l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(RootGeneration rootGeneration, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10, RootState rootState) {
            super(1);
            this.f9168e = rootGeneration;
            this.f9169i = securityCertificateViewModel;
            this.f9170j = z9;
            this.f9171k = z10;
            this.f9172l = rootState;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke(Date it) {
            Intrinsics3.m34267g(it, "it");
            return new AbstractC11805d.b.g(it, this.f9168e, this.f9169i.m10697h(it), this.f9170j, this.f9171k, ((RootState.c) this.f9172l).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$E */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9173e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9174i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9175j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RootState f9176k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E(RootGeneration rootGeneration, boolean z9, boolean z10, RootState rootState) {
            super(0);
            this.f9173e = rootGeneration;
            this.f9174i = z9;
            this.f9175j = z10;
            this.f9176k = rootState;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(this.f9173e, this.f9174i, this.f9175j, ((RootState.c) this.f9176k).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$F */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/Date;", "personal", "intermediate", "LS2/i$d;", "a", "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements Function2<Date, Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9177e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9178i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateViewModel f9179j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9180k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f9181l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F(RootState rootState, int i10, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10) {
            super(2);
            this.f9177e = rootState;
            this.f9178i = i10;
            this.f9179j = securityCertificateViewModel;
            this.f9180k = z9;
            this.f9181l = z10;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d mo40893invoke(Date personal, Date intermediate) {
            Intrinsics3.m34267g(personal, "personal");
            Intrinsics3.m34267g(intermediate, "intermediate");
            return new AbstractC11805d.b.l(personal, intermediate, RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9177e).getRootType(), this.f9178i), this.f9179j.m10697h(personal), this.f9179j.m10697h(intermediate), this.f9180k, this.f9181l, ((RootState.c) this.f9177e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$G */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9182e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9183i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9184j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9185k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9182e = rootState;
            this.f9183i = i10;
            this.f9184j = z9;
            this.f9185k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9182e).getRootType(), this.f9183i), this.f9184j, this.f9185k, ((RootState.c) this.f9182e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$H */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/Date;", "it", "LS2/i$d;", "a", "(Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements Function1<Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9186e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9187i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateViewModel f9188j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9189k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f9190l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(RootState rootState, int i10, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10) {
            super(1);
            this.f9186e = rootState;
            this.f9187i = i10;
            this.f9188j = securityCertificateViewModel;
            this.f9189k = z9;
            this.f9190l = z10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke(Date it) {
            Intrinsics3.m34267g(it, "it");
            return new AbstractC11805d.b.C10974b(it, RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9186e).getRootType(), this.f9187i), this.f9188j.m10697h(it), this.f9189k, this.f9190l, ((RootState.c) this.f9186e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$I */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements InterfaceC10177a<Unit> {
        public I() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RootState rootStateM6357f = Scp343.f5406a.m6357f();
            HttpsFilteringState httpsFilteringStateMo6546B4 = SecurityCertificateViewModel.this.httpsFilteringManager.mo6546B4();
            SecurityCertificateViewModel.this.configurationHolder.m1367e(SecurityCertificateViewModel.this.m10703n(rootStateM6357f, httpsFilteringStateMo6546B4, SecurityCertificateViewModel.this.magiskHelper.mo6688b(), httpsFilteringStateMo6546B4.getHttpsFilteringEnabled(), httpsFilteringStateMo6546B4.m6683d()));
            SecurityCertificateViewModel.this.m10705p().postValue(SecurityCertificateViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: S2.i$J */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<HttpsCertificateRemoveResult, Unit> f9192e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9193i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateType f9194j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public J(Function1<? super HttpsCertificateRemoveResult, Unit> function1, SecurityCertificateViewModel securityCertificateViewModel, SecurityCertificateType securityCertificateType) {
            super(0);
            this.f9192e = function1;
            this.f9193i = securityCertificateViewModel;
            this.f9194j = securityCertificateType;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f9192e.invoke(this.f9193i.httpsFilteringManager.mo6580k9(this.f9194j));
        }
    }

    /* JADX INFO: renamed from: S2.i$K */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9196i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public K(boolean z9) {
            super(0);
            this.f9196i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateViewModel.this.httpsFilteringManager.mo6563R7(this.f9196i);
        }
    }

    /* JADX INFO: renamed from: S2.i$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11802a extends FunctionReferenceImpl implements Function1<HttpsFilteringManager.c.b, Unit> {
        public C11802a(Object obj) {
            super(1, obj, SecurityCertificateViewModel.class, "onCertificateExported", "onCertificateExported(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Success;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m10723b(HttpsFilteringManager.c.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SecurityCertificateViewModel) this.receiver).m10706q(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringManager.c.b bVar) {
            m10723b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S2.i$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11803b extends FunctionReferenceImpl implements Function1<HttpsFilteringManager.c.a, Unit> {
        public C11803b(Object obj) {
            super(1, obj, SecurityCertificateViewModel.class, "onFailure", "onFailure(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Error;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m10724b(HttpsFilteringManager.c.a p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SecurityCertificateViewModel) this.receiver).m10707r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringManager.c.a aVar) {
            m10724b(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S2.i$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\t\rB)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, m34209d2 = {"LS2/i$d;", "", "", "rooted", "certificateInstalled", "httpsFilteringEnabled", "httpsCertificateInstalled", "<init>", "(ZZZZ)V", "a", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "b", "c", "LS2/i$d$a;", "LS2/i$d$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11805d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean rooted;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean certificateInstalled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean httpsFilteringEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean httpsCertificateInstalled;

        /* JADX INFO: renamed from: S2.i$d$a */
        /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m34209d2 = {"LS2/i$d$a;", "LS2/i$d;", "", "certificateInstalled", "httpsFilteringEnabled", "httpsCertificateInstalled", "<init>", "(ZZZ)V", "a", "b", "LS2/i$d$a$a;", "LS2/i$d$a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class a extends AbstractC11805d {

            /* JADX INFO: renamed from: S2.i$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LS2/i$d$a$a;", "LS2/i$d$a;", "Ljava/util/Date;", "personalValidationDate", "", "personalCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "<init>", "(Ljava/util/Date;ZZZ)V", "e", "Ljava/util/Date;", "f", "()Ljava/util/Date;", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C10973a extends a {

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10973a(Date personalValidationDate, boolean z9, boolean z10, boolean z11) {
                    super(true, z10, z11, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    this.personalValidationDate = personalValidationDate;
                    this.personalCertExpired = z9;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final boolean getPersonalCertExpired() {
                    return this.personalCertExpired;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final Date getPersonalValidationDate() {
                    return this.personalValidationDate;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$a$b */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LS2/i$d$a$b;", "LS2/i$d$a;", "", "httpsFilteringEnabled", "httpsCertificateInstalled", "<init>", "(ZZ)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b extends a {
                public b(boolean z9, boolean z10) {
                    super(false, z9, z10, null);
                }
            }

            public /* synthetic */ a(boolean z9, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
                this(z9, z10, z11);
            }

            public a(boolean z9, boolean z10, boolean z11) {
                super(false, z9, z10, z11, null);
            }
        }

        /* JADX INFO: renamed from: S2.i$d$b */
        /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\u001e\u001f !\u000e\u0011\u0012\u0014\u001a\"#$%BA\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0012\u0010\u001c\u0082\u0001\r&'()*+,-./012¨\u00063"}, m34209d2 = {"LS2/i$d$b;", "LS2/i$d;", "", "certificateInSystemStore", "certificateInUserStore", "LJ/p;", "rootType", "certificateInstalled", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(ZZLJ/p;ZZZLI5/b$b;)V", "e", "Z", "()Z", "f", "g", "LJ/p;", "h", "()LJ/p;", "LI5/b$b;", "getRawRootType", "()LI5/b$b;", "LI5/b$b$a;", IntegerTokenConverter.CONVERTER_KEY, "LI5/b$b$a;", "()LI5/b$b$a;", "rootManager", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "LS2/i$d$b$a;", "LS2/i$d$b$b;", "LS2/i$d$b$c;", "LS2/i$d$b$d;", "LS2/i$d$b$e;", "LS2/i$d$b$f;", "LS2/i$d$b$g;", "LS2/i$d$b$h;", "LS2/i$d$b$i;", "LS2/i$d$b$j;", "LS2/i$d$b$k;", "LS2/i$d$b$l;", "LS2/i$d$b$m;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class b extends AbstractC11805d {

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public final boolean certificateInSystemStore;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final boolean certificateInUserStore;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final RootGeneration rootType;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final RootState.b rawRootType;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            public final RootState.b.a rootManager;

            /* JADX INFO: renamed from: S2.i$d$b$a */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LS2/i$d$b$a;", "LS2/i$d$b;", "Ljava/util/Date;", "intermediateValidationDate", "LJ/p;", "rootType", "", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;LJ/p;ZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "getIntermediateValidationDate", "()Ljava/util/Date;", "k", "Z", "getIntermediateCertExpired", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, RootState.b rawRootType) {
                    super(true, true, rootType, true, z10, z11, rawRootType, null);
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.intermediateCertExpired = z9;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LS2/i$d$b$b;", "LS2/i$d$b;", "Ljava/util/Date;", "intermediateValidationDate", "LJ/p;", "rootType", "", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;LJ/p;ZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "()Ljava/util/Date;", "k", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C10974b extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10974b(Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, RootState.b rawRootType) {
                    super(false, true, rootType, true, z10, z11, rawRootType, null);
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.intermediateCertExpired = z9;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getIntermediateCertExpired() {
                    return this.intermediateCertExpired;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final Date getIntermediateValidationDate() {
                    return this.intermediateValidationDate;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$c */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m34209d2 = {"LS2/i$d$b$c;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "intermediateValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "l", "()Ljava/util/Date;", "k", "Z", "()Z", "m", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: l, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX INFO: renamed from: m, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Date personalValidationDate, Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, boolean z12, RootState.b rawRootType) {
                    super(true, true, rootType, true, z11, z12, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.personalCertExpired = z9;
                    this.intermediateCertExpired = z10;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getIntermediateCertExpired() {
                    return this.intermediateCertExpired;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final Date getIntermediateValidationDate() {
                    return this.intermediateValidationDate;
                }

                /* JADX INFO: renamed from: k, reason: from getter */
                public final boolean getPersonalCertExpired() {
                    return this.personalCertExpired;
                }

                /* JADX INFO: renamed from: l, reason: from getter */
                public final Date getPersonalValidationDate() {
                    return this.personalValidationDate;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LS2/i$d$b$d;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;LJ/p;ZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "()Ljava/util/Date;", "k", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C10975d extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10975d(Date personalValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, RootState.b rawRootType) {
                    super(false, true, rootType, true, z10, z11, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.personalCertExpired = z9;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getPersonalCertExpired() {
                    return this.personalCertExpired;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final Date getPersonalValidationDate() {
                    return this.personalValidationDate;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$e */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"LS2/i$d$b$e;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "intermediateValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "getPersonalValidationDate", "()Ljava/util/Date;", "k", "l", "Z", "()Z", "m", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class e extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: l, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX INFO: renamed from: m, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(Date personalValidationDate, Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, boolean z12, RootState.b rawRootType) {
                    super(false, true, rootType, true, z11, z12, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.personalCertExpired = z9;
                    this.intermediateCertExpired = z10;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getIntermediateCertExpired() {
                    return this.intermediateCertExpired;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final Date getIntermediateValidationDate() {
                    return this.intermediateValidationDate;
                }

                /* JADX INFO: renamed from: k, reason: from getter */
                public final boolean getPersonalCertExpired() {
                    return this.personalCertExpired;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$f */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, m34209d2 = {"LS2/i$d$b$f;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "intermediateValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "getPersonalValidationDate", "()Ljava/util/Date;", "k", IntegerTokenConverter.CONVERTER_KEY, "l", "Z", "getPersonalCertExpired", "()Z", "m", "getIntermediateCertExpired", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class f extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: l, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX INFO: renamed from: m, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(Date personalValidationDate, Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, boolean z12, RootState.b rawRootType) {
                    super(true, true, rootType, true, z11, z12, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.personalCertExpired = z9;
                    this.intermediateCertExpired = z10;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final Date getIntermediateValidationDate() {
                    return this.intermediateValidationDate;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$g */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LS2/i$d$b$g;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;LJ/p;ZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "()Ljava/util/Date;", "k", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class g extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(Date personalValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, RootState.b rawRootType) {
                    super(false, true, rootType, true, z10, z11, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.personalCertExpired = z9;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getPersonalCertExpired() {
                    return this.personalCertExpired;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final Date getPersonalValidationDate() {
                    return this.personalValidationDate;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$h */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"LS2/i$d$b$h;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "intermediateValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "getPersonalValidationDate", "()Ljava/util/Date;", "k", "l", "Z", "()Z", "m", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class h extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: l, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX INFO: renamed from: m, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(Date personalValidationDate, Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, boolean z12, RootState.b rawRootType) {
                    super(false, true, rootType, true, z11, z12, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.personalCertExpired = z9;
                    this.intermediateCertExpired = z10;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getIntermediateCertExpired() {
                    return this.intermediateCertExpired;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final Date getIntermediateValidationDate() {
                    return this.intermediateValidationDate;
                }

                /* JADX INFO: renamed from: k, reason: from getter */
                public final boolean getPersonalCertExpired() {
                    return this.personalCertExpired;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$i */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LS2/i$d$b$i;", "LS2/i$d$b;", "LJ/p;", "rootType", "", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(LJ/p;ZZLI5/b$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class i extends b {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public i(RootGeneration rootType, boolean z9, boolean z10, RootState.b rawRootType) {
                    super(false, false, rootType, false, z9, z10, rawRootType, null);
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$j */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, m34209d2 = {"LS2/i$d$b$j;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "intermediateValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "getPersonalValidationDate", "()Ljava/util/Date;", "k", "getIntermediateValidationDate", "l", "Z", "getPersonalCertExpired", "()Z", "m", "getIntermediateCertExpired", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class j extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: l, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX INFO: renamed from: m, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public j(Date personalValidationDate, Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, boolean z12, RootState.b rawRootType) {
                    super(true, true, rootType, true, z11, z12, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.personalCertExpired = z9;
                    this.intermediateCertExpired = z10;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$k */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LS2/i$d$b$k;", "LS2/i$d$b;", "LJ/p;", "rootType", "", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(LJ/p;ZZLI5/b$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class k extends b {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public k(RootGeneration rootType, boolean z9, boolean z10, RootState.b rawRootType) {
                    super(true, true, rootType, true, z9, z10, rawRootType, null);
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$l */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m34209d2 = {"LS2/i$d$b$l;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "intermediateValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V", "j", "Ljava/util/Date;", "l", "()Ljava/util/Date;", "k", "Z", "()Z", "m", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class l extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: l, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX INFO: renamed from: m, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public l(Date personalValidationDate, Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, boolean z12, RootState.b rawRootType) {
                    super(true, true, rootType, true, z11, z12, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.personalCertExpired = z9;
                    this.intermediateCertExpired = z10;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getIntermediateCertExpired() {
                    return this.intermediateCertExpired;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final Date getIntermediateValidationDate() {
                    return this.intermediateValidationDate;
                }

                /* JADX INFO: renamed from: k, reason: from getter */
                public final boolean getPersonalCertExpired() {
                    return this.personalCertExpired;
                }

                /* JADX INFO: renamed from: l, reason: from getter */
                public final Date getPersonalValidationDate() {
                    return this.personalValidationDate;
                }
            }

            /* JADX INFO: renamed from: S2.i$d$b$m */
            /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, m34209d2 = {"LS2/i$d$b$m;", "LS2/i$d$b;", "Ljava/util/Date;", "personalValidationDate", "intermediateValidationDate", "LJ/p;", "rootType", "", "personalCertExpired", "intermediateCertExpired", "httpsFilteringEnabled", "httpsCertificateInstalled", "LI5/b$b;", "rawRootType", "<init>", "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V", "j", "Ljava/util/Date;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/Date;", "k", "getIntermediateValidationDate", "l", "Z", "getPersonalCertExpired", "()Z", "m", "getIntermediateCertExpired", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class m extends b {

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Date personalValidationDate;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                public final Date intermediateValidationDate;

                /* JADX INFO: renamed from: l, reason: from kotlin metadata */
                public final boolean personalCertExpired;

                /* JADX INFO: renamed from: m, reason: from kotlin metadata */
                public final boolean intermediateCertExpired;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public m(Date personalValidationDate, Date intermediateValidationDate, RootGeneration rootType, boolean z9, boolean z10, boolean z11, boolean z12, RootState.b rawRootType) {
                    super(true, true, rootType, true, z11, z12, rawRootType, null);
                    Intrinsics3.m34267g(personalValidationDate, "personalValidationDate");
                    Intrinsics3.m34267g(intermediateValidationDate, "intermediateValidationDate");
                    Intrinsics3.m34267g(rootType, "rootType");
                    Intrinsics3.m34267g(rawRootType, "rawRootType");
                    this.personalValidationDate = personalValidationDate;
                    this.intermediateValidationDate = intermediateValidationDate;
                    this.personalCertExpired = z9;
                    this.intermediateCertExpired = z10;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final Date getPersonalValidationDate() {
                    return this.personalValidationDate;
                }
            }

            public /* synthetic */ b(boolean z9, boolean z10, RootGeneration rootGeneration, boolean z11, boolean z12, boolean z13, RootState.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
                this(z9, z10, rootGeneration, z11, z12, z13, bVar);
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getCertificateInSystemStore() {
                return this.certificateInSystemStore;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getCertificateInUserStore() {
                return this.certificateInUserStore;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final RootState.b.a getRootManager() {
                return this.rootManager;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final RootGeneration getRootType() {
                return this.rootType;
            }

            public b(boolean z9, boolean z10, RootGeneration rootGeneration, boolean z11, boolean z12, boolean z13, RootState.b bVar) {
                super(true, z11, z12, z13, null);
                this.certificateInSystemStore = z9;
                this.certificateInUserStore = z10;
                this.rootType = rootGeneration;
                this.rawRootType = bVar;
                this.rootManager = bVar instanceof RootState.b.a ? (RootState.b.a) bVar : null;
            }
        }

        public /* synthetic */ AbstractC11805d(boolean z9, boolean z10, boolean z11, boolean z12, DefaultConstructorMarker defaultConstructorMarker) {
            this(z9, z10, z11, z12);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getCertificateInstalled() {
            return this.certificateInstalled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getHttpsCertificateInstalled() {
            return this.httpsCertificateInstalled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getRooted() {
            return this.rooted;
        }

        public AbstractC11805d(boolean z9, boolean z10, boolean z11, boolean z12) {
            this.rooted = z9;
            this.certificateInstalled = z10;
            this.httpsFilteringEnabled = z11;
            this.httpsCertificateInstalled = z12;
        }
    }

    /* JADX INFO: renamed from: S2.i$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11806e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9244a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f9245b;

        static {
            int[] iArr = new int[RootGeneration.values().length];
            try {
                iArr[RootGeneration.Legacy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RootGeneration.Unknown.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RootGeneration.Modern.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9244a = iArr;
            int[] iArr2 = new int[CertificateState.values().length];
            try {
                iArr2[CertificateState.PersonalNotInstalledIntermediateNotInstalled.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CertificateState.PersonalInUserStorageIntermediateNotInstalled.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemAndUserStorageIntermediateInUserStorage.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemStorageIntermediateNotInstalled.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemAndUserStorageIntermediateNotInstalled.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CertificateState.PersonalNotInstalledIntermediateInUserStorage.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemStorageIntermediateInUserStorage.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CertificateState.PersonalInUserStorageIntermediateInUserStorage.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[CertificateState.PersonalNotInstalledIntermediateInSystemStorage.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[CertificateState.PersonalNotInstalledIntermediateInSystemAndUserStorage.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CertificateState.PersonalInUserStorageIntermediateInSystemStorage.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CertificateState.PersonalInUserStorageIntermediateInSystemAndUserStorage.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemStorageIntermediateInSystemStorage.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemAndUserStorageIntermediateInSystemStorage.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemStorageIntermediateInSystemAndUserStorage.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            f9245b = iArr2;
        }
    }

    /* JADX INFO: renamed from: S2.i$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11807f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f9247i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11807f(InterfaceC10177a<Unit> interfaceC10177a) {
            super(0);
            this.f9247i = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateViewModel.this.httpsFilteringManager.mo6585s7();
            this.f9247i.invoke();
        }
    }

    /* JADX INFO: renamed from: S2.i$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11808g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f9249i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11808g(InterfaceC10177a<Unit> interfaceC10177a) {
            super(0);
            this.f9249i = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateViewModel.this.httpsFilteringManager.mo6588ta();
            this.f9249i.invoke();
        }
    }

    /* JADX INFO: renamed from: S2.i$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11809h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<HttpsCertificateMoveResult, Unit> f9250e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9251i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C11809h(Function1<? super HttpsCertificateMoveResult, Unit> function1, SecurityCertificateViewModel securityCertificateViewModel) {
            super(0);
            this.f9250e = function1;
            this.f9251i = securityCertificateViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f9250e.invoke(this.f9251i.httpsFilteringManager.mo6556J4());
        }
    }

    /* JADX INFO: renamed from: S2.i$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11810i extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9252e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9253i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9254j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9255k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11810i(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9252e = rootState;
            this.f9253i = i10;
            this.f9254j = z9;
            this.f9255k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9252e).getRootType(), this.f9253i), this.f9254j, this.f9255k, ((RootState.c) this.f9252e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/Date;", "personal", "intermediate", "LS2/i$d;", "a", "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11811j extends Lambda implements Function2<Date, Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9256e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9257i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9258j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9259k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RootState f9260l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11811j(RootGeneration rootGeneration, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10, RootState rootState) {
            super(2);
            this.f9256e = rootGeneration;
            this.f9257i = securityCertificateViewModel;
            this.f9258j = z9;
            this.f9259k = z10;
            this.f9260l = rootState;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d mo40893invoke(Date personal, Date intermediate) {
            Intrinsics3.m34267g(personal, "personal");
            Intrinsics3.m34267g(intermediate, "intermediate");
            return new AbstractC11805d.b.c(personal, intermediate, this.f9256e, this.f9257i.m10697h(personal), this.f9257i.m10697h(intermediate), this.f9258j, this.f9259k, ((RootState.c) this.f9260l).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11812k extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9261e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9262i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9263j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9264k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11812k(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9261e = rootState;
            this.f9262i = i10;
            this.f9263j = z9;
            this.f9264k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9261e).getRootType(), this.f9262i), this.f9263j, this.f9264k, ((RootState.c) this.f9261e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$l */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/Date;", "personal", "intermediate", "LS2/i$d;", "a", "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function2<Date, Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9265e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9266i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9267j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9268k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RootState f9269l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(RootGeneration rootGeneration, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10, RootState rootState) {
            super(2);
            this.f9265e = rootGeneration;
            this.f9266i = securityCertificateViewModel;
            this.f9267j = z9;
            this.f9268k = z10;
            this.f9269l = rootState;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d mo40893invoke(Date personal, Date intermediate) {
            Intrinsics3.m34267g(personal, "personal");
            Intrinsics3.m34267g(intermediate, "intermediate");
            return new AbstractC11805d.b.f(personal, intermediate, this.f9265e, this.f9266i.m10697h(personal), this.f9266i.m10697h(intermediate), this.f9267j, this.f9268k, ((RootState.c) this.f9269l).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$m */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9270e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9271i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9272j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9273k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9270e = rootState;
            this.f9271i = i10;
            this.f9272j = z9;
            this.f9273k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9270e).getRootType(), this.f9271i), this.f9272j, this.f9273k, ((RootState.c) this.f9270e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$n */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/Date;", "it", "LS2/i$d;", "a", "(Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<Date, AbstractC11805d> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9275i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9276j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z9, boolean z10) {
            super(1);
            this.f9275i = z9;
            this.f9276j = z10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke(Date it) {
            Intrinsics3.m34267g(it, "it");
            return new AbstractC11805d.a.C10973a(it, SecurityCertificateViewModel.this.m10697h(it), this.f9275i, this.f9276j);
        }
    }

    /* JADX INFO: renamed from: S2.i$o */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f9277e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9278i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z9, boolean z10) {
            super(0);
            this.f9277e = z9;
            this.f9278i = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.a.b(this.f9277e, this.f9278i);
        }
    }

    /* JADX INFO: renamed from: S2.i$p */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/Date;", "personal", "intermediate", "LS2/i$d;", "a", "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function2<Date, Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9279e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9280i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9281j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9282k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RootState f9283l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(RootGeneration rootGeneration, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10, RootState rootState) {
            super(2);
            this.f9279e = rootGeneration;
            this.f9280i = securityCertificateViewModel;
            this.f9281j = z9;
            this.f9282k = z10;
            this.f9283l = rootState;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d mo40893invoke(Date personal, Date intermediate) {
            Intrinsics3.m34267g(personal, "personal");
            Intrinsics3.m34267g(intermediate, "intermediate");
            return new AbstractC11805d.b.e(personal, intermediate, this.f9279e, this.f9280i.m10697h(personal), this.f9280i.m10697h(intermediate), this.f9281j, this.f9282k, ((RootState.c) this.f9283l).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$q */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9284e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9285i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9286j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9287k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9284e = rootState;
            this.f9285i = i10;
            this.f9286j = z9;
            this.f9287k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9284e).getRootType(), this.f9285i), this.f9286j, this.f9287k, ((RootState.c) this.f9284e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$r */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/Date;", "personal", "intermediate", "LS2/i$d;", "a", "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function2<Date, Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootGeneration f9288e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel f9289i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9290j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9291k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RootState f9292l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(RootGeneration rootGeneration, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10, RootState rootState) {
            super(2);
            this.f9288e = rootGeneration;
            this.f9289i = securityCertificateViewModel;
            this.f9290j = z9;
            this.f9291k = z10;
            this.f9292l = rootState;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d mo40893invoke(Date personal, Date intermediate) {
            Intrinsics3.m34267g(personal, "personal");
            Intrinsics3.m34267g(intermediate, "intermediate");
            return new AbstractC11805d.b.h(personal, intermediate, this.f9288e, this.f9289i.m10697h(personal), this.f9289i.m10697h(intermediate), this.f9290j, this.f9291k, ((RootState.c) this.f9292l).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$s */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/Date;", "it", "LS2/i$d;", "a", "(Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<Date, AbstractC11805d> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9294i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9295j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(boolean z9, boolean z10) {
            super(1);
            this.f9294i = z9;
            this.f9295j = z10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke(Date it) {
            Intrinsics3.m34267g(it, "it");
            return new AbstractC11805d.a.C10973a(it, SecurityCertificateViewModel.this.m10697h(it), this.f9294i, this.f9295j);
        }
    }

    /* JADX INFO: renamed from: S2.i$t */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9296e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9297i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9298j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9299k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9296e = rootState;
            this.f9297i = i10;
            this.f9298j = z9;
            this.f9299k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9296e).getRootType(), this.f9297i), this.f9298j, this.f9299k, ((RootState.c) this.f9296e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$u */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/Date;", "it", "LS2/i$d;", "a", "(Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9300e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9301i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateViewModel f9302j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9303k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f9304l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(RootState rootState, int i10, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10) {
            super(1);
            this.f9300e = rootState;
            this.f9301i = i10;
            this.f9302j = securityCertificateViewModel;
            this.f9303k = z9;
            this.f9304l = z10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke(Date it) {
            Intrinsics3.m34267g(it, "it");
            return new AbstractC11805d.b.a(it, RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9300e).getRootType(), this.f9301i), this.f9302j.m10697h(it), this.f9303k, this.f9304l, ((RootState.c) this.f9300e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$v */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9305e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9306i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9307j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9308k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9305e = rootState;
            this.f9306i = i10;
            this.f9307j = z9;
            this.f9308k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9305e).getRootType(), this.f9306i), this.f9307j, this.f9308k, ((RootState.c) this.f9305e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$w */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/Date;", "personal", "intermediate", "LS2/i$d;", "a", "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements Function2<Date, Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9309e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9310i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateViewModel f9311j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9312k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f9313l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(RootState rootState, int i10, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10) {
            super(2);
            this.f9309e = rootState;
            this.f9310i = i10;
            this.f9311j = securityCertificateViewModel;
            this.f9312k = z9;
            this.f9313l = z10;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d mo40893invoke(Date personal, Date intermediate) {
            Intrinsics3.m34267g(personal, "personal");
            Intrinsics3.m34267g(intermediate, "intermediate");
            return new AbstractC11805d.b.m(personal, intermediate, RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9309e).getRootType(), this.f9310i), this.f9311j.m10697h(personal), this.f9311j.m10697h(intermediate), this.f9312k, this.f9313l, ((RootState.c) this.f9309e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$x */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9314e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9315i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9316j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9317k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9314e = rootState;
            this.f9315i = i10;
            this.f9316j = z9;
            this.f9317k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9314e).getRootType(), this.f9315i), this.f9316j, this.f9317k, ((RootState.c) this.f9314e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$y */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/Date;", "personal", "intermediate", "LS2/i$d;", "a", "(Ljava/util/Date;Ljava/util/Date;)LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements Function2<Date, Date, AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9318e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9319i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateViewModel f9320j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9321k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f9322l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(RootState rootState, int i10, SecurityCertificateViewModel securityCertificateViewModel, boolean z9, boolean z10) {
            super(2);
            this.f9318e = rootState;
            this.f9319i = i10;
            this.f9320j = securityCertificateViewModel;
            this.f9321k = z9;
            this.f9322l = z10;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d mo40893invoke(Date personal, Date intermediate) {
            Intrinsics3.m34267g(personal, "personal");
            Intrinsics3.m34267g(intermediate, "intermediate");
            return new AbstractC11805d.b.j(personal, intermediate, RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9318e).getRootType(), this.f9319i), this.f9320j.m10697h(personal), this.f9320j.m10697h(intermediate), this.f9321k, this.f9322l, ((RootState.c) this.f9318e).getRootType());
        }
    }

    /* JADX INFO: renamed from: S2.i$z */
    /* JADX INFO: compiled from: SecurityCertificateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i$d;", "a", "()LS2/i$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<AbstractC11805d> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RootState f9323e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9324i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9325j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9326k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(RootState rootState, int i10, boolean z9, boolean z10) {
            super(0);
            this.f9323e = rootState;
            this.f9324i = i10;
            this.f9325j = z9;
            this.f9326k = z10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11805d invoke() {
            return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(((RootState.c) this.f9323e).getRootType(), this.f9324i), this.f9325j, this.f9326k, ((RootState.c) this.f9323e).getRootType());
        }
    }

    public SecurityCertificateViewModel(HttpsFilteringManager httpsFilteringManager, MagiskHelper magiskHelper, Bus bus, Threading threading) {
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(magiskHelper, "magiskHelper");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.httpsFilteringManager = httpsFilteringManager;
        this.magiskHelper = magiskHelper;
        this.bus = bus;
        this.liveData = new RealTimeLiveData<>();
        this.exportCertificateStateLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("ca-details-vm");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(HttpsFilteringManager.c.b.class), true, false, true, new C11802a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(HttpsFilteringManager.c.a.class), true, false, true, new C11803b(this)));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m10697h(Date certDate) {
        return certDate.before(new Date());
    }

    /* JADX INFO: renamed from: i */
    public final void m10698i(InterfaceC10177a<Unit> payload) {
        Intrinsics3.m34267g(payload, "payload");
        this.singleThread.mo34931d(new C11807f(payload));
    }

    /* JADX INFO: renamed from: j */
    public final void m10699j(InterfaceC10177a<Unit> payload) {
        Intrinsics3.m34267g(payload, "payload");
        this.singleThread.mo34931d(new C11808g(payload));
    }

    /* JADX INFO: renamed from: k */
    public final void m10700k(Function1<? super HttpsCertificateMoveResult, Unit> onMoved) {
        Intrinsics3.m34267g(onMoved, "onMoved");
        this.singleThread.mo34931d(new C11809h(onMoved, this));
    }

    /* JADX INFO: renamed from: l */
    public final void m10701l(Uri uri) {
        this.httpsFilteringManager.mo6552E8(uri, SecurityCertificateType.Personal);
    }

    /* JADX INFO: renamed from: m */
    public final String m10702m() {
        return this.httpsFilteringManager.mo6559K5(SecurityCertificateType.Personal);
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC11805d m10703n(RootState rootState, HttpsFilteringState httpsFilteringState, int magiskVersion, boolean httpsFilteringEnabled, boolean certificateInstalled) {
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        CertificateState state = certificateInfo != null ? certificateInfo.getState() : null;
        switch (state == null ? -1 : C11806e.f9245b[state.ordinal()]) {
            case -1:
                if (rootState instanceof RootState.a) {
                    return new AbstractC11805d.a.b(httpsFilteringEnabled, certificateInstalled);
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                RootState.c cVar = (RootState.c) rootState;
                return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(cVar.getRootType(), magiskVersion), httpsFilteringEnabled, certificateInstalled, cVar.getRootType());
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                if (rootState instanceof RootState.a) {
                    return new AbstractC11805d.a.b(httpsFilteringEnabled, certificateInstalled);
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                RootState.c cVar2 = (RootState.c) rootState;
                return new AbstractC11805d.b.i(RootGeneration.INSTANCE.m6690a(cVar2.getRootType(), magiskVersion), httpsFilteringEnabled, certificateInstalled, cVar2.getRootType());
            case 2:
                if (rootState instanceof RootState.a) {
                    return m10714y(httpsFilteringState, new s(httpsFilteringEnabled, certificateInstalled), new A(httpsFilteringEnabled, certificateInstalled));
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                RootGeneration rootGenerationM6690a = RootGeneration.INSTANCE.m6690a(((RootState.c) rootState).getRootType(), magiskVersion);
                int i10 = C11806e.f9244a[rootGenerationM6690a.ordinal()];
                if (i10 == 1) {
                    return m10714y(httpsFilteringState, new B(rootGenerationM6690a, this, httpsFilteringEnabled, certificateInstalled, rootState), new C(rootGenerationM6690a, httpsFilteringEnabled, certificateInstalled, rootState));
                }
                if (i10 == 2 || i10 == 3) {
                    return m10714y(httpsFilteringState, new D(rootGenerationM6690a, this, httpsFilteringEnabled, certificateInstalled, rootState), new E(rootGenerationM6690a, httpsFilteringEnabled, certificateInstalled, rootState));
                }
                throw new NoWhenBranchMatchedException();
            case 3:
                if (rootState instanceof RootState.a) {
                    return m10711v(httpsFilteringState.getCertificateInfo().getState());
                }
                if (rootState instanceof RootState.c) {
                    return m10713x(httpsFilteringState, new F(rootState, magiskVersion, this, httpsFilteringEnabled, certificateInstalled), new G(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                throw new NoWhenBranchMatchedException();
            case 4:
            case 5:
                if (rootState instanceof RootState.a) {
                    return m10711v(httpsFilteringState.getCertificateInfo().getState());
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                RootState.c cVar3 = (RootState.c) rootState;
                return new AbstractC11805d.b.k(RootGeneration.INSTANCE.m6690a(cVar3.getRootType(), magiskVersion), httpsFilteringEnabled, certificateInstalled, cVar3.getRootType());
            case 6:
                if (rootState instanceof RootState.a) {
                    return m10711v(httpsFilteringState.getCertificateInfo().getState());
                }
                if (rootState instanceof RootState.c) {
                    return m10712w(httpsFilteringState, new H(rootState, magiskVersion, this, httpsFilteringEnabled, certificateInstalled), new C11810i(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                throw new NoWhenBranchMatchedException();
            case 7:
                if (rootState instanceof RootState.a) {
                    return m10711v(httpsFilteringState.getCertificateInfo().getState());
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                RootGeneration rootGenerationM6690a2 = RootGeneration.INSTANCE.m6690a(((RootState.c) rootState).getRootType(), magiskVersion);
                int i11 = C11806e.f9244a[rootGenerationM6690a2.ordinal()];
                if (i11 == 1) {
                    return m10713x(httpsFilteringState, new C11811j(rootGenerationM6690a2, this, httpsFilteringEnabled, certificateInstalled, rootState), new C11812k(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                if (i11 == 2 || i11 == 3) {
                    return m10713x(httpsFilteringState, new l(rootGenerationM6690a2, this, httpsFilteringEnabled, certificateInstalled, rootState), new m(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                throw new NoWhenBranchMatchedException();
            case 8:
                if (rootState instanceof RootState.a) {
                    return m10714y(httpsFilteringState, new n(httpsFilteringEnabled, certificateInstalled), new o(httpsFilteringEnabled, certificateInstalled));
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                RootGeneration rootGenerationM6690a3 = RootGeneration.INSTANCE.m6690a(((RootState.c) rootState).getRootType(), magiskVersion);
                int i12 = C11806e.f9244a[rootGenerationM6690a3.ordinal()];
                if (i12 == 1) {
                    return m10713x(httpsFilteringState, new p(rootGenerationM6690a3, this, httpsFilteringEnabled, certificateInstalled, rootState), new q(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                if (i12 == 2 || i12 == 3) {
                    return m10713x(httpsFilteringState, new r(rootGenerationM6690a3, this, httpsFilteringEnabled, certificateInstalled, rootState), new t(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                throw new NoWhenBranchMatchedException();
            case 9:
            case 10:
                if (rootState instanceof RootState.a) {
                    return m10711v(httpsFilteringState.getCertificateInfo().getState());
                }
                if (rootState instanceof RootState.c) {
                    return m10712w(httpsFilteringState, new u(rootState, magiskVersion, this, httpsFilteringEnabled, certificateInstalled), new v(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                throw new NoWhenBranchMatchedException();
            case 11:
            case 12:
                if (rootState instanceof RootState.a) {
                    return m10711v(httpsFilteringState.getCertificateInfo().getState());
                }
                if (rootState instanceof RootState.c) {
                    return m10713x(httpsFilteringState, new w(rootState, magiskVersion, this, httpsFilteringEnabled, certificateInstalled), new x(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                throw new NoWhenBranchMatchedException();
            case 13:
            case 14:
            case 15:
            case 16:
                if (rootState instanceof RootState.a) {
                    return m10711v(httpsFilteringState.getCertificateInfo().getState());
                }
                if (rootState instanceof RootState.c) {
                    return m10713x(httpsFilteringState, new y(rootState, magiskVersion, this, httpsFilteringEnabled, certificateInstalled), new z(rootState, magiskVersion, httpsFilteringEnabled, certificateInstalled));
                }
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: o */
    public final RealTimeLiveData<HttpsFilteringManager.c> m10704o() {
        return this.exportCertificateStateLiveData;
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
        super.onCleared();
    }

    /* JADX INFO: renamed from: p */
    public final RealTimeLiveData<OptionalHolder<AbstractC11805d>> m10705p() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: q */
    public final void m10706q(HttpsFilteringManager.c.b event) {
        this.exportCertificateStateLiveData.postValue(event);
        this.bus.mo35004d(Reflection.m34216b(event.getClass()));
    }

    /* JADX INFO: renamed from: r */
    public final void m10707r(HttpsFilteringManager.c.a event) {
        this.exportCertificateStateLiveData.postValue(event);
        this.bus.mo35004d(Reflection.m34216b(event.getClass()));
    }

    /* JADX INFO: renamed from: s */
    public final void m10708s() {
        this.singleThread.mo34931d(new I());
    }

    /* JADX INFO: renamed from: t */
    public final void m10709t(SecurityCertificateType certificateType, Function1<? super HttpsCertificateRemoveResult, Unit> onRemoved) {
        Intrinsics3.m34267g(certificateType, "certificateType");
        Intrinsics3.m34267g(onRemoved, "onRemoved");
        this.singleThread.mo34931d(new J(onRemoved, this, certificateType));
    }

    /* JADX INFO: renamed from: u */
    public final void m10710u(boolean enabled) {
        this.singleThread.mo34931d(new K(enabled));
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC11805d m10711v(CertificateState state) {
        f9148j.info("Suspicious configuration was received with state =[" + state.name() + "]");
        HttpsFilteringState httpsFilteringStateMo6546B4 = this.httpsFilteringManager.mo6546B4();
        return new AbstractC11805d.a.b(httpsFilteringStateMo6546B4.getHttpsFilteringEnabled(), httpsFilteringStateMo6546B4.m6683d());
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC11805d m10712w(HttpsFilteringState httpsFilteringState, Function1<? super Date, ? extends AbstractC11805d> function1, InterfaceC10177a<? extends AbstractC11805d> interfaceC10177a) {
        Date intermediateValidationDate;
        AbstractC11805d abstractC11805dInvoke;
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        return (certificateInfo == null || (intermediateValidationDate = certificateInfo.getIntermediateValidationDate()) == null || (abstractC11805dInvoke = function1.invoke(intermediateValidationDate)) == null) ? interfaceC10177a.invoke() : abstractC11805dInvoke;
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC11805d m10713x(HttpsFilteringState httpsFilteringState, Function2<? super Date, ? super Date, ? extends AbstractC11805d> function2, InterfaceC10177a<? extends AbstractC11805d> interfaceC10177a) {
        Date personalValidationDate;
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        if (certificateInfo == null || (personalValidationDate = certificateInfo.getPersonalValidationDate()) == null) {
            return interfaceC10177a.invoke();
        }
        Date intermediateValidationDate = httpsFilteringState.getCertificateInfo().getIntermediateValidationDate();
        return intermediateValidationDate == null ? interfaceC10177a.invoke() : function2.mo40893invoke(personalValidationDate, intermediateValidationDate);
    }

    /* JADX INFO: renamed from: y */
    public final AbstractC11805d m10714y(HttpsFilteringState httpsFilteringState, Function1<? super Date, ? extends AbstractC11805d> function1, InterfaceC10177a<? extends AbstractC11805d> interfaceC10177a) {
        Date personalValidationDate;
        AbstractC11805d abstractC11805dInvoke;
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        return (certificateInfo == null || (personalValidationDate = certificateInfo.getPersonalValidationDate()) == null || (abstractC11805dInvoke = function1.invoke(personalValidationDate)) == null) ? interfaceC10177a.invoke() : abstractC11805dInvoke;
    }
}
