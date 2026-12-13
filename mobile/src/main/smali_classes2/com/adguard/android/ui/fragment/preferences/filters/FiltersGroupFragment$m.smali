.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->V(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/J;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/J;",
        "Le7/E;",
        "a",
        "(LN4/J;)V"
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
            "LI2/z$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/z$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LN4/J;)V
    .locals 3

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->e:LC5/b;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LN4/a;->r(Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$b;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$b;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LN4/a;->q(Lkotlin/jvm/functions/Function1;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$e;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$e;-><init>()V

    .line 26
    .line 27
    .line 28
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$c;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$c;

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, LN4/a;->x(LN4/S;Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->e:LC5/b;

    .line 34
    .line 35
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, LI2/z$a;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {v0}, LI2/z$a;->d()Lcom/adguard/android/model/filter/FilterGroup;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v0, 0x0

    .line 49
    :goto_0
    sget-object v1, Lcom/adguard/android/model/filter/FilterGroup;->Custom:Lcom/adguard/android/model/filter/FilterGroup;

    .line 50
    .line 51
    if-ne v0, v1, :cond_1

    .line 52
    .line 53
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 58
    .line 59
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, LN4/a;->v(Lkotlin/jvm/functions/Function1;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;->a(LN4/J;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
