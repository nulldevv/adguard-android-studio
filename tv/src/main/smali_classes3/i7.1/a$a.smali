.class public final Li7/a$a;
.super Ljava/lang/Object;
.source "AbstractSignatureParts.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LM7/i;

.field public final b:La7/y;

.field public final c:LM7/n;


# direct methods
.method public constructor <init>(LM7/i;La7/y;LM7/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li7/a$a;->a:LM7/i;

    .line 5
    .line 6
    iput-object p2, p0, Li7/a$a;->b:La7/y;

    .line 7
    .line 8
    iput-object p3, p0, Li7/a$a;->c:LM7/n;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()La7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Li7/a$a;->b:La7/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LM7/i;
    .locals 1

    .line 1
    iget-object v0, p0, Li7/a$a;->a:LM7/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LM7/n;
    .locals 1

    .line 1
    iget-object v0, p0, Li7/a$a;->c:LM7/n;

    .line 2
    .line 3
    return-object v0
.end method
