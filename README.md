# ✈️ Automação de Testes Web - BlazeDemo
![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/-Selenium-%2343B02A?style=for-the-badge&logo=selenium&logoColor=white)
![Cucumber](https://img.shields.io/badge/Cucumber-white?style=for-the-badge&logo=cucumber&logoColor=23D96C)

Este projeto apresenta a automação de testes funcionais para o site de reserva de passagens **BlazeDemo**. O foco principal foi a implementação de uma arquitetura robusta e escalável utilizando **BDD** e o padrão de projeto **Page Objects**.

---

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/-Selenium-%2343B02A?style=for-the-badge&logo=selenium&logoColor=white)
![Cucumber](https://img.shields.io/badge/Cucumber-white?style=for-the-badge&logo=cucumber&logoColor=23D96C)
![JUnit5](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Apache Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=Apache%20Maven&logoColor=white)

## 📌 Tecnologias e Padrões Utilizados
* **Linguagem:** Java
* **Framework de Testes:** Selenium WebDriver e JUnit
* **Gestão de Dependências:** Maven
* **Metodologia:** BDD (Behavior Driven Development) com Cucumber (Gherkin)
* **Design Pattern:** Page Objects (para melhor manutenção e reuso de código)

---

## ⚙️ Cenários de Teste (Gherkin)
Os testes foram escritos em linguagem natural para facilitar a comunicação entre o time técnico e de negócios:
- **Fluxo de Reserva:** Pesquisa de voos, seleção de passagens e preenchimento do formulário de compra.
- **Validação de Mensagens:** Verificação de confirmação de reserva e mensagens de erro.

---

## 🚀 Como Executar o Projeto
1. Clone este repositório: `git clone https://github.com/Leandrocardinho/blazeDemo142_`
2. Certifique-se de ter o **JDK 11+** e o **Maven** instalados.
3. Execute os testes via terminal: 
   ```bash
   mvn test
