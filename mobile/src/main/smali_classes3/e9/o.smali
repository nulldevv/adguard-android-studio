.class public Le9/o;
.super Le9/r;
.source "LinkReferenceDefinition.java"


# instance fields
.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Le9/r;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Le9/r;-><init>()V

    .line 3
    iput-object p1, p0, Le9/o;->f:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Le9/o;->g:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Le9/o;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a(Le9/y;)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Le9/y;->b(Le9/o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/o;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/o;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/o;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
