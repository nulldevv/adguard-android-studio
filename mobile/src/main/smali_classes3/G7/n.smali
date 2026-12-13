.class public final enum LG7/n;
.super Ljava/lang/Enum;
.source "UnsignedType.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LG7/n;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[LG7/n;

.field public static final enum UBYTE:LG7/n;

.field public static final enum UINT:LG7/n;

.field public static final enum ULONG:LG7/n;

.field public static final enum USHORT:LG7/n;


# instance fields
.field private final arrayClassId:Li8/b;

.field private final classId:Li8/b;

.field private final typeName:Li8/f;


# direct methods
.method private static final synthetic $values()[LG7/n;
    .locals 4

    .line 1
    sget-object v0, LG7/n;->UBYTE:LG7/n;

    .line 2
    .line 3
    sget-object v1, LG7/n;->USHORT:LG7/n;

    .line 4
    .line 5
    sget-object v2, LG7/n;->UINT:LG7/n;

    .line 6
    .line 7
    sget-object v3, LG7/n;->ULONG:LG7/n;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LG7/n;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LG7/n;

    .line 2
    .line 3
    const-string v1, "kotlin/UByte"

    .line 4
    .line 5
    invoke-static {v1}, Li8/b;->e(Ljava/lang/String;)Li8/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "fromString(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "UBYTE"

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v0, v3, v4, v1}, LG7/n;-><init>(Ljava/lang/String;ILi8/b;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LG7/n;->UBYTE:LG7/n;

    .line 21
    .line 22
    new-instance v0, LG7/n;

    .line 23
    .line 24
    const-string v1, "kotlin/UShort"

    .line 25
    .line 26
    invoke-static {v1}, Li8/b;->e(Ljava/lang/String;)Li8/b;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v3, "USHORT"

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    invoke-direct {v0, v3, v4, v1}, LG7/n;-><init>(Ljava/lang/String;ILi8/b;)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LG7/n;->USHORT:LG7/n;

    .line 40
    .line 41
    new-instance v0, LG7/n;

    .line 42
    .line 43
    const-string v1, "kotlin/UInt"

    .line 44
    .line 45
    invoke-static {v1}, Li8/b;->e(Ljava/lang/String;)Li8/b;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v3, "UINT"

    .line 53
    .line 54
    const/4 v4, 0x2

    .line 55
    invoke-direct {v0, v3, v4, v1}, LG7/n;-><init>(Ljava/lang/String;ILi8/b;)V

    .line 56
    .line 57
    .line 58
    sput-object v0, LG7/n;->UINT:LG7/n;

    .line 59
    .line 60
    new-instance v0, LG7/n;

    .line 61
    .line 62
    const-string v1, "kotlin/ULong"

    .line 63
    .line 64
    invoke-static {v1}, Li8/b;->e(Ljava/lang/String;)Li8/b;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v2, "ULONG"

    .line 72
    .line 73
    const/4 v3, 0x3

    .line 74
    invoke-direct {v0, v2, v3, v1}, LG7/n;-><init>(Ljava/lang/String;ILi8/b;)V

    .line 75
    .line 76
    .line 77
    sput-object v0, LG7/n;->ULONG:LG7/n;

    .line 78
    .line 79
    invoke-static {}, LG7/n;->$values()[LG7/n;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, LG7/n;->$VALUES:[LG7/n;

    .line 84
    .line 85
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, LG7/n;->$ENTRIES:Lm7/a;

    .line 90
    .line 91
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILi8/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LG7/n;->classId:Li8/b;

    .line 5
    .line 6
    invoke-virtual {p3}, Li8/b;->j()Li8/f;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string p2, "getShortClassName(...)"

    .line 11
    .line 12
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LG7/n;->typeName:Li8/f;

    .line 16
    .line 17
    new-instance p2, Li8/b;

    .line 18
    .line 19
    invoke-virtual {p3}, Li8/b;->h()Li8/c;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Li8/f;->d()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, "Array"

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {p2, p3, p1}, Li8/b;-><init>(Li8/c;Li8/f;)V

    .line 49
    .line 50
    .line 51
    iput-object p2, p0, LG7/n;->arrayClassId:Li8/b;

    .line 52
    .line 53
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LG7/n;
    .locals 1

    .line 1
    const-class v0, LG7/n;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LG7/n;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LG7/n;
    .locals 1

    .line 1
    sget-object v0, LG7/n;->$VALUES:[LG7/n;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LG7/n;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getArrayClassId()Li8/b;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/n;->arrayClassId:Li8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getClassId()Li8/b;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/n;->classId:Li8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTypeName()Li8/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/n;->typeName:Li8/f;

    .line 2
    .line 3
    return-object v0
.end method
