.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->Z(Landroid/view/View;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LC4/h;)V
    .locals 10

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
    move-result v1

    .line 14
    new-instance v2, Lkotlin/jvm/internal/G;

    .line 15
    .line 16
    invoke-direct {v2}, Lkotlin/jvm/internal/G;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v9, LS2/b$h;

    .line 20
    .line 21
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    const/4 v8, 0x0

    .line 38
    move-object v3, v9

    .line 39
    invoke-direct/range {v3 .. v8}, LS2/b$h;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V

    .line 40
    .line 41
    .line 42
    iput-object v9, v2, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$d;

    .line 45
    .line 46
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 47
    .line 48
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)V

    .line 49
    .line 50
    .line 51
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$a;

    .line 52
    .line 53
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 54
    .line 55
    invoke-direct {v4, v2, v5, v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$a;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v4}, LC4/h;->j(Lkotlin/jvm/functions/Function1;)V

    .line 59
    .line 60
    .line 61
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$b;

    .line 62
    .line 63
    invoke-direct {v4, v3, v2, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$b;-><init>(Lt7/p;Lkotlin/jvm/internal/G;I)V

    .line 64
    .line 65
    .line 66
    const-string v5, "Https filtering: enable for all apps, act 1"

    .line 67
    .line 68
    invoke-virtual {p1, v0, v5, v4}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 69
    .line 70
    .line 71
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;

    .line 72
    .line 73
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 74
    .line 75
    invoke-direct {v4, v2, v5, v3, v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Lt7/p;I)V

    .line 76
    .line 77
    .line 78
    const-string v0, "Https filtering: enable for all apps, act 2"

    .line 79
    .line 80
    invoke-virtual {p1, v1, v0, v4}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i;->a(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
