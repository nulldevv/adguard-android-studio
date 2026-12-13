.class public final LB8/w$a$b;
.super LB8/w$a;
.source "IntersectionType.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB8/w$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, LB8/w$a;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public c(LA8/w0;)LB8/w$a$b;
    .locals 1

    .line 1
    const-string v0, "nextType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic combine(LA8/w0;)LB8/w$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LB8/w$a$b;->c(LA8/w0;)LB8/w$a$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
