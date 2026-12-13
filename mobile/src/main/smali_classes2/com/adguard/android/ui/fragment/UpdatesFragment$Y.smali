.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->F0(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Li/a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Li/a;",
        "it",
        "Le7/E;",
        "a",
        "(Li/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->i:Landroid/view/View;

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


# virtual methods
.method public final a(Li/a;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Li/a$b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->L(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->Y(Lcom/adguard/android/ui/fragment/UpdatesFragment;Lb5/b;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->i:Landroid/view/View;

    .line 30
    .line 31
    check-cast p1, Li/a$b;

    .line 32
    .line 33
    invoke-virtual {p1}, Li/a$b;->a()Li/a$b$a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->f0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;Li/a$b$a;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    instance-of v0, p1, Li/a$c;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->L(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    move-object v1, p1

    .line 54
    check-cast v1, Li/a$c;

    .line 55
    .line 56
    invoke-virtual {v1}, Li/a$c;->a()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-virtual {v0, v1}, Lb5/b;->f(I)V

    .line 61
    .line 62
    .line 63
    sget-object v1, Le7/E;->a:Le7/E;

    .line 64
    .line 65
    :cond_2
    if-nez v1, :cond_6

    .line 66
    .line 67
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 68
    .line 69
    check-cast p1, Li/a$c;

    .line 70
    .line 71
    invoke-virtual {p1}, Li/a$c;->a()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->i:Landroid/view/View;

    .line 76
    .line 77
    invoke-static {v0, p1, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->V(Lcom/adguard/android/ui/fragment/UpdatesFragment;ILandroid/view/View;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    instance-of v0, p1, Li/a$a;

    .line 82
    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->i:Landroid/view/View;

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_6

    .line 92
    .line 93
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 94
    .line 95
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->L(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/b;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 102
    .line 103
    .line 104
    :cond_4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 105
    .line 106
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->Y(Lcom/adguard/android/ui/fragment/UpdatesFragment;Lb5/b;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 110
    .line 111
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-nez v0, :cond_5

    .line 116
    .line 117
    return-void

    .line 118
    :cond_5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 119
    .line 120
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    check-cast p1, Li/a$a;

    .line 125
    .line 126
    invoke-virtual {p1}, Li/a$a;->a()Landroid/net/Uri;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {v1, v0, p1}, LI2/d0;->E(Landroid/app/Activity;Landroid/net/Uri;)V

    .line 131
    .line 132
    .line 133
    :cond_6
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;->a(Li/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
