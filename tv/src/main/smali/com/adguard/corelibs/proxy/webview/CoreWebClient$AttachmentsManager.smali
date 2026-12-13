.class public Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;
.super Ljava/lang/Object;
.source "CoreWebClient.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/webview/CoreWebClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AttachmentsManager"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adguard/corelibs/proxy/webview/CoreWebClient;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;->this$0:Lcom/adguard/corelibs/proxy/webview/CoreWebClient;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCurrentAttachmentId()I
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;->this$0:Lcom/adguard/corelibs/proxy/webview/CoreWebClient;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->access$008(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public saveAttachmentData(ILjava/lang/String;)I
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p2, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;->this$0:Lcom/adguard/corelibs/proxy/webview/CoreWebClient;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->access$100(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return p1
.end method
