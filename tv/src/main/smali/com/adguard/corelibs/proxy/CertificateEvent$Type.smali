.class public final enum Lcom/adguard/corelibs/proxy/CertificateEvent$Type;
.super Ljava/lang/Enum;
.source "CertificateEvent.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/CertificateEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Type"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/proxy/CertificateEvent$Type;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

.field public static final enum EV_CERT:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

.field public static final enum UNKNOWN_CA:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

.field private static lookup:Ljava/util/Map;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UseSparseArrays"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/adguard/corelibs/proxy/CertificateEvent$Type;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/proxy/CertificateEvent$Type;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->EV_CERT:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->UNKNOWN_CA:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 2
    .line 3
    const-string v1, "EV_CERT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->EV_CERT:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 12
    .line 13
    const-string v1, "UNKNOWN_CA"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->UNKNOWN_CA:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 20
    .line 21
    invoke-static {}, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->$values()[Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->$VALUES:[Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 26
    .line 27
    new-instance v0, Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->lookup:Ljava/util/Map;

    .line 33
    .line 34
    invoke-static {}, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->values()[Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    array-length v1, v0

    .line 39
    :goto_0
    if-ge v2, v1, :cond_0

    .line 40
    .line 41
    aget-object v3, v0, v2

    .line 42
    .line 43
    sget-object v4, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->lookup:Ljava/util/Map;

    .line 44
    .line 45
    iget v5, v3, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->code:I

    .line 46
    .line 47
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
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
    iput p3, p0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getByCode(I)Lcom/adguard/corelibs/proxy/CertificateEvent$Type;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->lookup:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 12
    .line 13
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/CertificateEvent$Type;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/proxy/CertificateEvent$Type;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->$VALUES:[Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->code:I

    .line 2
    .line 3
    return v0
.end method
