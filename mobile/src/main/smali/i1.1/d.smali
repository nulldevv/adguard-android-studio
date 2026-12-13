.class public final synthetic Li1/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements LI5/d$c;


# instance fields
.field public final synthetic a:Li1/e;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Li1/e;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li1/d;->a:Li1/e;

    .line 5
    .line 6
    iput p2, p0, Li1/d;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Li1/d;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Li1/d;->a:Li1/e;

    .line 2
    .line 3
    iget v1, p0, Li1/d;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Li1/d;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Li1/e;->a(Li1/e;ILjava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
