.class public final enum Ls2/x;
.super Ljava/lang/Enum;
.source "UnlockButtonVariant.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ls2/x;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\u0008\u0002\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Ls2/x;",
        "",
        "",
        "titleRes",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getTitleRes",
        "()I",
        "Trial",
        "Buy",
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

.field private static final synthetic $VALUES:[Ls2/x;

.field public static final enum Buy:Ls2/x;

.field public static final enum Trial:Ls2/x;


# instance fields
.field private final titleRes:I


# direct methods
.method private static final synthetic $values()[Ls2/x;
    .locals 2

    .line 1
    sget-object v0, Ls2/x;->Trial:Ls2/x;

    .line 2
    .line 3
    sget-object v1, Ls2/x;->Buy:Ls2/x;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ls2/x;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ls2/x;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget v2, Le/l;->kB:I

    .line 5
    .line 6
    const-string v3, "Trial"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Ls2/x;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Ls2/x;->Trial:Ls2/x;

    .line 12
    .line 13
    new-instance v0, Ls2/x;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    sget v2, Le/l;->jB:I

    .line 17
    .line 18
    const-string v3, "Buy"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Ls2/x;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ls2/x;->Buy:Ls2/x;

    .line 24
    .line 25
    invoke-static {}, Ls2/x;->$values()[Ls2/x;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Ls2/x;->$VALUES:[Ls2/x;

    .line 30
    .line 31
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Ls2/x;->$ENTRIES:Lm7/a;

    .line 36
    .line 37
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
    iput p3, p0, Ls2/x;->titleRes:I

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
            "Ls2/x;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls2/x;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ls2/x;
    .locals 1

    .line 1
    const-class v0, Ls2/x;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ls2/x;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ls2/x;
    .locals 1

    .line 1
    sget-object v0, Ls2/x;->$VALUES:[Ls2/x;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ls2/x;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getTitleRes()I
    .locals 1

    .line 1
    iget v0, p0, Ls2/x;->titleRes:I

    .line 2
    .line 3
    return v0
.end method
