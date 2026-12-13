.class public Lm9/a$b;
.super Ljava/lang/Object;
.source "Collector.java"

# interfaces
.implements Lm9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Ll9/h;

.field public b:Ll9/h;

.field public final c:Lm9/d;


# direct methods
.method public constructor <init>(Ll9/h;Lm9/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lm9/a$b;->b:Ll9/h;

    .line 6
    .line 7
    iput-object p1, p0, Lm9/a$b;->a:Ll9/h;

    .line 8
    .line 9
    iput-object p2, p0, Lm9/a$b;->c:Lm9/d;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic c(Lm9/a$b;)Ll9/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/a$b;->b:Ll9/h;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Ll9/m;I)Lm9/e$a;
    .locals 0

    .line 1
    sget-object p1, Lm9/e$a;->CONTINUE:Lm9/e$a;

    .line 2
    .line 3
    return-object p1
.end method

.method public b(Ll9/m;I)Lm9/e$a;
    .locals 1

    .line 1
    instance-of p2, p1, Ll9/h;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    check-cast p1, Ll9/h;

    .line 6
    .line 7
    iget-object p2, p0, Lm9/a$b;->c:Lm9/d;

    .line 8
    .line 9
    iget-object v0, p0, Lm9/a$b;->a:Ll9/h;

    .line 10
    .line 11
    invoke-virtual {p2, v0, p1}, Lm9/d;->a(Ll9/h;Ll9/h;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iput-object p1, p0, Lm9/a$b;->b:Ll9/h;

    .line 18
    .line 19
    sget-object p1, Lm9/e$a;->STOP:Lm9/e$a;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, Lm9/e$a;->CONTINUE:Lm9/e$a;

    .line 23
    .line 24
    return-object p1
.end method
