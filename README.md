# GeradorQRCode

Um aplicativo Java simples para gerar códigos QR a partir de qualquer texto, link ou informação desejada, salvando o resultado como uma imagem PNG. O projeto utiliza a API pública [QRServer](https://goqr.me/api/) para criar os códigos QR.

## Sumário

- [Descrição](#descrição)
- [Funcionalidades](#funcionalidades)
- [Pré-requisitos](#pré-requisitos)
- [Como executar](#como-executar)
- [Exemplo de uso](#exemplo-de-uso)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Personalização](#personalização)
- [Licença](#licença)

## Descrição

O **GeradorQRCode** é um aplicativo de linha de comando que solicita ao usuário um texto ou link, gera um código QR correspondente e salva a imagem no diretório local. Ideal para criar rapidamente QR codes para compartilhamento de informações, URLs, frases, etc.

## Funcionalidades

- Entrada de dados via terminal (texto, links, frases, etc.)
- Geração automática do QR code usando uma API online
- Salvamento do QR code como arquivo PNG com nome personalizado
- Mensagens de status e tratamento de erros de conexão

## Pré-requisitos

- **Java 17** ou superior (recomendado Java 24, conforme configurado no projeto)
- **Maven** para compilação e execução do projeto

## Como executar

1. **Clone o repositório:**
   ```sh
   git clone https://github.com/muliroZ/GeradorQRCode.git
   cd GeradorQRCode
   ```

2. **Compile o projeto com Maven:**
   ```sh
   mvn clean package
   ```

3. **Execute o aplicativo:**
   ```sh
   mvn exec:java -Dexec.mainClass="com.qrcodegen.GeradorQRCode"
   ```
   Ou, se preferir, execute o JAR gerado:
   ```sh
   java -cp target/GeradorQRCode-1.0-SNAPSHOT.jar com.qrcodegen.GeradorQRCode
   ```

## Exemplo de uso

```
=== Bem vindo(a) ao app *GeradorQRCode* ! ===
</> Coloque aqui os dados que deseja converter em um código QR (frases, links e etc.):
--> https://github.com/muliroZ

Digite o nome do arquivo (nome do seu QR code): meu_qrcode
Acessando a URL...

Arquivo salvo em: .\meu_qrcode.png
```

O arquivo `meu_qrcode.png` será criado no diretório atual.

## Estrutura do projeto

```
GeradorQRCode/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── qrcodegen/
│                   └── GeradorQRCode.java
└── target/
```

- O código principal está em [`src/main/java/com/qrcodegen/GeradorQRCode.java`](src/main/java/com/qrcodegen/GeradorQRCode.java).
- As configurações de build estão em [`pom.xml`](pom.xml).

## Personalização

- Para alterar o tamanho do QR code, modifique o parâmetro `size` na constante `API_URL` dentro do arquivo [`GeradorQRCode.java`](src/main/java/com/qrcodegen/GeradorQRCode.java).
- Para mudar o formato da imagem, altere o parâmetro `format` (ex: `png`, `jpg`).

## Licença

Este projeto está sob a licença MIT. Sinta-se livre para usar, modificar e distribuir.

---
Desenvolvido por muliroZ