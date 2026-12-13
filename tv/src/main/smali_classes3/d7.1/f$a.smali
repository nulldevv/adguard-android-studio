.class public final Ld7/f$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaPackageFragmentProvider.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld7/f;->e(Lq7/c;)Le7/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Le7/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ld7/f;

.field public final synthetic i:Lh7/u;


# direct methods
.method public constructor <init>(Ld7/f;Lh7/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld7/f$a;->e:Ld7/f;

    .line 2
    .line 3
    iput-object p2, p0, Ld7/f$a;->i:Lh7/u;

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
.method public final a()Le7/h;
    .locals 3

    .line 1
    new-instance v0, Le7/h;

    .line 2
    .line 3
    iget-object v1, p0, Ld7/f$a;->e:Ld7/f;

    .line 4
    .line 5
    invoke-static {v1}, Ld7/f;->d(Ld7/f;)Ld7/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Ld7/f$a;->i:Lh7/u;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Le7/h;-><init>(Ld7/g;Lh7/u;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ld7/f$a;->a()Le7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
