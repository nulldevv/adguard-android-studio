.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i;->a(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF4/c;",
        "Le7/E;",
        "a",
        "(LF4/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "LS2/b$h;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

.field public final synthetic j:Lt7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/p<",
            "Ly4/p;",
            "LD4/j;",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Lt7/p;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "LS2/b$h;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;",
            "Lt7/p<",
            "-",
            "Ly4/p;",
            "-",
            "LD4/j;",
            "-",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;-",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->j:Lt7/p;

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->k:I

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
.method public final a(LF4/c;)V
    .locals 4

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->De:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LF4/c;->h()LC4/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget v1, Le/l;->Ce:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 22
    .line 23
    .line 24
    sget v0, Le/g;->o5:I

    .line 25
    .line 26
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c$a;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->e:Lkotlin/jvm/internal/G;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 31
    .line 32
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c$a;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0, v1}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c$b;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->j:Lt7/p;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->e:Lkotlin/jvm/internal/G;

    .line 43
    .line 44
    iget v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->k:I

    .line 45
    .line 46
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c$b;-><init>(Lt7/p;Lkotlin/jvm/internal/G;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
