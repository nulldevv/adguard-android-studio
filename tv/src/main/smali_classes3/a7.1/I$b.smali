.class public final enum La7/I$b;
.super Ljava/lang/Enum;
.source "SpecialGenericSignatures.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = La7/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "La7/I$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[La7/I$b;

.field public static final enum OBJECT_PARAMETER_GENERIC:La7/I$b;

.field public static final enum OBJECT_PARAMETER_NON_GENERIC:La7/I$b;

.field public static final enum ONE_COLLECTION_PARAMETER:La7/I$b;


# instance fields
.field private final isObjectReplacedWithTypeParameter:Z

.field private final valueParametersSignature:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[La7/I$b;
    .locals 3

    .line 1
    sget-object v0, La7/I$b;->ONE_COLLECTION_PARAMETER:La7/I$b;

    .line 2
    .line 3
    sget-object v1, La7/I$b;->OBJECT_PARAMETER_NON_GENERIC:La7/I$b;

    .line 4
    .line 5
    sget-object v2, La7/I$b;->OBJECT_PARAMETER_GENERIC:La7/I$b;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [La7/I$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, La7/I$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Ljava/util/Collection<+Ljava/lang/Object;>;"

    .line 5
    .line 6
    const-string v3, "ONE_COLLECTION_PARAMETER"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2, v1}, La7/I$b;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    sput-object v0, La7/I$b;->ONE_COLLECTION_PARAMETER:La7/I$b;

    .line 12
    .line 13
    new-instance v0, La7/I$b;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const-string v2, "OBJECT_PARAMETER_NON_GENERIC"

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-direct {v0, v2, v3, v1, v3}, La7/I$b;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    sput-object v0, La7/I$b;->OBJECT_PARAMETER_NON_GENERIC:La7/I$b;

    .line 23
    .line 24
    new-instance v0, La7/I$b;

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    const-string v2, "Ljava/lang/Object;"

    .line 28
    .line 29
    const-string v4, "OBJECT_PARAMETER_GENERIC"

    .line 30
    .line 31
    invoke-direct {v0, v4, v1, v2, v3}, La7/I$b;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    sput-object v0, La7/I$b;->OBJECT_PARAMETER_GENERIC:La7/I$b;

    .line 35
    .line 36
    invoke-static {}, La7/I$b;->$values()[La7/I$b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, La7/I$b;->$VALUES:[La7/I$b;

    .line 41
    .line 42
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, La7/I$b;->$ENTRIES:Lu6/a;

    .line 47
    .line 48
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, La7/I$b;->valueParametersSignature:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p4, p0, La7/I$b;->isObjectReplacedWithTypeParameter:Z

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)La7/I$b;
    .locals 1

    .line 1
    const-class v0, La7/I$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, La7/I$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[La7/I$b;
    .locals 1

    .line 1
    sget-object v0, La7/I$b;->$VALUES:[La7/I$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [La7/I$b;

    .line 8
    .line 9
    return-object v0
.end method
