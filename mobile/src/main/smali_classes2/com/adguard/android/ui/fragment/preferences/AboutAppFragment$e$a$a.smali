.class public final Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;
.super Lkotlin/jvm/internal/r;
.source "AboutAppFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
        "<anonymous>"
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
            "LI2/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/a$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/a$a;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;->E(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;

    move-result-object v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;

    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b$a;

    invoke-virtual {v0}, LI2/a$a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b$a;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;->H(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;)V

    .line 4
    :cond_1
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;

    invoke-virtual {v0}, LI2/a$a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, LI2/a$a;->a()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 5
    invoke-virtual {v0}, LI2/a$a;->b()Ljava/util/List;

    move-result-object v0

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$e$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;

    .line 6
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 8
    check-cast v4, Lo2/k;

    .line 9
    invoke-virtual {v4}, Lo2/k;->a()Lo2/y0;

    move-result-object v5

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;->C(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)Lo2/u;

    move-result-object v6

    invoke-virtual {v4}, Lo2/k;->b()Lo2/s0;

    move-result-object v4

    invoke-static {v5, v6, v4}, Lo2/q;->a(Lo2/y0;Lo2/z0;Lo2/s0;)LN4/S;

    move-result-object v4

    .line 10
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 11
    :cond_2
    invoke-static {v1, v3}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
