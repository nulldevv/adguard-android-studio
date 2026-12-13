.class public final enum Ls2/n;
.super Ljava/lang/Enum;
.source "StoriesStrategy.kt"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ls2/n;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Ls2/n;",
        "",
        "Ljava/io/Serializable;",
        "<init>",
        "(Ljava/lang/String;I)V",
        "BackgroundWork",
        "UnlockAdvancedFeatures",
        "MorePrivacyTools",
        "WatchVideosAdFree",
        "StatisticsAdsBlocked",
        "StatisticsTrackersBlocked",
        "StatisticsSavedData",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Ls2/n;

.field public static final enum BackgroundWork:Ls2/n;

.field public static final enum MorePrivacyTools:Ls2/n;

.field public static final enum StatisticsAdsBlocked:Ls2/n;

.field public static final enum StatisticsSavedData:Ls2/n;

.field public static final enum StatisticsTrackersBlocked:Ls2/n;

.field public static final enum UnlockAdvancedFeatures:Ls2/n;

.field public static final enum WatchVideosAdFree:Ls2/n;


# direct methods
.method private static final synthetic $values()[Ls2/n;
    .locals 7

    .line 1
    sget-object v0, Ls2/n;->BackgroundWork:Ls2/n;

    .line 2
    .line 3
    sget-object v1, Ls2/n;->UnlockAdvancedFeatures:Ls2/n;

    .line 4
    .line 5
    sget-object v2, Ls2/n;->MorePrivacyTools:Ls2/n;

    .line 6
    .line 7
    sget-object v3, Ls2/n;->WatchVideosAdFree:Ls2/n;

    .line 8
    .line 9
    sget-object v4, Ls2/n;->StatisticsAdsBlocked:Ls2/n;

    .line 10
    .line 11
    sget-object v5, Ls2/n;->StatisticsTrackersBlocked:Ls2/n;

    .line 12
    .line 13
    sget-object v6, Ls2/n;->StatisticsSavedData:Ls2/n;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ls2/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ls2/n;

    .line 2
    .line 3
    const-string v1, "BackgroundWork"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ls2/n;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ls2/n;->BackgroundWork:Ls2/n;

    .line 10
    .line 11
    new-instance v0, Ls2/n;

    .line 12
    .line 13
    const-string v1, "UnlockAdvancedFeatures"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ls2/n;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ls2/n;->UnlockAdvancedFeatures:Ls2/n;

    .line 20
    .line 21
    new-instance v0, Ls2/n;

    .line 22
    .line 23
    const-string v1, "MorePrivacyTools"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ls2/n;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Ls2/n;->MorePrivacyTools:Ls2/n;

    .line 30
    .line 31
    new-instance v0, Ls2/n;

    .line 32
    .line 33
    const-string v1, "WatchVideosAdFree"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ls2/n;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Ls2/n;->WatchVideosAdFree:Ls2/n;

    .line 40
    .line 41
    new-instance v0, Ls2/n;

    .line 42
    .line 43
    const-string v1, "StatisticsAdsBlocked"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ls2/n;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Ls2/n;->StatisticsAdsBlocked:Ls2/n;

    .line 50
    .line 51
    new-instance v0, Ls2/n;

    .line 52
    .line 53
    const-string v1, "StatisticsTrackersBlocked"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ls2/n;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Ls2/n;->StatisticsTrackersBlocked:Ls2/n;

    .line 60
    .line 61
    new-instance v0, Ls2/n;

    .line 62
    .line 63
    const-string v1, "StatisticsSavedData"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ls2/n;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Ls2/n;->StatisticsSavedData:Ls2/n;

    .line 70
    .line 71
    invoke-static {}, Ls2/n;->$values()[Ls2/n;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Ls2/n;->$VALUES:[Ls2/n;

    .line 76
    .line 77
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Ls2/n;->$ENTRIES:Lm7/a;

    .line 82
    .line 83
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Ls2/n;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls2/n;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ls2/n;
    .locals 1

    .line 1
    const-class v0, Ls2/n;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ls2/n;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ls2/n;
    .locals 1

    .line 1
    sget-object v0, Ls2/n;->$VALUES:[Ls2/n;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ls2/n;

    .line 8
    .line 9
    return-object v0
.end method
