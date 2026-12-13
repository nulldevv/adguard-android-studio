.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;
.super Lkotlin/jvm/internal/r;
.source "HttpsExclusionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->a(LN4/d0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/S<",
        "*>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\u0008\u00030\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/S;",
        "Le7/E;",
        "a",
        "(LN4/S;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LS2/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lkotlin/jvm/internal/E;

.field public final synthetic j:Lkotlin/jvm/internal/D;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/D;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/a$a;",
            ">;",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/jvm/internal/D;",
            "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->i:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->k:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LN4/S;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/S<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->e:LC5/b;

    .line 7
    .line 8
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LS2/a$a;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->i:Lkotlin/jvm/internal/E;

    .line 18
    .line 19
    instance-of v2, p1, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    check-cast p1, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    :goto_0
    if-eqz p1, :cond_2

    .line 28
    .line 29
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->j:Lkotlin/jvm/internal/D;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->k:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 32
    .line 33
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->K(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LS2/a;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v0}, LS2/a$a;->c()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;->m()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {v4, v5, v6}, LS2/a;->j(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    iput-boolean v4, v2, Lkotlin/jvm/internal/D;->e:Z

    .line 50
    .line 51
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->K(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LS2/a;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v0}, LS2/a$a;->c()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;->m()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v2, v0, v3}, LS2/a;->n(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;->o()V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const/4 v0, -0x1

    .line 72
    :goto_1
    iput v0, v1, Lkotlin/jvm/internal/E;->e:I

    .line 73
    .line 74
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/S;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;->a(LN4/S;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
