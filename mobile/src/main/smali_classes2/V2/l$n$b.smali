.class public final LV2/l$n$b;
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
        "LV2/l$i;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Le7/n;",
        "",
        "LG/h;",
        "<name for destructuring parameter 0>",
        "LV2/l$i;",
        "a",
        "(Le7/n;)LV2/l$i;"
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

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LV2/l;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/l$n$b;->e:LV2/l;

    .line 2
    .line 3
    iput-boolean p2, p0, LV2/l$n$b;->i:Z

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
.method public final a(Le7/n;)LV2/l$i;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/n<",
            "Ljava/lang/Long;",
            "+",
            "LG/h;",
            ">;)",
            "LV2/l$i;"
        }
    .end annotation

    .line 1
    const-string v0, "<name for destructuring parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Le7/n;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p1}, Le7/n;->b()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, LG/h;

    .line 21
    .line 22
    iget-object v2, p0, LV2/l$n$b;->e:LV2/l;

    .line 23
    .line 24
    iget-boolean v3, p0, LV2/l$n$b;->i:Z

    .line 25
    .line 26
    invoke-static {v2, p1, v0, v1, v3}, LV2/l;->L(LV2/l;LG/h;JZ)LV2/l$i;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Le7/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV2/l$n$b;->a(Le7/n;)LV2/l$i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
