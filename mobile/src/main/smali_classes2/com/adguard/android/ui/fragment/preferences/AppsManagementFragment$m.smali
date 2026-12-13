.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->v0(ZLandroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "a",
        "(LC4/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->i:Z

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
.method public final a(LC4/h;)V
    .locals 12

    .line 1
    const-string v0, "$this$sceneDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/h;->e()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    invoke-virtual {p1}, LC4/h;->e()I

    .line 15
    .line 16
    .line 17
    move-result v8

    .line 18
    new-instance v9, Lkotlin/jvm/internal/G;

    .line 19
    .line 20
    invoke-direct {v9}, Lkotlin/jvm/internal/G;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v10, LI2/k$f;

    .line 24
    .line 25
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    const/4 v6, 0x0

    .line 42
    move-object v1, v10

    .line 43
    invoke-direct/range {v1 .. v6}, LI2/k$f;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V

    .line 44
    .line 45
    .line 46
    iput-object v10, v9, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 47
    .line 48
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 51
    .line 52
    invoke-direct {v10, v1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)V

    .line 53
    .line 54
    .line 55
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a;

    .line 56
    .line 57
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 58
    .line 59
    iget-boolean v4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->i:Z

    .line 60
    .line 61
    move-object v1, v11

    .line 62
    move-object v2, v9

    .line 63
    move v5, v7

    .line 64
    move v6, v0

    .line 65
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ZII)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v11}, LC4/h;->j(Lkotlin/jvm/functions/Function1;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$b;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 74
    .line 75
    invoke-direct {v1, v10, v9, v2}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$b;-><init>(Lt7/p;Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)V

    .line 76
    .line 77
    .line 78
    const-string v2, "Ad Blocking: enable for all apps (free version)"

    .line 79
    .line 80
    invoke-virtual {p1, v0, v2, v1}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 81
    .line 82
    .line 83
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$c;

    .line 84
    .line 85
    invoke-direct {v0, v10, v9, v8}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$c;-><init>(Lt7/p;Lkotlin/jvm/internal/G;I)V

    .line 86
    .line 87
    .line 88
    const-string v1, "Ad Blocking: enable for all apps, act 1"

    .line 89
    .line 90
    invoke-virtual {p1, v7, v1, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 91
    .line 92
    .line 93
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$d;

    .line 94
    .line 95
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 96
    .line 97
    invoke-direct {v0, v9, v1, v10, v7}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$d;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Lt7/p;I)V

    .line 98
    .line 99
    .line 100
    const-string v1, "Ad Blocking: enable for all apps, act 2"

    .line 101
    .line 102
    invoke-virtual {p1, v8, v1, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m;->a(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
