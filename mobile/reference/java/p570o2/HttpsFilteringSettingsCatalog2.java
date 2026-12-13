package p570o2;

import androidx.annotation.StringRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Date;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p086I5.RootState;
import p090J.CertificateInfo;
import p090J.CertificateState;
import p090J.HttpsFilteringState;
import p090J.RootGeneration;
import p315e.C7986b;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.M, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b\"\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001f\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001f\"\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f\"\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%¨\u0006'"}, m34209d2 = {"LJ/l;", "state", "LI5/b;", "rootState", "", "magiskVersion", "Lo2/p;", "b", "(LJ/l;LI5/b;I)Lo2/p;", "LJ/c;", "certificateState", "g", "(LJ/c;)Lo2/p;", "installedResId", "reinstallResId", "Ljava/util/Date;", "date", "Lo2/F0;", "c", "(IILjava/util/Date;)Lo2/F0;", "f", "(Ljava/util/Date;)Lo2/F0;", DateTokenConverter.CONVERTER_KEY, "", "e", "(Ljava/util/Date;)Z", "a", "I", "attentionPaint", "descriptionPaint", "Lo2/F0$a;", "Lo2/F0$a;", "personalNotInstalled", "intermediateNotInstalled", "personalRequiresReinstall", "intermediateRequiresReinstall", "LC3/a;", "LC3/a;", "LOG", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class HttpsFilteringSettingsCatalog2 {

    /* JADX INFO: renamed from: a */
    public static final int f37805a;

    /* JADX INFO: renamed from: b */
    public static final int f37806b;

    /* JADX INFO: renamed from: c */
    public static final SettingText.Colored f37807c;

    /* JADX INFO: renamed from: d */
    public static final SettingText.Colored f37808d;

    /* JADX INFO: renamed from: e */
    public static final SettingText.Colored f37809e;

    /* JADX INFO: renamed from: f */
    public static final SettingText.Colored f37810f;

    /* JADX INFO: renamed from: g */
    public static final AsyncLoggerDecorator f37811g;

    /* JADX INFO: renamed from: o2.M$a */
    /* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37812a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37813b;

        static {
            int[] iArr = new int[RootGeneration.values().length];
            try {
                iArr[RootGeneration.Legacy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RootGeneration.Modern.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RootGeneration.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37812a = iArr;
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
                iArr2[CertificateState.PersonalInSystemStorageIntermediateNotInstalled.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemAndUserStorageIntermediateNotInstalled.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CertificateState.PersonalNotInstalledIntermediateInUserStorage.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CertificateState.PersonalInUserStorageIntermediateInUserStorage.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemAndUserStorageIntermediateInUserStorage.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CertificateState.PersonalInSystemStorageIntermediateInUserStorage.ordinal()] = 8;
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
            f37813b = iArr2;
        }
    }

    static {
        int i10 = C7986b.f27271E;
        f37805a = i10;
        f37806b = C7986b.f27269C;
        f37807c = new SettingText.Colored(i10, new SettingText.Resource(C7996l.f28777Fk, null, 2, null));
        f37808d = new SettingText.Colored(i10, new SettingText.Resource(C7996l.f28605Bk, null, 2, null));
        f37809e = new SettingText.Colored(i10, new SettingText.Resource(C7996l.f28820Gk, null, 2, null));
        f37810f = new SettingText.Colored(i10, new SettingText.Resource(C7996l.f28648Ck, null, 2, null));
        f37811g = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(HttpsFilteringSettingsCatalog.class)));
    }

    /* JADX INFO: renamed from: b */
    public static final CertificateRowTexts m35592b(HttpsFilteringState httpsFilteringState, RootState rootState, int i10) {
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        Date personalValidationDate = certificateInfo != null ? certificateInfo.getPersonalValidationDate() : null;
        Date intermediateValidationDate = certificateInfo != null ? certificateInfo.getIntermediateValidationDate() : null;
        CertificateState state = certificateInfo != null ? certificateInfo.getState() : null;
        switch (state == null ? -1 : a.f37813b[state.ordinal()]) {
            case -1:
            case 1:
                if (rootState instanceof RootState.a) {
                    return new CertificateRowTexts(f37807c, null);
                }
                if (rootState instanceof RootState.c) {
                    return new CertificateRowTexts(f37807c, f37808d);
                }
                throw new NoWhenBranchMatchedException();
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 2:
                if (rootState instanceof RootState.a) {
                    return new CertificateRowTexts(personalValidationDate == null ? f37807c : m35596f(personalValidationDate), null);
                }
                if (rootState instanceof RootState.c) {
                    return new CertificateRowTexts(personalValidationDate == null ? f37807c : m35596f(personalValidationDate), f37808d);
                }
                throw new NoWhenBranchMatchedException();
            case 3:
            case 4:
                if (rootState instanceof RootState.a) {
                    return m35597g(state);
                }
                if (rootState instanceof RootState.c) {
                    return new CertificateRowTexts(f37809e, f37808d);
                }
                throw new NoWhenBranchMatchedException();
            case 5:
                if (rootState instanceof RootState.a) {
                    return m35597g(state);
                }
                if (rootState instanceof RootState.c) {
                    return intermediateValidationDate == null ? new CertificateRowTexts(f37807c, f37808d) : new CertificateRowTexts(m35593c(C7996l.f28562Ak, C7996l.f28820Gk, intermediateValidationDate), f37807c);
                }
                throw new NoWhenBranchMatchedException();
            case 6:
                if (rootState instanceof RootState.a) {
                    return personalValidationDate == null ? new CertificateRowTexts(f37807c, null) : new CertificateRowTexts(m35596f(personalValidationDate), null);
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (personalValidationDate == null || intermediateValidationDate == null) {
                    return new CertificateRowTexts(f37807c, f37808d);
                }
                return new CertificateRowTexts(m35594d(intermediateValidationDate), m35595e(personalValidationDate) ? f37809e : new SettingText.Colored(f37805a, new SettingText.Resource(C7996l.f28691Dk, null, 2, null)));
            case 7:
                if (rootState instanceof RootState.a) {
                    return m35597g(state);
                }
                if (rootState instanceof RootState.c) {
                    return (personalValidationDate == null || intermediateValidationDate == null) ? new CertificateRowTexts(f37807c, f37808d) : new CertificateRowTexts(m35596f(personalValidationDate), m35594d(intermediateValidationDate));
                }
                throw new NoWhenBranchMatchedException();
            case 8:
                if (rootState instanceof RootState.a) {
                    return m35597g(state);
                }
                if (!(rootState instanceof RootState.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (personalValidationDate == null || intermediateValidationDate == null) {
                    return new CertificateRowTexts(f37807c, f37808d);
                }
                int i11 = a.f37812a[RootGeneration.INSTANCE.m6690a(((RootState.c) rootState).getRootType(), i10).ordinal()];
                if (i11 == 1) {
                    return new CertificateRowTexts(m35596f(personalValidationDate), m35594d(intermediateValidationDate));
                }
                if (i11 == 2 || i11 == 3) {
                    return new CertificateRowTexts(m35594d(intermediateValidationDate), f37809e);
                }
                throw new NoWhenBranchMatchedException();
            case 9:
            case 10:
                if (rootState instanceof RootState.a) {
                    return m35597g(state);
                }
                if (rootState instanceof RootState.c) {
                    return intermediateValidationDate == null ? new CertificateRowTexts(f37807c, f37808d) : new CertificateRowTexts(f37807c, f37810f);
                }
                throw new NoWhenBranchMatchedException();
            case 11:
            case 12:
                if (rootState instanceof RootState.a) {
                    return m35597g(state);
                }
                if (rootState instanceof RootState.c) {
                    return (personalValidationDate == null || intermediateValidationDate == null) ? new CertificateRowTexts(f37807c, f37808d) : new CertificateRowTexts(m35596f(personalValidationDate), f37810f);
                }
                throw new NoWhenBranchMatchedException();
            case 13:
            case 14:
            case 15:
            case 16:
                if (rootState instanceof RootState.a) {
                    return m35597g(state);
                }
                if (rootState instanceof RootState.c) {
                    return (personalValidationDate == null || intermediateValidationDate == null) ? new CertificateRowTexts(f37807c, f37808d) : new CertificateRowTexts(f37809e, f37810f);
                }
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final SettingText m35593c(@StringRes int i10, @StringRes int i11, Date date) {
        return m35595e(date) ? new SettingText.Colored(f37805a, new SettingText.Resource(i11, null, 2, null)) : new SettingText.Colored(f37806b, new SettingText.Dated(i10, date));
    }

    /* JADX INFO: renamed from: d */
    public static final SettingText m35594d(Date date) {
        return m35593c(C7996l.f28562Ak, C7996l.f28648Ck, date);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m35595e(Date date) {
        return date.before(new Date());
    }

    /* JADX INFO: renamed from: f */
    public static final SettingText m35596f(Date date) {
        return m35593c(C7996l.f28734Ek, C7996l.f28820Gk, date);
    }

    /* JADX INFO: renamed from: g */
    public static final CertificateRowTexts m35597g(CertificateState certificateState) {
        f37811g.info("Suspicious configuration was received with state =[" + certificateState.name() + "]");
        return new CertificateRowTexts(f37807c, null);
    }
}
