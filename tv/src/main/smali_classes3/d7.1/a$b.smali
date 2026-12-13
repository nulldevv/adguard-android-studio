.class public final Ld7/a$b;
.super Lkotlin/jvm/internal/r;
.source "context.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld7/a;->h(Ld7/g;LS6/g;)Ld7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "La7/y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ld7/g;

.field public final synthetic i:LS6/g;


# direct methods
.method public constructor <init>(Ld7/g;LS6/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld7/a$b;->e:Ld7/g;

    .line 2
    .line 3
    iput-object p2, p0, Ld7/a$b;->i:LS6/g;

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
.method public final a()La7/y;
    .locals 2

    .line 1
    iget-object v0, p0, Ld7/a$b;->e:Ld7/g;

    .line 2
    .line 3
    iget-object v1, p0, Ld7/a$b;->i:LS6/g;

    .line 4
    .line 5
    invoke-static {v0, v1}, Ld7/a;->g(Ld7/g;LS6/g;)La7/y;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ld7/a$b;->a()La7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
