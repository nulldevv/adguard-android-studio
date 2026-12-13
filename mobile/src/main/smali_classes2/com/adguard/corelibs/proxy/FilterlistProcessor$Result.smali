.class public Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;
.super Ljava/lang/Object;
.source "FilterlistProcessor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/FilterlistProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Result"
.end annotation


# instance fields
.field public final content:Ljava/lang/String;

.field public final error:Lcom/adguard/corelibs/proxy/FilterlistProcessor$Error;

.field public final metadata:Lcom/adguard/corelibs/proxy/FilterlistProcessor$Metadata;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/corelibs/proxy/FilterlistProcessor$Metadata;Lcom/adguard/corelibs/proxy/FilterlistProcessor$Error;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;->content:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;->metadata:Lcom/adguard/corelibs/proxy/FilterlistProcessor$Metadata;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;->error:Lcom/adguard/corelibs/proxy/FilterlistProcessor$Error;

    .line 9
    .line 10
    return-void
.end method
