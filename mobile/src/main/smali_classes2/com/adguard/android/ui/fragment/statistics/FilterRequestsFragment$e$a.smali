.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;
.super Lkotlin/jvm/internal/r;
.source "FilterRequestsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e;->a(LN4/J;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 5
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
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;

    sget v1, Le/l;->l7:I

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;-><init>(I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$c;

    sget v1, Le/l;->j7:I

    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$c;-><init>(ILt7/a;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    move-result-object v0

    invoke-virtual {v0}, LV2/k;->l()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh/d$d;

    .line 6
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h;

    invoke-direct {v3, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lh/d$d;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;

    sget v1, Le/l;->m7:I

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;-><init>(I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$c;

    sget v1, Le/l;->k7:I

    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a$b;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$c;-><init>(ILt7/a;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    move-result-object v0

    invoke-virtual {v0}, LV2/k;->m()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt1/c;

    .line 11
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$i;

    invoke-direct {v3, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lt1/c;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 12
    :cond_1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;

    sget v1, Le/l;->Q7:I

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;-><init>(I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    invoke-static {}, LG/g;->getEntries()Lm7/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LG/g;

    .line 15
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$f;

    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->K(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/g;)I

    move-result v4

    invoke-direct {v3, v1, v2, v4}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$f;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/g;I)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 16
    :cond_2
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;

    sget v1, Le/l;->D7:I

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;-><init>(I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, LG/e;->DNS:LG/e;

    sget v3, Le/l;->H7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->DOCUMENT:Ld3/a;

    sget v3, Le/l;->u7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->STYLESHEET:Ld3/a;

    sget v3, Le/l;->s7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->XML_HTTP_REQUEST:Ld3/a;

    sget v3, Le/l;->r7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->IMAGE:Ld3/a;

    sget v3, Le/l;->v7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->MEDIA:Ld3/a;

    sget v3, Le/l;->w7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->FONT:Ld3/a;

    sget v3, Le/l;->t7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->OBJECT:Ld3/a;

    sget v3, Le/l;->x7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->PING:Ld3/a;

    sget v3, Le/l;->z7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->SCRIPT:Ld3/a;

    sget v3, Le/l;->A7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->SUBDOCUMENT:Ld3/a;

    sget v3, Le/l;->B7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->WEBSOCKET:Ld3/a;

    sget v3, Le/l;->C7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, Ld3/a;->OTHER:Ld3/a;

    sget v3, Le/l;->y7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, LG/e;->Firewall:LG/e;

    sget v3, Le/l;->I7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, LG/e;->Connection:LG/e;

    sget v3, Le/l;->F7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, LG/e;->HttpsTunnel:LG/e;

    sget v3, Le/l;->J7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, LG/e;->CookieModified:LG/e;

    sget v3, Le/l;->G7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    sget-object v2, LG/e;->RemovedHtmlElement:LG/e;

    sget v3, Le/l;->K7:I

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;

    sget v1, Le/l;->N7:I

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;-><init>(I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    invoke-static {}, LG/f;->getEntries()Lm7/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 39
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LG/f;

    .line 40
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$e;

    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->J(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/f;)I

    move-result v4

    invoke-direct {v3, v1, v2, v4}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/f;I)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 41
    :cond_3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;

    sget v1, Le/l;->M7:I

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;-><init>(I)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$j;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
