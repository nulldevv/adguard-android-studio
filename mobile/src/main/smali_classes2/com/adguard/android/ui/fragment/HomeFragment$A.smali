.class public final Lcom/adguard/android/ui/fragment/HomeFragment$A;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment;->t0(LI2/G$i;)Ljava/lang/Object;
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
.field public final synthetic e:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic j:LI2/G$i;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A;->e:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A;->j:LI2/G$i;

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
.method public final a(Lt7/a;)V
    .locals 7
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
    sget-object v1, Lb2/a;->a:Lb2/a;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A;->e:Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    sget-object v3, Lb2/a$a$b;->e:Lb2/a$a$b;

    .line 11
    .line 12
    new-instance v5, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 15
    .line 16
    invoke-direct {v5, v0, v2}, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 17
    .line 18
    .line 19
    new-instance v6, Lcom/adguard/android/ui/fragment/HomeFragment$A$b;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A;->j:LI2/G$i;

    .line 24
    .line 25
    invoke-direct {v6, v0, v4, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$A$b;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i;Lt7/a;)V

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual/range {v1 .. v6}, Lb2/a;->d(Landroid/app/Activity;Lb2/a$a;Landroid/view/View;Lt7/a;Lt7/a;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lt7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$A;->a(Lt7/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
