#ContractManagementSystem
Este projeto é uma aplicação em Java que simula o processamento de contratos, gerando parcelas mensais a partir de um valor total, considerando juros e taxas de pagamento online.
A ideia central é aplicar conceitos de Programação Orientada a Objetos (POO) e interfaces, simulando a lógica de um serviço de pagamentos (ex.: PayPal).

Funcionalidades: 
Cadastro de um contrato (número, data, valor).
Processamento automático em parcelas mensais.
Cálculo de juros simples e taxa de pagamento.
Geração de parcelas detalhadas com data e valor.

Tecnologias Utilizadas: 
Java 17+
Pacote java.time (LocalDate, DateTimeFormatter) para manipulação de datas.
Collections (List, ArrayList) para armazenar parcelas.
Scanner para entrada de dados no console

Conceitos Envolvidos: 
POO: abstração, encapsulamento, interfaces e polimorfismo.
Inversão de dependência: ContractService não depende diretamente de PaypalService, mas da interface OnlinePaymentService.
SOLID Principles: favorece extensibilidade (pode-se criar novos serviços de pagamento além do PayPal)
