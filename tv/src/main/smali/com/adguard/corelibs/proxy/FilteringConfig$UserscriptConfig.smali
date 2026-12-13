.class public Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;
.super Ljava/lang/Object;
.source "FilteringConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/FilteringConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "UserscriptConfig"
.end annotation


# instance fields
.field private metaData:Ljava/lang/String;

.field private userjsData:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;->metaData:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;->userjsData:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getMetaData()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;->metaData:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUserjsData()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;->userjsData:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
