.class public final enum Lcom/squareup/wire/A$a;
.super Ljava/lang/Enum;
.source "WireField.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/squareup/wire/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/squareup/wire/A$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\u0006R\u0011\u0010\u0008\u001a\u00020\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\u0006j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/squareup/wire/A$a;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "",
        "isRepeated",
        "()Z",
        "isPacked",
        "isOneOf",
        "REQUIRED",
        "OPTIONAL",
        "REPEATED",
        "ONE_OF",
        "PACKED",
        "OMIT_IDENTITY",
        "wire-runtime"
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

.field private static final synthetic $VALUES:[Lcom/squareup/wire/A$a;

.field public static final enum OMIT_IDENTITY:Lcom/squareup/wire/A$a;

.field public static final enum ONE_OF:Lcom/squareup/wire/A$a;

.field public static final enum OPTIONAL:Lcom/squareup/wire/A$a;

.field public static final enum PACKED:Lcom/squareup/wire/A$a;

.field public static final enum REPEATED:Lcom/squareup/wire/A$a;

.field public static final enum REQUIRED:Lcom/squareup/wire/A$a;


# direct methods
.method private static final synthetic $values()[Lcom/squareup/wire/A$a;
    .locals 6

    .line 1
    sget-object v0, Lcom/squareup/wire/A$a;->REQUIRED:Lcom/squareup/wire/A$a;

    .line 2
    .line 3
    sget-object v1, Lcom/squareup/wire/A$a;->OPTIONAL:Lcom/squareup/wire/A$a;

    .line 4
    .line 5
    sget-object v2, Lcom/squareup/wire/A$a;->REPEATED:Lcom/squareup/wire/A$a;

    .line 6
    .line 7
    sget-object v3, Lcom/squareup/wire/A$a;->ONE_OF:Lcom/squareup/wire/A$a;

    .line 8
    .line 9
    sget-object v4, Lcom/squareup/wire/A$a;->PACKED:Lcom/squareup/wire/A$a;

    .line 10
    .line 11
    sget-object v5, Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/squareup/wire/A$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/squareup/wire/A$a;

    .line 2
    .line 3
    const-string v1, "REQUIRED"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/squareup/wire/A$a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/squareup/wire/A$a;->REQUIRED:Lcom/squareup/wire/A$a;

    .line 10
    .line 11
    new-instance v0, Lcom/squareup/wire/A$a;

    .line 12
    .line 13
    const-string v1, "OPTIONAL"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/squareup/wire/A$a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/squareup/wire/A$a;->OPTIONAL:Lcom/squareup/wire/A$a;

    .line 20
    .line 21
    new-instance v0, Lcom/squareup/wire/A$a;

    .line 22
    .line 23
    const-string v1, "REPEATED"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/squareup/wire/A$a;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/squareup/wire/A$a;->REPEATED:Lcom/squareup/wire/A$a;

    .line 30
    .line 31
    new-instance v0, Lcom/squareup/wire/A$a;

    .line 32
    .line 33
    const-string v1, "ONE_OF"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/squareup/wire/A$a;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/squareup/wire/A$a;->ONE_OF:Lcom/squareup/wire/A$a;

    .line 40
    .line 41
    new-instance v0, Lcom/squareup/wire/A$a;

    .line 42
    .line 43
    const-string v1, "PACKED"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/squareup/wire/A$a;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/squareup/wire/A$a;->PACKED:Lcom/squareup/wire/A$a;

    .line 50
    .line 51
    new-instance v0, Lcom/squareup/wire/A$a;

    .line 52
    .line 53
    const-string v1, "OMIT_IDENTITY"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/squareup/wire/A$a;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;

    .line 60
    .line 61
    invoke-static {}, Lcom/squareup/wire/A$a;->$values()[Lcom/squareup/wire/A$a;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/squareup/wire/A$a;->$VALUES:[Lcom/squareup/wire/A$a;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/squareup/wire/A$a;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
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
            "Lcom/squareup/wire/A$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/A$a;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/squareup/wire/A$a;
    .locals 1

    .line 1
    const-class v0, Lcom/squareup/wire/A$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/squareup/wire/A$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/squareup/wire/A$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/squareup/wire/A$a;->$VALUES:[Lcom/squareup/wire/A$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/squareup/wire/A$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final isOneOf()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/squareup/wire/A$a;->ONE_OF:Lcom/squareup/wire/A$a;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public final isPacked()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/squareup/wire/A$a;->PACKED:Lcom/squareup/wire/A$a;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public final isRepeated()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/squareup/wire/A$a;->REPEATED:Lcom/squareup/wire/A$a;

    .line 2
    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/squareup/wire/A$a;->PACKED:Lcom/squareup/wire/A$a;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method
