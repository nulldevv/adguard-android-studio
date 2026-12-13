.class public Lcom/adguard/corelibs/CoreLibs$UpdateResult;
.super Ljava/lang/Object;
.source "CoreLibs.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/CoreLibs;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "UpdateResult"
.end annotation


# instance fields
.field public timeToNextUpdateSeconds:J

.field public updated:Z


# direct methods
.method public constructor <init>(JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/adguard/corelibs/CoreLibs$UpdateResult;->timeToNextUpdateSeconds:J

    .line 5
    .line 6
    iput-boolean p3, p0, Lcom/adguard/corelibs/CoreLibs$UpdateResult;->updated:Z

    .line 7
    .line 8
    return-void
.end method
