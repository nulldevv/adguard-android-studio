.class public Lcom/adguard/corelibs/network/DnsConstants;
.super Ljava/lang/Object;
.source "DnsConstants.java"


# static fields
.field public static final DNS_PORT:I = 0x35

.field public static final FAKE_DNS_SERVER:Ljava/lang/String; = "198.18.53.53"

.field public static final FALLBACK_DNS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "2a10:50c0::1:ff"

    .line 2
    .line 3
    const-string v1, "2a10:50c0::2:ff"

    .line 4
    .line 5
    const-string v2, "94.140.14.140"

    .line 6
    .line 7
    const-string v3, "94.140.14.141"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/corelibs/network/DnsConstants;->FALLBACK_DNS:Ljava/util/List;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
