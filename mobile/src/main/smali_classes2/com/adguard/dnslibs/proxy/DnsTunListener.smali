.class public Lcom/adguard/dnslibs/proxy/DnsTunListener;
.super Ljava/lang/Object;
.source "DnsTunListener.java"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/dnslibs/proxy/DnsTunListener$State;,
        Lcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;,
        Lcom/adguard/dnslibs/proxy/DnsTunListener$InitResult;,
        Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;,
        Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;,
        Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;,
        Lcom/adguard/dnslibs/proxy/DnsTunListener$ReplyHandler;
    }
.end annotation


# instance fields
.field private final nativePtr:J

.field private requestCallback:Lcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;

.field private state:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "adguard-dns"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(IILcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$State;->NEW:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->state:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 7
    .line 8
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iput-object p3, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->requestCallback:Lcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/adguard/dnslibs/proxy/DnsTunListener;->create()J

    .line 14
    .line 15
    .line 16
    move-result-wide v7

    .line 17
    iput-wide v7, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->nativePtr:J

    .line 18
    .line 19
    move-object v1, p0

    .line 20
    move-wide v2, v7

    .line 21
    move v4, p1

    .line 22
    move v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-direct/range {v1 .. v6}, Lcom/adguard/dnslibs/proxy/DnsTunListener;->init(JIILcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;)Lcom/adguard/dnslibs/proxy/DnsTunListener$InitResult;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p2, p1, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitResult;->error:Ljava/lang/String;

    .line 29
    .line 30
    if-nez p2, :cond_0

    .line 31
    .line 32
    sget-object p1, Lcom/adguard/dnslibs/proxy/DnsTunListener$State;->INITIALIZED:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 33
    .line 34
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->state:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-direct {p0, v7, v8}, Lcom/adguard/dnslibs/proxy/DnsTunListener;->delete(J)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p1, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitResult;->error:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/adguard/dnslibs/proxy/DnsTunListener;->parseInitError(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    throw p1
.end method

.method private native create()J
.end method

.method private native deinit(J)V
.end method

.method private native delete(J)V
.end method

.method private native init(JIILcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;)Lcom/adguard/dnslibs/proxy/DnsTunListener$InitResult;
.end method

.method private static parseInitError(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;
    .locals 2

    .line 1
    const-string v0, "Invalid file descriptor"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;

    .line 10
    .line 11
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;->INVALID_FD:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;

    .line 12
    .line 13
    invoke-direct {v0, v1, p0}, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;-><init>(Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    const-string v0, "Invalid MTU"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;

    .line 26
    .line 27
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;->INVALID_MTU:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;

    .line 28
    .line 29
    invoke-direct {v0, v1, p0}, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;-><init>(Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    const-string v0, "Callback is null"

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;

    .line 42
    .line 43
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;->INVALID_CALLBACK:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;

    .line 44
    .line 45
    invoke-direct {v0, v1, p0}, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;-><init>(Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_2
    const-string v0, "Failed to initialize tcpip stack"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;

    .line 58
    .line 59
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;->TCPIP_INIT_FAILED:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;

    .line 60
    .line 61
    invoke-direct {v0, v1, p0}, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;-><init>(Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_3
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;

    .line 66
    .line 67
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;->TCPIP_INIT_FAILED:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;

    .line 68
    .line 69
    invoke-direct {v0, v1, p0}, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;-><init>(Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->state:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsTunListener$State;->INITIALIZED:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->nativePtr:J

    .line 8
    .line 9
    invoke-direct {p0, v0, v1}, Lcom/adguard/dnslibs/proxy/DnsTunListener;->deinit(J)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$State;->NEW:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->state:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->state:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 17
    .line 18
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsTunListener$State;->NEW:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 19
    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->nativePtr:J

    .line 23
    .line 24
    invoke-direct {p0, v0, v1}, Lcom/adguard/dnslibs/proxy/DnsTunListener;->delete(J)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsTunListener$State;->CLOSED:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->state:Lcom/adguard/dnslibs/proxy/DnsTunListener$State;

    .line 30
    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener;->requestCallback:Lcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;

    .line 33
    .line 34
    return-void
.end method
