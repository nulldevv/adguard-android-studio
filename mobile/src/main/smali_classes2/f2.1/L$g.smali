.class public final enum Lf2/L$g;
.super Ljava/lang/Enum;
.source "TabFragment.kt"

# interfaces
.implements Lu3/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lf2/L$g;",
        ">;",
        "Lu3/c;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0008\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004R\u0014\u0010\u0008\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lf2/L$g;",
        "",
        "Lu3/c;",
        "<init>",
        "(Ljava/lang/String;I)V",
        "",
        "getDataHash",
        "()J",
        "dataHash",
        "Normal",
        "SearchWithoutSuggestions",
        "SearchWithSuggestions",
        "InProgress",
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

.field private static final synthetic $VALUES:[Lf2/L$g;

.field public static final enum InProgress:Lf2/L$g;

.field public static final enum Normal:Lf2/L$g;

.field public static final enum SearchWithSuggestions:Lf2/L$g;

.field public static final enum SearchWithoutSuggestions:Lf2/L$g;


# direct methods
.method private static final synthetic $values()[Lf2/L$g;
    .locals 4

    .line 1
    sget-object v0, Lf2/L$g;->Normal:Lf2/L$g;

    .line 2
    .line 3
    sget-object v1, Lf2/L$g;->SearchWithoutSuggestions:Lf2/L$g;

    .line 4
    .line 5
    sget-object v2, Lf2/L$g;->SearchWithSuggestions:Lf2/L$g;

    .line 6
    .line 7
    sget-object v3, Lf2/L$g;->InProgress:Lf2/L$g;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lf2/L$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lf2/L$g;

    .line 2
    .line 3
    const-string v1, "Normal"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lf2/L$g;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lf2/L$g;->Normal:Lf2/L$g;

    .line 10
    .line 11
    new-instance v0, Lf2/L$g;

    .line 12
    .line 13
    const-string v1, "SearchWithoutSuggestions"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lf2/L$g;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lf2/L$g;->SearchWithoutSuggestions:Lf2/L$g;

    .line 20
    .line 21
    new-instance v0, Lf2/L$g;

    .line 22
    .line 23
    const-string v1, "SearchWithSuggestions"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lf2/L$g;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lf2/L$g;->SearchWithSuggestions:Lf2/L$g;

    .line 30
    .line 31
    new-instance v0, Lf2/L$g;

    .line 32
    .line 33
    const-string v1, "InProgress"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lf2/L$g;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lf2/L$g;->InProgress:Lf2/L$g;

    .line 40
    .line 41
    invoke-static {}, Lf2/L$g;->$values()[Lf2/L$g;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lf2/L$g;->$VALUES:[Lf2/L$g;

    .line 46
    .line 47
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lf2/L$g;->$ENTRIES:Lm7/a;

    .line 52
    .line 53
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
            "Lf2/L$g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lf2/L$g;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lf2/L$g;
    .locals 1

    .line 1
    const-class v0, Lf2/L$g;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/L$g;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lf2/L$g;
    .locals 1

    .line 1
    sget-object v0, Lf2/L$g;->$VALUES:[Lf2/L$g;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lf2/L$g;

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
