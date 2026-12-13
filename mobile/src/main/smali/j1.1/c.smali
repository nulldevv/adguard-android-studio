.class public interface abstract Lj1/c;
.super Ljava/lang/Object;
.source "UiSettingsManager.kt"

# interfaces
.implements Lh0/c;
.implements Lh0/b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u00080\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0008\u0012\u0008f\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\n\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u000f\u0010\u000b\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u000b\u0010\u0008J\u000f\u0010\u000c\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u000c\u0010\u0008J\u000f\u0010\r\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\r\u0010\u0008J\u000f\u0010\u000e\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u000e\u0010\u0008J\u000f\u0010\u000f\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u000f\u0010\u0010\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0010\u0010\u0008R\u001c\u0010\u0016\u001a\u00020\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R\u001c\u0010\u001c\u001a\u00020\u00178&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\u00020\u00178&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u0019\"\u0004\u0008\u001e\u0010\u001bR\u001c\u0010%\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R\u001c\u0010(\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008&\u0010\"\"\u0004\u0008\'\u0010$R\u001c\u0010+\u001a\u00020\u00178&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\u0019\"\u0004\u0008*\u0010\u001bR\u001c\u0010.\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010\"\"\u0004\u0008-\u0010$R\u001c\u00101\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008/\u0010\"\"\u0004\u00080\u0010$R\u001c\u00104\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00082\u0010\"\"\u0004\u00083\u0010$R\u001c\u00107\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010\"\"\u0004\u00086\u0010$R\u001c\u0010:\u001a\u00020\u00178&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u0010\u0019\"\u0004\u00089\u0010\u001bR\u001c\u0010>\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010\u0005\"\u0004\u0008<\u0010=R\u001c\u0010A\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008?\u0010\u0005\"\u0004\u0008@\u0010=R\u001c\u0010D\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u0010\u0005\"\u0004\u0008C\u0010=R\u001c\u0010G\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u0010\u0005\"\u0004\u0008F\u0010=R\u001c\u0010J\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008H\u0010\u0005\"\u0004\u0008I\u0010=R\u001c\u0010M\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008K\u0010\u0005\"\u0004\u0008L\u0010=R\u001c\u0010P\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008N\u0010\u0005\"\u0004\u0008O\u0010=R\"\u0010W\u001a\u0008\u0012\u0004\u0012\u00020R0Q8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008S\u0010T\"\u0004\u0008U\u0010VR$\u0010Z\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010Q8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008X\u0010T\"\u0004\u0008Y\u0010VR\u001c\u0010]\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008[\u0010\u0005\"\u0004\u0008\\\u0010=R\u001e\u0010c\u001a\u0004\u0018\u00010^8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008_\u0010`\"\u0004\u0008a\u0010bR\u001e\u0010i\u001a\u0004\u0018\u00010d8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008e\u0010f\"\u0004\u0008g\u0010hR\u001e\u0010o\u001a\u0004\u0018\u00010j8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010nR\u001e\u0010u\u001a\u0004\u0018\u00010p8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008q\u0010r\"\u0004\u0008s\u0010tR\"\u0010|\u001a\u0008\u0012\u0004\u0012\u00020w0v8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008x\u0010y\"\u0004\u0008z\u0010{R\u001c\u0010\u007f\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008}\u0010\u0005\"\u0004\u0008~\u0010=R\u001f\u0010\u0082\u0001\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0080\u0001\u0010\u0005\"\u0005\u0008\u0081\u0001\u0010=R\u001f\u0010\u0085\u0001\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0083\u0001\u0010\u0005\"\u0005\u0008\u0084\u0001\u0010=R\u001f\u0010\u0088\u0001\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0086\u0001\u0010\u0005\"\u0005\u0008\u0087\u0001\u0010=\u00a8\u0006\u0089\u0001"
    }
    d2 = {
        "Lj1/c;",
        "Lh0/c;",
        "Lh0/b;",
        "",
        "G7",
        "()Z",
        "Le7/E;",
        "W9",
        "()V",
        "ea",
        "Pa",
        "u6",
        "D6",
        "Y5",
        "Wa",
        "P6",
        "i6",
        "Lcom/adguard/android/storage/DatePeriod;",
        "F2",
        "()Lcom/adguard/android/storage/DatePeriod;",
        "T",
        "(Lcom/adguard/android/storage/DatePeriod;)V",
        "selectedStatisticsDatePeriod",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "n3",
        "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "Z",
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
        "setForeverDismissedHttpsFilteringCard",
        "(Z)V",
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
        "vb",
        "db",
        "applicationUpdateSnackShownThisSession",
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
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract B3()Z
.end method

.method public abstract D1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
.end method

.method public abstract D6()V
.end method

.method public abstract E0()Z
.end method

.method public abstract F2()Lcom/adguard/android/storage/DatePeriod;
.end method

.method public abstract F6(Z)V
.end method

.method public abstract G7()Z
.end method

.method public abstract H0(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract H3(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
.end method

.method public abstract I3()Z
.end method

.method public abstract I9(Z)V
.end method

.method public abstract J2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
.end method

.method public abstract K()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/android/model/Card;",
            ">;"
        }
    .end annotation
.end method

.method public abstract K3(Lz1/r;)V
.end method

.method public abstract K6(Z)V
.end method

.method public abstract L0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
.end method

.method public abstract M()Lcom/adguard/android/storage/PromoNotification;
.end method

.method public abstract M5(Z)V
.end method

.method public abstract N0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
.end method

.method public abstract P6()V
.end method

.method public abstract Pa()V
.end method

.method public abstract Q2()Z
.end method

.method public abstract S(Lcom/adguard/android/storage/PromoNotification;)V
.end method

.method public abstract T(Lcom/adguard/android/storage/DatePeriod;)V
.end method

.method public abstract U1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
.end method

.method public abstract U4(Z)V
.end method

.method public abstract V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
.end method

.method public abstract W9()V
.end method

.method public abstract Wa()V
.end method

.method public abstract X2()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract X6(Z)V
.end method

.method public abstract Y()Z
.end method

.method public abstract Y0()Z
.end method

.method public abstract Y5()V
.end method

.method public abstract Z(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
.end method

.method public abstract Z0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
.end method

.method public abstract a1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
.end method

.method public abstract a7(Z)V
.end method

.method public abstract c0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
.end method

.method public abstract d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
.end method

.method public abstract d3()Lz1/b;
.end method

.method public abstract db(Z)V
.end method

.method public abstract e0()Z
.end method

.method public abstract ea()V
.end method

.method public abstract h9(Z)V
.end method

.method public abstract ha(Z)V
.end method

.method public abstract i()Z
.end method

.method public abstract i6()V
.end method

.method public abstract k3()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
.end method

.method public abstract l0()Z
.end method

.method public abstract n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
.end method

.method public abstract n2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
.end method

.method public abstract n3()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
.end method

.method public abstract p3()Z
.end method

.method public abstract q()Lz1/j;
.end method

.method public abstract q0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
.end method

.method public abstract q1(Ljava/util/Set;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
.end method

.method public abstract r3()Z
.end method

.method public abstract s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
.end method

.method public abstract s2(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract t1()Lz1/r;
.end method

.method public abstract t5(Z)V
.end method

.method public abstract u1(Lz1/b;)V
.end method

.method public abstract u6()V
.end method

.method public abstract vb()Z
.end method

.method public abstract y(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V
.end method

.method public abstract z1()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/android/model/Card;",
            ">;"
        }
    .end annotation
.end method

.method public abstract z2(Lz1/j;)V
.end method
