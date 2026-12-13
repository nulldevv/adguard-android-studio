.class public final Ly8/d$a$b;
.super Lkotlin/jvm/internal/r;
.source "DeserializedClassDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly8/d$a;-><init>(Ly8/d;LB8/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/Collection<",
        "+",
        "LJ7/m;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ly8/d$a;


# direct methods
.method public constructor <init>(Ly8/d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly8/d$a$b;->e:Ly8/d$a;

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
            "LJ7/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d$a$b;->e:Ly8/d$a;

    .line 2
    .line 3
    sget-object v1, Lt8/d;->o:Lt8/d;

    .line 4
    .line 5
    sget-object v2, Lt8/h;->a:Lt8/h$a;

    .line 6
    .line 7
    invoke-virtual {v2}, Lt8/h$a;->a()Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    sget-object v3, LR7/d;->WHEN_GET_ALL_DESCRIPTORS:LR7/d;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, v3}, Ly8/h;->j(Lt8/d;Lkotlin/jvm/functions/Function1;LR7/b;)Ljava/util/Collection;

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
    invoke-virtual {p0}, Ly8/d$a$b;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
