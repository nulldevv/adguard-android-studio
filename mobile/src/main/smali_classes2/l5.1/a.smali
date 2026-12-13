.class public final enum Ll5/a;
.super Ljava/lang/Enum;
.source "CompositionSlot.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ll5/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Ll5/a;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "to",
        "Ll5/d;",
        "swapTiming",
        "(Ll5/a;)Ll5/d;",
        "Default",
        "Pause",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Ll5/a;

.field public static final enum Default:Ll5/a;

.field public static final enum Pause:Ll5/a;


# direct methods
.method private static final synthetic $values()[Ll5/a;
    .locals 2

    .line 1
    sget-object v0, Ll5/a;->Default:Ll5/a;

    .line 2
    .line 3
    sget-object v1, Ll5/a;->Pause:Ll5/a;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ll5/a;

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
    new-instance v0, Ll5/a;

    .line 2
    .line 3
    const-string v1, "Default"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ll5/a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ll5/a;->Default:Ll5/a;

    .line 10
    .line 11
    new-instance v0, Ll5/a;

    .line 12
    .line 13
    const-string v1, "Pause"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ll5/a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ll5/a;->Pause:Ll5/a;

    .line 20
    .line 21
    invoke-static {}, Ll5/a;->$values()[Ll5/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Ll5/a;->$VALUES:[Ll5/a;

    .line 26
    .line 27
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Ll5/a;->$ENTRIES:Lm7/a;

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

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Ll5/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll5/a;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ll5/a;
    .locals 1

    .line 1
    const-class v0, Ll5/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll5/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ll5/a;
    .locals 1

    .line 1
    sget-object v0, Ll5/a;->$VALUES:[Ll5/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll5/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final swapTiming(Ll5/a;)Ll5/d;
    .locals 1

    .line 1
    const-string v0, "to"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-ne p0, p1, :cond_0

    .line 7
    .line 8
    sget-object p1, Ll5/d;->None:Ll5/d;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v0, Ll5/a;->Default:Ll5/a;

    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    sget-object p1, Ll5/d;->Now:Ll5/d;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    sget-object p1, Ll5/d;->Deferred:Ll5/d;

    .line 19
    .line 20
    :goto_0
    return-object p1
.end method
