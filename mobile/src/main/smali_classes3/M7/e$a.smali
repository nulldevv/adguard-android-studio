.class public LM7/e$a;
.super Ljava/lang/Object;
.source "AbstractTypeParameterDescriptor.java"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/e;-><init>(Lz8/n;LJ7/m;LK7/g;Li8/f;LA8/x0;ZILJ7/b0;LJ7/e0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lt7/a<",
        "LA8/h0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lz8/n;

.field public final synthetic i:LJ7/e0;

.field public final synthetic j:LM7/e;


# direct methods
.method public constructor <init>(LM7/e;Lz8/n;LJ7/e0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/e$a;->j:LM7/e;

    .line 2
    .line 3
    iput-object p2, p0, LM7/e$a;->e:Lz8/n;

    .line 4
    .line 5
    iput-object p3, p0, LM7/e$a;->i:LJ7/e0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()LA8/h0;
    .locals 4

    .line 1
    new-instance v0, LM7/e$c;

    .line 2
    .line 3
    iget-object v1, p0, LM7/e$a;->j:LM7/e;

    .line 4
    .line 5
    iget-object v2, p0, LM7/e$a;->e:Lz8/n;

    .line 6
    .line 7
    iget-object v3, p0, LM7/e$a;->i:LJ7/e0;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, LM7/e$c;-><init>(LM7/e;Lz8/n;LJ7/e0;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/e$a;->a()LA8/h0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
