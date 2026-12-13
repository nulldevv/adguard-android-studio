.class public final Lcom/adguard/android/ui/fragment/HomeFragment$h$l;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$h;->z(Ljava/lang/String;Landroid/view/View;)V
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

.field public final synthetic i:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Lcom/adguard/android/ui/fragment/HomeFragment$h;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Ljava/lang/String;Lcom/adguard/android/ui/fragment/HomeFragment$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->i:Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->l:Lcom/adguard/android/ui/fragment/HomeFragment$h;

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
    .locals 8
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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->i:Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->j:Landroid/view/View;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->k:Ljava/lang/String;

    .line 13
    .line 14
    new-instance v5, Lcom/adguard/android/ui/fragment/HomeFragment$h$l$a;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->l:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 17
    .line 18
    invoke-direct {v5, v0, v3}, Lcom/adguard/android/ui/fragment/HomeFragment$h$l$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment$h;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    new-instance v6, Lcom/adguard/android/ui/fragment/HomeFragment$h$l$b;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 24
    .line 25
    invoke-direct {v6, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$h$l$b;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 26
    .line 27
    .line 28
    new-instance v7, Lcom/adguard/android/ui/fragment/HomeFragment$h$l$c;

    .line 29
    .line 30
    invoke-direct {v7, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h$l$c;-><init>(Lt7/a;)V

    .line 31
    .line 32
    .line 33
    invoke-static/range {v1 .. v7}, LB2/b;->c(LB2/a;Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;Lt7/a;Lt7/a;Lt7/a;)Ly4/d;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lt7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h$l;->a(Lt7/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
