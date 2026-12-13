.class public Lcom/adguard/corelibs/proxy/CookieModifiedEvent;
.super Ljava/lang/Object;
.source "CookieModifiedEvent.java"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public appliedRules:[Lcom/adguard/filter/NativeFilterRule;

.field public modified:Lcom/adguard/corelibs/proxy/HttpHeader;

.field public original:Lcom/adguard/corelibs/proxy/HttpHeader;

.field public requestId:J

.field public sessionId:J

.field public source:Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(JJI[Lcom/adguard/filter/NativeFilterRule;Lcom/adguard/corelibs/proxy/HttpHeader;Lcom/adguard/corelibs/proxy/HttpHeader;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->sessionId:J

    .line 4
    iput-wide p3, p0, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->requestId:J

    .line 5
    invoke-static {p5}, Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;->getByCode(I)Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;

    move-result-object p1

    iput-object p1, p0, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->source:Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;

    .line 6
    iput-object p6, p0, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->appliedRules:[Lcom/adguard/filter/NativeFilterRule;

    .line 7
    iput-object p7, p0, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->original:Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 8
    iput-object p8, p0, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->modified:Lcom/adguard/corelibs/proxy/HttpHeader;

    return-void
.end method
