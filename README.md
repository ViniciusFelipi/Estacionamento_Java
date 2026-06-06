# 🚗 Garbage Collector Park

> "Nós coletamos o seu carro (e não deixamos ele ocupar memória desnecessária)."

## 📖 Sobre o Projeto

O **Garbage Collector Park** é um sistema de gerenciamento para estacionamento e estética automotiva desenvolvido em **Java**, utilizando **Swing** para a interface gráfica e **FlatLaf** para um visual moderno e agradável.

O sistema permite registrar a entrada e saída de veículos, calcular valores de estacionamento por tempo de permanência e oferecer serviços de lavagem automotiva com preços fixos.

Este projeto foi desenvolvido com foco na aplicação prática dos conceitos de **Programação Orientada a Objetos (POO)**, incluindo herança, polimorfismo e encapsulamento.

---

## ✨ Funcionalidades

* Cadastro de veículo (placa e modelo).
* Registro de horário de entrada e saída.
* Controle de funcionamento do estabelecimento.
* Cálculo automático do valor do estacionamento.
* Serviços de estética automotiva:

  * Lavagem Simples
  * Lavagem Completa
    
* Emissão de ticket com:

  * Data atual
  * Horário de entrada
  * Horário de saída
  * Serviço contratado
  * Valor total
* Interface moderna utilizando FlatLaf.
* Validação de horário de funcionamento.

---

## ⏰ Horário de Funcionamento

O sistema permite operações apenas entre:

**07:00 às 18:00**

Caso o usuário tente registrar uma entrada fora desse período, será exibida a mensagem:

```text
Estabelecimento Fechado!
```

---

## 💰 Tabela de Preços

| Serviço          | Valor             |
| ---------------- | ----------------- |
| Estacionamento   | R$ 10,00 por hora |
| Lavagem Simples  | R$ 40,00          |
| Lavagem Completa | R$ 70,00          |

---

## 🏗️ Estrutura do Projeto

### Classe Servico (Classe Pai)

Responsável por armazenar informações básicas do veículo:

* Placa
* Modelo

Método:

```java
calcularTotal()
```

---

### Classe Estacionamento (Herda de Servico)

Responsável por:

* Registrar horário de entrada
* Registrar horário de saída
* Calcular valor baseado no tempo de permanência

---

### Classe Estetica (Herda de Servico)

Responsável por:

* Gerenciar os tipos de lavagem
* Calcular preços fixos dos serviços

---

## 🖥️ Tecnologias Utilizadas

* Java
* Swing
* FlatLaf
* LocalDate
* LocalTime
* StringBuilder
* Programação Orientada a Objetos (POO)

---

## 📸 Interface

O sistema possui:

* Campos de texto para placa e modelo
* Seleção de serviços através de Radio Buttons
* Botões de entrada e saída
* Área para emissão de ticket
* Tema visual FlatLaf

---

## 🚀 Como Executar

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/garbage-collector-park.git
```

2. Abra o projeto no NetBeans ou outra IDE Java.

3. Adicione a biblioteca FlatLaf ao projeto.

4. Execute a classe principal.

---

## 🎯 Objetivo Acadêmico

Este projeto foi desenvolvido para praticar conceitos de:

* Herança
* Polimorfismo
* Encapsulamento
* Interfaces Gráficas com Swing
* Manipulação de Data e Hora
* Organização de código orientada a objetos

---

## 👨‍💻 Autor

Desenvolvido por **Vinicius Felipe** como projeto acadêmico de Programação Orientada a Objetos.
