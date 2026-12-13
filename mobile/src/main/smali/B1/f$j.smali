.class public final LB1/f$j;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterInitDecorator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB1/f;->A(Lh4/d;Ljava/lang/String;)Le4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le4/e<",
        "+",
        "Lh4/g;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Le4/e;",
        "Lh4/g;",
        "a",
        "()Le4/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LB1/f;

.field public final synthetic i:Lh4/d;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LB1/f;Lh4/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB1/f$j;->e:LB1/f;

    .line 2
    .line 3
    iput-object p2, p0, LB1/f$j;->i:Lh4/d;

    .line 4
    .line 5
    iput-object p3, p0, LB1/f$j;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Le4/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le4/e<",
            "Lh4/g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB1/f$j;->e:LB1/f;

    .line 2
    .line 3
    invoke-static {v0}, LB1/f;->N(LB1/f;)Lh4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LB1/f$j;->i:Lh4/d;

    .line 8
    .line 9
    iget-object v2, p0, LB1/f$j;->j:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {v0, v1, v2}, Lh4/a;->A(Lh4/d;Ljava/lang/String;)Le4/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LB1/f$j;->a()Le4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
