.class public final Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;
.super Lkotlin/jvm/internal/r;
.source "DeveloperToolsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->N(LI2/s$b;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroid/view/View;",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Landroid/view/View;",
        "view",
        "",
        "isChecked",
        "Le7/E;",
        "a",
        "(Landroid/view/View;Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/s$b;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

.field public final synthetic j:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public constructor <init>(LI2/s$b;Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->e:LI2/s$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->j:Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Z)V
    .locals 12

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->e:LI2/s$b;

    .line 9
    .line 10
    invoke-virtual {v0}, LI2/s$b;->b()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    .line 22
    .line 23
    new-instance v2, LC5/c;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->j:Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    invoke-direct {v2, v0}, LC5/c;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->e:LI2/s$b;

    .line 31
    .line 32
    invoke-virtual {v0}, LI2/s$b;->b()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->e:LI2/s$b;

    .line 37
    .line 38
    invoke-virtual {v0}, LI2/s$b;->h()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->D(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Lp0/a;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    sget-object v7, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g$a;

    .line 49
    .line 50
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g$b;

    .line 51
    .line 52
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    .line 53
    .line 54
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->e:LI2/s$b;

    .line 55
    .line 56
    invoke-direct {v9, v0, v6, p2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LI2/s$b;Z)V

    .line 57
    .line 58
    .line 59
    const/16 v10, 0x40

    .line 60
    .line 61
    const/4 v11, 0x0

    .line 62
    const/4 v8, 0x0

    .line 63
    move-object v6, p1

    .line 64
    invoke-static/range {v1 .. v11}, Lu2/g;->f(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->G(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LI2/s;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1, p2}, LI2/s;->p(Z)V

    .line 75
    .line 76
    .line 77
    :goto_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;->a(Landroid/view/View;Z)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Le7/E;->a:Le7/E;

    .line 13
    .line 14
    return-object p1
.end method
