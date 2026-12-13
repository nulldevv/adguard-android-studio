.class public final Lf2/L$j;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L;->p1(Ljava/lang/String;Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/b<",
        "LK2/h;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LC5/b;",
        "LK2/h;",
        "it",
        "Le7/E;",
        "a",
        "(LC5/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lf2/L;

.field public final synthetic i:Lcom/adguard/android/ui/view/BrowserWebView;

.field public final synthetic j:Landroid/widget/ImageView;

.field public final synthetic k:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

.field public final synthetic l:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$j;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$j;->i:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$j;->j:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$j;->k:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$j;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LK2/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LK2/h;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    instance-of v1, v0, LK2/h$a;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lf2/L$j;->e:Lf2/L;

    .line 20
    .line 21
    iget-object v1, p0, Lf2/L$j;->i:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 22
    .line 23
    iget-object v2, p0, Lf2/L$j;->j:Landroid/widget/ImageView;

    .line 24
    .line 25
    check-cast v0, LK2/h$a;

    .line 26
    .line 27
    invoke-static {p1, v1, v2, v0}, Lf2/L;->v0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;LK2/h$a;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v1, v0, LK2/h$b;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iget-object p1, p0, Lf2/L$j;->e:Lf2/L;

    .line 36
    .line 37
    iget-object v1, p0, Lf2/L$j;->i:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 38
    .line 39
    check-cast v0, LK2/h$b;

    .line 40
    .line 41
    invoke-static {p1, v1, v0}, Lf2/L;->w0(Lf2/L;Landroid/webkit/WebView;LK2/h$b;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    instance-of v1, v0, LK2/h$c;

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    iget-object p1, p0, Lf2/L$j;->e:Lf2/L;

    .line 50
    .line 51
    iget-object v1, p0, Lf2/L$j;->i:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 52
    .line 53
    iget-object v2, p0, Lf2/L$j;->k:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 54
    .line 55
    check-cast v0, LK2/h$c;

    .line 56
    .line 57
    invoke-static {p1, v1, v2, v0}, Lf2/L;->x0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;LK2/h$c;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    instance-of v1, v0, LK2/h$f;

    .line 62
    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    iget-object v1, p0, Lf2/L$j;->e:Lf2/L;

    .line 66
    .line 67
    iget-object v2, p0, Lf2/L$j;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 68
    .line 69
    check-cast v0, LK2/h$f;

    .line 70
    .line 71
    invoke-virtual {v0}, LK2/h$f;->e()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-virtual {v0}, LK2/h$f;->d()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-static {v1, v2, v3, v0, p1}, Lf2/L;->z0(Lf2/L;Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    instance-of p1, v0, LK2/h$e;

    .line 84
    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    iget-object p1, p0, Lf2/L$j;->e:Lf2/L;

    .line 88
    .line 89
    invoke-static {p1}, Lf2/L;->C0(Lf2/L;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    instance-of p1, v0, LK2/h$d;

    .line 94
    .line 95
    if-eqz p1, :cond_6

    .line 96
    .line 97
    iget-object p1, p0, Lf2/L$j;->e:Lf2/L;

    .line 98
    .line 99
    iget-object v1, p0, Lf2/L$j;->i:Lcom/adguard/android/ui/view/BrowserWebView;

    .line 100
    .line 101
    check-cast v0, LK2/h$d;

    .line 102
    .line 103
    invoke-static {p1, v1, v0}, Lf2/L;->y0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;LK2/h$d;)V

    .line 104
    .line 105
    .line 106
    :cond_6
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$j;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
