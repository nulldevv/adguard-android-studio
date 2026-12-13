.class public Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;
.super Ljava/lang/Exception;
.source "DnsTunListener.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsTunListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InitException"
.end annotation


# instance fields
.field private final errorCode:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;


# direct methods
.method public constructor <init>(Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;->errorCode:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getErrorCode()Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsTunListener$InitException;->errorCode:Lcom/adguard/dnslibs/proxy/DnsTunListener$InitError;

    .line 2
    .line 3
    return-object v0
.end method
