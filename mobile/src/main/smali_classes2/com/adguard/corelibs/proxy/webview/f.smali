.class public final synthetic Lcom/adguard/corelibs/proxy/webview/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lcom/adguard/corelibs/proxy/webview/CoreWebClient;

.field public final synthetic i:Landroid/webkit/WebView;

.field public final synthetic j:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;Landroid/webkit/WebView;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/webview/f;->e:Lcom/adguard/corelibs/proxy/webview/CoreWebClient;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/webview/f;->i:Landroid/webkit/WebView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/adguard/corelibs/proxy/webview/f;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/adguard/corelibs/proxy/webview/f;->k:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/adguard/corelibs/proxy/webview/f;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/adguard/corelibs/proxy/webview/f;->m:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/f;->e:Lcom/adguard/corelibs/proxy/webview/CoreWebClient;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/webview/f;->i:Landroid/webkit/WebView;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/webview/f;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/adguard/corelibs/proxy/webview/f;->k:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/adguard/corelibs/proxy/webview/f;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/adguard/corelibs/proxy/webview/f;->m:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static/range {v0 .. v5}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->p(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;Landroid/webkit/WebView;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
