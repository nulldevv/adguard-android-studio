.class public final synthetic Lcom/adguard/corelibs/proxy/webview/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroid/webkit/WebView;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/webview/e;->e:Landroid/webkit/WebView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/webview/e;->i:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/e;->e:Landroid/webkit/WebView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/webview/e;->i:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->B(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
