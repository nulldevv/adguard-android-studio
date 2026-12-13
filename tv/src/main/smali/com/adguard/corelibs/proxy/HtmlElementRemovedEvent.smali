.class public Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;
.super Ljava/lang/Object;
.source "HtmlElementRemovedEvent.java"


# instance fields
.field public blockedUrl:Ljava/lang/String;

.field public filterRule:Lcom/adguard/filter/NativeFilterRule;

.field public htmlElement:Ljava/lang/String;

.field public htmlElementName:Ljava/lang/String;

.field public requestId:J

.field public resourceType:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Li2/a;",
            ">;"
        }
    .end annotation
.end field

.field public sessionId:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(JJLcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->sessionId:J

    .line 4
    iput-wide p3, p0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->requestId:J

    .line 5
    iput-object p5, p0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->filterRule:Lcom/adguard/filter/NativeFilterRule;

    .line 6
    iput-object p6, p0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->blockedUrl:Ljava/lang/String;

    .line 7
    iput-object p7, p0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->htmlElementName:Ljava/lang/String;

    .line 8
    iput-object p8, p0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->htmlElement:Ljava/lang/String;

    .line 9
    invoke-static {p9}, Li2/a;->toEnumSet(I)Ljava/util/EnumSet;

    move-result-object p1

    iput-object p1, p0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->resourceType:Ljava/util/EnumSet;

    return-void
.end method
