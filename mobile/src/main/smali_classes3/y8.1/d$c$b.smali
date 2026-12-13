.class public final Ly8/d$c$b;
.super Lkotlin/jvm/internal/r;
.source "DeserializedClassDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly8/d$c;-><init>(Ly8/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/Set<",
        "+",
        "Li8/f;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ly8/d$c;


# direct methods
.method public constructor <init>(Ly8/d$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly8/d$c$b;->e:Ly8/d$c;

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
.method public final a()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Li8/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d$c$b;->e:Ly8/d$c;

    .line 2
    .line 3
    invoke-static {v0}, Ly8/d$c;->a(Ly8/d$c;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly8/d$c$b;->a()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
