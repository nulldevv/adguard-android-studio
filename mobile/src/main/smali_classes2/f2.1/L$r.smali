.class public final Lf2/L$r;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L;->G1(Landroid/view/View;Ljava/lang/String;Lv2/k;Ljava/lang/Integer;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LM4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LM4/e;",
        "Le7/E;",
        "a",
        "(LM4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lf2/L;

.field public final synthetic i:Lv2/k;

.field public final synthetic j:Ljava/lang/Integer;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lf2/L;Lv2/k;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$r;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$r;->i:Lv2/k;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$r;->j:Ljava/lang/Integer;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$r;->k:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LM4/e;)V
    .locals 7

    .line 1
    const-string v0, "$this$popupRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lf2/L$r$a;

    .line 7
    .line 8
    iget-object v2, p0, Lf2/L$r;->e:Lf2/L;

    .line 9
    .line 10
    iget-object v3, p0, Lf2/L$r;->i:Lv2/k;

    .line 11
    .line 12
    iget-object v4, p0, Lf2/L$r;->j:Ljava/lang/Integer;

    .line 13
    .line 14
    iget-object v6, p0, Lf2/L$r;->k:Ljava/lang/String;

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    move-object v5, p1

    .line 18
    invoke-direct/range {v1 .. v6}, Lf2/L$r$a;-><init>(Lf2/L;Lv2/k;Ljava/lang/Integer;LM4/e;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, LM4/e;->d(Lkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lf2/L$r$b;

    .line 25
    .line 26
    iget-object v1, p0, Lf2/L$r;->e:Lf2/L;

    .line 27
    .line 28
    invoke-direct {v0, p1, v1}, Lf2/L$r$b;-><init>(LM4/e;Lf2/L;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$r;->a(LM4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
