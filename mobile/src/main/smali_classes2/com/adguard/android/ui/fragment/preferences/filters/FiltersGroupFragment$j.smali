.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/z$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LI2/z$b;",
        "kotlin.jvm.PlatformType",
        "it",
        "Le7/E;",
        "a",
        "(LI2/z$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Lcom/adguard/android/model/filter/FilterGroup;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/model/filter/FilterGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->j:Lcom/adguard/android/model/filter/FilterGroup;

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
.method public final a(LI2/z$b;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 2
    .line 3
    new-instance v1, LC5/c;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v1, v2}, LC5/c;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, LI2/z$b;->a()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 17
    .line 18
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->y(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LD1/h;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-interface {v3}, LD1/h;->i()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 27
    .line 28
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->z(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)Lp0/a;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 33
    .line 34
    const-string v6, "$recyclerView"

    .line 35
    .line 36
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j$a;

    .line 40
    .line 41
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 42
    .line 43
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->j:Lcom/adguard/android/model/filter/FilterGroup;

    .line 44
    .line 45
    invoke-direct {v8, v6, p1, v7}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LI2/z$b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 46
    .line 47
    .line 48
    const/16 v9, 0x60

    .line 49
    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    invoke-static/range {v0 .. v10}, Lu2/g;->f(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/z$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;->a(LI2/z$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
