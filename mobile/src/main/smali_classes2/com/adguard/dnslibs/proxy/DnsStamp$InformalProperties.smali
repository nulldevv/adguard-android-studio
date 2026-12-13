.class public final enum Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;
.super Ljava/lang/Enum;
.source "DnsStamp.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsStamp;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "InformalProperties"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

.field public static final enum DNSSEC:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

.field public static final enum NO_FILTER:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

.field public static final enum NO_LOG:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;


# instance fields
.field private final flagValue:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->DNSSEC:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->NO_LOG:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->NO_FILTER:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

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
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 2
    .line 3
    const-string v1, "DNSSEC"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->DNSSEC:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 13
    .line 14
    const-string v1, "NO_LOG"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->NO_LOG:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 23
    .line 24
    const-string v1, "NO_FILTER"

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->NO_FILTER:Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 31
    .line 32
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->$values()[Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 37
    .line 38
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
    iput p3, p0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->flagValue:I

    .line 5
    .line 6
    return-void
.end method

.method private static toEnumSet(I)Ljava/util/EnumSet;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->values()[Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    iget v5, v4, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->flagValue:I

    .line 18
    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/2addr v5, p0

    .line 23
    if-eqz v5, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;

    .line 8
    .line 9
    return-object v0
.end method
