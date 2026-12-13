.class public final Lo2/a0$z1;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0;->N(Lo2/K0;Lo2/v0;Lo2/O$b;Lt7/o;Lt7/a;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo2/F0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "T",
        "Lo2/F0;",
        "a",
        "()Lo2/F0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/a0;

.field public final synthetic i:I

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Lo2/F0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo2/a0;ILt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/a0;",
            "I",
            "Lt7/a<",
            "+",
            "Lo2/F0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/a0$z1;->e:Lo2/a0;

    .line 2
    .line 3
    iput p2, p0, Lo2/a0$z1;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lo2/a0$z1;->j:Lt7/a;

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
.method public final a()Lo2/F0;
    .locals 3

    .line 1
    iget-object v0, p0, Lo2/a0$z1;->e:Lo2/a0;

    .line 2
    .line 3
    iget v1, p0, Lo2/a0$z1;->i:I

    .line 4
    .line 5
    iget-object v2, p0, Lo2/a0$z1;->j:Lt7/a;

    .line 6
    .line 7
    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Lo2/F0;

    .line 12
    .line 13
    invoke-static {v0, v1, v2}, Lo2/a0;->z(Lo2/a0;ILo2/F0;)Lo2/F0;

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
    invoke-virtual {p0}, Lo2/a0$z1;->a()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
