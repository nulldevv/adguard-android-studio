.class public final enum Lcom/adguard/flm/protobuf/FilterListType;
.super Ljava/lang/Enum;
.source "FilterListType.kt"

# interfaces
.implements Lcom/squareup/wire/z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/flm/protobuf/FilterListType$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/flm/protobuf/FilterListType;",
        ">;",
        "Lcom/squareup/wire/z;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u0000 \n2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/flm/protobuf/FilterListType;",
        "",
        "Lcom/squareup/wire/z;",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getValue",
        "()I",
        "Companion",
        "STANDARD",
        "DNS",
        "MISC",
        "flm_release"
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

.field private static final synthetic $VALUES:[Lcom/adguard/flm/protobuf/FilterListType;

.field public static final ADAPTER:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Lcom/adguard/flm/protobuf/FilterListType;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/adguard/flm/protobuf/FilterListType$Companion;

.field public static final enum DNS:Lcom/adguard/flm/protobuf/FilterListType;

.field public static final enum MISC:Lcom/adguard/flm/protobuf/FilterListType;

.field public static final enum STANDARD:Lcom/adguard/flm/protobuf/FilterListType;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/flm/protobuf/FilterListType;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->STANDARD:Lcom/adguard/flm/protobuf/FilterListType;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/flm/protobuf/FilterListType;->DNS:Lcom/adguard/flm/protobuf/FilterListType;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/flm/protobuf/FilterListType;->MISC:Lcom/adguard/flm/protobuf/FilterListType;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/adguard/flm/protobuf/FilterListType;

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
    new-instance v0, Lcom/adguard/flm/protobuf/FilterListType;

    .line 2
    .line 3
    const-string v1, "STANDARD"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/flm/protobuf/FilterListType;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/flm/protobuf/FilterListType;->STANDARD:Lcom/adguard/flm/protobuf/FilterListType;

    .line 10
    .line 11
    new-instance v1, Lcom/adguard/flm/protobuf/FilterListType;

    .line 12
    .line 13
    const-string v2, "DNS"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/adguard/flm/protobuf/FilterListType;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/adguard/flm/protobuf/FilterListType;->DNS:Lcom/adguard/flm/protobuf/FilterListType;

    .line 20
    .line 21
    new-instance v1, Lcom/adguard/flm/protobuf/FilterListType;

    .line 22
    .line 23
    const-string v2, "MISC"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v1, v2, v3, v3}, Lcom/adguard/flm/protobuf/FilterListType;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v1, Lcom/adguard/flm/protobuf/FilterListType;->MISC:Lcom/adguard/flm/protobuf/FilterListType;

    .line 30
    .line 31
    invoke-static {}, Lcom/adguard/flm/protobuf/FilterListType;->$values()[Lcom/adguard/flm/protobuf/FilterListType;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sput-object v1, Lcom/adguard/flm/protobuf/FilterListType;->$VALUES:[Lcom/adguard/flm/protobuf/FilterListType;

    .line 36
    .line 37
    invoke-static {v1}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sput-object v1, Lcom/adguard/flm/protobuf/FilterListType;->$ENTRIES:Lm7/a;

    .line 42
    .line 43
    new-instance v1, Lcom/adguard/flm/protobuf/FilterListType$Companion;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-direct {v1, v2}, Lcom/adguard/flm/protobuf/FilterListType$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 47
    .line 48
    .line 49
    sput-object v1, Lcom/adguard/flm/protobuf/FilterListType;->Companion:Lcom/adguard/flm/protobuf/FilterListType$Companion;

    .line 50
    .line 51
    const-class v1, Lcom/adguard/flm/protobuf/FilterListType;

    .line 52
    .line 53
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 58
    .line 59
    new-instance v3, Lcom/adguard/flm/protobuf/FilterListType$Companion$ADAPTER$1;

    .line 60
    .line 61
    invoke-direct {v3, v1, v2, v0}, Lcom/adguard/flm/protobuf/FilterListType$Companion$ADAPTER$1;-><init>(Lkotlin/reflect/KClass;Lcom/squareup/wire/y;Lcom/adguard/flm/protobuf/FilterListType;)V

    .line 62
    .line 63
    .line 64
    sput-object v3, Lcom/adguard/flm/protobuf/FilterListType;->ADAPTER:Lcom/squareup/wire/q;

    .line 65
    .line 66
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
    iput p3, p0, Lcom/adguard/flm/protobuf/FilterListType;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static final fromValue(I)Lcom/adguard/flm/protobuf/FilterListType;
    .locals 1
    .annotation runtime Ls7/b;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->Companion:Lcom/adguard/flm/protobuf/FilterListType$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/adguard/flm/protobuf/FilterListType$Companion;->fromValue(I)Lcom/adguard/flm/protobuf/FilterListType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/flm/protobuf/FilterListType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListType;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/flm/protobuf/FilterListType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/flm/protobuf/FilterListType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/flm/protobuf/FilterListType;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->$VALUES:[Lcom/adguard/flm/protobuf/FilterListType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/flm/protobuf/FilterListType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/flm/protobuf/FilterListType;->value:I

    .line 2
    .line 3
    return v0
.end method
