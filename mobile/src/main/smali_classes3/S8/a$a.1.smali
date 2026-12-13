.class public final LS8/a$a;
.super Ll7/d;
.source "Flow.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS8/a;->collect(LS8/f;Lj7/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Ll7/f;
    c = "kotlinx.coroutines.flow.AbstractFlow"
    f = "Flow.kt"
    l = {
        0xe6
    }
    m = "collect"
.end annotation


# instance fields
.field public e:Ljava/lang/Object;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LS8/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS8/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public k:I


# direct methods
.method public constructor <init>(LS8/a;Lj7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS8/a<",
            "TT;>;",
            "Lj7/d<",
            "-",
            "LS8/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS8/a$a;->j:LS8/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ll7/d;-><init>(Lj7/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LS8/a$a;->i:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LS8/a$a;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LS8/a$a;->k:I

    .line 9
    .line 10
    iget-object p1, p0, LS8/a$a;->j:LS8/a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LS8/a;->collect(LS8/f;Lj7/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
