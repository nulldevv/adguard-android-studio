.class public final enum Lcom/adguard/android/model/Card;
.super Ljava/lang/Enum;
.source "Card.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/model/Card$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/model/Card;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0013\u0008\u0086\u0081\u0002\u0018\u0000 \n2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/model/Card;",
        "",
        "Lx5/e;",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getCode",
        "()I",
        "Companion",
        "BackgroundWork",
        "ShowHidden",
        "DeveloperTools",
        "PrivateBrowser",
        "StatisticAdsBlocked",
        "StatisticSavedDataUsage",
        "HttpsFiltering",
        "StatisticTrackersBlocked",
        "UnlockAdvancedFeatures",
        "MorePrivacyTools",
        "WatchVideosAdFree",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/model/Card;

.field public static final enum BackgroundWork:Lcom/adguard/android/model/Card;

.field public static final Companion:Lcom/adguard/android/model/Card$Companion;

.field public static final enum DeveloperTools:Lcom/adguard/android/model/Card;

.field public static final enum HttpsFiltering:Lcom/adguard/android/model/Card;

.field public static final enum MorePrivacyTools:Lcom/adguard/android/model/Card;

.field public static final enum PrivateBrowser:Lcom/adguard/android/model/Card;

.field public static final enum ShowHidden:Lcom/adguard/android/model/Card;

.field public static final enum StatisticAdsBlocked:Lcom/adguard/android/model/Card;

.field public static final enum StatisticSavedDataUsage:Lcom/adguard/android/model/Card;

.field public static final enum StatisticTrackersBlocked:Lcom/adguard/android/model/Card;

.field public static final enum UnlockAdvancedFeatures:Lcom/adguard/android/model/Card;

.field public static final enum WatchVideosAdFree:Lcom/adguard/android/model/Card;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/model/Card;
    .locals 11

    .line 1
    sget-object v0, Lcom/adguard/android/model/Card;->BackgroundWork:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/model/Card;->ShowHidden:Lcom/adguard/android/model/Card;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/model/Card;->DeveloperTools:Lcom/adguard/android/model/Card;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/model/Card;->PrivateBrowser:Lcom/adguard/android/model/Card;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/android/model/Card;->StatisticAdsBlocked:Lcom/adguard/android/model/Card;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/android/model/Card;->StatisticSavedDataUsage:Lcom/adguard/android/model/Card;

    .line 12
    .line 13
    sget-object v6, Lcom/adguard/android/model/Card;->HttpsFiltering:Lcom/adguard/android/model/Card;

    .line 14
    .line 15
    sget-object v7, Lcom/adguard/android/model/Card;->StatisticTrackersBlocked:Lcom/adguard/android/model/Card;

    .line 16
    .line 17
    sget-object v8, Lcom/adguard/android/model/Card;->UnlockAdvancedFeatures:Lcom/adguard/android/model/Card;

    .line 18
    .line 19
    sget-object v9, Lcom/adguard/android/model/Card;->MorePrivacyTools:Lcom/adguard/android/model/Card;

    .line 20
    .line 21
    sget-object v10, Lcom/adguard/android/model/Card;->WatchVideosAdFree:Lcom/adguard/android/model/Card;

    .line 22
    .line 23
    filled-new-array/range {v0 .. v10}, [Lcom/adguard/android/model/Card;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    const-string v1, "BackgroundWork"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/android/model/Card;->BackgroundWork:Lcom/adguard/android/model/Card;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 13
    .line 14
    const-string v1, "ShowHidden"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/android/model/Card;->ShowHidden:Lcom/adguard/android/model/Card;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 23
    .line 24
    const-string v1, "DeveloperTools"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/adguard/android/model/Card;->DeveloperTools:Lcom/adguard/android/model/Card;

    .line 31
    .line 32
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 33
    .line 34
    const-string v1, "PrivateBrowser"

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/adguard/android/model/Card;->PrivateBrowser:Lcom/adguard/android/model/Card;

    .line 41
    .line 42
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 43
    .line 44
    const-string v1, "StatisticAdsBlocked"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/adguard/android/model/Card;->StatisticAdsBlocked:Lcom/adguard/android/model/Card;

    .line 51
    .line 52
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 53
    .line 54
    const-string v1, "StatisticSavedDataUsage"

    .line 55
    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/adguard/android/model/Card;->StatisticSavedDataUsage:Lcom/adguard/android/model/Card;

    .line 61
    .line 62
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 63
    .line 64
    const-string v1, "HttpsFiltering"

    .line 65
    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/adguard/android/model/Card;->HttpsFiltering:Lcom/adguard/android/model/Card;

    .line 71
    .line 72
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 73
    .line 74
    const-string v1, "StatisticTrackersBlocked"

    .line 75
    .line 76
    const/16 v2, 0x8

    .line 77
    .line 78
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lcom/adguard/android/model/Card;->StatisticTrackersBlocked:Lcom/adguard/android/model/Card;

    .line 82
    .line 83
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 84
    .line 85
    const-string v1, "UnlockAdvancedFeatures"

    .line 86
    .line 87
    const/16 v3, 0x9

    .line 88
    .line 89
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    sput-object v0, Lcom/adguard/android/model/Card;->UnlockAdvancedFeatures:Lcom/adguard/android/model/Card;

    .line 93
    .line 94
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 95
    .line 96
    const-string v1, "MorePrivacyTools"

    .line 97
    .line 98
    const/16 v2, 0xa

    .line 99
    .line 100
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lcom/adguard/android/model/Card;->MorePrivacyTools:Lcom/adguard/android/model/Card;

    .line 104
    .line 105
    new-instance v0, Lcom/adguard/android/model/Card;

    .line 106
    .line 107
    const-string v1, "WatchVideosAdFree"

    .line 108
    .line 109
    const/16 v3, 0xb

    .line 110
    .line 111
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/model/Card;-><init>(Ljava/lang/String;II)V

    .line 112
    .line 113
    .line 114
    sput-object v0, Lcom/adguard/android/model/Card;->WatchVideosAdFree:Lcom/adguard/android/model/Card;

    .line 115
    .line 116
    invoke-static {}, Lcom/adguard/android/model/Card;->$values()[Lcom/adguard/android/model/Card;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sput-object v0, Lcom/adguard/android/model/Card;->$VALUES:[Lcom/adguard/android/model/Card;

    .line 121
    .line 122
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    sput-object v0, Lcom/adguard/android/model/Card;->$ENTRIES:Lm7/a;

    .line 127
    .line 128
    new-instance v0, Lcom/adguard/android/model/Card$Companion;

    .line 129
    .line 130
    const/4 v1, 0x0

    .line 131
    invoke-direct {v0, v1}, Lcom/adguard/android/model/Card$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/adguard/android/model/Card;->Companion:Lcom/adguard/android/model/Card$Companion;

    .line 135
    .line 136
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/android/model/Card;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/model/Card;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/model/Card;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/model/Card;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/model/Card;->$VALUES:[Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/model/Card;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/model/Card;->code:I

    .line 2
    .line 3
    return v0
.end method
