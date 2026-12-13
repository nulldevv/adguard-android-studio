.class public final enum Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
.super Ljava/lang/Enum;
.source "DnsProxySettings.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsProxySettings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "BlockingMode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public static final enum ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public static final enum NXDOMAIN:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public static final enum REFUSED:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public static final enum UNSPECIFIED_ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;


# instance fields
.field private final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->REFUSED:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->NXDOMAIN:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->UNSPECIFIED_ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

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
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x4

    .line 5
    const-string v3, "REFUSED"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->REFUSED:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 13
    .line 14
    const-string v1, "NXDOMAIN"

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->NXDOMAIN:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 23
    .line 24
    const-string v1, "ADDRESS"

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 31
    .line 32
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    const/4 v2, 0x5

    .line 36
    const-string v3, "UNSPECIFIED_ADDRESS"

    .line 37
    .line 38
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;-><init>(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->UNSPECIFIED_ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 42
    .line 43
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->$values()[Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 48
    .line 49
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
    iput p3, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static fromCode(I)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 5

    .line 1
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->values()[Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget v4, v3, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->code:I

    .line 12
    .line 13
    if-ne v4, p0, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string v0, "code is out of range"

    .line 22
    .line 23
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->code:I

    .line 2
    .line 3
    return v0
.end method
