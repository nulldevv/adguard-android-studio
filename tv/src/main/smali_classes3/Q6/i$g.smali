.class public final LQ6/i$g;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInsCustomizer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ6/i;->m(LR6/e;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LR6/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Le7/f;

.field public final synthetic i:LR6/e;


# direct methods
.method public constructor <init>(Le7/f;LR6/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ6/i$g;->e:Le7/f;

    .line 2
    .line 3
    iput-object p2, p0, LQ6/i$g;->i:LR6/e;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()LR6/e;
    .locals 3

    .line 1
    iget-object v0, p0, LQ6/i$g;->e:Le7/f;

    .line 2
    .line 3
    sget-object v1, Lb7/g;->a:Lb7/g;

    .line 4
    .line 5
    const-string v2, "EMPTY"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, LQ6/i$g;->i:LR6/e;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Le7/f;->K0(Lb7/g;LR6/e;)Le7/f;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ6/i$g;->a()LR6/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
