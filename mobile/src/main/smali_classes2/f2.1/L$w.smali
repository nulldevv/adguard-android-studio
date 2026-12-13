.class public final Lf2/L$w;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L;->L1(Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/ui/view/ConstructIEII;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/android/ui/view/ConstructIEII;",
        "it",
        "Le7/E;",
        "b",
        "(Lcom/adguard/android/ui/view/ConstructIEII;)V"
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

.field public final synthetic i:Lcom/adguard/android/ui/view/ConstructIEII;

.field public final synthetic j:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

.field public final synthetic k:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic l:Landroid/view/ViewGroup;

.field public final synthetic m:Landroid/view/ViewGroup;

.field public final synthetic n:Landroid/widget/ImageView;

.field public final synthetic o:Landroid/widget/ImageView;

.field public final synthetic p:Landroid/widget/ImageView;

.field public final synthetic q:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$w;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$w;->i:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$w;->j:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$w;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$w;->l:Landroid/view/ViewGroup;

    .line 10
    .line 11
    iput-object p6, p0, Lf2/L$w;->m:Landroid/view/ViewGroup;

    .line 12
    .line 13
    iput-object p7, p0, Lf2/L$w;->n:Landroid/widget/ImageView;

    .line 14
    .line 15
    iput-object p8, p0, Lf2/L$w;->o:Landroid/widget/ImageView;

    .line 16
    .line 17
    iput-object p9, p0, Lf2/L$w;->p:Landroid/widget/ImageView;

    .line 18
    .line 19
    iput-object p10, p0, Lf2/L$w;->q:Landroid/widget/ImageView;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic a(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lf2/L$w;->c(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$search"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/webkit/WebView;->getProgress()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    const/16 v0, 0xa

    .line 30
    .line 31
    if-le p2, v0, :cond_0

    .line 32
    .line 33
    invoke-static {p0}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/webkit/WebView;->clearView()V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-static {p0}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    invoke-virtual {p2}, Landroid/webkit/WebView;->stopLoading()V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-static {p0}, Lf2/L;->u0(Lf2/L;)LJ5/a;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    if-eqz p2, :cond_2

    .line 56
    .line 57
    sget-object v0, Lf2/L$g;->Normal:Lf2/L$g;

    .line 58
    .line 59
    invoke-virtual {p2, v0}, LJ5/a;->a(Lu3/c;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-static {p0}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-eqz p2, :cond_3

    .line 67
    .line 68
    invoke-virtual {p2}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-eqz p2, :cond_3

    .line 73
    .line 74
    invoke-static {p0, p1, p2}, Lf2/L;->G0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p0}, Lf2/L;->o0(Lf2/L;)Landroid/widget/TextView;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    invoke-static {p0, p1, p2}, Lf2/L;->F0(Lf2/L;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    return-void
.end method


# virtual methods
.method public final b(Lcom/adguard/android/ui/view/ConstructIEII;)V
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lf2/L$w;->e:Lf2/L;

    .line 7
    .line 8
    invoke-virtual {p1}, Lf2/l;->I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lf2/L$w;->e:Lf2/L;

    .line 13
    .line 14
    invoke-virtual {v0}, Lf2/L;->b1()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->n0(Ljava/lang/String;)Ls1/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lf2/L$w;->i:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 26
    .line 27
    sget v1, Le/e;->y3:I

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/adguard/android/ui/view/ConstructIEII;->b(IZ)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lf2/L$w;->i:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 34
    .line 35
    sget-object v1, Lf2/L$w$a;->e:Lf2/L$w$a;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/adguard/android/ui/view/ConstructIEII;->setStartIconClickListener(Lt7/a;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lf2/L$w;->i:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 41
    .line 42
    const/16 v1, 0x8

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/adguard/android/ui/view/ConstructIEII;->setMiddleIconVisibility(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lf2/L$w;->i:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 48
    .line 49
    sget-object v1, Lf2/L$w$b;->e:Lf2/L$w$b;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lcom/adguard/android/ui/view/ConstructIEII;->setMiddleIconClickListener(Lt7/a;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lf2/L$w;->e:Lf2/L;

    .line 55
    .line 56
    iget-object v1, p0, Lf2/L$w;->i:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 57
    .line 58
    invoke-static {v0, v1, p1}, Lf2/L;->H0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lf2/L$w;->e:Lf2/L;

    .line 62
    .line 63
    invoke-virtual {p1}, Lf2/l;->G()Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/4 v0, 0x0

    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz p1, :cond_1

    .line 70
    .line 71
    invoke-static {p1, v1, v2, v0}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    iget-object p1, p0, Lf2/L$w;->e:Lf2/L;

    .line 75
    .line 76
    invoke-static {p1}, Lf2/L;->o0(Lf2/L;)Landroid/widget/TextView;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_2

    .line 81
    .line 82
    iget-object v3, p0, Lf2/L$w;->e:Lf2/L;

    .line 83
    .line 84
    invoke-static {v3, p1}, Lf2/L;->h0(Lf2/L;Landroid/widget/TextView;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    iget-object p1, p0, Lf2/L$w;->j:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/google/android/material/progressindicator/BaseProgressIndicator;->show()V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Lf2/L$w;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 93
    .line 94
    invoke-static {p1, v1, v2, v0}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lf2/L$w;->l:Landroid/view/ViewGroup;

    .line 98
    .line 99
    invoke-static {p1, v1, v2, v0}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lf2/L$w;->m:Landroid/view/ViewGroup;

    .line 103
    .line 104
    invoke-static {p1}, LW4/r;->c(Landroid/view/View;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lf2/L$w;->n:Landroid/widget/ImageView;

    .line 108
    .line 109
    sget v0, Le/e;->W0:I

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lf2/L$w;->n:Landroid/widget/ImageView;

    .line 115
    .line 116
    iget-object v0, p0, Lf2/L$w;->e:Lf2/L;

    .line 117
    .line 118
    iget-object v3, p0, Lf2/L$w;->i:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 119
    .line 120
    new-instance v4, Lf2/Z;

    .line 121
    .line 122
    invoke-direct {v4, v0, v3}, Lf2/Z;-><init>(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lf2/L$w;->o:Landroid/widget/ImageView;

    .line 129
    .line 130
    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lf2/L$w;->n:Landroid/widget/ImageView;

    .line 134
    .line 135
    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, Lf2/L$w;->p:Landroid/widget/ImageView;

    .line 139
    .line 140
    iget-object v0, p0, Lf2/L$w;->e:Lf2/L;

    .line 141
    .line 142
    invoke-static {v0}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-eqz v0, :cond_3

    .line 147
    .line 148
    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-ne v0, v2, :cond_3

    .line 153
    .line 154
    move v0, v2

    .line 155
    goto :goto_0

    .line 156
    :cond_3
    move v0, v1

    .line 157
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, Lf2/L$w;->q:Landroid/widget/ImageView;

    .line 161
    .line 162
    iget-object v0, p0, Lf2/L$w;->e:Lf2/L;

    .line 163
    .line 164
    invoke-static {v0}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    if-eqz v0, :cond_4

    .line 169
    .line 170
    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoForward()Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-ne v0, v2, :cond_4

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_4
    move v2, v1

    .line 178
    :goto_1
    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 179
    .line 180
    .line 181
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/view/ConstructIEII;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$w;->b(Lcom/adguard/android/ui/view/ConstructIEII;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
