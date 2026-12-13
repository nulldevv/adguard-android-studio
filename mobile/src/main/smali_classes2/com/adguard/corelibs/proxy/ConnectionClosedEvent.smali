.class public Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;
.super Ljava/lang/Object;
.source "ConnectionClosedEvent.java"


# instance fields
.field public bytesReceived:J

.field public bytesSent:J

.field public id:J

.field public msElapsedOnClose:J

.field public msOpenTimestamp:J


# direct methods
.method public constructor <init>(JJJJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->id:J

    .line 5
    .line 6
    iput-wide p3, p0, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->msOpenTimestamp:J

    .line 7
    .line 8
    iput-wide p5, p0, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->msElapsedOnClose:J

    .line 9
    .line 10
    iput-wide p7, p0, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->bytesSent:J

    .line 11
    .line 12
    iput-wide p9, p0, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->bytesReceived:J

    .line 13
    .line 14
    return-void
.end method
