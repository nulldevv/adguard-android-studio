.class public final LG7/d$a$b;
.super Lkotlin/jvm/internal/r;
.source "DeserializedClassDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG7/d$a;-><init>(LG7/d;LJ7/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/Collection<",
        "+",
        "LR6/m;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LG7/d$a;


# direct methods
.method public constructor <init>(LG7/d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG7/d$a$b;->e:LG7/d$a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Collection;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LR6/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d$a$b;->e:LG7/d$a;

    .line 2
    .line 3
    sget-object v1, LB7/d;->o:LB7/d;

    .line 4
    .line 5
    sget-object v2, LB7/h;->a:LB7/h$a;

    .line 6
    .line 7
    invoke-virtual {v2}, LB7/h$a;->a()Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    sget-object v3, LZ6/d;->WHEN_GET_ALL_DESCRIPTORS:LZ6/d;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, v3}, LG7/h;->j(LB7/d;Lkotlin/jvm/functions/Function1;LZ6/b;)Ljava/util/Collection;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG7/d$a$b;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
