.class public Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;
.super Ljava/lang/Object;
.source "ConnectionRequestResult.java"


# static fields
.field public static final BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

.field public static final DROP:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

.field public static final REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

.field public static final UNREACHABLE:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

.field public static final UNREACHABLE_PROHIBITED:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;


# instance fields
.field private final forceDirectConnection:Z

.field private final redirectAddress:Ljava/net/InetSocketAddress;

.field private final resultType:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 12
    .line 13
    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 21
    .line 22
    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->DROP:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->DROP:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 30
    .line 31
    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->UNREACHABLE:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 32
    .line 33
    invoke-direct {v0, v1, v2}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->UNREACHABLE:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 37
    .line 38
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 39
    .line 40
    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->UNREACHABLE_PROHIBITED:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 41
    .line 42
    invoke-direct {v0, v1, v2}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->UNREACHABLE_PROHIBITED:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 46
    .line 47
    return-void
.end method

.method private constructor <init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;Z)V

    return-void
.end method

.method private constructor <init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->resultType:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 4
    iput-object p2, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->redirectAddress:Ljava/net/InetSocketAddress;

    .line 5
    iput-boolean p3, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->forceDirectConnection:Z

    return-void
.end method

.method public static bypass(Z)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, p0}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;Z)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static redirect(Ljava/net/InetSocketAddress;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->redirect(Ljava/net/InetSocketAddress;Z)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    move-result-object p0

    return-object p0
.end method

.method public static redirect(Ljava/net/InetSocketAddress;Z)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;
    .locals 2

    .line 2
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->REDIRECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    invoke-direct {v0, v1, p0, p1}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;Ljava/net/InetSocketAddress;Z)V

    return-object v0
.end method


# virtual methods
.method public getRedirectAddress()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->redirectAddress:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResultType()Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->resultType:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 2
    .line 3
    return-object v0
.end method

.method public isForceDirectConnection()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->forceDirectConnection:Z

    .line 2
    .line 3
    return v0
.end method
