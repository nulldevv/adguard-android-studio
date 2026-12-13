.class public final enum Lk5/A;
.super Ljava/lang/Enum;
.source "HashType.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/A$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk5/A$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lk5/A;",
        ">;",
        "Lcom/google/crypto/tink/shaded/protobuf/A$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lk5/A;

.field public static final enum SHA1:Lk5/A;

.field public static final SHA1_VALUE:I = 0x1

.field public static final enum SHA224:Lk5/A;

.field public static final SHA224_VALUE:I = 0x5

.field public static final enum SHA256:Lk5/A;

.field public static final SHA256_VALUE:I = 0x3

.field public static final enum SHA384:Lk5/A;

.field public static final SHA384_VALUE:I = 0x2

.field public static final enum SHA512:Lk5/A;

.field public static final SHA512_VALUE:I = 0x4

.field public static final enum UNKNOWN_HASH:Lk5/A;

.field public static final UNKNOWN_HASH_VALUE:I

.field public static final enum UNRECOGNIZED:Lk5/A;

.field private static final internalValueMap:Lcom/google/crypto/tink/shaded/protobuf/A$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/A$d<",
            "Lk5/A;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lk5/A;

    .line 2
    .line 3
    const-string v1, "UNKNOWN_HASH"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lk5/A;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lk5/A;->UNKNOWN_HASH:Lk5/A;

    .line 10
    .line 11
    new-instance v1, Lk5/A;

    .line 12
    .line 13
    const-string v2, "SHA1"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lk5/A;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lk5/A;->SHA1:Lk5/A;

    .line 20
    .line 21
    new-instance v2, Lk5/A;

    .line 22
    .line 23
    const-string v3, "SHA384"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lk5/A;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lk5/A;->SHA384:Lk5/A;

    .line 30
    .line 31
    new-instance v3, Lk5/A;

    .line 32
    .line 33
    const-string v4, "SHA256"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lk5/A;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lk5/A;->SHA256:Lk5/A;

    .line 40
    .line 41
    new-instance v4, Lk5/A;

    .line 42
    .line 43
    const-string v5, "SHA512"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lk5/A;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lk5/A;->SHA512:Lk5/A;

    .line 50
    .line 51
    new-instance v5, Lk5/A;

    .line 52
    .line 53
    const-string v6, "SHA224"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lk5/A;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lk5/A;->SHA224:Lk5/A;

    .line 60
    .line 61
    new-instance v6, Lk5/A;

    .line 62
    .line 63
    const/4 v7, 0x6

    .line 64
    const/4 v8, -0x1

    .line 65
    const-string v9, "UNRECOGNIZED"

    .line 66
    .line 67
    invoke-direct {v6, v9, v7, v8}, Lk5/A;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v6, Lk5/A;->UNRECOGNIZED:Lk5/A;

    .line 71
    .line 72
    filled-new-array/range {v0 .. v6}, [Lk5/A;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Lk5/A;->$VALUES:[Lk5/A;

    .line 77
    .line 78
    new-instance v0, Lk5/A$a;

    .line 79
    .line 80
    invoke-direct {v0}, Lk5/A$a;-><init>()V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lk5/A;->internalValueMap:Lcom/google/crypto/tink/shaded/protobuf/A$d;

    .line 84
    .line 85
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
    iput p3, p0, Lk5/A;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lk5/A;
    .locals 1

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_4

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lk5/A;->SHA224:Lk5/A;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    sget-object p0, Lk5/A;->SHA512:Lk5/A;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    sget-object p0, Lk5/A;->SHA256:Lk5/A;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_3
    sget-object p0, Lk5/A;->SHA384:Lk5/A;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_4
    sget-object p0, Lk5/A;->SHA1:Lk5/A;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_5
    sget-object p0, Lk5/A;->UNKNOWN_HASH:Lk5/A;

    .line 36
    .line 37
    return-object p0
.end method

.method public static internalGetValueMap()Lcom/google/crypto/tink/shaded/protobuf/A$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/crypto/tink/shaded/protobuf/A$d<",
            "Lk5/A;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lk5/A;->internalValueMap:Lcom/google/crypto/tink/shaded/protobuf/A$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static internalGetVerifier()Lcom/google/crypto/tink/shaded/protobuf/A$e;
    .locals 1

    .line 1
    sget-object v0, Lk5/A$b;->a:Lcom/google/crypto/tink/shaded/protobuf/A$e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lk5/A;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lk5/A;->forNumber(I)Lk5/A;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lk5/A;
    .locals 1

    .line 1
    const-class v0, Lk5/A;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lk5/A;

    return-object p0
.end method

.method public static values()[Lk5/A;
    .locals 1

    .line 1
    sget-object v0, Lk5/A;->$VALUES:[Lk5/A;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lk5/A;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lk5/A;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    .line 1
    sget-object v0, Lk5/A;->UNRECOGNIZED:Lk5/A;

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lk5/A;->value:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v1, "Can\'t get the number of an unknown enum value."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method
