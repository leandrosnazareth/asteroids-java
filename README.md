# Asteroids Java

Jogo inspirado no clássico Asteroids, desenvolvido em Java utilizando OpenGL (LWJGL).

## Objetivo

Destrua o máximo de asteroides possível sem colidir com eles. O placar é exibido no topo da tela e é zerado ao bater ou fechar o jogo.

## Requisitos

- Java 17+
- Maven
- LWJGL 3 (as dependências já estão configuradas no `pom.xml` para Windows e Linux)
- Placa de vídeo compatível com OpenGL

## Como executar

1. Clone o repositório:
   ```
   git clone <url-do-repositorio>
   ```
2. Compile o projeto:
   ```
   mvn clean package
   ```
3. Execute a aplicação:
   ```
   mvn exec:java -Dexec.mainClass="com.leandrosnazareth.asteroids_java.AsteroidsJavaApplication"
   ```
   Ou execute diretamente o JAR gerado.

## Controles

- **Seta Esquerda/Direita**: Rotaciona a nave
- **Seta Cima**: Impulsiona para frente
- **Seta Baixo**: Ré (impulsiona para trás)
- **Espaço**: Atira
- **Fechar janela**: Sai do jogo e zera o placar

## Responsividade

O jogo se adapta automaticamente ao tamanho da janela. Ao maximizar ou redimensionar, todos os elementos acompanham a área visível.

## Pontuação

- Cada asteroide destruído vale 10 pontos.
- O placar é zerado ao colidir com um asteroide ou ao fechar o jogo.

## Observações

- O texto do placar é desenhado com blocos gráficos simples para garantir compatibilidade.
- O projeto não utiliza frameworks gráficos avançados para manter o código didático e simples.

## Licença

Este projeto é open source e pode ser utilizado livremente para fins educacionais.

## Desenvolvedor

- **Leandro Nazareth**
- E-mail: leandrosnazareth@gmail.com
- [LinkedIn](https://www.linkedin.com/in/leandrosnazareth/)


