.class public final synthetic Lf2/E;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/view/BrowserWebView;

.field public final synthetic i:Lf2/L;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf2/E;->e:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 5
    .line 6
    iput-object p2, p0, Lf2/E;->i:Lf2/L;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/E;->e:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 2
    .line 3
    iget-object v1, p0, Lf2/E;->i:Lf2/L;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lf2/L;->Z(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
