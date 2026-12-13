.class Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;
.super Ljava/lang/Object;
.source "DnsTunListener.java"

# interfaces
.implements Lcom/adguard/dnslibs/proxy/DnsTunListener$ReplyHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsTunListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "NativeReplyHandler"
.end annotation


# instance fields
.field private final completionId:J

.field private final nativePtr:J

.field private volatile replied:Z


# direct methods
.method public constructor <init>(JJ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->replied:Z

    .line 6
    .line 7
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->nativePtr:J

    .line 8
    .line 9
    iput-wide p3, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->completionId:J

    .line 10
    .line 11
    return-void
.end method

.method private static native nativeSendReply(JJ[B)V
.end method


# virtual methods
.method public onReply([B)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->replied:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->replied:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->replied:Z

    .line 12
    .line 13
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->nativePtr:J

    .line 14
    .line 15
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->completionId:J

    .line 16
    .line 17
    invoke-static {v0, v1, v2, v3, p1}, Lcom/adguard/dnslibs/proxy/DnsTunListener$NativeReplyHandler;->nativeSendReply(JJ[B)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    monitor-exit p0

    .line 24
    goto :goto_2

    .line 25
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p1

    .line 27
    :cond_1
    :goto_2
    return-void
.end method
