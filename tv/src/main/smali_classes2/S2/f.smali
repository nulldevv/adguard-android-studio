.class public final enum LS2/f;
.super Ljava/lang/Enum;
.source "Methods.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS2/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LS2/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0013\u0008\u0002\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "LS2/f;",
        "",
        "LS2/f$a;",
        "cause",
        "<init>",
        "(Ljava/lang/String;ILS2/f$a;)V",
        "with",
        "(LS2/f$a;)LS2/f;",
        "LS2/f$a;",
        "getCause",
        "()LS2/f$a;",
        "setCause",
        "(LS2/f$a;)V",
        "a",
        "InProgress",
        "Done",
        "Canceled",
        "common_release"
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

.field private static final synthetic $VALUES:[LS2/f;

.field public static final enum Canceled:LS2/f;

.field public static final enum Done:LS2/f;

.field public static final enum InProgress:LS2/f;


# instance fields
.field private cause:LS2/f$a;


# direct methods
.method private static final synthetic $values()[LS2/f;
    .locals 3

    .line 1
    sget-object v0, LS2/f;->InProgress:LS2/f;

    .line 2
    .line 3
    sget-object v1, LS2/f;->Done:LS2/f;

    .line 4
    .line 5
    sget-object v2, LS2/f;->Canceled:LS2/f;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [LS2/f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v6, LS2/f;

    .line 2
    .line 3
    const/4 v4, 0x1

    .line 4
    const/4 v5, 0x0

    .line 5
    const-string v1, "InProgress"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, v6

    .line 10
    invoke-direct/range {v0 .. v5}, LS2/f;-><init>(Ljava/lang/String;ILS2/f$a;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sput-object v6, LS2/f;->InProgress:LS2/f;

    .line 14
    .line 15
    new-instance v0, LS2/f;

    .line 16
    .line 17
    const/4 v11, 0x1

    .line 18
    const/4 v12, 0x0

    .line 19
    const-string v8, "Done"

    .line 20
    .line 21
    const/4 v9, 0x1

    .line 22
    const/4 v10, 0x0

    .line 23
    move-object v7, v0

    .line 24
    invoke-direct/range {v7 .. v12}, LS2/f;-><init>(Ljava/lang/String;ILS2/f$a;ILkotlin/jvm/internal/h;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, LS2/f;->Done:LS2/f;

    .line 28
    .line 29
    new-instance v0, LS2/f;

    .line 30
    .line 31
    const/4 v5, 0x1

    .line 32
    const/4 v6, 0x0

    .line 33
    const-string v2, "Canceled"

    .line 34
    .line 35
    const/4 v3, 0x2

    .line 36
    const/4 v4, 0x0

    .line 37
    move-object v1, v0

    .line 38
    invoke-direct/range {v1 .. v6}, LS2/f;-><init>(Ljava/lang/String;ILS2/f$a;ILkotlin/jvm/internal/h;)V

    .line 39
    .line 40
    .line 41
    sput-object v0, LS2/f;->Canceled:LS2/f;

    .line 42
    .line 43
    invoke-static {}, LS2/f;->$values()[LS2/f;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, LS2/f;->$VALUES:[LS2/f;

    .line 48
    .line 49
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LS2/f;->$ENTRIES:Lu6/a;

    .line 54
    .line 55
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILS2/f$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS2/f$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LS2/f;->cause:LS2/f$a;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILS2/f$a;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x1

    if-eqz p4, :cond_0

    .line 2
    sget-object p3, LS2/f$a;->NoCause:LS2/f$a;

    :cond_0
    invoke-direct {p0, p1, p2, p3}, LS2/f;-><init>(Ljava/lang/String;ILS2/f$a;)V

    return-void
.end method

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "LS2/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS2/f;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LS2/f;
    .locals 1

    .line 1
    const-class v0, LS2/f;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS2/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LS2/f;
    .locals 1

    .line 1
    sget-object v0, LS2/f;->$VALUES:[LS2/f;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LS2/f;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getCause()LS2/f$a;
    .locals 1

    .line 1
    iget-object v0, p0, LS2/f;->cause:LS2/f$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setCause(LS2/f$a;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LS2/f;->cause:LS2/f$a;

    .line 7
    .line 8
    return-void
.end method

.method public final with(LS2/f$a;)LS2/f;
    .locals 1

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LS2/f;->cause:LS2/f$a;

    .line 7
    .line 8
    return-object p0
.end method
