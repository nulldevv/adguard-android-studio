.class public final LV2/l$n$a;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/l$n;->a(LV2/l$g;)LV2/l$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Le7/n<",
        "+",
        "Ljava/lang/Long;",
        "+",
        "LG/h;",
        ">;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Le7/n;",
        "",
        "LG/h;",
        "<name for destructuring parameter 0>",
        "",
        "invoke",
        "(Le7/n;)Ljava/lang/Boolean;",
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
.field public final synthetic e:LV2/l;

.field public final synthetic i:LG/k;

.field public final synthetic j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lt1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV2/l;LG/k;Ljava/util/HashMap;Ljava/util/Set;Ljava/lang/String;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV2/l;",
            "LG/k;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lt1/c;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LV2/l$n$a;->e:LV2/l;

    .line 2
    .line 3
    iput-object p2, p0, LV2/l$n$a;->i:LG/k;

    .line 4
    .line 5
    iput-object p3, p0, LV2/l$n$a;->j:Ljava/util/HashMap;

    .line 6
    .line 7
    iput-object p4, p0, LV2/l$n$a;->k:Ljava/util/Set;

    .line 8
    .line 9
    iput-object p5, p0, LV2/l$n$a;->l:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, LV2/l$n$a;->m:Ljava/util/HashMap;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Le7/n;)Ljava/lang/Boolean;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/n<",
            "Ljava/lang/Long;",
            "+",
            "LG/h;",
            ">;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    const-string v0, "<name for destructuring parameter 0>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Le7/n;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LG/h;

    .line 2
    iget-object v0, p0, LV2/l$n$a;->e:LV2/l;

    invoke-static {v0, p1}, LV2/l;->r(LV2/l;LG/h;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 3
    iget-object v1, p0, LV2/l$n$a;->e:LV2/l;

    invoke-static {v1}, LV2/l;->u(LV2/l;)Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_2

    .line 4
    :cond_0
    iget-object v1, p0, LV2/l$n$a;->i:LG/k;

    invoke-virtual {v1, p1}, LG/k;->b(LG/h;)Z

    move-result v1

    if-nez v1, :cond_1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    .line 5
    :cond_1
    iget-object v1, p0, LV2/l$n$a;->e:LV2/l;

    iget-object v2, p0, LV2/l$n$a;->j:Ljava/util/HashMap;

    iget-object v3, p0, LV2/l$n$a;->k:Ljava/util/Set;

    invoke-static {v1, v0, v2, v3}, LV2/l;->A(LV2/l;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Set;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    .line 6
    :cond_2
    iget-object v0, p0, LV2/l$n$a;->l:Ljava/lang/String;

    if-eqz v0, :cond_4

    iget-object v1, p0, LV2/l$n$a;->e:LV2/l;

    iget-object v2, p0, LV2/l$n$a;->m:Ljava/util/HashMap;

    iget-object v3, p0, LV2/l$n$a;->j:Ljava/util/HashMap;

    invoke-static {v1, p1, v0, v2, v3}, LV2/l;->z(LV2/l;LG/h;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    const/4 p1, 0x0

    goto :goto_1

    :cond_4
    :goto_0
    const/4 p1, 0x1

    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    .line 7
    :cond_5
    :goto_2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 8
    check-cast p1, Le7/n;

    invoke-virtual {p0, p1}, LV2/l$n$a;->invoke(Le7/n;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
