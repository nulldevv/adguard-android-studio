.class public final LA8/F$a;
.super Lkotlin/jvm/internal/r;
.source "IntersectionTypeConstructor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA8/F;->d()LA8/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LB8/g;",
        "LA8/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LA8/F;


# direct methods
.method public constructor <init>(LA8/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA8/F$a;->e:LA8/F;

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
.method public final a(LB8/g;)LA8/O;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA8/F$a;->e:LA8/F;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LA8/F;->h(LB8/g;)LA8/F;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, LA8/F;->d()LA8/O;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LB8/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LA8/F$a;->a(LB8/g;)LA8/O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
