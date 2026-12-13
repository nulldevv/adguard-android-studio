.class public final enum LV7/m;
.super Ljava/lang/Enum;
.source "Regex.kt"

# interfaces
.implements LV7/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LV7/m;",
        ">;",
        "LV7/f;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0010\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u001b\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0008\u001a\u0004\u0008\u000b\u0010\nj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "LV7/m;",
        "",
        "LV7/f;",
        "",
        "value",
        "mask",
        "<init>",
        "(Ljava/lang/String;III)V",
        "I",
        "getValue",
        "()I",
        "getMask",
        "IGNORE_CASE",
        "MULTILINE",
        "LITERAL",
        "UNIX_LINES",
        "COMMENTS",
        "DOT_MATCHES_ALL",
        "CANON_EQ",
        "kotlin-stdlib"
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

.field private static final synthetic $VALUES:[LV7/m;

.field public static final enum CANON_EQ:LV7/m;

.field public static final enum COMMENTS:LV7/m;

.field public static final enum DOT_MATCHES_ALL:LV7/m;

.field public static final enum IGNORE_CASE:LV7/m;

.field public static final enum LITERAL:LV7/m;

.field public static final enum MULTILINE:LV7/m;

.field public static final enum UNIX_LINES:LV7/m;


# instance fields
.field private final mask:I

.field private final value:I


# direct methods
.method private static final synthetic $values()[LV7/m;
    .locals 7

    .line 1
    sget-object v0, LV7/m;->IGNORE_CASE:LV7/m;

    .line 2
    .line 3
    sget-object v1, LV7/m;->MULTILINE:LV7/m;

    .line 4
    .line 5
    sget-object v2, LV7/m;->LITERAL:LV7/m;

    .line 6
    .line 7
    sget-object v3, LV7/m;->UNIX_LINES:LV7/m;

    .line 8
    .line 9
    sget-object v4, LV7/m;->COMMENTS:LV7/m;

    .line 10
    .line 11
    sget-object v5, LV7/m;->DOT_MATCHES_ALL:LV7/m;

    .line 12
    .line 13
    sget-object v6, LV7/m;->CANON_EQ:LV7/m;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [LV7/m;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v7, LV7/m;

    .line 2
    .line 3
    const/4 v5, 0x2

    .line 4
    const/4 v6, 0x0

    .line 5
    const-string v1, "IGNORE_CASE"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v0, v7

    .line 11
    invoke-direct/range {v0 .. v6}, LV7/m;-><init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    sput-object v7, LV7/m;->IGNORE_CASE:LV7/m;

    .line 15
    .line 16
    new-instance v0, LV7/m;

    .line 17
    .line 18
    const/4 v13, 0x2

    .line 19
    const/4 v14, 0x0

    .line 20
    const-string v9, "MULTILINE"

    .line 21
    .line 22
    const/4 v10, 0x1

    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    move-object v8, v0

    .line 27
    invoke-direct/range {v8 .. v14}, LV7/m;-><init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LV7/m;->MULTILINE:LV7/m;

    .line 31
    .line 32
    new-instance v0, LV7/m;

    .line 33
    .line 34
    const/4 v6, 0x2

    .line 35
    const/4 v7, 0x0

    .line 36
    const-string v2, "LITERAL"

    .line 37
    .line 38
    const/16 v4, 0x10

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    move-object v1, v0

    .line 42
    invoke-direct/range {v1 .. v7}, LV7/m;-><init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, LV7/m;->LITERAL:LV7/m;

    .line 46
    .line 47
    new-instance v0, LV7/m;

    .line 48
    .line 49
    const-string v9, "UNIX_LINES"

    .line 50
    .line 51
    const/4 v10, 0x3

    .line 52
    const/4 v11, 0x1

    .line 53
    move-object v8, v0

    .line 54
    invoke-direct/range {v8 .. v14}, LV7/m;-><init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V

    .line 55
    .line 56
    .line 57
    sput-object v0, LV7/m;->UNIX_LINES:LV7/m;

    .line 58
    .line 59
    new-instance v0, LV7/m;

    .line 60
    .line 61
    const-string v2, "COMMENTS"

    .line 62
    .line 63
    const/4 v3, 0x4

    .line 64
    const/4 v4, 0x4

    .line 65
    move-object v1, v0

    .line 66
    invoke-direct/range {v1 .. v7}, LV7/m;-><init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LV7/m;->COMMENTS:LV7/m;

    .line 70
    .line 71
    new-instance v0, LV7/m;

    .line 72
    .line 73
    const-string v9, "DOT_MATCHES_ALL"

    .line 74
    .line 75
    const/4 v10, 0x5

    .line 76
    const/16 v11, 0x20

    .line 77
    .line 78
    move-object v8, v0

    .line 79
    invoke-direct/range {v8 .. v14}, LV7/m;-><init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V

    .line 80
    .line 81
    .line 82
    sput-object v0, LV7/m;->DOT_MATCHES_ALL:LV7/m;

    .line 83
    .line 84
    new-instance v0, LV7/m;

    .line 85
    .line 86
    const-string v2, "CANON_EQ"

    .line 87
    .line 88
    const/4 v3, 0x6

    .line 89
    const/16 v4, 0x80

    .line 90
    .line 91
    move-object v1, v0

    .line 92
    invoke-direct/range {v1 .. v7}, LV7/m;-><init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, LV7/m;->CANON_EQ:LV7/m;

    .line 96
    .line 97
    invoke-static {}, LV7/m;->$values()[LV7/m;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sput-object v0, LV7/m;->$VALUES:[LV7/m;

    .line 102
    .line 103
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, LV7/m;->$ENTRIES:Lu6/a;

    .line 108
    .line 109
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LV7/m;->value:I

    iput p4, p0, LV7/m;->mask:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_0

    move p4, p3

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LV7/m;-><init>(Ljava/lang/String;III)V

    return-void
.end method

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "LV7/m;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LV7/m;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LV7/m;
    .locals 1

    .line 1
    const-class v0, LV7/m;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LV7/m;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LV7/m;
    .locals 1

    .line 1
    sget-object v0, LV7/m;->$VALUES:[LV7/m;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LV7/m;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getMask()I
    .locals 1

    .line 1
    iget v0, p0, LV7/m;->mask:I

    .line 2
    .line 3
    return v0
.end method

.method public getValue()I
    .locals 1

    .line 1
    iget v0, p0, LV7/m;->value:I

    .line 2
    .line 3
    return v0
.end method
