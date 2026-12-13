.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;
.super Lkotlin/jvm/internal/r;
.source "HttpsExclusionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->d0(LN4/b0;LC5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/d0;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/d0;",
        "Le7/E;",
        "a",
        "(LN4/d0;)V"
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/a$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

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
.method public final a(LN4/d0;)V
    .locals 6

    .line 1
    const-string v0, "$this$remove"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 13
    .line 14
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 15
    .line 16
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, LN4/a0;->f()Li5/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$a;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->e:LC5/b;

    .line 26
    .line 27
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 28
    .line 29
    invoke-direct {v3, v4, v5}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->e:LC5/b;

    .line 38
    .line 39
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 40
    .line 41
    invoke-direct {v2, v3, v0, v1, v4}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$b;-><init>(LC5/b;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/D;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v2}, LN4/a0;->a(Lkotlin/jvm/functions/Function1;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$c;

    .line 48
    .line 49
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->e:LC5/b;

    .line 50
    .line 51
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 52
    .line 53
    invoke-direct {v2, v3, v4, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$c;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/D;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v2}, LN4/a0;->j(Lkotlin/jvm/functions/Function1;)V

    .line 57
    .line 58
    .line 59
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$d;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m$d;

    .line 60
    .line 61
    invoke-virtual {p1, v0}, LN4/a0;->i(Lkotlin/jvm/functions/Function1;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/d0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;->a(LN4/d0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
