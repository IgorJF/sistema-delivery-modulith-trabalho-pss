# Sistema de Delivery — Monólito Modular com Spring Boot e Spring Modulith

Trabalho Final da disciplina **Projeto de Sistemas de Software (2026/2) — UFES**
Tema 3: **Arquitetura Monolítica Modular** aplicada a um Sistema de Delivery.

Aplicação desktop (Java Swing, padrão MVP) para o atendente de um delivery: cadastrar clientes e
itens, montar pedidos, pagar (PIX, cartão ou dinheiro) e acompanhar a entrega até a conclusão.
Tudo roda como **uma única unidade de implantação** (1 JAR, 1 processo JVM), mas o código é dividido
em **módulos de negócio com fronteiras verificadas automaticamente** pelo Spring Modulith.

### Participantes:
- Ana Luiza Gonçalves de Souza
- Daniel Caldana Jeveaux
- Igor Jorge Ferraz
- Jean Mendes Paradella
- Maria Eduarda Pimenta Barboza
- Paulo Vitor Laurindo Campos

---

## 1. Pré-requisitos

| Ferramenta | Versão | Como conferir |
|---|---|---|
| JDK (Java Development Kit) | **21** | `java -version` e `javac -version` |
| Apache Maven | 3.9 ou superior | `mvn -v` |
| Ambiente gráfico | Windows, macOS ou Linux com interface gráfica | a aplicação abre janelas Swing |


## 2. Código

```bash
git clone https://github.com/IgorJF/sistema-delivery-modulith-trabalho-pss.git
cd sistema-delivery-modulith-trabalho-pss
```

## 3. Compilar, testar e gerar o executável

```bash
mvn clean package
```

Esse comando:
1. compila o projeto com Java 21;
2. executa o teste de arquitetura `ArquiteturaModulithTest` 

Saída esperada no final: `Tests run: 1, Failures: 0, Errors: 0` e `BUILD SUCCESS`.

## 4. Executar

```bash
mvn spring-boot:run
```

> Os dados ficam em listas na memória (camada DAO). Ao iniciar, a classe `DataSeeder` cadastra
> 10 clientes e 15 itens de exemplo. Ao fechar a aplicação, tudo o que foi cadastrado é perdido.

## 5. Verificação da arquitetura (Spring Modulith)

```bash
mvn test
```

O teste `src/test/java/br/ufes/ArquiteturaModulithTest.java` executa:

```java
ApplicationModules modules = ApplicationModules.of("br.ufes");
modules.forEach(System.out::println); // lista os módulos detectados
modules.verify();                     // falha se alguma fronteira for violada
```

O `verify()` reprova o build se:
- um módulo acessar classes do subpacote `internal` de outro módulo;
- existir ciclo de dependência entre módulos.

Módulos detectados (cada subpacote direto de `br.ufes`): `cliente`, `item`, `pedido`, `pagamento`,
`entrega` (negócio) e `presenter`, `view` (apresentação).

## 6. Arquitetura e organização do código

```
src/main/java/br/ufes
├── Main.java                 @SpringBootApplication: sobe o contêiner Spring e abre a tela principal
├── DataSeeder.java           @Component: cadastra clientes e itens de exemplo ao iniciar
├── cliente/                  MÓDULO Cliente
│   ├── ClienteService.java       API pública (interface)
│   ├── ClienteDTO.java           API pública (DTO imutável)
│   └── internal/                 oculto para os outros módulos
│       ├── service/ ClienteServiceImpl (@Service, recebe o DAO por injeção)
│       ├── dao/     IClienteDAO, ClienteDAOImpl (@Repository, lista em memória)
│       └── model/   Cliente
├── item/                     MÓDULO Item
├── ItemService, ItemDTO
│   └── internal/
│       ├── service/ ItemServiceImpl 
│       ├── dao/     ItemDAO, ItemDAOImpl 
│       └── model/   Item 
├── pagamento/                MÓDULO Pagamento
│   ├── IPagamentoService, PagamentoDTO
│   ├── IPagamentoObserver, PagamentoAprovadoEvento, PagamentoRecusadoEvento   (Observer)
│   └── internal/ 
│       ├── service/  PagamentoServiceImpl 
│       ├── dao/      IPagamentoDAO, PagamentoDAOImpl 
│       └── model/    Pagamento
│       └── strategy/ IEstrategiaPagamento, PagamentoCartaoStrategy, PagamentoDinheiroStrategy, PagamentoPixStrategy
├── pedido/                   MÓDULO Pedido
│   ├── PedidoService.java, PedidoDTO.java, ItemPedidoDTO.java, StatusPedido.java
│   └── internal/
│       ├── service/ PedidoServiceImpl.java
│       ├── dao/     IPedidoDAO.java, PedidoDAOImpl.java
│       └── model/   Pedido.java, ItemPedido.java
├── entrega/                  MÓDULO Entrega
│   ├── EntregaService.java, EntregaDTO.java
│   └── internal/
│       ├── service/ EntregaServiceImpl.java
│       ├── dao/     IEntregaDAO.java, EntregaDAOImpl.java
│       ├── model/   Entrega.java
│       └── state/   EntregaState.java
│                   AguardandoDespachoState.java → EmRotaState.java → EntregueState.java
├── presenter/                Presenters (MVP) + presenter/state (estados das telas)  (State)
└── view/                     Telas Swing (JFrame)
```

Padrões de projeto adotados: **MVP** (telas), **State** (modos das telas e ciclo de vida da entrega),
**Strategy** (formas de pagamento), **Observer** (notificação do resultado do pagamento),
**DAO** (persistência em memória), **DTO** (dados que atravessam a fronteira dos módulos) e
**Injeção de Dependência** via contêiner do Spring.

## 7. Tecnologias

- Java 21
- Apache Maven
- Spring Boot 3.4.0 (`spring-boot-starter`)
- Spring Modulith 1.3.0 (`spring-modulith-starter-test`: ApplicationModules + ArchUnit)
- JUnit 5
- Java Swing (telas geradas com o editor do NetBeans; `AbsoluteLayout` vem do Maven Central)

