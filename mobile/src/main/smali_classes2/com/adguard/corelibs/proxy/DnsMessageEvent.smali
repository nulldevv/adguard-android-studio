.class public Lcom/adguard/corelibs/proxy/DnsMessageEvent;
.super Ljava/lang/Object;
.source "DnsMessageEvent.java"


# instance fields
.field public message:[B

.field public requestId:S

.field public sessionId:J


# direct methods
.method public constructor <init>(JS[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->sessionId:J

    .line 5
    .line 6
    iput-short p3, p0, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->requestId:S

    .line 7
    .line 8
    iput-object p4, p0, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->message:[B

    .line 9
    .line 10
    return-void
.end method
