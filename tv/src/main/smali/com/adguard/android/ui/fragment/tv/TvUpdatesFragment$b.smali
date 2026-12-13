.class public final enum Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;
.super Ljava/lang/Enum;
.source "TvUpdatesFragment.kt"

# interfaces
.implements Lx2/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;",
        ">;",
        "Lx2/c;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\r\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004R\u0014\u0010\u0008\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;",
        "",
        "Lx2/c;",
        "<init>",
        "(Ljava/lang/String;I)V",
        "",
        "getDataHash",
        "()J",
        "dataHash",
        "Done",
        "Updating",
        "Downloading",
        "FilterErrorAppUpdateAvailable",
        "FilterErrorAppUpdateNotAvailable",
        "AppUpdateAvailable",
        "AppUpdateDownloaded",
        "AppUpdateDownloadError",
        "SomeUpdatesNotInstalled",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum AppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum AppUpdateDownloadError:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum AppUpdateDownloaded:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum Done:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum Downloading:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum FilterErrorAppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum FilterErrorAppUpdateNotAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum SomeUpdatesNotInstalled:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

.field public static final enum Updating:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;
    .locals 9

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Done:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Updating:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Downloading:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateNotAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 12
    .line 13
    sget-object v6, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloaded:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 14
    .line 15
    sget-object v7, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloadError:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 16
    .line 17
    sget-object v8, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->SomeUpdatesNotInstalled:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 2
    .line 3
    const-string v1, "Done"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Done:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 12
    .line 13
    const-string v1, "Updating"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Updating:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 22
    .line 23
    const-string v1, "Downloading"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Downloading:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 32
    .line 33
    const-string v1, "FilterErrorAppUpdateAvailable"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 42
    .line 43
    const-string v1, "FilterErrorAppUpdateNotAvailable"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateNotAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 52
    .line 53
    const-string v1, "AppUpdateAvailable"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 62
    .line 63
    const-string v1, "AppUpdateDownloaded"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloaded:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 70
    .line 71
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 72
    .line 73
    const-string v1, "AppUpdateDownloadError"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloadError:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 80
    .line 81
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 82
    .line 83
    const-string v1, "SomeUpdatesNotInstalled"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->SomeUpdatesNotInstalled:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 91
    .line 92
    invoke-static {}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->$values()[Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->$VALUES:[Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 97
    .line 98
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->$ENTRIES:Lu6/a;

    .line 103
    .line 104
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

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->$VALUES:[Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getDataHash()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    return-wide v0
.end method
