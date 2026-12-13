.class public final LS8/A$a;
.super Ll7/d;
.source "Share.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS8/A;->b(Lj7/d;)Ljava/lang/Object;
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
    c = "kotlinx.coroutines.flow.SubscribedFlowCollector"
    f = "Share.kt"
    l = {
        0x1a3,
        0x1a7
    }
    m = "onSubscription"
.end annotation


# instance fields
.field public e:Ljava/lang/Object;

.field public i:Ljava/lang/Object;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LS8/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS8/A<",
            "TT;>;"
        }
    .end annotation
.end field

.field public l:I


# direct methods
.method public constructor <init>(LS8/A;Lj7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS8/A<",
            "TT;>;",
            "Lj7/d<",
            "-",
            "LS8/A$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS8/A$a;->k:LS8/A;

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
    iput-object p1, p0, LS8/A$a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LS8/A$a;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LS8/A$a;->l:I

    .line 9
    .line 10
    iget-object p1, p0, LS8/A$a;->k:LS8/A;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LS8/A;->b(Lj7/d;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
