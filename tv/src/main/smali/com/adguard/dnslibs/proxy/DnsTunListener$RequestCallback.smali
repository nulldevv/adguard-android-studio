.class public interface abstract Lcom/adguard/dnslibs/proxy/DnsTunListener$RequestCallback;
.super Ljava/lang/Object;
.source "DnsTunListener.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsTunListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "RequestCallback"
.end annotation

.annotation runtime Ljava/lang/FunctionalInterface;
.end annotation


# virtual methods
.method public abstract onRequest([BLcom/adguard/dnslibs/proxy/DnsTunListener$ReplyHandler;)V
.end method
