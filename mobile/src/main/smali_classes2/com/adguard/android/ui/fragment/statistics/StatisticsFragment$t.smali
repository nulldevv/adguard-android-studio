.class public final enum Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;
.super Ljava/lang/Enum;
.source "StatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "t"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0082\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\u0008\u0002\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
        "",
        "",
        "textId",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getTextId",
        "()I",
        "Requests",
        "DataUsage",
        "Dns",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

.field public static final enum DataUsage:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

.field public static final enum Dns:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

.field public static final enum Requests:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;


# instance fields
.field private final textId:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->Requests:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->DataUsage:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->Dns:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget v2, Le/l;->dB:I

    .line 5
    .line 6
    const-string v3, "Requests"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->Requests:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    sget v2, Le/l;->bB:I

    .line 17
    .line 18
    const-string v3, "DataUsage"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->DataUsage:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    sget v2, Le/l;->cB:I

    .line 29
    .line 30
    const-string v3, "Dns"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->Dns:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 36
    .line 37
    invoke-static {}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->$values()[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->$VALUES:[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 42
    .line 43
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->$ENTRIES:Lm7/a;

    .line 48
    .line 49
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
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
    iput p3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->textId:I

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
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->$VALUES:[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getTextId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->textId:I

    .line 2
    .line 3
    return v0
.end method
