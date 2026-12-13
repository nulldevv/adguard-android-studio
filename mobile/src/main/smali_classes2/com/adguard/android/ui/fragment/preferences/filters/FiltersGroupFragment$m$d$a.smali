.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d;->a(LN4/b0;)V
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
.field public final synthetic e:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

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
    .locals 10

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
    new-instance v7, Lkotlin/jvm/internal/G;

    .line 15
    .line 16
    invoke-direct {v7}, Lkotlin/jvm/internal/G;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v1, ""

    .line 20
    .line 21
    iput-object v1, v7, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 22
    .line 23
    new-instance v8, LC5/b;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-direct {v8, v1, v2, v1}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 28
    .line 29
    .line 30
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$a;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$a;

    .line 31
    .line 32
    invoke-virtual {p1, v1}, LN4/a0;->i(Lkotlin/jvm/functions/Function1;)V

    .line 33
    .line 34
    .line 35
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$b;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 40
    .line 41
    move-object v1, v9

    .line 42
    move-object v2, v8

    .line 43
    move-object v5, v0

    .line 44
    move-object v6, v7

    .line 45
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$b;-><init>(LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/G;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v9}, LN4/a0;->a(Lkotlin/jvm/functions/Function1;)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$c;

    .line 52
    .line 53
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 54
    .line 55
    invoke-direct {v1, v8, v2, v0, v7}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$c;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/G;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v1}, LN4/a0;->j(Lkotlin/jvm/functions/Function1;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, LN4/a0;->f()Li5/d;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$d;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 68
    .line 69
    invoke-direct {v0, v8, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a$d;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, LC5/b;->e(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/d0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m$d$a;->a(LN4/d0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
