package p554I2;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p513w.DeviceManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.I, reason: use source file name */
/* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 #2\u00020\u0001:\u0005:\u001b\u001d!'B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ%\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010-R\u0016\u00109\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, m34209d2 = {"LI2/I;", "LM5/a;", "LJ/i;", "httpsFilteringManager", "Lw/a;", "deviceManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LJ/i;Lw/a;LJ3/t;Lm3/N;)V", "Le7/E;", "m", "()V", "", "enabled", "n", "(Z)V", "p", "Le7/n;", "Lw/a$b;", "Lw/a$a;", "from", "LI2/I$a;", "o", "(Le7/n;)LI2/I$a;", "b", "LJ/i;", "c", "Lw/a;", "Lg5/l;", "LI2/I$c;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "l", "()Lg5/l;", "liveData", "Lm3/L;", "e", "Lm3/L;", "singleThread", "", "LI2/I$d;", "f", "Ljava/util/List;", "installationStepsRedirectToSettings", "g", "installationStepsCopyAndRedirect", "h", "installationStepsCopyAndRedirectAlternative", IntegerTokenConverter.CONVERTER_KEY, "installationStepsHonorCopyAndRedirect", "j", "installationStepsColorOsCopyAndRedirect", "k", "Z", "additionalTooltipExpanded", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsInstallCaViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DeviceManager deviceManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> liveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<d> installationStepsRedirectToSettings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List<d> installationStepsCopyAndRedirect;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final List<d> installationStepsCopyAndRedirectAlternative;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<d> installationStepsHonorCopyAndRedirect;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final List<d> installationStepsColorOsCopyAndRedirect;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean additionalTooltipExpanded;

    /* JADX INFO: renamed from: I2.I$a */
    /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b*\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tR\u0011\u0010\f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+¨\u0006,"}, m34209d2 = {"LI2/I$a;", "", "", "fallbackTextResId", "fillableTextResId", "<init>", "(Ljava/lang/String;III)V", "I", "getFallbackTextResId", "()I", "getFillableTextResId", "getManEntryToReturnTo", "manEntryToReturnTo", "GooglePixel11", "GooglePixel12", "GooglePixel13", "GooglePixel14", "GooglePixel15", "Honor12", "Honor13", "Honor14", "Honor15", "Huawei12", "Motorola11", "Motorola13", "Motorola14", "OnePlus11", "OnePlus13", "Oppo12", "Oppo13", "Oppo14", "Oppo15", "Realme13", "Realme14", "Samsung11", "Samsung12", "Samsung13", "Samsung14", "Samsung15", "Sony14", "Sony15", "Vivo11", "Vivo14", "Xiaomi13", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        GooglePixel11(C7996l.f28598Bd, C7996l.f28641Cd),
        GooglePixel12(C7996l.f28598Bd, C7996l.f28641Cd),
        GooglePixel13(C7996l.f28684Dd, C7996l.f28727Ed),
        GooglePixel14(C7996l.f30469td, C7996l.f30512ud),
        GooglePixel15(C7996l.f30469td, C7996l.f30512ud),
        Honor12(C7996l.f29954hd, C7996l.f29997id),
        Honor13(C7996l.f30039jd, C7996l.f30082kd),
        Honor14(C7996l.f30125ld, C7996l.f30168md),
        Honor15(C7996l.f30211nd, C7996l.f30254od),
        Huawei12(C7996l.f30297pd, C7996l.f30340qd),
        Motorola11(C7996l.f29275Rd, C7996l.f29317Sd),
        Motorola13(C7996l.f30383rd, C7996l.f30426sd),
        Motorola14(C7996l.f30469td, C7996l.f30512ud),
        OnePlus11(C7996l.f30555vd, C7996l.f30598wd),
        OnePlus13(C7996l.f30641xd, C7996l.f30684yd),
        Oppo12(C7996l.f30641xd, C7996l.f30684yd),
        Oppo13(C7996l.f30641xd, C7996l.f30684yd),
        Oppo14(C7996l.f30727zd, C7996l.f28555Ad),
        Oppo15(C7996l.f30641xd, C7996l.f30684yd),
        Realme13(C7996l.f30641xd, C7996l.f30684yd),
        Realme14(C7996l.f30727zd, C7996l.f28555Ad),
        Samsung11(C7996l.f28770Fd, C7996l.f28813Gd),
        Samsung12(C7996l.f28770Fd, C7996l.f28813Gd),
        Samsung13(C7996l.f28855Hd, C7996l.f28897Id),
        Samsung14(C7996l.f28939Jd, C7996l.f28981Kd),
        Samsung15(C7996l.f28939Jd, C7996l.f28981Kd),
        Sony14(C7996l.f29023Ld, C7996l.f29065Md),
        Sony15(C7996l.f29023Ld, C7996l.f29065Md),
        Vivo11(C7996l.f29107Nd, C7996l.f29149Od),
        Vivo14(C7996l.f28598Bd, C7996l.f28641Cd),
        Xiaomi13(C7996l.f29191Pd, C7996l.f29233Qd);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final int fallbackTextResId;
        private final int fillableTextResId;

        /* JADX INFO: renamed from: I2.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C10911a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3911a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.GooglePixel11.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.GooglePixel12.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.GooglePixel13.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.GooglePixel14.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.GooglePixel15.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.Samsung11.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.Samsung12.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[a.Samsung13.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[a.Samsung14.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[a.Samsung15.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[a.Honor12.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[a.Honor13.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[a.Honor14.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[a.Honor15.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[a.Huawei12.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[a.Motorola11.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[a.Motorola13.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[a.Motorola14.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[a.OnePlus11.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[a.OnePlus13.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[a.Oppo12.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[a.Oppo13.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[a.Oppo14.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[a.Oppo15.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[a.Realme13.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[a.Realme14.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[a.Sony14.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[a.Sony15.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[a.Vivo11.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[a.Vivo14.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[a.Xiaomi13.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                f3911a = iArr;
            }
        }

        a(int i10, int i11) {
            this.fallbackTextResId = i10;
            this.fillableTextResId = i11;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public final int getFallbackTextResId() {
            return this.fallbackTextResId;
        }

        public final int getFillableTextResId() {
            return this.fillableTextResId;
        }

        public final int getManEntryToReturnTo() {
            switch (C10911a.f3911a[ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    return 3;
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    return 4;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: renamed from: I2.I$c, reason: from toString */
    /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J^\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b \u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\b)\u0010\u0014¨\u0006,"}, m34209d2 = {"LI2/I$c;", "", "", "certInstalled", "certAndIntermediateCertInstalled", "", "LI2/I$d;", "installationSteps", "LI2/I$a;", "additionalTooltipType", "LI2/I$e;", "settingsNavigationType", "tooltipExpanded", "", "certificateLabelId", "<init>", "(ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;)V", "a", "(ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;)LI2/I$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", DateTokenConverter.CONVERTER_KEY, "c", "Ljava/util/List;", "g", "()Ljava/util/List;", "LI2/I$a;", "()LI2/I$a;", "LI2/I$e;", "h", "()LI2/I$e;", "f", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean certInstalled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean certAndIntermediateCertInstalled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<d> installationSteps;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final a additionalTooltipType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final e settingsNavigationType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean tooltipExpanded;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String certificateLabelId;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(boolean z9, boolean z10, List<? extends d> installationSteps, a aVar, e settingsNavigationType, boolean z11, String certificateLabelId) {
            Intrinsics3.m34267g(installationSteps, "installationSteps");
            Intrinsics3.m34267g(settingsNavigationType, "settingsNavigationType");
            Intrinsics3.m34267g(certificateLabelId, "certificateLabelId");
            this.certInstalled = z9;
            this.certAndIntermediateCertInstalled = z10;
            this.installationSteps = installationSteps;
            this.additionalTooltipType = aVar;
            this.settingsNavigationType = settingsNavigationType;
            this.tooltipExpanded = z11;
            this.certificateLabelId = certificateLabelId;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Configuration m5008b(Configuration configuration, boolean z9, boolean z10, List list, a aVar, e eVar, boolean z11, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z9 = configuration.certInstalled;
            }
            if ((i10 & 2) != 0) {
                z10 = configuration.certAndIntermediateCertInstalled;
            }
            boolean z12 = z10;
            if ((i10 & 4) != 0) {
                list = configuration.installationSteps;
            }
            List list2 = list;
            if ((i10 & 8) != 0) {
                aVar = configuration.additionalTooltipType;
            }
            a aVar2 = aVar;
            if ((i10 & 16) != 0) {
                eVar = configuration.settingsNavigationType;
            }
            e eVar2 = eVar;
            if ((i10 & 32) != 0) {
                z11 = configuration.tooltipExpanded;
            }
            boolean z13 = z11;
            if ((i10 & 64) != 0) {
                str = configuration.certificateLabelId;
            }
            return configuration.m5009a(z9, z12, list2, aVar2, eVar2, z13, str);
        }

        /* JADX INFO: renamed from: a */
        public final Configuration m5009a(boolean certInstalled, boolean certAndIntermediateCertInstalled, List<? extends d> installationSteps, a additionalTooltipType, e settingsNavigationType, boolean tooltipExpanded, String certificateLabelId) {
            Intrinsics3.m34267g(installationSteps, "installationSteps");
            Intrinsics3.m34267g(settingsNavigationType, "settingsNavigationType");
            Intrinsics3.m34267g(certificateLabelId, "certificateLabelId");
            return new Configuration(certInstalled, certAndIntermediateCertInstalled, installationSteps, additionalTooltipType, settingsNavigationType, tooltipExpanded, certificateLabelId);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final a getAdditionalTooltipType() {
            return this.additionalTooltipType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getCertAndIntermediateCertInstalled() {
            return this.certAndIntermediateCertInstalled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getCertInstalled() {
            return this.certInstalled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.certInstalled == configuration.certInstalled && this.certAndIntermediateCertInstalled == configuration.certAndIntermediateCertInstalled && Intrinsics3.m34262b(this.installationSteps, configuration.installationSteps) && this.additionalTooltipType == configuration.additionalTooltipType && this.settingsNavigationType == configuration.settingsNavigationType && this.tooltipExpanded == configuration.tooltipExpanded && Intrinsics3.m34262b(this.certificateLabelId, configuration.certificateLabelId);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getCertificateLabelId() {
            return this.certificateLabelId;
        }

        /* JADX INFO: renamed from: g */
        public final List<d> m5014g() {
            return this.installationSteps;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final e getSettingsNavigationType() {
            return this.settingsNavigationType;
        }

        public int hashCode() {
            int iHashCode = ((((Boolean.hashCode(this.certInstalled) * 31) + Boolean.hashCode(this.certAndIntermediateCertInstalled)) * 31) + this.installationSteps.hashCode()) * 31;
            a aVar = this.additionalTooltipType;
            return ((((((iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31) + this.settingsNavigationType.hashCode()) * 31) + Boolean.hashCode(this.tooltipExpanded)) * 31) + this.certificateLabelId.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getTooltipExpanded() {
            return this.tooltipExpanded;
        }

        public String toString() {
            return "Configuration(certInstalled=" + this.certInstalled + ", certAndIntermediateCertInstalled=" + this.certAndIntermediateCertInstalled + ", installationSteps=" + this.installationSteps + ", additionalTooltipType=" + this.additionalTooltipType + ", settingsNavigationType=" + this.settingsNavigationType + ", tooltipExpanded=" + this.tooltipExpanded + ", certificateLabelId=" + this.certificateLabelId + ")";
        }
    }

    /* JADX INFO: renamed from: I2.I$d */
    /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"LI2/I$d;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "LI2/I$d$a;", "LI2/I$d$b;", "LI2/I$d$c;", "LI2/I$d$d;", "LI2/I$d$e;", "LI2/I$d$f;", "LI2/I$d$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface d {

        /* JADX INFO: renamed from: I2.I$d$a */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/I$d$a;", "LI2/I$d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements d {

            /* JADX INFO: renamed from: a */
            public static final a f3919a = new a();
        }

        /* JADX INFO: renamed from: I2.I$d$b */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/I$d$b;", "LI2/I$d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements d {

            /* JADX INFO: renamed from: a */
            public static final b f3920a = new b();
        }

        /* JADX INFO: renamed from: I2.I$d$c */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/I$d$c;", "LI2/I$d;", "", "settingsLabelIdentifier", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String settingsLabelIdentifier;

            public c(String settingsLabelIdentifier) {
                Intrinsics3.m34267g(settingsLabelIdentifier, "settingsLabelIdentifier");
                this.settingsLabelIdentifier = settingsLabelIdentifier;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getSettingsLabelIdentifier() {
                return this.settingsLabelIdentifier;
            }
        }

        /* JADX INFO: renamed from: I2.I$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/I$d$d;", "LI2/I$d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10912d implements d {

            /* JADX INFO: renamed from: a */
            public static final C10912d f3922a = new C10912d();
        }

        /* JADX INFO: renamed from: I2.I$d$e */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/I$d$e;", "LI2/I$d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e implements d {

            /* JADX INFO: renamed from: a */
            public static final e f3923a = new e();
        }

        /* JADX INFO: renamed from: I2.I$d$f */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/I$d$f;", "LI2/I$d;", "", "settingsLabelIdentifier", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String settingsLabelIdentifier;

            /* JADX WARN: Multi-variable type inference failed */
            public f() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getSettingsLabelIdentifier() {
                return this.settingsLabelIdentifier;
            }

            public f(String settingsLabelIdentifier) {
                Intrinsics3.m34267g(settingsLabelIdentifier, "settingsLabelIdentifier");
                this.settingsLabelIdentifier = settingsLabelIdentifier;
            }

            public /* synthetic */ f(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "ca_certificate" : str);
            }
        }

        /* JADX INFO: renamed from: I2.I$d$g */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m34209d2 = {"LI2/I$d$g;", "LI2/I$d;", "", "settingsLabelIdentifier1", "settingsLabelIdentifier2", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String settingsLabelIdentifier1;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final String settingsLabelIdentifier2;

            public g(String settingsLabelIdentifier1, String settingsLabelIdentifier2) {
                Intrinsics3.m34267g(settingsLabelIdentifier1, "settingsLabelIdentifier1");
                Intrinsics3.m34267g(settingsLabelIdentifier2, "settingsLabelIdentifier2");
                this.settingsLabelIdentifier1 = settingsLabelIdentifier1;
                this.settingsLabelIdentifier2 = settingsLabelIdentifier2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getSettingsLabelIdentifier1() {
                return this.settingsLabelIdentifier1;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getSettingsLabelIdentifier2() {
                return this.settingsLabelIdentifier2;
            }
        }
    }

    /* JADX INFO: renamed from: I2.I$e */
    /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/I$e;", "", "<init>", "(Ljava/lang/String;I)V", "Settings", "SecuritySettings", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum e {
        Settings,
        SecuritySettings;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.I$f */
    /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.I$f$a */
        /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3928a;

            static {
                int[] iArr = new int[DeviceManager.b.values().length];
                try {
                    iArr[DeviceManager.b.Google.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DeviceManager.b.Samsung.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DeviceManager.b.Vivo.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DeviceManager.b.Oppo.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DeviceManager.b.Realme.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DeviceManager.b.OnePlus.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DeviceManager.b.Honor.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[DeviceManager.b.Huawei.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[DeviceManager.b.Motorola.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[DeviceManager.b.Sony.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[DeviceManager.b.Xiaomi.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[DeviceManager.b.Other.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                f3928a = iArr;
            }
        }

        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List list;
            e eVar;
            HttpsFilteringState httpsFilteringStateMo6546B4 = HttpsInstallCaViewModel.this.httpsFilteringManager.mo6546B4();
            boolean zM6683d = httpsFilteringStateMo6546B4.m6683d();
            boolean zM6680a = httpsFilteringStateMo6546B4.m6680a();
            RealTimeLiveData<Configuration> realTimeLiveDataM5003l = HttpsInstallCaViewModel.this.m5003l();
            DeviceManager.b deviceBrand = HttpsInstallCaViewModel.this.deviceManager.getDeviceBrand();
            int[] iArr = a.f3928a;
            switch (iArr[deviceBrand.ordinal()]) {
                case 1:
                case 2:
                    list = HttpsInstallCaViewModel.this.installationStepsRedirectToSettings;
                    break;
                case 3:
                    list = HttpsInstallCaViewModel.this.installationStepsCopyAndRedirectAlternative;
                    break;
                case 4:
                case 5:
                case 6:
                    list = HttpsInstallCaViewModel.this.installationStepsColorOsCopyAndRedirect;
                    break;
                case 7:
                    list = HttpsInstallCaViewModel.this.installationStepsHonorCopyAndRedirect;
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    list = HttpsInstallCaViewModel.this.installationStepsCopyAndRedirect;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            List list2 = list;
            HttpsInstallCaViewModel httpsInstallCaViewModel = HttpsInstallCaViewModel.this;
            a aVarM5006o = httpsInstallCaViewModel.m5006o(Tuples3.m27680a(httpsInstallCaViewModel.deviceManager.getDeviceBrand(), HttpsInstallCaViewModel.this.deviceManager.getAndroidVersion()));
            switch (iArr[HttpsInstallCaViewModel.this.deviceManager.getDeviceBrand().ordinal()]) {
                case 1:
                case 2:
                    eVar = e.SecuritySettings;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    eVar = e.Settings;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            realTimeLiveDataM5003l.postValue(new Configuration(zM6683d, zM6680a, list2, aVarM5006o, eVar, HttpsInstallCaViewModel.this.additionalTooltipExpanded, "ca_certificate"));
        }
    }

    /* JADX INFO: renamed from: I2.I$g */
    /* JADX INFO: compiled from: HttpsInstallCaViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3930i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f3930i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsInstallCaViewModel.this.httpsFilteringManager.mo6563R7(this.f3930i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HttpsInstallCaViewModel(HttpsFilteringManager httpsFilteringManager, DeviceManager deviceManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(deviceManager, "deviceManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.httpsFilteringManager = httpsFilteringManager;
        this.deviceManager = deviceManager;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("https-install-ca-view-model");
        int i10 = 1;
        d.f fVar = new d.f(null, i10, 0 == true ? 1 : 0);
        d.a aVar = d.a.f3919a;
        d.b bVar = d.b.f3920a;
        this.installationStepsRedirectToSettings = Collections4.m28627p(d.C10912d.f3922a, fVar, aVar, bVar);
        d.c cVar = new d.c("ca_certificate");
        d.e eVar = d.e.f3923a;
        this.installationStepsCopyAndRedirect = Collections4.m28627p(cVar, eVar, new d.f(0 == true ? 1 : 0, i10, 0 == true ? 1 : 0), aVar, bVar);
        this.installationStepsCopyAndRedirectAlternative = Collections4.m28627p(new d.c("credentials_install"), eVar, new d.g("credentials_install", "ca_certificate"), aVar, bVar);
        this.installationStepsHonorCopyAndRedirect = Collections4.m28627p(new d.c("credentials_install_nosdcard"), eVar, new d.f("ca_certificate"), aVar, bVar);
        this.installationStepsColorOsCopyAndRedirect = Collections4.m28627p(new d.c("oplus_credentials_install"), eVar, new d.f("ca_certificate"), aVar, bVar);
    }

    /* JADX INFO: renamed from: l */
    public final RealTimeLiveData<Configuration> m5003l() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: m */
    public final void m5004m() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: n */
    public final void m5005n(boolean enabled) {
        this.singleThread.mo34931d(new g(enabled));
    }

    /* JADX INFO: renamed from: o */
    public final a m5006o(Tuples<? extends DeviceManager.b, ? extends DeviceManager.a> from) {
        DeviceManager.b bVar = DeviceManager.b.Google;
        DeviceManager.a aVar = DeviceManager.a.Android_11;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar, aVar))) {
            return a.GooglePixel11;
        }
        DeviceManager.a aVar2 = DeviceManager.a.Android_12;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar, aVar2))) {
            return a.GooglePixel12;
        }
        DeviceManager.a aVar3 = DeviceManager.a.Android_13;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar, aVar3))) {
            return a.GooglePixel13;
        }
        DeviceManager.a aVar4 = DeviceManager.a.Android_14;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar, aVar4))) {
            return a.GooglePixel14;
        }
        DeviceManager.a aVar5 = DeviceManager.a.Android_15;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar, aVar5))) {
            return a.GooglePixel15;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(DeviceManager.b.Huawei, aVar2))) {
            return a.Huawei12;
        }
        DeviceManager.b bVar2 = DeviceManager.b.Motorola;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar2, aVar))) {
            return a.Motorola11;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar2, aVar3))) {
            return a.Motorola13;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar2, aVar4))) {
            return a.Motorola14;
        }
        DeviceManager.b bVar3 = DeviceManager.b.OnePlus;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar3, aVar))) {
            return a.OnePlus11;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar3, aVar3))) {
            return a.OnePlus13;
        }
        DeviceManager.b bVar4 = DeviceManager.b.Oppo;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar4, aVar2))) {
            return a.Oppo12;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar4, aVar3))) {
            return a.Oppo13;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar4, aVar4))) {
            return a.Oppo14;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar4, aVar5))) {
            return a.Oppo15;
        }
        DeviceManager.b bVar5 = DeviceManager.b.Realme;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar5, aVar3))) {
            return a.Realme13;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar5, aVar4))) {
            return a.Realme14;
        }
        DeviceManager.b bVar6 = DeviceManager.b.Samsung;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar6, aVar))) {
            return a.Samsung11;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar6, aVar2))) {
            return a.Samsung12;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar6, aVar3))) {
            return a.Samsung13;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar6, aVar4))) {
            return a.Samsung14;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar6, aVar5))) {
            return a.Samsung15;
        }
        DeviceManager.b bVar7 = DeviceManager.b.Sony;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar7, aVar4))) {
            return a.Sony14;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar7, aVar5))) {
            return a.Sony15;
        }
        DeviceManager.b bVar8 = DeviceManager.b.Vivo;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar8, aVar))) {
            return a.Vivo11;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar8, aVar4))) {
            return a.Vivo14;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(DeviceManager.b.Xiaomi, aVar3))) {
            return a.Xiaomi13;
        }
        DeviceManager.b bVar9 = DeviceManager.b.Honor;
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar9, aVar2))) {
            return a.Honor12;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar9, aVar3))) {
            return a.Honor13;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar9, aVar4))) {
            return a.Honor14;
        }
        if (Intrinsics3.m34262b(from, Tuples3.m27680a(bVar9, aVar5))) {
            return a.Honor15;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final void m5007p() {
        this.additionalTooltipExpanded = !this.additionalTooltipExpanded;
        Configuration value = this.liveData.getValue();
        if (value != null) {
            this.liveData.postValue(Configuration.m5008b(value, false, false, null, null, null, this.additionalTooltipExpanded, null, 95, null));
        }
    }
}
