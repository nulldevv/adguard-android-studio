.class public Lcom/adguard/corelibs/proxy/CertificateEvent;
.super Ljava/lang/Object;
.source "CertificateEvent.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/CertificateEvent$Type;,
        Lcom/adguard/corelibs/proxy/CertificateEvent$Action;
    }
.end annotation


# instance fields
.field public domain:Ljava/lang/String;

.field public sessionId:J

.field public type:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;


# direct methods
.method public constructor <init>(JILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/CertificateEvent;->sessionId:J

    .line 5
    .line 6
    invoke-static {p3}, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->getByCode(I)Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/CertificateEvent;->type:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 11
    .line 12
    iput-object p4, p0, Lcom/adguard/corelibs/proxy/CertificateEvent;->domain:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method
