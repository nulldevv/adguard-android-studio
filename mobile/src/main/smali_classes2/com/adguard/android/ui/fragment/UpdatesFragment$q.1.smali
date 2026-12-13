.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$q;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->v0(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Object;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Le7/E;",
        "invoke",
        "(Ljava/lang/Object;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/UpdatesFragment;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->b(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;Landroid/view/View;)V
    .locals 9

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lz/d;->UpdateAppClick:Lz/d;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->j0()Lz/e;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Li/c;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v4, v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v4, v0

    .line 29
    :goto_0
    if-eqz v4, :cond_2

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    const/4 v2, 0x2

    .line 33
    const-string v3, ".apk"

    .line 34
    .line 35
    invoke-static {v4, v3, v1, v2, v0}, LN8/o;->w(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x1

    .line 40
    if-ne v1, v2, :cond_2

    .line 41
    .line 42
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Li/c;->c()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_1
    invoke-virtual {p0, v4, v0}, LI2/d0;->T(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    if-eqz v4, :cond_4

    .line 57
    .line 58
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    sget-object v2, Lg5/k;->a:Lg5/k;

    .line 66
    .line 67
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const-string p0, "getContext(...)"

    .line 72
    .line 73
    invoke-static {v3, p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const/16 v7, 0xc

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v5, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    invoke-static/range {v2 .. v8}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    :goto_1
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->N(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/a;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    invoke-virtual {p1}, Lb5/c;->a()V

    .line 92
    .line 93
    .line 94
    :cond_5
    new-instance p1, La5/h;

    .line 95
    .line 96
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-direct {p1, p2}, La5/h;-><init>(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
    sget p2, Le/l;->KE:I

    .line 103
    .line 104
    invoke-virtual {p1, p2}, La5/b;->r(I)La5/b;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, La5/h;

    .line 109
    .line 110
    sget p2, Le/l;->JE:I

    .line 111
    .line 112
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q$b;

    .line 113
    .line 114
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$q$b;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p2, v0}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, La5/h;

    .line 122
    .line 123
    const/4 p2, -0x2

    .line 124
    invoke-virtual {p1, p2}, La5/b;->k(I)La5/b;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, La5/h;

    .line 129
    .line 130
    invoke-virtual {p1}, La5/b;->j()Lb5/c;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Lb5/a;

    .line 135
    .line 136
    if-eqz p1, :cond_6

    .line 137
    .line 138
    invoke-virtual {p1}, Lb5/c;->d()V

    .line 139
    .line 140
    .line 141
    :cond_6
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->Z(Lcom/adguard/android/ui/fragment/UpdatesFragment;Lb5/a;)V

    .line 142
    .line 143
    .line 144
    :goto_2
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 10

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->e:Landroid/view/View;

    instance-of v0, p1, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-nez p1, :cond_1

    return-void

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;

    move-result-object v0

    invoke-virtual {v0}, LI2/d0;->o()Lg5/l;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, LI2/d0$a$d;

    if-eqz v2, :cond_2

    check-cast v0, LI2/d0$a$d;

    goto :goto_1

    :cond_2
    move-object v0, v1

    :goto_1
    if-eqz v0, :cond_3

    invoke-virtual {v0}, LI2/d0$a$d;->a()Li/c;

    move-result-object v0

    goto :goto_2

    :cond_3
    move-object v0, v1

    :goto_2
    if-nez v0, :cond_5

    .line 5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->E(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;

    move-result-object p1

    if-eqz p1, :cond_4

    sget-object v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    invoke-virtual {p1, v0}, LJ5/a;->a(Lu3/c;)V

    :cond_4
    return-void

    .line 6
    :cond_5
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v2

    const-string v3, "updateApplicationView"

    if-nez v2, :cond_6

    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object v2, v1

    :cond_6
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    sget v5, Le/l;->hE:I

    invoke-virtual {v0}, Li/c;->d()Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    const/4 v8, 0x4

    const/4 v9, 0x0

    const/4 v7, 0x0

    invoke-static/range {v4 .. v9}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 7
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v2

    if-nez v2, :cond_7

    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object v2, v1

    :cond_7
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string v4, "getContext(...)"

    invoke-static {p1, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v4, Le/l;->iE:I

    const-string v5, "showDialog"

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v6

    if-nez v4, :cond_8

    move-object p1, v1

    goto :goto_3

    :cond_8
    const/4 v7, 0x1

    .line 8
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {p1, v4, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const/16 v4, 0x3f

    invoke-static {p1, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object p1

    :goto_3
    if-eqz p1, :cond_9

    .line 9
    invoke-static {p1}, Lcom/adguard/android/extension/CharSequenceExtensionsKt;->a(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    move-result-object p1

    goto :goto_4

    :cond_9
    move-object p1, v1

    :goto_4
    invoke-virtual {v2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleNote(Ljava/lang/CharSequence;)V

    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object p1

    if-nez p1, :cond_a

    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_a
    new-instance v2, Lj5/b;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v4}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v4

    if-nez v4, :cond_b

    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object v4, v1

    :cond_b
    new-instance v6, Lcom/adguard/android/ui/fragment/UpdatesFragment$q$a;

    iget-object v7, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-direct {v6, v7, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$q$a;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;)V

    invoke-static {v5, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v5

    filled-new-array {v5}, [Le7/n;

    move-result-object v5

    invoke-direct {v2, v4, v5}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    invoke-virtual {p1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 11
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object p1

    if-nez p1, :cond_c

    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_c
    sget v2, Le/e;->d1:I

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-static {p1, v2, v5, v4, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 12
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object p1

    if-nez p1, :cond_d

    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_d
    const/16 v2, 0x8

    invoke-virtual {p1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setEndIconVisibility(I)V

    .line 13
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->O(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Landroid/widget/Button;

    move-result-object p1

    const-string v2, "updateAppButton"

    if-nez p1, :cond_e

    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_e
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 14
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->O(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Landroid/widget/Button;

    move-result-object p1

    if-nez p1, :cond_f

    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    goto :goto_5

    :cond_f
    move-object v1, p1

    :goto_5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    new-instance v2, LP1/K0;

    invoke-direct {v2, p1, v0}, LP1/K0;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
