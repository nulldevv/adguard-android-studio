package p348h;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.CoreLibs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p042E1.DevSettingsStorage;
import p054F3.ConnectivityStateChanged;
import p054F3.InternetState;
import p124M3.BaseUpdatableModule;
import p124M3.UpdateState;
import p164Q3.HttpClient;
import p243Y2.CoreLibsHttpRequestHelper;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p383k1.UpdateManager2;
import p407m3.Bus;
import p407m3.C9591k;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p532x7.Random3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h.e, reason: use source file name */
/* JADX INFO: compiled from: CRLiteManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 ,2\u00020\u0001:\u0005-./01B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b0\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\u00020\u0018*\u0004\u0018\u00010\u00142\u000e\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010'\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010&R\u0018\u0010+\u001a\u00020(*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u00062"}, m34209d2 = {"Lh/e;", "LM3/a;", "LE1/e;", "storage", "LQ3/a;", "httpClient", "Lm3/N;", "threading", "<init>", "(LE1/e;LQ3/a;Lm3/N;)V", "", "Lkotlin/Function0;", "Le7/n;", "LM3/d;", "", "z", "()Ljava/util/List;", "", "s6", "()J", "Lcom/adguard/corelibs/CoreLibs$UpdateResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lh/e$b;", "T9", "(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lh/e$b;", "g", "LE1/e;", "h", "LQ3/a;", "Lh/e$a;", IntegerTokenConverter.CONVERTER_KEY, "Lh/e$a;", "assistant", "value", "N6", "C7", "(J)V", "crLiteRecommendedUpdateTime", "", "o7", "(Lh/e$b;)Ljava/lang/String;", "logMessage", "j", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CRLiteManager extends BaseUpdatableModule {

    /* JADX INFO: renamed from: k */
    public static final Logger2 f32549k = LoggerFactory.f756a.m1215b(Reflection.m34216b(CRLiteManager.class));

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final DevSettingsStorage storage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: h.e$a */
    /* JADX INFO: compiled from: CRLiteManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m34209d2 = {"Lh/e$a;", "", "<init>", "()V", "", "a", "J", "()J", "defaultCrLiteRecommendedUpdateTime", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long defaultCrLiteRecommendedUpdateTime;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getDefaultCrLiteRecommendedUpdateTime() {
            return this.defaultCrLiteRecommendedUpdateTime;
        }
    }

    /* JADX INFO: renamed from: h.e$b */
    /* JADX INFO: compiled from: CRLiteManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m34209d2 = {"Lh/e$b;", "", "<init>", "()V", "a", "b", "c", "Lh/e$b$a;", "Lh/e$b$b;", "Lh/e$b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: h.e$b$a */
        /* JADX INFO: compiled from: CRLiteManager.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lh/e$b$a;", "Lh/e$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f32554a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1984458511;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* JADX INFO: renamed from: h.e$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: CRLiteManager.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lh/e$b$b;", "Lh/e$b;", "", "millis", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Success extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long millis;

            public Success(long j10) {
                super(null);
                this.millis = j10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getMillis() {
                return this.millis;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && this.millis == ((Success) other).millis;
            }

            public int hashCode() {
                return Long.hashCode(this.millis);
            }

            public String toString() {
                return "Success(millis=" + this.millis + ")";
            }
        }

        /* JADX INFO: renamed from: h.e$b$c, reason: from toString */
        /* JADX INFO: compiled from: CRLiteManager.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lh/e$b$c;", "Lh/e$b;", "", "millis", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class UpToDate extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long millis;

            public UpToDate(long j10) {
                super(null);
                this.millis = j10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getMillis() {
                return this.millis;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpToDate) && this.millis == ((UpToDate) other).millis;
            }

            public int hashCode() {
                return Long.hashCode(this.millis);
            }

            public String toString() {
                return "UpToDate(millis=" + this.millis + ")";
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: h.e$c */
    /* JADX INFO: compiled from: CRLiteManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Lh/e$c;", "", "a", "b", "Lh/e$c$a;", "Lh/e$c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: h.e$c$a, reason: from toString */
        /* JADX INFO: compiled from: CRLiteManager.kt */
        @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lh/e$c$a;", "LM3/d$a;", "Lh/e$c;", "Lh/e$b;", "crLiteDBUpdate", "<init>", "(Lh/e$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lh/e$b;", "()Lh/e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Finished implements UpdateState.a, c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final b crLiteDBUpdate;

            public Finished(b crLiteDBUpdate) {
                Intrinsics3.m34267g(crLiteDBUpdate, "crLiteDBUpdate");
                this.crLiteDBUpdate = crLiteDBUpdate;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final b getCrLiteDBUpdate() {
                return this.crLiteDBUpdate;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Finished) && Intrinsics3.m34262b(this.crLiteDBUpdate, ((Finished) other).crLiteDBUpdate);
            }

            public int hashCode() {
                return this.crLiteDBUpdate.hashCode();
            }

            public String toString() {
                return "Finished(crLiteDBUpdate=" + this.crLiteDBUpdate + ")";
            }
        }

        /* JADX INFO: renamed from: h.e$c$b */
        /* JADX INFO: compiled from: CRLiteManager.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lh/e$c$b;", "", "Lh/e$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements UpdateState, c {

            /* JADX INFO: renamed from: a */
            public static final b f32558a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1037046746;
            }

            public String toString() {
                return "InProgress";
            }
        }
    }

    /* JADX INFO: renamed from: h.e$f */
    /* JADX INFO: compiled from: CRLiteManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Tuples<? extends Object, ? extends Boolean>> {

        /* JADX INFO: renamed from: e */
        public static final f f32571e = new f();

        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            return Tuples3.m27680a(c.b.f32558a, Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: h.e$g */
    /* JADX INFO: compiled from: CRLiteManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Tuples<? extends Object, ? extends Boolean>> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            long jM29410s6;
            long jCurrentTimeMillis;
            CoreLibsHttpRequestHelper coreLibsHttpRequestHelper = new CoreLibsHttpRequestHelper(CRLiteManager.this.httpClient);
            b bVarM29408T9 = CRLiteManager.this.m29408T9(CoreLibs.performCRLiteDBUpdate(coreLibsHttpRequestHelper), coreLibsHttpRequestHelper.getException());
            CRLiteManager cRLiteManager = CRLiteManager.this;
            CRLiteManager.f32549k.debug(cRLiteManager.m29409o7(bVarM29408T9));
            if (bVarM29408T9 instanceof b.Success) {
                jM29410s6 = ((b.Success) bVarM29408T9).getMillis();
                jCurrentTimeMillis = System.currentTimeMillis();
            } else if (bVarM29408T9 instanceof b.UpToDate) {
                jM29410s6 = ((b.UpToDate) bVarM29408T9).getMillis();
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (!(bVarM29408T9 instanceof b.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                jM29410s6 = cRLiteManager.m29410s6();
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            cRLiteManager.m29406C7(jM29410s6 + jCurrentTimeMillis);
            return Tuples3.m27680a(new c.Finished(bVarM29408T9), Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CRLiteManager(DevSettingsStorage storage, HttpClient httpClient, Threading threading) {
        super("crlite", threading);
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.httpClient = httpClient;
        this.assistant = new a();
    }

    /* JADX INFO: renamed from: C7 */
    public final void m29406C7(long j10) {
        this.storage.mo2532b(Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: N6 */
    public final long m29407N6() {
        Long lMo2534d = this.storage.mo2534d();
        return lMo2534d != null ? lMo2534d.longValue() : this.assistant.getDefaultCrLiteRecommendedUpdateTime();
    }

    /* JADX INFO: renamed from: T9 */
    public final b m29408T9(CoreLibs.UpdateResult updateResult, Exception exc) {
        if (updateResult == null) {
            return b.a.f32554a;
        }
        if (exc != null) {
            return b.a.f32554a;
        }
        long j10 = updateResult.timeToNextUpdateSeconds;
        if (j10 <= 0 || !updateResult.updated) {
            return (j10 <= 0 || updateResult.updated) ? new b.UpToDate(43200000L) : new b.UpToDate(j10 * 1000);
        }
        return new b.Success(j10 * 1000);
    }

    /* JADX INFO: renamed from: o7 */
    public final String m29409o7(b bVar) {
        if (bVar instanceof b.a) {
            return "CRLite DB update failed";
        }
        if (bVar instanceof b.UpToDate) {
            return "CRLite DB is up to date, next update in " + ((b.UpToDate) bVar).getMillis() + " milliseconds";
        }
        if (!(bVar instanceof b.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        return "CRLite DB has been updated, next update in " + ((b.Success) bVar).getMillis() + " milliseconds";
    }

    /* JADX INFO: renamed from: s6 */
    public final long m29410s6() {
        return ((long) (Random3.INSTANCE.mo40003e(10, 50) * 60)) * 1000;
    }

    @Override // p124M3.UpdatableModule
    /* JADX INFO: renamed from: z */
    public List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> mo1070z() {
        return Collections4.m28627p(f.f32571e, new g());
    }

    /* JADX INFO: renamed from: h.e$e */
    /* JADX INFO: compiled from: CRLiteManager.kt */
    @Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, m34209d2 = {"Lh/e$e;", "", "Lk1/d;", "updateManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "", "retryOnFailure", "<init>", "(Lk1/d;Lm3/e;Lm3/N;Z)V", "LF3/g;", "state", "Le7/E;", "h", "(LF3/g;)V", "LM3/d;", "updateState", "Lm3/k;", "latch", "g", "(LM3/d;Lm3/k;)V", "a", "Lk1/d;", "b", "Lm3/e;", "c", "Z", "Lm3/L;", DateTokenConverter.CONVERTER_KEY, "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "subscriptions", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e {

        /* JADX INFO: renamed from: g */
        public static final Logger2 f32560g = LoggerFactory.f756a.m1215b(Reflection.m34216b(e.class));

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final UpdateManager2 updateManager;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Bus bus;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean retryOnFailure;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final SerialWorkExecutor singleThread;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final ArrayList<Subscription2> subscriptions;

        /* JADX INFO: renamed from: h.e$e$a */
        /* JADX INFO: compiled from: CRLiteManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ConnectivityStateChanged, Unit> {
            public a(Object obj) {
                super(1, obj, e.class, "onInternetStateChanged", "onInternetStateChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m29423b(ConnectivityStateChanged p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((e) this.receiver).m29422h(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConnectivityStateChanged connectivityStateChanged) {
                m29423b(connectivityStateChanged);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: h.e$e$c */
        /* JADX INFO: compiled from: CRLiteManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConnectivityStateChanged f32566e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ e f32567i;

            /* JADX INFO: renamed from: h.e$e$c$a */
            /* JADX INFO: compiled from: CRLiteManager.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ e f32568e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C9591k f32569i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(e eVar, C9591k c9591k) {
                    super(1);
                    this.f32568e = eVar;
                    this.f32569i = c9591k;
                }

                /* JADX INFO: renamed from: a */
                public final void m29424a(UpdateState it) {
                    Intrinsics3.m34267g(it, "it");
                    this.f32568e.m29421g(it, this.f32569i);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m29424a(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: h.e$e$c$b */
            /* JADX INFO: compiled from: CRLiteManager.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class b {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f32570a;

                static {
                    int[] iArr = new int[InternetState.values().length];
                    try {
                        iArr[InternetState.Unavailable.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[InternetState.Connecting.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[InternetState.Available.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f32570a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ConnectivityStateChanged connectivityStateChanged, e eVar) {
                super(0);
                this.f32566e = connectivityStateChanged;
                this.f32567i = eVar;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                e.f32560g.debug("Internet state changed to " + this.f32566e + ", let's check if CRLite DB should be updated on application start up");
                int i10 = b.f32570a[this.f32566e.getNewConnectivityState().getInternetState().ordinal()];
                if (i10 == 1 || i10 == 2) {
                    ConnectivityStateChanged connectivityStateChanged = this.f32566e;
                    e.f32560g.debug("Cannot perform CRLite DB update with connectivity state '" + connectivityStateChanged.getNewConnectivityState().getInternetState() + "'");
                    return;
                }
                if (i10 != 3) {
                    return;
                }
                if (this.f32567i.updateManager.m7848a("crlite")) {
                    C9591k c9591k = new C9591k(1);
                    this.f32567i.updateManager.m7850c("crlite", new a(this.f32567i, c9591k));
                    c9591k.m35026a();
                } else {
                    e eVar = this.f32567i;
                    e.f32560g.debug("Cannot perform CRLite DB update since no UpdatableModules registered for 'crlite' id");
                    Bus.a.m35008c(eVar.bus, eVar.subscriptions, false, 2, null);
                }
            }
        }

        public e(UpdateManager2 updateManager, Bus bus, Threading threading, boolean z9) {
            Intrinsics3.m34267g(updateManager, "updateManager");
            Intrinsics3.m34267g(bus, "bus");
            Intrinsics3.m34267g(threading, "threading");
            this.updateManager = updateManager;
            this.bus = bus;
            this.retryOnFailure = z9;
            this.singleThread = threading.mo34954b("initial-crlite-update");
            ArrayList<Subscription2> arrayList = new ArrayList<>();
            this.subscriptions = arrayList;
            arrayList.add(bus.mo35002b(Reflection.m34216b(ConnectivityStateChanged.class), false, true, true, new a(this)));
            f32560g.info("InitialCRLiteUpdateAssistant is initialized");
        }

        /* JADX INFO: renamed from: g */
        public final void m29421g(UpdateState updateState, C9591k latch) {
            c cVar = updateState instanceof c ? (c) updateState : null;
            if (cVar == null) {
                f32560g.debug("An unexpected state '" + updateState + "' was received");
                latch.m35028c();
                Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
                return;
            }
            if (Intrinsics3.m34262b(cVar, c.b.f32558a)) {
                f32560g.debug("CRLite DB update is in progress");
                return;
            }
            if (cVar instanceof c.Finished) {
                c.Finished finished = (c.Finished) cVar;
                f32560g.debug("CRLite DB update finished with state: '" + finished.getCrLiteDBUpdate() + "'");
                if ((!(finished.getCrLiteDBUpdate() instanceof b.a)) || !this.retryOnFailure) {
                    Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
                }
                latch.m35028c();
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m29422h(ConnectivityStateChanged state) {
            this.singleThread.mo34931d(new c(state, this));
        }

        public /* synthetic */ e(UpdateManager2 updateManager2, Bus bus, Threading threading, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(updateManager2, bus, threading, (i10 & 8) != 0 ? false : z9);
        }
    }
}
