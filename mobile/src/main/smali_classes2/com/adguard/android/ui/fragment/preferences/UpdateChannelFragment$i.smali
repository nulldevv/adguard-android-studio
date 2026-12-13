.class public final Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;
.super Lkotlin/jvm/internal/r;
.source "UpdateChannelFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/c0$a;",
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
        "LI2/c0$a;",
        "config",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->i:Landroidx/recyclerview/widget/RecyclerView;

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
.method public final a(LC5/b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/c0$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "config"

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
    check-cast v0, LI2/c0$a;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;

    .line 16
    .line 17
    invoke-virtual {v0}, LI2/c0$a;->a()Lcom/adguard/android/storage/UpdateChannel;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lo2/P0;->c(Lcom/adguard/android/storage/UpdateChannel;)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x0

    .line 26
    new-array v3, v3, [Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v5, 0x4

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0}, LI2/c0$a;->b()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;

    .line 42
    .line 43
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;->G(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;->C(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;)LI2/c0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, LI2/c0;->h()V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;->B(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;)LN4/Q;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 70
    .line 71
    const-string v2, "$recyclerView"

    .line 72
    .line 73
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;->F(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;->E(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;LN4/Q;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$i;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
