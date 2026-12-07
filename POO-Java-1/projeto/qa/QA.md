# QA — Estacionamento (Entrega Final)

Conferido no Apache NetBeans 25, com o codigo em Java 17. O diagrama da parcial (Controle, Leitura e Principal) saiu desta pasta: o enunciado da entrega final nao pede diagrama, e aquele desenho nao corresponde mais ao codigo.

| Ponto cobrado | Onde esta | Resultado |
|---|---|---|
| Evolucao da parcial, sem console | Controle*, Leitura e Principal removidos; regras de tarifa e as duas excecoes permanecem | OK |
| Pacote default, uma classe por arquivo | 29 arquivos em src, nenhum package | OK |
| Nome e RA no topo de todas as classes | Primeira linha de cada classe, exceto FormPrincipal | OK |
| FormPrincipal: versao do NetBeans na linha 1 e nome na linha 2 | // Apache NetBeans 25 e // Alan Diogo Ribeiro de Carvalho | OK |
| Todo JFrame com prefixo Form | 15 formularios | OK |
| Classes BD com List/ArrayList, separadas da tela | BDCliente, BDVeiculo, BDVaga, BDTicket, com inserir, consultar, alterar e excluir | OK |
| //MÉTODO SINGLETON nos JFrame e nas classes BD | getInstancia() em cada um | OK |
| Menu no FormPrincipal | Cadastro, Movimento, Relatorio e Sair | OK |
| JTable no cadastro e nos relatorios em grupo | Formularios de cadastro e FormRelatorio* | OK |
| JList e JComboBox depois da JTable | FormEntrada e combos de cliente/veiculo | OK |
| Consulta individual em formulario proprio | FormConsultaCliente e FormConsultaVeiculo | OK |
| Relatorio geral separado do cadastro | FormRelatorioGeral | OK |
| Clique do botao so chama um metodo curto | listeners chamam incluir, alterar, excluir, registrar, sair | OK |
| Construtor sem argumento preenche todos os atributos | Cliente, Veiculo, Carro, Moto, Caminhonete, Vaga, Ticket | OK |
| Construtor sobrecarregado nas entidades, com //Sobrecarga | segunda versao de cada construtor, e ela e a usada na inclusao | OK |
| //Sobrescrita acima dos metodos redefinidos | toString, getTipoVaga e calcularTarifa(int) | OK |
| //Reflexividade so na cadeia entre classes do projeto | getProprietario(), getVeiculo(), getVaga() | OK |
| PlacaInvalidaException e VagaIndisponivelException, sem multicatch | lancadas no cadastro, na entrada e na consulta | OK |
| Tarifa da parcial preservada | tolerancia 15 min, hora com (min+59)/60, diaria com (min+1439)/1440 | OK |
| Sem banco, login, validacao de CPF ou biblioteca externa | ArrayList em memoria e Swing do JDK | OK |
