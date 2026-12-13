.class public final synthetic Lf2/z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/view/BrowserWebView;

.field public final synthetic i:Lf2/L;

.field public final synthetic j:Lcom/adguard/android/ui/view/ConstructIEII;

.field public final synthetic k:Landroid/widget/TextView;

.field public final synthetic l:Landroid/widget/ImageView;

.field public final synthetic m:Landroid/widget/ImageView;

.field public final synthetic n:Landroid/widget/ImageView;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf2/z;->e:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 5
    .line 6
    iput-object p2, p0, Lf2/z;->i:Lf2/L;

    .line 7
    .line 8
    iput-object p3, p0, Lf2/z;->j:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 9
    .line 10
    iput-object p4, p0, Lf2/z;->k:Landroid/widget/TextView;

    .line 11
    .line 12
    iput-object p5, p0, Lf2/z;->l:Landroid/widget/ImageView;

    .line 13
    .line 14
    iput-object p6, p0, Lf2/z;->m:Landroid/widget/ImageView;

    .line 15
    .line 16
    iput-object p7, p0, Lf2/z;->n:Landroid/widget/ImageView;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lf2/z;->e:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 2
    .line 3
    iget-object v1, p0, Lf2/z;->i:Lf2/L;

    .line 4
    .line 5
    iget-object v2, p0, Lf2/z;->j:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 6
    .line 7
    iget-object v3, p0, Lf2/z;->k:Landroid/widget/TextView;

    .line 8
    .line 9
    iget-object v4, p0, Lf2/z;->l:Landroid/widget/ImageView;

    .line 10
    .line 11
    iget-object v5, p0, Lf2/z;->m:Landroid/widget/ImageView;

    .line 12
    .line 13
    iget-object v6, p0, Lf2/z;->n:Landroid/widget/ImageView;

    .line 14
    .line 15
    move-object v7, p1

    .line 16
    move v8, p2

    .line 17
    invoke-static/range {v0 .. v8}, Lf2/L;->f0(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
