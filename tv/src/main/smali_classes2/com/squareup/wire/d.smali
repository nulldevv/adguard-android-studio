.class public final enum Lcom/squareup/wire/d;
.super Ljava/lang/Enum;
.source "FieldEncoding.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/squareup/wire/d$a;,
        Lcom/squareup/wire/d$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/squareup/wire/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u0000 \u000c2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0006\u0012\u0002\u0008\u00030\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\t\u001a\u0004\u0008\n\u0010\u000bj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/squareup/wire/d;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;II)V",
        "Lcom/squareup/wire/q;",
        "rawProtoAdapter",
        "()Lcom/squareup/wire/q;",
        "I",
        "getValue$wire_runtime",
        "()I",
        "Companion",
        "a",
        "VARINT",
        "FIXED64",
        "LENGTH_DELIMITED",
        "FIXED32",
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
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[Lcom/squareup/wire/d;

.field public static final Companion:Lcom/squareup/wire/d$a;

.field public static final enum FIXED32:Lcom/squareup/wire/d;

.field public static final enum FIXED64:Lcom/squareup/wire/d;

.field public static final enum LENGTH_DELIMITED:Lcom/squareup/wire/d;

.field public static final enum VARINT:Lcom/squareup/wire/d;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/squareup/wire/d;
    .locals 4

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Lcom/squareup/wire/d;->FIXED64:Lcom/squareup/wire/d;

    .line 4
    .line 5
    sget-object v2, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 6
    .line 7
    sget-object v3, Lcom/squareup/wire/d;->FIXED32:Lcom/squareup/wire/d;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/squareup/wire/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-string v1, "VARINT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/squareup/wire/d;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 10
    .line 11
    new-instance v0, Lcom/squareup/wire/d;

    .line 12
    .line 13
    const-string v1, "FIXED64"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/squareup/wire/d;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/squareup/wire/d;->FIXED64:Lcom/squareup/wire/d;

    .line 20
    .line 21
    new-instance v0, Lcom/squareup/wire/d;

    .line 22
    .line 23
    const-string v1, "LENGTH_DELIMITED"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/squareup/wire/d;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 30
    .line 31
    new-instance v0, Lcom/squareup/wire/d;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    const/4 v2, 0x5

    .line 35
    const-string v3, "FIXED32"

    .line 36
    .line 37
    invoke-direct {v0, v3, v1, v2}, Lcom/squareup/wire/d;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/squareup/wire/d;->FIXED32:Lcom/squareup/wire/d;

    .line 41
    .line 42
    invoke-static {}, Lcom/squareup/wire/d;->$values()[Lcom/squareup/wire/d;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lcom/squareup/wire/d;->$VALUES:[Lcom/squareup/wire/d;

    .line 47
    .line 48
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sput-object v0, Lcom/squareup/wire/d;->$ENTRIES:Lu6/a;

    .line 53
    .line 54
    new-instance v0, Lcom/squareup/wire/d$a;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-direct {v0, v1}, Lcom/squareup/wire/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/squareup/wire/d;->Companion:Lcom/squareup/wire/d$a;

    .line 61
    .line 62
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
    iput p3, p0, Lcom/squareup/wire/d;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static final get$wire_runtime(I)Lcom/squareup/wire/d;
    .locals 1
    .annotation runtime LA6/b;
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->Companion:Lcom/squareup/wire/d$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/squareup/wire/d$a;->a(I)Lcom/squareup/wire/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "Lcom/squareup/wire/d;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/squareup/wire/d;
    .locals 1

    .line 1
    const-class v0, Lcom/squareup/wire/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/squareup/wire/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/squareup/wire/d;
    .locals 1

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->$VALUES:[Lcom/squareup/wire/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/squareup/wire/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue$wire_runtime()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/squareup/wire/d;->value:I

    .line 2
    .line 3
    return v0
.end method

.method public final rawProtoAdapter()Lcom/squareup/wire/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_3

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    sget-object v0, Lcom/squareup/wire/q;->BYTES:Lcom/squareup/wire/q;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Lm6/l;

    .line 25
    .line 26
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    sget-object v0, Lcom/squareup/wire/q;->FIXED64:Lcom/squareup/wire/q;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget-object v0, Lcom/squareup/wire/q;->FIXED32:Lcom/squareup/wire/q;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget-object v0, Lcom/squareup/wire/q;->UINT64:Lcom/squareup/wire/q;

    .line 37
    .line 38
    :goto_0
    return-object v0
.end method
