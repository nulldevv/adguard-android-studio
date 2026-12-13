.class public final enum LL1/k;
.super Ljava/lang/Enum;
.source "FilterGroup_N93_3707ec4543.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL1/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL1/k;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0008\u0086\u0081\u0002\u0018\u0000 \u000c2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\t\u001a\u0004\u0008\n\u0010\u000bj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "LL1/k;",
        "",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "",
        "toJsonString",
        "()Ljava/lang/String;",
        "I",
        "getCode",
        "()I",
        "Companion",
        "a",
        "Ads",
        "Privacy",
        "Social",
        "Annoyances",
        "Security",
        "Language",
        "Other",
        "Custom",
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

.field private static final synthetic $VALUES:[LL1/k;

.field public static final enum Ads:LL1/k;

.field public static final enum Annoyances:LL1/k;

.field public static final Companion:LL1/k$a;

.field public static final enum Custom:LL1/k;

.field public static final enum Language:LL1/k;

.field public static final enum Other:LL1/k;

.field public static final enum Privacy:LL1/k;

.field public static final enum Security:LL1/k;

.field public static final enum Social:LL1/k;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[LL1/k;
    .locals 8

    .line 1
    sget-object v0, LL1/k;->Ads:LL1/k;

    .line 2
    .line 3
    sget-object v1, LL1/k;->Privacy:LL1/k;

    .line 4
    .line 5
    sget-object v2, LL1/k;->Social:LL1/k;

    .line 6
    .line 7
    sget-object v3, LL1/k;->Annoyances:LL1/k;

    .line 8
    .line 9
    sget-object v4, LL1/k;->Security:LL1/k;

    .line 10
    .line 11
    sget-object v5, LL1/k;->Language:LL1/k;

    .line 12
    .line 13
    sget-object v6, LL1/k;->Other:LL1/k;

    .line 14
    .line 15
    sget-object v7, LL1/k;->Custom:LL1/k;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [LL1/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL1/k;

    .line 2
    .line 3
    const-string v1, "Ads"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LL1/k;->Ads:LL1/k;

    .line 11
    .line 12
    new-instance v0, LL1/k;

    .line 13
    .line 14
    const-string v1, "Privacy"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LL1/k;->Privacy:LL1/k;

    .line 21
    .line 22
    new-instance v0, LL1/k;

    .line 23
    .line 24
    const-string v1, "Social"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LL1/k;->Social:LL1/k;

    .line 31
    .line 32
    new-instance v0, LL1/k;

    .line 33
    .line 34
    const-string v1, "Annoyances"

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, LL1/k;->Annoyances:LL1/k;

    .line 41
    .line 42
    new-instance v0, LL1/k;

    .line 43
    .line 44
    const-string v1, "Security"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, LL1/k;->Security:LL1/k;

    .line 51
    .line 52
    new-instance v0, LL1/k;

    .line 53
    .line 54
    const-string v1, "Language"

    .line 55
    .line 56
    const/4 v2, 0x7

    .line 57
    invoke-direct {v0, v1, v3, v2}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, LL1/k;->Language:LL1/k;

    .line 61
    .line 62
    new-instance v0, LL1/k;

    .line 63
    .line 64
    const-string v1, "Other"

    .line 65
    .line 66
    const/4 v3, 0x6

    .line 67
    invoke-direct {v0, v1, v3, v3}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v0, LL1/k;->Other:LL1/k;

    .line 71
    .line 72
    new-instance v0, LL1/k;

    .line 73
    .line 74
    const-string v1, "Custom"

    .line 75
    .line 76
    const/4 v3, -0x1

    .line 77
    invoke-direct {v0, v1, v2, v3}, LL1/k;-><init>(Ljava/lang/String;II)V

    .line 78
    .line 79
    .line 80
    sput-object v0, LL1/k;->Custom:LL1/k;

    .line 81
    .line 82
    invoke-static {}, LL1/k;->$values()[LL1/k;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sput-object v0, LL1/k;->$VALUES:[LL1/k;

    .line 87
    .line 88
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    sput-object v0, LL1/k;->$ENTRIES:Lm7/a;

    .line 93
    .line 94
    new-instance v0, LL1/k$a;

    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    invoke-direct {v0, v1}, LL1/k$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 98
    .line 99
    .line 100
    sput-object v0, LL1/k;->Companion:LL1/k$a;

    .line 101
    .line 102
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
    iput p3, p0, LL1/k;->code:I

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
            "LL1/k;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL1/k;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL1/k;
    .locals 1

    .line 1
    const-class v0, LL1/k;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL1/k;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL1/k;
    .locals 1

    .line 1
    sget-object v0, LL1/k;->$VALUES:[LL1/k;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL1/k;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getCode()I
    .locals 1

    .line 1
    iget v0, p0, LL1/k;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public final toJsonString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
