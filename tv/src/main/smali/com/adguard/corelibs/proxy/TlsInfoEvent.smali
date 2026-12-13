.class public Lcom/adguard/corelibs/proxy/TlsInfoEvent;
.super Ljava/lang/Object;
.source "TlsInfoEvent.java"


# instance fields
.field public cert:[B

.field public cipher:Ljava/lang/String;

.field public ech:Z

.field public quic:Z

.field public sessionId:J

.field public tlsVersion:I


# direct methods
.method public constructor <init>(J[BILjava/lang/String;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->sessionId:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->cert:[B

    .line 7
    .line 8
    iput p4, p0, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->tlsVersion:I

    .line 9
    .line 10
    iput-object p5, p0, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->cipher:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p6, p0, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->ech:Z

    .line 13
    .line 14
    iput-boolean p7, p0, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->quic:Z

    .line 15
    .line 16
    return-void
.end method
