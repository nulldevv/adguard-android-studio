.class public final LA8/g$e$b;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeConstructor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA8/g$e;->a(LA8/g$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LA8/G;",
        "Le7/E;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LA8/g;


# direct methods
.method public constructor <init>(LA8/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA8/g$e$b;->e:LA8/g;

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
.method public final a(LA8/G;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA8/g$e$b;->e:LA8/g;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LA8/g;->t(LA8/G;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LA8/G;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LA8/g$e$b;->a(LA8/G;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
