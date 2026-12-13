.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;ILC5/a;LX4/a;ZZZZZLjava/lang/Integer;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;",
        "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;",
        "it",
        "",
        "a",
        "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:I

.field public final synthetic j:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:LX4/a;

.field public final synthetic l:Z

.field public final synthetic m:Z

.field public final synthetic n:Z

.field public final synthetic o:Z

.field public final synthetic p:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ILC5/a;LX4/a;ZZZZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LX4/a;",
            "ZZZZZ)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->j:LC5/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->k:LX4/a;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->l:Z

    .line 10
    .line 11
    iput-boolean p6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->m:Z

    .line 12
    .line 13
    iput-boolean p7, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->n:Z

    .line 14
    .line 15
    iput-boolean p8, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->o:Z

    .line 16
    .line 17
    iput-boolean p9, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->p:Z

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->e:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->n()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->i:I

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->r()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-ne v0, v1, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->j:LC5/a;

    .line 27
    .line 28
    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->j()LC5/a;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, LC5/a;->a()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-ne v0, v1, :cond_0

    .line 53
    .line 54
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->k:LX4/a;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->m()LX4/a;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-ne v0, v1, :cond_0

    .line 61
    .line 62
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->l:Z

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->q()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-ne v0, v1, :cond_0

    .line 69
    .line 70
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->m:Z

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->i()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-ne v0, v1, :cond_0

    .line 77
    .line 78
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->n:Z

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->l()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-ne v0, v1, :cond_0

    .line 85
    .line 86
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->o:Z

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->p()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-ne v0, v1, :cond_0

    .line 93
    .line 94
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->p:Z

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;->k()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-ne v0, p1, :cond_0

    .line 101
    .line 102
    const/4 p1, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_0
    const/4 p1, 0x0

    .line 105
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a$d;->a(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
