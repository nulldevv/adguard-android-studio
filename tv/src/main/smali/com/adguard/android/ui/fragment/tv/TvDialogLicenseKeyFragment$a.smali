.class public final enum Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;
.super Ljava/lang/Enum;
.source "TvDialogLicenseKeyFragment.kt"

# interfaces
.implements Lx2/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;",
        ">;",
        "Lx2/c;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0006\u0008\u0082\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004R\u0014\u0010\u0008\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;",
        "",
        "Lx2/c;",
        "<init>",
        "(Ljava/lang/String;I)V",
        "",
        "getDataHash",
        "()J",
        "dataHash",
        "Ready",
        "InProgress",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

.field public static final enum InProgress:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

.field public static final enum Ready:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->Ready:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->InProgress:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 2
    .line 3
    const-string v1, "Ready"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->Ready:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 12
    .line 13
    const-string v1, "InProgress"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->InProgress:Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 20
    .line 21
    invoke-static {}, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->$values()[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->$VALUES:[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 26
    .line 27
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->$ENTRIES:Lu6/a;

    .line 32
    .line 33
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
            "Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;->$VALUES:[Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;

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
