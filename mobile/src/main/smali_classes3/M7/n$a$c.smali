.class public LM7/n$a$c;
.super Ljava/lang/Object;
.source "EnumEntrySyntheticClassDescriptor.java"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/n$a;-><init>(LM7/n;Lz8/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lt7/a<",
        "Ljava/util/Collection<",
        "LJ7/m;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LM7/n;

.field public final synthetic i:LM7/n$a;


# direct methods
.method public constructor <init>(LM7/n$a;LM7/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/n$a$c;->i:LM7/n$a;

    .line 2
    .line 3
    iput-object p2, p0, LM7/n$a$c;->e:LM7/n;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LJ7/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM7/n$a$c;->i:LM7/n$a;

    .line 2
    .line 3
    invoke-static {v0}, LM7/n$a;->k(LM7/n$a;)Ljava/util/Collection;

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
    invoke-virtual {p0}, LM7/n$a$c;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
