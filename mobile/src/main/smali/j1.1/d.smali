.class public final Lj1/d;
.super Ljava/lang/Object;
.source "UiSettingsManagerImpl.kt"

# interfaces
.implements Lj1/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj1/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\"\n\u0002\u0008\u0013\u0018\u00002\u00020\u0001:\u0002\u00a2\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\u0008\u001a\u00020\u00062\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008 \u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\"\u0010(\u001a\u00020\r8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010\u000f\"\u0004\u0008&\u0010\'R$\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020)8B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R$\u00105\u001a\u0002002\u0006\u0010*\u001a\u0002008V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R$\u0010:\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u00087\u00108\"\u0004\u0008$\u00109R$\u0010=\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u00108\"\u0004\u0008<\u00109R$\u0010C\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008?\u0010@\"\u0004\u0008A\u0010BR$\u0010F\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008D\u0010@\"\u0004\u0008E\u0010BR$\u0010I\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008G\u00108\"\u0004\u0008H\u00109R$\u0010L\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u0010@\"\u0004\u0008K\u0010BR$\u0010O\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008M\u0010@\"\u0004\u0008N\u0010BR$\u0010R\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010@\"\u0004\u0008Q\u0010BR$\u0010U\u001a\u00020>2\u0006\u0010*\u001a\u00020>8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008S\u0010@\"\u0004\u0008T\u0010BR$\u0010X\u001a\u0002062\u0006\u0010*\u001a\u0002068V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008V\u00108\"\u0004\u0008W\u00109R$\u0010[\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Y\u0010\u000f\"\u0004\u0008Z\u0010\'R$\u0010^\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\\\u0010\u000f\"\u0004\u0008]\u0010\'R$\u0010a\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008_\u0010\u000f\"\u0004\u0008`\u0010\'R$\u0010d\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008b\u0010\u000f\"\u0004\u0008c\u0010\'R$\u0010g\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008e\u0010\u000f\"\u0004\u0008f\u0010\'R$\u0010j\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008h\u0010\u000f\"\u0004\u0008i\u0010\'R0\u0010q\u001a\u0008\u0012\u0004\u0012\u00020l0k2\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020l0k8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008m\u0010n\"\u0004\u0008o\u0010pR4\u0010t\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010k2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010k8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008r\u0010n\"\u0004\u0008s\u0010pR$\u0010w\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008u\u0010\u000f\"\u0004\u0008v\u0010\'R(\u0010}\u001a\u0004\u0018\u00010x2\u0008\u0010*\u001a\u0004\u0018\u00010x8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008y\u0010z\"\u0004\u0008{\u0010|R,\u0010\u0083\u0001\u001a\u0004\u0018\u00010~2\u0008\u0010*\u001a\u0004\u0018\u00010~8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u007f\u0010\u0080\u0001\"\u0006\u0008\u0081\u0001\u0010\u0082\u0001R/\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0084\u00012\t\u0010*\u001a\u0005\u0018\u00010\u0084\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001\"\u0006\u0008\u0087\u0001\u0010\u0088\u0001R/\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u0010*\u001a\u0005\u0018\u00010\u008a\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u008b\u0001\u0010\u008c\u0001\"\u0006\u0008\u008d\u0001\u0010\u008e\u0001R7\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020)0\u0090\u00012\r\u0010*\u001a\t\u0012\u0004\u0012\u00020)0\u0090\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0091\u0001\u0010\u0092\u0001\"\u0006\u0008\u0093\u0001\u0010\u0094\u0001R\'\u0010\u0098\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0096\u0001\u0010\u000f\"\u0005\u0008\u0097\u0001\u0010\'R\'\u0010\u009b\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0099\u0001\u0010\u000f\"\u0005\u0008\u009a\u0001\u0010\'R\'\u0010\u009e\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009c\u0001\u0010\u000f\"\u0005\u0008\u009d\u0001\u0010\'R\'\u0010\u00a1\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009f\u0001\u0010\u000f\"\u0005\u0008\u00a0\u0001\u0010\'\u00a8\u0006\u00a3\u0001"
    }
    d2 = {
        "Lj1/d;",
        "Lj1/c;",
        "LE1/W;",
        "storage",
        "<init>",
        "(LE1/W;)V",
        "Lcom/adguard/android/storage/LicenseExpirationPeriod;",
        "stored",
        "U0",
        "(Lcom/adguard/android/storage/LicenseExpirationPeriod;)Lcom/adguard/android/storage/LicenseExpirationPeriod;",
        "Lcom/adguard/android/storage/TrialExpirationPeriod;",
        "K1",
        "(Lcom/adguard/android/storage/TrialExpirationPeriod;)Lcom/adguard/android/storage/TrialExpirationPeriod;",
        "",
        "G7",
        "()Z",
        "Le7/E;",
        "W9",
        "()V",
        "Lh0/a;",
        "D",
        "()Lh0/a;",
        "params",
        "z",
        "(Lh0/a;)V",
        "ea",
        "Pa",
        "u6",
        "D6",
        "Y5",
        "Wa",
        "P6",
        "i6",
        "c",
        "LE1/W;",
        "d",
        "Z",
        "vb",
        "db",
        "(Z)V",
        "applicationUpdateSnackShownThisSession",
        "",
        "value",
        "R0",
        "()Ljava/lang/String;",
        "e2",
        "(Ljava/lang/String;)V",
        "whatsNewDialogShownLastVersion",
        "Lcom/adguard/android/storage/DatePeriod;",
        "F2",
        "()Lcom/adguard/android/storage/DatePeriod;",
        "T",
        "(Lcom/adguard/android/storage/DatePeriod;)V",
        "selectedStatisticsDatePeriod",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "n3",
        "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V",
        "selectedNetworkTypeForRequestsOnStatisticsScreen",
        "V1",
        "H3",
        "selectedNetworkTypeForDataUsageOnStatisticsScreen",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
        "s",
        "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
        "U1",
        "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V",
        "selectedStatisticsSortedByForApplications",
        "d1",
        "D1",
        "selectedStatisticsSortedByForCompanies",
        "q0",
        "L0",
        "selectedNetworkTypeForDnsOnStatisticsScreen",
        "a1",
        "n2",
        "selectedSortedByOnAllDomainsStatisticsScreen",
        "k3",
        "N0",
        "selectedSortedByOnAllSubdomainsStatisticsScreen",
        "n",
        "J2",
        "selectedSortedByForDomainsOnCompanyStatisticsScreen",
        "r",
        "y",
        "selectedSortedByForApplicationsOnCompanyStatisticsScreen",
        "c0",
        "Z0",
        "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen",
        "e0",
        "c2",
        "foreverDismissedHttpsFilteringCard",
        "l0",
        "ha",
        "integrationDialogWasShown",
        "B3",
        "X6",
        "incompatibleVersionsDialogWasShown",
        "p3",
        "a7",
        "exitDialogShouldBeShown",
        "r3",
        "K6",
        "backgroundActivityCardShouldBeShown",
        "Q2",
        "F6",
        "privateBrowserOnboardingShouldBeShown",
        "",
        "Lcom/adguard/android/model/Card;",
        "z1",
        "()Ljava/util/List;",
        "H0",
        "(Ljava/util/List;)V",
        "hiddenHomeCards",
        "K",
        "s2",
        "applicableHomeCardIds",
        "Y0",
        "M5",
        "promoScreenShown",
        "Lcom/adguard/android/storage/PromoNotification;",
        "M",
        "()Lcom/adguard/android/storage/PromoNotification;",
        "S",
        "(Lcom/adguard/android/storage/PromoNotification;)V",
        "promoNotification",
        "Lz1/j;",
        "q",
        "()Lz1/j;",
        "z2",
        "(Lz1/j;)V",
        "licenseExpirationNotification",
        "Lz1/r;",
        "t1",
        "()Lz1/r;",
        "K3",
        "(Lz1/r;)V",
        "trialExpirationNotification",
        "Lz1/b;",
        "d3",
        "()Lz1/b;",
        "u1",
        "(Lz1/b;)V",
        "callToBuyLicenseNotification",
        "",
        "X2",
        "()Ljava/util/Set;",
        "q1",
        "(Ljava/util/Set;)V",
        "processedFiltersUpdatesProblemsSnacks",
        "Y",
        "I9",
        "licenseOrTrialScreenExpiredShown",
        "I3",
        "t5",
        "notificationsDialogAlreadyShown",
        "E0",
        "U4",
        "showDeveloperToolsOnHomeScreen",
        "i",
        "h9",
        "notificationsDialogShouldBeShown",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final c:LE1/W;

.field public d:Z


# direct methods
.method public constructor <init>(LE1/W;)V
    .locals 1

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lj1/d;->c:LE1/W;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public B3()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->B3()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->h()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public D()Lh0/a;
    .locals 20

    .line 1
    invoke-virtual/range {p0 .. p0}, Lj1/d;->F2()Lcom/adguard/android/storage/DatePeriod;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual/range {p0 .. p0}, Lj1/d;->n3()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual/range {p0 .. p0}, Lj1/d;->V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual/range {p0 .. p0}, Lj1/d;->s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual/range {p0 .. p0}, Lj1/d;->d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual/range {p0 .. p0}, Lj1/d;->q0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    invoke-virtual/range {p0 .. p0}, Lj1/d;->a1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-virtual/range {p0 .. p0}, Lj1/d;->k3()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-virtual/range {p0 .. p0}, Lj1/d;->n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    invoke-virtual/range {p0 .. p0}, Lj1/d;->r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-virtual/range {p0 .. p0}, Lj1/d;->c0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 42
    .line 43
    .line 44
    move-result-object v11

    .line 45
    invoke-virtual/range {p0 .. p0}, Lj1/d;->e0()Z

    .line 46
    .line 47
    .line 48
    move-result v12

    .line 49
    invoke-virtual/range {p0 .. p0}, Lj1/d;->l0()Z

    .line 50
    .line 51
    .line 52
    move-result v13

    .line 53
    invoke-virtual/range {p0 .. p0}, Lj1/d;->p3()Z

    .line 54
    .line 55
    .line 56
    move-result v14

    .line 57
    invoke-virtual/range {p0 .. p0}, Lj1/d;->R0()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v15

    .line 61
    invoke-virtual/range {p0 .. p0}, Lj1/d;->z1()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v17

    .line 65
    invoke-virtual/range {p0 .. p0}, Lj1/d;->Q2()Z

    .line 66
    .line 67
    .line 68
    move-result v16

    .line 69
    invoke-virtual/range {p0 .. p0}, Lj1/d;->E0()Z

    .line 70
    .line 71
    .line 72
    move-result v18

    .line 73
    new-instance v19, Lh0/a;

    .line 74
    .line 75
    move-object/from16 v0, v19

    .line 76
    .line 77
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object v14

    .line 89
    invoke-static/range {v16 .. v16}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object v16

    .line 93
    invoke-static/range {v18 .. v18}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 94
    .line 95
    .line 96
    move-result-object v18

    .line 97
    invoke-direct/range {v0 .. v18}, Lh0/a;-><init>(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)V

    .line 98
    .line 99
    .line 100
    return-object v19
.end method

.method public D1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->D1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public D6()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/W;->H0(Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public E0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->E0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public F2()Lcom/adguard/android/storage/DatePeriod;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->F2()Lcom/adguard/android/storage/DatePeriod;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->b()Lcom/adguard/android/storage/DatePeriod;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public F6(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->S3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public G7()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lj1/d;->R0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lj1/d$a;->a:Lj1/d$a;

    .line 6
    .line 7
    invoke-virtual {v1}, Lj1/d$a;->t()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    xor-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    return v0
.end method

.method public H0(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/16 v2, 0xa

    .line 12
    .line 13
    invoke-static {p1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/adguard/android/model/Card;

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/adguard/android/model/Card;->getCode()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-interface {v0, v1}, LE1/W;->H0(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public H3(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->H3(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public I3()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->I3()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->l()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public I9(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->V3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public J2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->J2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public K()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/android/model/Card;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->K()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/lang/Number;

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    sget-object v4, Lcom/adguard/android/model/Card;->Companion:Lcom/adguard/android/model/Card$Companion;

    .line 36
    .line 37
    const/4 v5, 0x2

    .line 38
    invoke-static {v4, v3, v1, v5, v1}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/adguard/android/model/Card;

    .line 43
    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v1, v2

    .line 51
    :cond_2
    return-object v1
.end method

.method public final K1(Lcom/adguard/android/storage/TrialExpirationPeriod;)Lcom/adguard/android/storage/TrialExpirationPeriod;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lj1/d$a;->a:Lj1/d$a;

    .line 4
    .line 5
    invoke-virtual {p1}, Lj1/d$a;->s()Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    return-object p1
.end method

.method public K3(Lz1/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/W;->K3(Lz1/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public K6(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->U3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public L0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->L0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public M()Lcom/adguard/android/storage/PromoNotification;
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->T3()Le4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Le4/a$b;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Le4/a$b;

    .line 12
    .line 13
    invoke-virtual {v0}, Le4/a$b;->b()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/adguard/android/storage/PromoNotification;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v1, v0, Le4/a$c;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 25
    .line 26
    invoke-virtual {v0}, Lj1/d$a;->r()Lcom/adguard/android/storage/PromoNotification;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object v1, Le4/a$a;->a:Le4/a$a;

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    :goto_0
    return-object v0

    .line 41
    :cond_2
    new-instance v0, Le7/l;

    .line 42
    .line 43
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method public M5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->W3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public N0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->N0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public P6()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/W;->U3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Pa()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/W;->T(Lcom/adguard/android/storage/DatePeriod;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, v1}, LE1/W;->J2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 13
    .line 14
    invoke-interface {v0, v1}, LE1/W;->y(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 18
    .line 19
    invoke-interface {v0, v1}, LE1/W;->Z0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public Q2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->Q2()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->n()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public final R0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->N3()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->t()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public S(Lcom/adguard/android/storage/PromoNotification;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/W;->S(Lcom/adguard/android/storage/PromoNotification;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public T(Lcom/adguard/android/storage/DatePeriod;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->T(Lcom/adguard/android/storage/DatePeriod;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final U0(Lcom/adguard/android/storage/LicenseExpirationPeriod;)Lcom/adguard/android/storage/LicenseExpirationPeriod;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lj1/d$a;->a:Lj1/d$a;

    .line 4
    .line 5
    invoke-virtual {p1}, Lj1/d$a;->q()Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    return-object p1
.end method

.method public U1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->U1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public U4(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->Y3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->k()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public W9()V
    .locals 1

    .line 1
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj1/d$a;->t()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lj1/d;->e2(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public Wa()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/W;->M3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public X2()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->X2()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->o()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public X6(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->X3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public Y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->Y()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public Y0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->Y0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->p()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public Y5()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/W;->Z3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Z(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->Z(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Z0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->Z0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public a1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->a1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->f()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public a7(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->Z3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->c0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->k()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public c2(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->M3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->f()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public d3()Lz1/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->d3()Lz1/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public db(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lj1/d;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public e0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->e0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->e()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public final e2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/W;->a4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public ea()V
    .locals 1

    .line 1
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj1/d$a;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Lj1/d;->U4(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public h9(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->Q3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public ha(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->O3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public i()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->i()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->m()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public i6()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/W;->Q3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public k3()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->k3()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->f()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public l0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->l0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->i()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->f()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public n2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->n2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public n3()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->n3()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->k()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public bridge synthetic nb(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lh0/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lj1/d;->z(Lh0/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p3()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->p3()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->d()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public q()Lz1/j;
    .locals 7

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->q()Lz1/j;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lz1/j;->d()Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lj1/d;->U0(Lcom/adguard/android/storage/LicenseExpirationPeriod;)Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v5, 0x2

    .line 18
    const/4 v6, 0x0

    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    invoke-static/range {v1 .. v6}, Lz1/j;->b(Lz1/j;Lcom/adguard/android/storage/LicenseExpirationPeriod;JILjava/lang/Object;)Lz1/j;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    return-object v0
.end method

.method public q0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->q0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->k()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public q1(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->q1(Ljava/util/Set;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->f()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public r3()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->r3()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lj1/d$a;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lj1/d$a;->f()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public s2(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    const/16 v2, 0xa

    .line 8
    .line 9
    invoke-static {p1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/adguard/android/model/Card;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/adguard/android/model/Card;->getCode()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v1, 0x0

    .line 45
    :cond_1
    invoke-interface {v0, v1}, LE1/W;->s2(Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public bridge synthetic sb()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lj1/d;->D()Lh0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public t1()Lz1/r;
    .locals 7

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->t1()Lz1/r;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lz1/r;->d()Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lj1/d;->K1(Lcom/adguard/android/storage/TrialExpirationPeriod;)Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v5, 0x2

    .line 18
    const/4 v6, 0x0

    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    invoke-static/range {v1 .. v6}, Lz1/r;->b(Lz1/r;Lcom/adguard/android/storage/TrialExpirationPeriod;JILjava/lang/Object;)Lz1/r;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    return-object v0
.end method

.method public t5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/W;->L3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public u1(Lz1/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/W;->u1(Lz1/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u6()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/W;->U1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, v1}, LE1/W;->D1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 13
    .line 14
    invoke-interface {v0, v1}, LE1/W;->Z(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 18
    .line 19
    invoke-interface {v0, v1}, LE1/W;->L0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 23
    .line 24
    invoke-interface {v0, v1}, LE1/W;->H3(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 28
    .line 29
    invoke-interface {v0, v1}, LE1/W;->n2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 33
    .line 34
    invoke-interface {v0, v1}, LE1/W;->N0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public vb()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lj1/d;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public y(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/W;->y(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public z(Lh0/a;)V
    .locals 2

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lh0/a;->p()Lcom/adguard/android/storage/DatePeriod;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lj1/d;->F2()Lcom/adguard/android/storage/DatePeriod;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eq v1, v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lj1/d;->T(Lcom/adguard/android/storage/DatePeriod;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p1}, Lh0/a;->k()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lj1/d;->n3()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eq v1, v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lj1/d;->Z(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p1}, Lh0/a;->i()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lj1/d;->V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eq v1, v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lj1/d;->H3(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    invoke-virtual {p1}, Lh0/a;->q()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-virtual {p0}, Lj1/d;->s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eq v1, v0, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lj1/d;->U1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    invoke-virtual {p1}, Lh0/a;->r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    invoke-virtual {p0}, Lj1/d;->d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-eq v1, v0, :cond_4

    .line 77
    .line 78
    invoke-virtual {p0, v0}, Lj1/d;->D1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 79
    .line 80
    .line 81
    :cond_4
    invoke-virtual {p1}, Lh0/a;->j()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0}, Lj1/d;->q0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eq v1, v0, :cond_5

    .line 92
    .line 93
    invoke-virtual {p0, v0}, Lj1/d;->L0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 94
    .line 95
    .line 96
    :cond_5
    invoke-virtual {p1}, Lh0/a;->n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-virtual {p0}, Lj1/d;->a1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-eq v1, v0, :cond_6

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Lj1/d;->n2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 109
    .line 110
    .line 111
    :cond_6
    invoke-virtual {p1}, Lh0/a;->o()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-eqz v0, :cond_7

    .line 116
    .line 117
    invoke-virtual {p0}, Lj1/d;->k3()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    if-eq v1, v0, :cond_7

    .line 122
    .line 123
    invoke-virtual {p0, v0}, Lj1/d;->N0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 124
    .line 125
    .line 126
    :cond_7
    invoke-virtual {p1}, Lh0/a;->m()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_8

    .line 131
    .line 132
    invoke-virtual {p0}, Lj1/d;->n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-eq v1, v0, :cond_8

    .line 137
    .line 138
    invoke-virtual {p0, v0}, Lj1/d;->J2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 139
    .line 140
    .line 141
    :cond_8
    invoke-virtual {p1}, Lh0/a;->l()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-eqz v0, :cond_9

    .line 146
    .line 147
    invoke-virtual {p0}, Lj1/d;->r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    if-eq v1, v0, :cond_9

    .line 152
    .line 153
    invoke-virtual {p0, v0}, Lj1/d;->y(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 154
    .line 155
    .line 156
    :cond_9
    invoke-virtual {p1}, Lh0/a;->h()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    if-eqz v0, :cond_a

    .line 161
    .line 162
    invoke-virtual {p0}, Lj1/d;->c0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    if-eq v1, v0, :cond_a

    .line 167
    .line 168
    invoke-virtual {p0, v0}, Lj1/d;->Z0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 169
    .line 170
    .line 171
    :cond_a
    invoke-virtual {p1}, Lh0/a;->d()Ljava/lang/Boolean;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-eqz v0, :cond_b

    .line 176
    .line 177
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    invoke-virtual {p0}, Lj1/d;->e0()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-eq v1, v0, :cond_b

    .line 186
    .line 187
    invoke-virtual {p0, v0}, Lj1/d;->c2(Z)V

    .line 188
    .line 189
    .line 190
    :cond_b
    invoke-virtual {p1}, Lh0/a;->f()Ljava/lang/Boolean;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    if-eqz v0, :cond_c

    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    invoke-virtual {p0}, Lj1/d;->l0()Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eq v1, v0, :cond_c

    .line 205
    .line 206
    invoke-virtual {p0, v0}, Lj1/d;->ha(Z)V

    .line 207
    .line 208
    .line 209
    :cond_c
    invoke-virtual {p1}, Lh0/a;->c()Ljava/lang/Boolean;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-eqz v0, :cond_d

    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    invoke-virtual {p0}, Lj1/d;->p3()Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-eq v1, v0, :cond_d

    .line 224
    .line 225
    invoke-virtual {p0, v0}, Lj1/d;->a7(Z)V

    .line 226
    .line 227
    .line 228
    :cond_d
    invoke-virtual {p1}, Lh0/a;->t()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    if-eqz v0, :cond_e

    .line 233
    .line 234
    invoke-virtual {p0}, Lj1/d;->R0()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    if-nez v1, :cond_e

    .line 243
    .line 244
    invoke-virtual {p0, v0}, Lj1/d;->e2(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_e
    invoke-virtual {p1}, Lh0/a;->e()Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    if-eqz v0, :cond_f

    .line 252
    .line 253
    invoke-virtual {p0}, Lj1/d;->z1()Ljava/util/List;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-nez v1, :cond_f

    .line 262
    .line 263
    invoke-virtual {p0, v0}, Lj1/d;->H0(Ljava/util/List;)V

    .line 264
    .line 265
    .line 266
    :cond_f
    invoke-virtual {p1}, Lh0/a;->g()Ljava/lang/Boolean;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    if-eqz v0, :cond_10

    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    invoke-virtual {p0}, Lj1/d;->Q2()Z

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    if-eq v1, v0, :cond_10

    .line 281
    .line 282
    invoke-virtual {p0, v0}, Lj1/d;->F6(Z)V

    .line 283
    .line 284
    .line 285
    :cond_10
    invoke-virtual {p1}, Lh0/a;->s()Ljava/lang/Boolean;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    if-eqz p1, :cond_11

    .line 290
    .line 291
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 292
    .line 293
    .line 294
    move-result p1

    .line 295
    invoke-virtual {p0}, Lj1/d;->E0()Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-eq v0, p1, :cond_11

    .line 300
    .line 301
    invoke-virtual {p0, p1}, Lj1/d;->U4(Z)V

    .line 302
    .line 303
    .line 304
    :cond_11
    return-void
.end method

.method public z1()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/android/model/Card;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/W;->z1()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sget-object v3, Lcom/adguard/android/model/Card;->Companion:Lcom/adguard/android/model/Card$Companion;

    .line 35
    .line 36
    const/4 v4, 0x2

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static {v3, v2, v5, v4, v5}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/adguard/android/model/Card;

    .line 43
    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    sget-object v0, Lj1/d$a;->a:Lj1/d$a;

    .line 51
    .line 52
    invoke-virtual {v0}, Lj1/d$a;->g()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    :cond_2
    return-object v1
.end method

.method public z2(Lz1/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj1/d;->c:LE1/W;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/W;->z2(Lz1/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
