package p372j1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.Card;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.android.storage.LicenseExpirationPeriod;
import com.adguard.android.storage.PromoNotification;
import com.adguard.android.storage.TrialExpirationPeriod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p042E1.UiSettingsStorage;
import p320e4.DecodedValue;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Sets2;
import p349h0.UiSettingsImpExData;
import p530x5.Countable;
import p546z1.CallToBuyLicenseNotification;
import p546z1.LicenseExpirationNotification;
import p546z1.TrialExpirationNotification;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j1.d, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0002¢\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010(\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'R$\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020)8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00105\u001a\u0002002\u0006\u0010*\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010:\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b$\u00109R$\u0010=\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u00108\"\u0004\b<\u00109R$\u0010C\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010F\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR$\u0010I\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u00108\"\u0004\bH\u00109R$\u0010L\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010@\"\u0004\bK\u0010BR$\u0010O\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bM\u0010@\"\u0004\bN\u0010BR$\u0010R\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010@\"\u0004\bQ\u0010BR$\u0010U\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010@\"\u0004\bT\u0010BR$\u0010X\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bV\u00108\"\u0004\bW\u00109R$\u0010[\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bY\u0010\u000f\"\u0004\bZ\u0010'R$\u0010^\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\\\u0010\u000f\"\u0004\b]\u0010'R$\u0010a\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b_\u0010\u000f\"\u0004\b`\u0010'R$\u0010d\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bb\u0010\u000f\"\u0004\bc\u0010'R$\u0010g\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010\u000f\"\u0004\bf\u0010'R$\u0010j\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bh\u0010\u000f\"\u0004\bi\u0010'R0\u0010q\u001a\b\u0012\u0004\u0012\u00020l0k2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020l0k8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR4\u0010t\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010k2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010k8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR$\u0010w\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bu\u0010\u000f\"\u0004\bv\u0010'R(\u0010}\u001a\u0004\u0018\u00010x2\b\u0010*\u001a\u0004\u0018\u00010x8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R,\u0010\u0083\u0001\u001a\u0004\u0018\u00010~2\b\u0010*\u001a\u0004\u0018\u00010~8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R/\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0084\u00012\t\u0010*\u001a\u0005\u0018\u00010\u0084\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R/\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u0010*\u001a\u0005\u0018\u00010\u008a\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R7\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020)0\u0090\u00012\r\u0010*\u001a\t\u0012\u0004\u0012\u00020)0\u0090\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R'\u0010\u0098\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0096\u0001\u0010\u000f\"\u0005\b\u0097\u0001\u0010'R'\u0010\u009b\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0001\u0010\u000f\"\u0005\b\u009a\u0001\u0010'R'\u0010\u009e\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010\u000f\"\u0005\b\u009d\u0001\u0010'R'\u0010¡\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009f\u0001\u0010\u000f\"\u0005\b \u0001\u0010'¨\u0006£\u0001"}, m34209d2 = {"Lj1/d;", "Lj1/c;", "LE1/W;", "storage", "<init>", "(LE1/W;)V", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "stored", "U0", "(Lcom/adguard/android/storage/LicenseExpirationPeriod;)Lcom/adguard/android/storage/LicenseExpirationPeriod;", "Lcom/adguard/android/storage/TrialExpirationPeriod;", "K1", "(Lcom/adguard/android/storage/TrialExpirationPeriod;)Lcom/adguard/android/storage/TrialExpirationPeriod;", "", "G7", "()Z", "Le7/E;", "W9", "()V", "Lh0/a;", "D", "()Lh0/a;", "params", "z", "(Lh0/a;)V", "ea", "Pa", "u6", "D6", "Y5", "Wa", "P6", "i6", "c", "LE1/W;", DateTokenConverter.CONVERTER_KEY, "Z", "vb", "db", "(Z)V", "applicationUpdateSnackShownThisSession", "", "value", "R0", "()Ljava/lang/String;", "e2", "(Ljava/lang/String;)V", "whatsNewDialogShownLastVersion", "Lcom/adguard/android/storage/DatePeriod;", "F2", "()Lcom/adguard/android/storage/DatePeriod;", "T", "(Lcom/adguard/android/storage/DatePeriod;)V", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "n3", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "selectedNetworkTypeForRequestsOnStatisticsScreen", "V1", "H3", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "s", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "U1", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "selectedStatisticsSortedByForApplications", "d1", "D1", "selectedStatisticsSortedByForCompanies", "q0", "L0", "selectedNetworkTypeForDnsOnStatisticsScreen", "a1", "n2", "selectedSortedByOnAllDomainsStatisticsScreen", "k3", "N0", "selectedSortedByOnAllSubdomainsStatisticsScreen", "n", "J2", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "r", "y", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "c0", "Z0", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "e0", "c2", "foreverDismissedHttpsFilteringCard", "l0", "ha", "integrationDialogWasShown", "B3", "X6", "incompatibleVersionsDialogWasShown", "p3", "a7", "exitDialogShouldBeShown", "r3", "K6", "backgroundActivityCardShouldBeShown", "Q2", "F6", "privateBrowserOnboardingShouldBeShown", "", "Lcom/adguard/android/model/Card;", "z1", "()Ljava/util/List;", "H0", "(Ljava/util/List;)V", "hiddenHomeCards", "K", "s2", "applicableHomeCardIds", "Y0", "M5", "promoScreenShown", "Lcom/adguard/android/storage/PromoNotification;", "M", "()Lcom/adguard/android/storage/PromoNotification;", "S", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Lz1/j;", "q", "()Lz1/j;", "z2", "(Lz1/j;)V", "licenseExpirationNotification", "Lz1/r;", "t1", "()Lz1/r;", "K3", "(Lz1/r;)V", "trialExpirationNotification", "Lz1/b;", "d3", "()Lz1/b;", "u1", "(Lz1/b;)V", "callToBuyLicenseNotification", "", "X2", "()Ljava/util/Set;", "q1", "(Ljava/util/Set;)V", "processedFiltersUpdatesProblemsSnacks", "Y", "I9", "licenseOrTrialScreenExpiredShown", "I3", "t5", "notificationsDialogAlreadyShown", "E0", "U4", "showDeveloperToolsOnHomeScreen", IntegerTokenConverter.CONVERTER_KEY, "h9", "notificationsDialogShouldBeShown", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UiSettingsManagerImpl implements UiSettingsManager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final UiSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean applicationUpdateSnackShownThisSession;

    /* JADX INFO: renamed from: j1.d$a */
    /* JADX INFO: compiled from: UiSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\r\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010*\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0016\u0010)R\u001a\u0010,\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b+\u0010)R\u001a\u0010.\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b'\u0010)R\u001a\u0010/\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b\u0010\u0010)R\u001a\u00102\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b1\u0010)R\u001a\u00105\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u0010)R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000207068\u0006¢\u0006\f\n\u0004\b4\u00108\u001a\u0004\b!\u00109R\u001a\u0010=\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b<\u0010)R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8\u0006¢\u0006\f\n\u0004\b<\u0010@\u001a\u0004\b;\u0010AR\u001a\u0010C\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b-\u0010)R\u001a\u0010D\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010(\u001a\u0004\b0\u0010)R\u001a\u0010E\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b\n\u0010)R\u001a\u0010I\u001a\u00020?8\u0006X\u0086D¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bF\u0010HR\u001a\u0010K\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\bJ\u0010(\u001a\u0004\b3\u0010)¨\u0006L"}, m34209d2 = {"Lj1/d$a;", "", "<init>", "()V", "Lcom/adguard/android/storage/DatePeriod;", "b", "Lcom/adguard/android/storage/DatePeriod;", "()Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "c", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "k", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkTypeForUI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "f", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "groupedStatisticsSortedBy", "Lcom/adguard/android/storage/PromoNotification;", "e", "Lcom/adguard/android/storage/PromoNotification;", "r", "()Lcom/adguard/android/storage/PromoNotification;", "undecodablePromoNotification", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "q", "()Lcom/adguard/android/storage/LicenseExpirationPeriod;", "undecodableLicenseExpirationPeriod", "Lcom/adguard/android/storage/TrialExpirationPeriod;", "g", "Lcom/adguard/android/storage/TrialExpirationPeriod;", "s", "()Lcom/adguard/android/storage/TrialExpirationPeriod;", "undecodableTrialExpirationPeriod", "", "h", "Z", "()Z", "foreverDismissedHttpsFilteringCard", IntegerTokenConverter.CONVERTER_KEY, "integrationDialogWasShown", "j", "incompatibleVersionsDialogWasShown", "exitDialogShouldBeShown", "l", "a", "backgroundActivityCardShouldBeShown", "m", "n", "privateBrowserOnboardingShouldBeShown", "", "Lcom/adguard/android/model/Card;", "Ljava/util/List;", "()Ljava/util/List;", "hiddenHomeCards", "o", "p", "promoScreenShown", "", "", "Ljava/util/Set;", "()Ljava/util/Set;", "processedFiltersUpdatesProblemsSnacks", "licenseOrTrialScreenExpiredShown", "notificationsDialogAlreadyShown", "developerToolsOnHomeScreen", "t", "Ljava/lang/String;", "()Ljava/lang/String;", "whatsNewDialogVersion", "u", "notificationsDialogShouldBeShown", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final boolean foreverDismissedHttpsFilteringCard = false;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public static final boolean integrationDialogWasShown = false;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public static final boolean incompatibleVersionsDialogWasShown = false;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public static final boolean promoScreenShown = false;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public static final boolean licenseOrTrialScreenExpiredShown = false;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public static final boolean notificationsDialogAlreadyShown = false;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public static final boolean developerToolsOnHomeScreen = false;

        /* JADX INFO: renamed from: a */
        public static final a f35998a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final DatePeriod datePeriod = DatePeriod.AllTime;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final NetworkTypeForUI networkTypeForUI = NetworkTypeForUI.Any;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final GroupedStatisticsSortedBy groupedStatisticsSortedBy = GroupedStatisticsSortedBy.MostBlocked;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final PromoNotification undecodablePromoNotification = PromoNotification.FirstDay;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final LicenseExpirationPeriod undecodableLicenseExpirationPeriod = LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final TrialExpirationPeriod undecodableTrialExpirationPeriod = TrialExpirationPeriod.ThreeDaysBeforeExpiration;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public static final boolean exitDialogShouldBeShown = true;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public static final boolean backgroundActivityCardShouldBeShown = true;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public static final boolean privateBrowserOnboardingShouldBeShown = true;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public static final List<Card> hiddenHomeCards = Collections4.m28624m();

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public static final Set<String> processedFiltersUpdatesProblemsSnacks = Sets2.m28321d();

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public static final String whatsNewDialogVersion = "4.0";

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public static final boolean notificationsDialogShouldBeShown = true;

        /* JADX INFO: renamed from: a */
        public final boolean m33032a() {
            return backgroundActivityCardShouldBeShown;
        }

        /* JADX INFO: renamed from: b */
        public final DatePeriod m33033b() {
            return datePeriod;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m33034c() {
            return developerToolsOnHomeScreen;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m33035d() {
            return exitDialogShouldBeShown;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m33036e() {
            return foreverDismissedHttpsFilteringCard;
        }

        /* JADX INFO: renamed from: f */
        public final GroupedStatisticsSortedBy m33037f() {
            return groupedStatisticsSortedBy;
        }

        /* JADX INFO: renamed from: g */
        public final List<Card> m33038g() {
            return hiddenHomeCards;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m33039h() {
            return incompatibleVersionsDialogWasShown;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m33040i() {
            return integrationDialogWasShown;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m33041j() {
            return licenseOrTrialScreenExpiredShown;
        }

        /* JADX INFO: renamed from: k */
        public final NetworkTypeForUI m33042k() {
            return networkTypeForUI;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m33043l() {
            return notificationsDialogAlreadyShown;
        }

        /* JADX INFO: renamed from: m */
        public final boolean m33044m() {
            return notificationsDialogShouldBeShown;
        }

        /* JADX INFO: renamed from: n */
        public final boolean m33045n() {
            return privateBrowserOnboardingShouldBeShown;
        }

        /* JADX INFO: renamed from: o */
        public final Set<String> m33046o() {
            return processedFiltersUpdatesProblemsSnacks;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m33047p() {
            return promoScreenShown;
        }

        /* JADX INFO: renamed from: q */
        public final LicenseExpirationPeriod m33048q() {
            return undecodableLicenseExpirationPeriod;
        }

        /* JADX INFO: renamed from: r */
        public final PromoNotification m33049r() {
            return undecodablePromoNotification;
        }

        /* JADX INFO: renamed from: s */
        public final TrialExpirationPeriod m33050s() {
            return undecodableTrialExpirationPeriod;
        }

        /* JADX INFO: renamed from: t */
        public final String m33051t() {
            return whatsNewDialogVersion;
        }
    }

    public UiSettingsManagerImpl(UiSettingsStorage storage) {
        Intrinsics3.m34267g(storage, "storage");
        this.storage = storage;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: B3 */
    public boolean mo32956B3() {
        Boolean boolMo2423B3 = this.storage.mo2423B3();
        return boolMo2423B3 != null ? boolMo2423B3.booleanValue() : a.f35998a.m33039h();
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public UiSettingsImpExData mo1066sb() {
        DatePeriod datePeriodMo32960F2 = mo32960F2();
        NetworkTypeForUI networkTypeForUIMo33008n3 = mo33008n3();
        NetworkTypeForUI networkTypeForUIMo32982V1 = mo32982V1();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo33015s = mo33015s();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo32995d1 = mo32995d1();
        NetworkTypeForUI networkTypeForUIMo33011q0 = mo33011q0();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo32992a1 = mo32992a1();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo33004k3 = mo33004k3();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo33006n = mo33006n();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo33013r = mo33013r();
        NetworkTypeForUI networkTypeForUIMo32994c0 = mo32994c0();
        boolean zMo32998e0 = mo32998e0();
        boolean zMo33005l0 = mo33005l0();
        boolean zMo33009p3 = mo33009p3();
        return new UiSettingsImpExData(datePeriodMo32960F2, networkTypeForUIMo33008n3, networkTypeForUIMo32982V1, groupedStatisticsSortedByMo33015s, groupedStatisticsSortedByMo32995d1, networkTypeForUIMo33011q0, groupedStatisticsSortedByMo32992a1, groupedStatisticsSortedByMo33004k3, groupedStatisticsSortedByMo33006n, groupedStatisticsSortedByMo33013r, networkTypeForUIMo32994c0, Boolean.valueOf(zMo32998e0), Boolean.valueOf(zMo33005l0), Boolean.valueOf(zMo33009p3), m33027R0(), Boolean.valueOf(mo32977Q2()), mo33023z1(), Boolean.valueOf(mo32959E0()));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: D1 */
    public void mo32957D1(GroupedStatisticsSortedBy value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2424D1(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: D6 */
    public void mo32958D6() {
        this.storage.mo2427H0(null);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: E0 */
    public boolean mo32959E0() {
        Boolean boolMo2425E0 = this.storage.mo2425E0();
        return boolMo2425E0 != null ? boolMo2425E0.booleanValue() : a.f35998a.m33034c();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: F2 */
    public DatePeriod mo32960F2() {
        DatePeriod datePeriodMo2426F2 = this.storage.mo2426F2();
        return datePeriodMo2426F2 == null ? a.f35998a.m33033b() : datePeriodMo2426F2;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: F6 */
    public void mo32961F6(boolean z9) {
        this.storage.mo2445S3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: G7 */
    public boolean mo32962G7() {
        return !Intrinsics3.m34262b(m33027R0(), a.f35998a.m33051t());
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: H0 */
    public void mo32963H0(List<? extends Card> value) {
        Intrinsics3.m34267g(value, "value");
        UiSettingsStorage uiSettingsStorage = this.storage;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Card) it.next()).getCode()));
        }
        uiSettingsStorage.mo2427H0(arrayList);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: H3 */
    public void mo32964H3(NetworkTypeForUI value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2428H3(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: I3 */
    public boolean mo32965I3() {
        Boolean boolMo2429I3 = this.storage.mo2429I3();
        return boolMo2429I3 != null ? boolMo2429I3.booleanValue() : a.f35998a.m33043l();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: I9 */
    public void mo32966I9(boolean z9) {
        this.storage.mo2451V3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: J2 */
    public void mo32967J2(GroupedStatisticsSortedBy value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2430J2(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: K */
    public List<Card> mo32968K() {
        List<Integer> listMo2431K = this.storage.mo2431K();
        if (listMo2431K == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo2431K.iterator();
        while (it.hasNext()) {
            Card card = (Card) Countable.a.ofOrNull$default(Card.INSTANCE, ((Number) it.next()).intValue(), null, 2, null);
            if (card != null) {
                arrayList.add(card);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K1 */
    public final TrialExpirationPeriod m33026K1(TrialExpirationPeriod stored) {
        return stored == null ? a.f35998a.m33050s() : stored;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: K3 */
    public void mo32969K3(TrialExpirationNotification trialExpirationNotification) {
        this.storage.mo2432K3(trialExpirationNotification);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: K6 */
    public void mo32970K6(boolean z9) {
        this.storage.mo2449U3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: L0 */
    public void mo32971L0(NetworkTypeForUI value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2433L0(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: M */
    public PromoNotification mo32972M() {
        DecodedValue<PromoNotification, Integer> decodedValueMo2447T3 = this.storage.mo2447T3();
        if (decodedValueMo2447T3 instanceof DecodedValue.Recognized) {
            return (PromoNotification) ((DecodedValue.Recognized) decodedValueMo2447T3).m27609b();
        }
        if (decodedValueMo2447T3 instanceof DecodedValue.Unrecognized) {
            return a.f35998a.m33049r();
        }
        if (Intrinsics3.m34262b(decodedValueMo2447T3, DecodedValue.a.f31203a)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: M5 */
    public void mo32973M5(boolean z9) {
        this.storage.mo2452W3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: N0 */
    public void mo32974N0(GroupedStatisticsSortedBy value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2437N0(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: P6 */
    public void mo32975P6() {
        this.storage.mo2449U3(null);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Pa */
    public void mo32976Pa() {
        this.storage.mo2446T(null);
        this.storage.mo2430J2(null);
        this.storage.mo2483y(null);
        this.storage.mo2459Z0(null);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Q2 */
    public boolean mo32977Q2() {
        Boolean boolMo2441Q2 = this.storage.mo2441Q2();
        return boolMo2441Q2 != null ? boolMo2441Q2.booleanValue() : a.f35998a.m33045n();
    }

    /* JADX INFO: renamed from: R0 */
    public final String m33027R0() {
        String strMo2438N3 = this.storage.mo2438N3();
        return strMo2438N3 == null ? a.f35998a.m33051t() : strMo2438N3;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: S */
    public void mo32978S(PromoNotification promoNotification) {
        this.storage.mo2444S(promoNotification);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: T */
    public void mo32979T(DatePeriod value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2446T(value);
    }

    /* JADX INFO: renamed from: U0 */
    public final LicenseExpirationPeriod m33028U0(LicenseExpirationPeriod stored) {
        return stored == null ? a.f35998a.m33048q() : stored;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: U1 */
    public void mo32980U1(GroupedStatisticsSortedBy value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2448U1(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: U4 */
    public void mo32981U4(boolean z9) {
        this.storage.mo2457Y3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: V1 */
    public NetworkTypeForUI mo32982V1() {
        NetworkTypeForUI networkTypeForUIMo2450V1 = this.storage.mo2450V1();
        return networkTypeForUIMo2450V1 == null ? a.f35998a.m33042k() : networkTypeForUIMo2450V1;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: W9 */
    public void mo32983W9() {
        m33030e2(a.f35998a.m33051t());
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Wa */
    public void mo32984Wa() {
        this.storage.mo2436M3(null);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: X2 */
    public Set<String> mo32985X2() {
        Set<String> setMo2453X2 = this.storage.mo2453X2();
        return setMo2453X2 == null ? a.f35998a.m33046o() : setMo2453X2;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: X6 */
    public void mo32986X6(boolean z9) {
        this.storage.mo2454X3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Y */
    public boolean mo32987Y() {
        Boolean boolMo2455Y = this.storage.mo2455Y();
        return boolMo2455Y != null ? boolMo2455Y.booleanValue() : a.f35998a.m33041j();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Y0 */
    public boolean mo32988Y0() {
        Boolean boolMo2456Y0 = this.storage.mo2456Y0();
        return boolMo2456Y0 != null ? boolMo2456Y0.booleanValue() : a.f35998a.m33047p();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Y5 */
    public void mo32989Y5() {
        this.storage.mo2460Z3(null);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Z */
    public void mo32990Z(NetworkTypeForUI value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2458Z(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: Z0 */
    public void mo32991Z0(NetworkTypeForUI value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2459Z0(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: a1 */
    public GroupedStatisticsSortedBy mo32992a1() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2461a1 = this.storage.mo2461a1();
        return groupedStatisticsSortedByMo2461a1 == null ? a.f35998a.m33037f() : groupedStatisticsSortedByMo2461a1;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: a7 */
    public void mo32993a7(boolean z9) {
        this.storage.mo2460Z3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: c0 */
    public NetworkTypeForUI mo32994c0() {
        NetworkTypeForUI networkTypeForUIMo2463c0 = this.storage.mo2463c0();
        return networkTypeForUIMo2463c0 == null ? a.f35998a.m33042k() : networkTypeForUIMo2463c0;
    }

    /* JADX INFO: renamed from: c2 */
    public void m33029c2(boolean z9) {
        this.storage.mo2436M3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: d1 */
    public GroupedStatisticsSortedBy mo32995d1() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2464d1 = this.storage.mo2464d1();
        return groupedStatisticsSortedByMo2464d1 == null ? a.f35998a.m33037f() : groupedStatisticsSortedByMo2464d1;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: d3 */
    public CallToBuyLicenseNotification mo32996d3() {
        return this.storage.mo2465d3();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: db */
    public void mo32997db(boolean z9) {
        this.applicationUpdateSnackShownThisSession = z9;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: e0 */
    public boolean mo32998e0() {
        Boolean boolMo2466e0 = this.storage.mo2466e0();
        return boolMo2466e0 != null ? boolMo2466e0.booleanValue() : a.f35998a.m33036e();
    }

    /* JADX INFO: renamed from: e2 */
    public final void m33030e2(String str) {
        this.storage.mo2462a4(str);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: ea */
    public void mo32999ea() {
        mo32981U4(a.f35998a.m33034c());
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: h9 */
    public void mo33000h9(boolean z9) {
        this.storage.mo2442Q3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: ha */
    public void mo33001ha(boolean z9) {
        this.storage.mo2439O3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: i */
    public boolean mo33002i() {
        Boolean boolMo2467i = this.storage.mo2467i();
        return boolMo2467i != null ? boolMo2467i.booleanValue() : a.f35998a.m33044m();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: i6 */
    public void mo33003i6() {
        this.storage.mo2442Q3(null);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: k3 */
    public GroupedStatisticsSortedBy mo33004k3() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2468k3 = this.storage.mo2468k3();
        return groupedStatisticsSortedByMo2468k3 == null ? a.f35998a.m33037f() : groupedStatisticsSortedByMo2468k3;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: l0 */
    public boolean mo33005l0() {
        Boolean boolMo2469l0 = this.storage.mo2469l0();
        return boolMo2469l0 != null ? boolMo2469l0.booleanValue() : a.f35998a.m33040i();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: n */
    public GroupedStatisticsSortedBy mo33006n() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2470n = this.storage.mo2470n();
        return groupedStatisticsSortedByMo2470n == null ? a.f35998a.m33037f() : groupedStatisticsSortedByMo2470n;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: n2 */
    public void mo33007n2(GroupedStatisticsSortedBy value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2471n2(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: n3 */
    public NetworkTypeForUI mo33008n3() {
        NetworkTypeForUI networkTypeForUIMo2472n3 = this.storage.mo2472n3();
        return networkTypeForUIMo2472n3 == null ? a.f35998a.m33042k() : networkTypeForUIMo2472n3;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: p3 */
    public boolean mo33009p3() {
        Boolean boolMo2473p3 = this.storage.mo2473p3();
        return boolMo2473p3 != null ? boolMo2473p3.booleanValue() : a.f35998a.m33035d();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: q */
    public LicenseExpirationNotification mo33010q() {
        LicenseExpirationNotification licenseExpirationNotificationMo2474q = this.storage.mo2474q();
        if (licenseExpirationNotificationMo2474q != null) {
            return LicenseExpirationNotification.m40643b(licenseExpirationNotificationMo2474q, m33028U0(licenseExpirationNotificationMo2474q.getType()), 0L, 2, null);
        }
        return null;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: q0 */
    public NetworkTypeForUI mo33011q0() {
        NetworkTypeForUI networkTypeForUIMo2475q0 = this.storage.mo2475q0();
        return networkTypeForUIMo2475q0 == null ? a.f35998a.m33042k() : networkTypeForUIMo2475q0;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: q1 */
    public void mo33012q1(Set<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2476q1(value);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: r */
    public GroupedStatisticsSortedBy mo33013r() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2477r = this.storage.mo2477r();
        return groupedStatisticsSortedByMo2477r == null ? a.f35998a.m33037f() : groupedStatisticsSortedByMo2477r;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: r3 */
    public boolean mo33014r3() {
        Boolean boolMo2478r3 = this.storage.mo2478r3();
        return boolMo2478r3 != null ? boolMo2478r3.booleanValue() : a.f35998a.m33032a();
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: s */
    public GroupedStatisticsSortedBy mo33015s() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2479s = this.storage.mo2479s();
        return groupedStatisticsSortedByMo2479s == null ? a.f35998a.m33037f() : groupedStatisticsSortedByMo2479s;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: s2 */
    public void mo33016s2(List<? extends Card> list) {
        ArrayList arrayList;
        UiSettingsStorage uiSettingsStorage = this.storage;
        if (list != null) {
            arrayList = new ArrayList(Iterables2.m28635x(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Card) it.next()).getCode()));
            }
        } else {
            arrayList = null;
        }
        uiSettingsStorage.mo2480s2(arrayList);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: t1 */
    public TrialExpirationNotification mo33017t1() {
        TrialExpirationNotification trialExpirationNotificationMo2481t1 = this.storage.mo2481t1();
        if (trialExpirationNotificationMo2481t1 != null) {
            return TrialExpirationNotification.m40693b(trialExpirationNotificationMo2481t1, m33026K1(trialExpirationNotificationMo2481t1.getType()), 0L, 2, null);
        }
        return null;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: t5 */
    public void mo33018t5(boolean z9) {
        this.storage.mo2434L3(Boolean.valueOf(z9));
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: u1 */
    public void mo33019u1(CallToBuyLicenseNotification callToBuyLicenseNotification) {
        this.storage.mo2482u1(callToBuyLicenseNotification);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: u6 */
    public void mo33020u6() {
        this.storage.mo2448U1(null);
        this.storage.mo2424D1(null);
        this.storage.mo2458Z(null);
        this.storage.mo2433L0(null);
        this.storage.mo2428H3(null);
        this.storage.mo2471n2(null);
        this.storage.mo2437N0(null);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: vb, reason: from getter */
    public boolean getApplicationUpdateSnackShownThisSession() {
        return this.applicationUpdateSnackShownThisSession;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: y */
    public void mo33022y(GroupedStatisticsSortedBy value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2483y(value);
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(UiSettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        boolean zBooleanValue5;
        Intrinsics3.m34267g(params, "params");
        DatePeriod selectedStatisticsDatePeriod = params.getSelectedStatisticsDatePeriod();
        if (selectedStatisticsDatePeriod != null && mo32960F2() != selectedStatisticsDatePeriod) {
            mo32979T(selectedStatisticsDatePeriod);
        }
        NetworkTypeForUI selectedNetworkTypeForRequestsOnStatisticsScreen = params.getSelectedNetworkTypeForRequestsOnStatisticsScreen();
        if (selectedNetworkTypeForRequestsOnStatisticsScreen != null && mo33008n3() != selectedNetworkTypeForRequestsOnStatisticsScreen) {
            mo32990Z(selectedNetworkTypeForRequestsOnStatisticsScreen);
        }
        NetworkTypeForUI selectedNetworkTypeForDataUsageOnStatisticsScreen = params.getSelectedNetworkTypeForDataUsageOnStatisticsScreen();
        if (selectedNetworkTypeForDataUsageOnStatisticsScreen != null && mo32982V1() != selectedNetworkTypeForDataUsageOnStatisticsScreen) {
            mo32964H3(selectedNetworkTypeForDataUsageOnStatisticsScreen);
        }
        GroupedStatisticsSortedBy selectedStatisticsSortedByForApplications = params.getSelectedStatisticsSortedByForApplications();
        if (selectedStatisticsSortedByForApplications != null && mo33015s() != selectedStatisticsSortedByForApplications) {
            mo32980U1(selectedStatisticsSortedByForApplications);
        }
        GroupedStatisticsSortedBy selectedStatisticsSortedByForCompanies = params.getSelectedStatisticsSortedByForCompanies();
        if (selectedStatisticsSortedByForCompanies != null && mo32995d1() != selectedStatisticsSortedByForCompanies) {
            mo32957D1(selectedStatisticsSortedByForCompanies);
        }
        NetworkTypeForUI selectedNetworkTypeForDnsOnStatisticsScreen = params.getSelectedNetworkTypeForDnsOnStatisticsScreen();
        if (selectedNetworkTypeForDnsOnStatisticsScreen != null && mo33011q0() != selectedNetworkTypeForDnsOnStatisticsScreen) {
            mo32971L0(selectedNetworkTypeForDnsOnStatisticsScreen);
        }
        GroupedStatisticsSortedBy selectedSortedByOnAllDomainsStatisticsScreen = params.getSelectedSortedByOnAllDomainsStatisticsScreen();
        if (selectedSortedByOnAllDomainsStatisticsScreen != null && mo32992a1() != selectedSortedByOnAllDomainsStatisticsScreen) {
            mo33007n2(selectedSortedByOnAllDomainsStatisticsScreen);
        }
        GroupedStatisticsSortedBy selectedSortedByOnAllSubdomainsStatisticsScreen = params.getSelectedSortedByOnAllSubdomainsStatisticsScreen();
        if (selectedSortedByOnAllSubdomainsStatisticsScreen != null && mo33004k3() != selectedSortedByOnAllSubdomainsStatisticsScreen) {
            mo32974N0(selectedSortedByOnAllSubdomainsStatisticsScreen);
        }
        GroupedStatisticsSortedBy selectedSortedByForDomainsOnCompanyStatisticsScreen = params.getSelectedSortedByForDomainsOnCompanyStatisticsScreen();
        if (selectedSortedByForDomainsOnCompanyStatisticsScreen != null && mo33006n() != selectedSortedByForDomainsOnCompanyStatisticsScreen) {
            mo32967J2(selectedSortedByForDomainsOnCompanyStatisticsScreen);
        }
        GroupedStatisticsSortedBy selectedSortedByForApplicationsOnCompanyStatisticsScreen = params.getSelectedSortedByForApplicationsOnCompanyStatisticsScreen();
        if (selectedSortedByForApplicationsOnCompanyStatisticsScreen != null && mo33013r() != selectedSortedByForApplicationsOnCompanyStatisticsScreen) {
            mo33022y(selectedSortedByForApplicationsOnCompanyStatisticsScreen);
        }
        NetworkTypeForUI selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen = params.getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen();
        if (selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen != null && mo32994c0() != selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen) {
            mo32991Z0(selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen);
        }
        Boolean foreverDismissedHttpsFilteringSnackbar = params.getForeverDismissedHttpsFilteringSnackbar();
        if (foreverDismissedHttpsFilteringSnackbar != null && mo32998e0() != (zBooleanValue5 = foreverDismissedHttpsFilteringSnackbar.booleanValue())) {
            m33029c2(zBooleanValue5);
        }
        Boolean integrationDialogWasShown = params.getIntegrationDialogWasShown();
        if (integrationDialogWasShown != null && mo33005l0() != (zBooleanValue4 = integrationDialogWasShown.booleanValue())) {
            mo33001ha(zBooleanValue4);
        }
        Boolean exitDialogShouldBeShown = params.getExitDialogShouldBeShown();
        if (exitDialogShouldBeShown != null && mo33009p3() != (zBooleanValue3 = exitDialogShouldBeShown.booleanValue())) {
            mo32993a7(zBooleanValue3);
        }
        String whatsNewDialogShownLastVersion = params.getWhatsNewDialogShownLastVersion();
        if (whatsNewDialogShownLastVersion != null && !Intrinsics3.m34262b(m33027R0(), whatsNewDialogShownLastVersion)) {
            m33030e2(whatsNewDialogShownLastVersion);
        }
        List<Card> listM29440e = params.m29440e();
        if (listM29440e != null && !Intrinsics3.m34262b(mo33023z1(), listM29440e)) {
            mo32963H0(listM29440e);
        }
        Boolean privateBrowserOnboardingShouldBeShown = params.getPrivateBrowserOnboardingShouldBeShown();
        if (privateBrowserOnboardingShouldBeShown != null && mo32977Q2() != (zBooleanValue2 = privateBrowserOnboardingShouldBeShown.booleanValue())) {
            mo32961F6(zBooleanValue2);
        }
        Boolean showDeveloperToolsOnHomeScreen = params.getShowDeveloperToolsOnHomeScreen();
        if (showDeveloperToolsOnHomeScreen == null || mo32959E0() == (zBooleanValue = showDeveloperToolsOnHomeScreen.booleanValue())) {
            return;
        }
        mo32981U4(zBooleanValue);
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: z1 */
    public List<Card> mo33023z1() {
        List<Integer> listMo2484z1 = this.storage.mo2484z1();
        if (listMo2484z1 == null) {
            return a.f35998a.m33038g();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo2484z1.iterator();
        while (it.hasNext()) {
            Card card = (Card) Countable.a.ofOrNull$default(Card.INSTANCE, ((Number) it.next()).intValue(), null, 2, null);
            if (card != null) {
                arrayList.add(card);
            }
        }
        return arrayList;
    }

    @Override // p372j1.UiSettingsManager
    /* JADX INFO: renamed from: z2 */
    public void mo33024z2(LicenseExpirationNotification licenseExpirationNotification) {
        this.storage.mo2485z2(licenseExpirationNotification);
    }
}
