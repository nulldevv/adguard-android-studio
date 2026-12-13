.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->e0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LC5/a;IZZZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "routed",
        "Le7/E;",
        "a",
        "(Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:Z


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ZZZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->j:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->k:Z

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->l:Z

    .line 10
    .line 11
    iput-boolean p6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->m:Z

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 4
    .line 5
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->F(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x2

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v0, v1, v2, v3, v4}, Lp5/g$a;->a(Lp5/g;IZILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-boolean v6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->j:Z

    .line 23
    .line 24
    if-eqz v6, :cond_0

    .line 25
    .line 26
    move v6, v5

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v6, v2

    .line 29
    :goto_0
    invoke-static {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->E(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v0, v1, v2, v3, v4}, Lp5/k$a;->a(Lp5/k;IZILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-boolean v6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->k:Z

    .line 43
    .line 44
    if-eqz v6, :cond_1

    .line 45
    .line 46
    move v6, v5

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v6, v2

    .line 49
    :goto_1
    invoke-static {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->H(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-static {v0, v1, v2, v3, v4}, Lp5/n$a;->a(Lp5/n;IZILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 59
    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iget-boolean v6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->l:Z

    .line 63
    .line 64
    if-eqz v6, :cond_2

    .line 65
    .line 66
    move v6, v5

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    move v6, v2

    .line 69
    :goto_2
    invoke-static {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->I(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-static {v0, v1, v2, v3, v4}, Lp5/h$a;->a(Lp5/h;IZILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 79
    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->m:Z

    .line 83
    .line 84
    if-eqz p1, :cond_3

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_3
    move v5, v2

    .line 88
    :goto_3
    invoke-static {v1, v5}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->G(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-static {v0, p1, v2, v3, v4}, Lp5/f$a;->a(Lp5/f;IZILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$h;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
