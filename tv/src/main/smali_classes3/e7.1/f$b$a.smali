.class public final Le7/f$b$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaClassDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/f$b;-><init>(Le7/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/List<",
        "+",
        "LR6/g0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Le7/f;


# direct methods
.method public constructor <init>(Le7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/f$b$a;->e:Le7/f;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/f$b$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Le7/f$b$a;->e:Le7/f;

    invoke-static {v0}, LR6/h0;->d(LR6/i;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
