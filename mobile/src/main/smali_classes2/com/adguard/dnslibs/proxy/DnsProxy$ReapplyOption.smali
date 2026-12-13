.class public final enum Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;
.super Ljava/lang/Enum;
.source "DnsProxy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ReapplyOption"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

.field public static final enum FILTERS:Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

.field public static final enum SETTINGS:Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;


# instance fields
.field public final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->SETTINGS:Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->FILTERS:Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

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
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 2
    .line 3
    const-string v1, "SETTINGS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->SETTINGS:Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 13
    .line 14
    const-string v1, "FILTERS"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->FILTERS:Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 21
    .line 22
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->$values()[Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 27
    .line 28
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
    iput p3, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static encode(Ljava/util/EnumSet;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 17
    .line 18
    iget v1, v1, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->code:I

    .line 19
    .line 20
    or-int/2addr v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/dnslibs/proxy/DnsProxy$ReapplyOption;

    .line 8
    .line 9
    return-object v0
.end method
