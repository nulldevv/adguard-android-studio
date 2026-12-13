.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;
.super LG3/b;
.source "TvDialogAboutQrFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$a;,
        Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;,
        Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0015\u001a\u0004\u0008\u001b\u0010\u001c\u00a8\u0006!"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;",
        "LG3/b;",
        "<init>",
        "()V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "Lm6/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "m",
        "()Landroid/view/View;",
        "Ls1/h;",
        "j",
        "Lm6/g;",
        "r",
        "()Ls1/h;",
        "links",
        "LU0/a;",
        "k",
        "s",
        "()LU0/a;",
        "settingsManager",
        "l",
        "a",
        "b",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final l:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$a;


# instance fields
.field public final j:Lm6/g;

.field public final k:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->l:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LG3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$d;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->j:Lm6/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$e;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$e;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->k:Lm6/g;

    .line 28
    .line 29
    return-void
.end method

.method private final r()Ls1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ls1/h;

    .line 8
    .line 9
    return-object v0
.end method

.method private final s()LU0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->k:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU0/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public m()Landroid/view/View;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/f;->h:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    sget p2, Le/e;->F1:I

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroid/widget/TextView;

    .line 17
    .line 18
    sget v0, Le/e;->i1:I

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    move-object v1, p1

    .line 25
    check-cast v1, Landroid/widget/ImageView;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v0, 0x0

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const-string v2, "show_strategy"

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object p1, v0

    .line 42
    :goto_0
    instance-of v2, p1, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    move-object v0, p1

    .line 47
    check-cast v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;

    .line 48
    .line 49
    :cond_1
    if-nez v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, LG3/b;->dismiss()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    sget-object p1, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$c;->a:[I

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    aget p1, p1, v0

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    if-eq p1, v0, :cond_5

    .line 65
    .line 66
    const/4 v0, 0x2

    .line 67
    if-eq p1, v0, :cond_4

    .line 68
    .line 69
    const/4 v0, 0x3

    .line 70
    if-eq p1, v0, :cond_3

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    sget p1, Le/j;->N2:I

    .line 74
    .line 75
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(I)V

    .line 76
    .line 77
    .line 78
    sget-object v0, Lc4/g;->a:Lc4/g;

    .line 79
    .line 80
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->r()Ls1/h;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-interface {p1}, Ls1/h;->F()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const/4 v4, 0x4

    .line 92
    const/4 v5, 0x0

    .line 93
    const/4 v3, 0x0

    .line 94
    invoke-static/range {v0 .. v5}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    sget p1, Le/j;->M2:I

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(I)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Lc4/g;->a:Lc4/g;

    .line 104
    .line 105
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->r()Ls1/h;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->s()LU0/a;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-interface {p2}, LU0/a;->V()Lcom/adguard/android/storage/UpdateChannel;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p2}, Lcom/adguard/android/storage/UpdateChannel;->getChannelName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    const-string/jumbo v2, "tv_about"

    .line 125
    .line 126
    .line 127
    invoke-interface {p1, v2, p2}, Ls1/h;->B(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    const/4 v4, 0x4

    .line 132
    const/4 v5, 0x0

    .line 133
    const/4 v3, 0x0

    .line 134
    invoke-static/range {v0 .. v5}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    sget p1, Le/j;->L2:I

    .line 139
    .line 140
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(I)V

    .line 141
    .line 142
    .line 143
    sget-object v0, Lc4/g;->a:Lc4/g;

    .line 144
    .line 145
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;->r()Ls1/h;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-interface {p1}, Ls1/h;->h()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    const/4 v4, 0x4

    .line 157
    const/4 v5, 0x0

    .line 158
    const/4 v3, 0x0

    .line 159
    invoke-static/range {v0 .. v5}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :goto_1
    return-void
.end method
