.class public final Lb2/x$g$i$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g$i$a$a;->b(LE4/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/D;

.field public final synthetic i:Lkotlin/jvm/internal/D;

.field public final synthetic j:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Ly4/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;LC5/c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "Lkotlin/jvm/internal/D;",
            "LC5/c<",
            "Ly4/p;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$g$i$a$a$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$i$a$a$a;->i:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$g$i$a$a$a;->j:LC5/c;

    .line 6
    .line 7
    iput p4, p0, Lb2/x$g$i$a$a$a;->k:I

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/x$g$i$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lb2/x$g$i$a$a$a;->e:Lkotlin/jvm/internal/D;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 3
    iget-object v0, p0, Lb2/x$g$i$a$a$a;->i:Lkotlin/jvm/internal/D;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 4
    iget-object v0, p0, Lb2/x$g$i$a$a$a;->j:LC5/c;

    invoke-virtual {v0}, LC5/c;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly4/p;

    if-eqz v0, :cond_0

    iget v1, p0, Lb2/x$g$i$a$a$a;->k:I

    invoke-interface {v0, v1}, Ly4/p;->e(I)V

    :cond_0
    return-void
.end method
