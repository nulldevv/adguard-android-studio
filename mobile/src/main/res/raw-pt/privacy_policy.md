# Aviso de Privacidade do AdGuard para Android

*4 de agosto de 2025*

---

**Importante:** Este Aviso de Privacidade lista todas as informações que podemos coletar, explicando por que fazemos isso e como as utilizamos. Coletamos apenas as informações essenciais para que os produtos AdGuard funcionem completa e corretamente. Não compartilhamos nem vendemos suas informações pessoais. Estamos fortemente comprometidos com a proteção da privacidade do usuário e buscamos ser o mais transparentes possível.

---

Este Aviso de Privacidade complementa a Política de Privacidade do AdGuard, disponível em [adguard.com/privacy.html](https://adguard.com/privacy.html), que fornece informações sobre os termos e condições do processamento de dados pelo AdGuard.

## Quais dados o AdGuard para Android pode coletar e quando

Aqui descrevemos todas as situações em que dados são enviados aos nossos servidores, para que você tenha certeza de que coletamos apenas o mínimo necessário para o funcionamento adequado do aplicativo. As informações coletadas dependem de como você interage com nosso aplicativo.

### Registro de um novo usuário

Ao criar uma conta AdGuard para o usuário, as seguintes informações são enviadas para nossos servidores:

- E-mail
- Senha
- Identificador do aplicativo
- Consentimento do usuário para envio de relatos de falhas 
- Consentimento do usuário para envio de dados de telemetria

**Por que precisamos dessas informações:**

Usamos esses dados principalmente para verificar o status da licença e vinculá-la ao dispositivo, garantindo que suas chaves de licença estejam corretamente associadas aos dispositivos ativados. Essas informações também nos permitem exibir suas chaves de licença e a lista de dispositivos na sua conta AdGuard.

Se você consentiu em enviar relatórios de falhas e dados de telemetria, coletamos essas informações para nos ajudar a identificar e corrigir problemas no aplicativo, melhorar sua estabilidade e aprimorar o desempenho e a experiência do usuário como um todo. A coleta de relatórios de falhas nos permite detectar erros inesperados, enquanto os dados de telemetria fornecem insights sobre como o aplicativo é utilizado, permitindo que otimizemos recursos e resolvamos possíveis problemas de forma proativa.

Se você ativar a versão completa do aplicativo usando as credenciais da sua conta AdGuard, o aplicativo enviará seu login e senha para autenticar sua identidade de forma segura.

### Autorização do usuário

Os usuários podem ativar a licença fazendo login na conta pessoal dentro do aplicativo. As seguintes informações são enviadas para nossos servidores:

- Login (endereço de e-mail)
- Senha

Após a autorização, o aplicativo recebe uma licença ativa para essa conta vinda do servidor.

### Verificação do status da licença

Para validar o status da licença, o AdGuard se conecta aos seus servidores. Quando isso acontece, são enviados os seguintes dados:

- Identificador do aplicativo
- Versão do aplicativo
- Nome do dispositivo (usado na conta AdGuard para que o usuário veja a lista de dispositivos ativados com suas chaves de licença)
- Chave de licença
- Idioma do aplicativo
- Identificador da versão

**Por que precisamos dessas informações:** Utilizamos esses dados para verificar o status da licença e vinculá-la ao dispositivo. Essas informações também são usadas para exibir as chaves de licença na conta AdGuard do usuário.

Os usuários também podem inserir suas credenciais da conta AdGuard (login e senha) para ativar a versão completa do aplicativo. Nesse caso, o aplicativo também enviará esse par de login e senha ao servidor para autenticação.

### Redefinição da licença

A licença é redefinida mediante solicitação do usuário. Quando isso acontece, o identificador do aplicativo é enviado.

**Por que precisamos dessas informações:** Para saber para qual aplicativo realizar a redefinição da licença.

### Solicitação de período de teste

Quando um usuário solicita o período de teste, as seguintes informações são enviadas para nosso servidor para ativação:

- Identificador do aplicativo
- Endereço de e-mail do usuário
- Idioma do aplicativo
- Indicação de consentimento para receber e-mails de marketing
- Identificador da versão
- Canal de instalação do aplicativo

**Por que precisamos dessas informações:**

- Para saber qual dispositivo está solicitando os recursos de teste
- Para notificar o usuário sobre o período de teste. As instruções de ativação e outros materiais serão enviados ao e-mail fornecido
- Para saber se o usuário foi indicado por um afiliado do AdGuard e, se sim, qual afiliado
- Para identificar a origem da instalação do AdGuard

### Verificação de atualizações do aplicativo

Para verificar atualizações, o AdGuard se conecta aos seus servidores. Quando isso acontece, são enviadas as seguintes informações:

- Identificador do aplicativo
- Versão do aplicativo
- Idioma do aplicativo
- SDK (versão do sistema operacional do dispositivo)
- Canal de atualização

As verificações de atualização são realizadas periodicamente ou quando solicitadas pelo usuário. Não armazenamos nem utilizamos esses dados no futuro, mas os agregamos de forma anônima para contabilizar o número total de produtos AdGuard instalados.

### Verificação de atualizações de filtros

Para verificar atualizações dos filtros de bloqueio, o AdGuard se conecta aos seus servidores. Quando isso acontece, nenhuma informação é enviada. O aplicativo apenas baixa periodicamente um arquivo com todas as versões de filtros e suas atualizações disponíveis.

Ao atualizar filtros personalizados, acessamos os recursos especificados pelo usuário ao adicionar o filtro.

### Userscripts

Ao atualizar userscripts, primeiro verificamos se há uma nova versão e, em seguida, baixamos a atualização. Os userscripts pré-instalados são armazenados em nossos servidores. Também acessamos os recursos especificados pelo usuário ao adicionar userscripts.

### Envio de reclamação sobre página da web

O usuário pode relatar um problema em um site diretamente pelo aplicativo. O app abrirá automaticamente [reports.adguard.com](reports.adguard.com/new_issue.html) e encaminhará algumas informações sobre sua configuração. O usuário pode então alterá-las ou excluí-las.

Se o usuário não concordar em enviar essas informações clicando em *Próximo*, nada será armazenado ou enviado. Caso concorde, o relatório será público (mas anônimo) no [GitHub](https://github.com/AdguardTeam/AdguardFilters/issues).

### Envio de mensagem para o suporte

Os usuários podem enviar mensagens para o suporte diretamente pelo aplicativo. Nessa situação, as seguintes informações serão enviadas junto com a mensagem e o e-mail fornecido:

- Identificador do aplicativo
- Versão do aplicativo
- Nome do dispositivo (inclui o nome do fabricante e modelo)
- Versão do Android
- Versão do kernel do Android
- Lista de filtros ativados
- Configuração do aplicativo

Se a opção *Enviar logs do app e informações do sistema* estiver ativada, serão enviadas informações adicionais:

- Lista de threads do aplicativo e suas pilhas de execução
- Conteúdo do arquivo de log
- Lista de aplicativos instalados

Essas informações detalhadas são usadas pela equipe de suporte para resolver problemas mais complexos.

### Relatórios automáticos de falhas

Na primeira vez que o aplicativo é iniciado, os usuários são questionados se desejam permitir o envio automático de relatórios de falhas ao AdGuard. Se concordarem (e apenas nesse caso), as seguintes informações serão enviadas aos nossos servidores quando o app travar:

- Nome e modelo do dispositivo
- Versão do sistema operacional e do kernel
- Status de ROOT
- ID Android não identificável
- Quantidade total e livre de RAM
- Orientação da tela
- Resolução e densidade da tela
- Nome e versão do aplicativo
- Informações relacionadas à falha (mensagem de erro e rastreamento de pilha)
- Últimas linhas do arquivo de log

**Por que precisamos dessas informações:** Para solucionar problemas críticos e detectar novas falhas que não foram relatadas pelos usuários.

Os relatórios de falhas são armazenados apenas em nossos servidores e por um período de 30 dias. Não utilizamos serviços de terceiros para coletar e armazenar esses relatórios.

### Dados técnicos e de interação

No primeiro lançamento, os usuários são questionados se consentem em enviar dados técnicos e de interação, opção que vem **desativada por padrão**. Caso aceitem, os seguintes dados anônimos são enviados:

- Configuração do aplicativo (recursos ativados, status da licença e do app, etc.)
- Informações do dispositivo (marca, tipo, tamanho da tela, idioma, etc.)
- Interações do usuário (nomes das telas visitadas e eventos, como cliques em botões, etc.)

O envio dessas informações é **opcional**. Se você optar por não consentir, nenhum dado será transmitido. É possível **retirar seu consentimento a qualquer momento**.

Quando os dados são enviados para a AdGuard, seu **endereço IP** pode ser temporariamente registrado como parte dos logs do servidor.

Esses dados são usados **apenas internamente** e **não são compartilhados com terceiros**.

**Por que precisamos dessas informações:**

- Para descobrir quais recursos são mais utilizados
- Para identificar problemas que os usuários possam enfrentar ao usar o aplicativo
- Para corrigir erros na interface e na experiência do usuário (UI/UX)
- Para entender o que as pessoas gostam ou não gostam em nosso app

### Verificação de sites pelo Navegação Segura

Se a opção *Navegação Segura* estiver ativada, o AdGuard verificará cada site antes que o usuário o acesse. Utilizamos a [Safe Browsing API](https://adguard.com/kb/general/browsing-security/) para esse propósito, e as informações sobre o site visitado são enviadas na forma de prefixos de hash. Isso impossibilita a identificação do site específico que está sendo acessado. Além disso, periodicamente atualizamos nossa base de dados a partir de nossos servidores.

As informações descritas acima, quando coletadas pelo AdGuard para Android, geralmente não são correlacionadas com nenhum outro dado pessoal e são utilizadas de forma anônima, agregadas a informações semelhantes de outros usuários do software AdGuard para fins analíticos.
