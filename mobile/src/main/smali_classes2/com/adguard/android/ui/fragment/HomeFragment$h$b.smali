.class public final Lcom/adguard/android/ui/fragment/HomeFragment$h$b;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$h;->q(ZLI2/G$n;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lt7/a<",
        "+",
        "Le7/E;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lkotlin/Function0;",
        "Le7/E;",
        "queueElementDoneHandler",
        "a",
        "(Lt7/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp1/d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Z

.field public final synthetic l:Lcom/adguard/android/ui/fragment/HomeFragment$h;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Ljava/util/List;Landroid/view/View;ZLcom/adguard/android/ui/fragment/HomeFragment$h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;",
            "Landroid/view/View;",
            "Z",
            "Lcom/adguard/android/ui/fragment/HomeFragment$h;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->k:Z

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->l:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lt7/a;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "queueElementDoneHandler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v2, LC5/c;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-direct {v2, v0}, LC5/c;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->D(Lcom/adguard/android/ui/fragment/HomeFragment;)LD1/h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, LD1/h;->i()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->F(Lcom/adguard/android/ui/fragment/HomeFragment;)Lp0/a;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->i:Ljava/util/List;

    .line 36
    .line 37
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->j:Landroid/view/View;

    .line 38
    .line 39
    new-instance v9, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;

    .line 40
    .line 41
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->k:Z

    .line 42
    .line 43
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->l:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 44
    .line 45
    invoke-direct {v9, v1, v3, v0, v7}, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Ljava/util/List;ZLcom/adguard/android/ui/fragment/HomeFragment$h;)V

    .line 46
    .line 47
    .line 48
    const/16 v10, 0x20

    .line 49
    .line 50
    const/4 v11, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    move-object v8, p1

    .line 53
    invoke-static/range {v1 .. v11}, Lu2/g;->f(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lt7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->a(Lt7/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
