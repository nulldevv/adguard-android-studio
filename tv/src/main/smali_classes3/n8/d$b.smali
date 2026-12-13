.class public Ln8/d$b;
.super Ljava/lang/Object;
.source "Parser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln8/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lo8/e;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp8/a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ln8/e;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "+",
            "Lm8/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public e:Ln8/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ln8/d$b;->a:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Ln8/d$b;->b:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Ln8/d$b;->c:Ljava/util/List;

    .line 24
    .line 25
    invoke-static {}, Lj8/h;->t()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Ln8/d$b;->d:Ljava/util/Set;

    .line 30
    .line 31
    return-void
.end method

.method public static synthetic a(Ln8/d$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ln8/d$b;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Ln8/d$b;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Ln8/d$b;->d:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Ln8/d$b;)Ln8/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ln8/d$b;->g()Ln8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ln8/d$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ln8/d$b;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Ln8/d$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ln8/d$b;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public f()Ln8/d;
    .locals 2

    .line 1
    new-instance v0, Ln8/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ln8/d;-><init>(Ln8/d$b;Ln8/d$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final g()Ln8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Ln8/d$b;->e:Ln8/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ln8/d$b$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ln8/d$b$a;-><init>(Ln8/d$b;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
