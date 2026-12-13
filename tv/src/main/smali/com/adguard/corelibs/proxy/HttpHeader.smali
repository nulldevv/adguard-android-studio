.class public Lcom/adguard/corelibs/proxy/HttpHeader;
.super Ljava/lang/Object;
.source "HttpHeader.java"


# instance fields
.field private final name:Ljava/lang/String;

.field private final value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/HttpHeader;->name:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/HttpHeader;->value:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/HttpHeader;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/HttpHeader;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
