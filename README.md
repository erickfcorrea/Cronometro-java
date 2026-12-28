<p align="center"><img src="docs/readme/banner.webp" alt="Cronômetro com voltas e timer com alarme, em Java Swing" width="100%"></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Swing-1e1e1e?style=flat-square&logo=openjdk" alt="Java Swing">
  <img src="https://img.shields.io/badge/sem%20depend%C3%AAncias-1e1e1e?style=flat-square" alt="Sem dependências">
</p>

# Cronômetro e Timer

Programa de computador para medir o tempo, feito em Java com Swing. Tem um cronômetro com voltas e um timer que toca um alarme no fim.

## Telas

| Cronômetro | Timer regressivo |
| :---: | :---: |
| <img src="screenshots/cronometro.png" alt="Cronômetro marcando 6 segundos, com o menu Ferramentas aberto"> | <img src="screenshots/timer-regressivo.png" alt="Timer de 5 minutos marcando 04:35"> |

## O que ele faz

- **Cronômetro:** inicia, pausa e zera, com precisão de centésimos na tela.
- **Voltas:** marca cada volta e salva a lista em `voltas.txt`.
- **Timer regressivo:** você escolhe os minutos, e ele toca um som quando acaba. Abre no menu **Ferramentas → Timer Regressivo**.
- **Tema escuro** nas duas janelas.

## Como executar

Precisa do Java (JDK) instalado. Na pasta do projeto:

```bash
javac -d out src/*.java
java -cp out Main
```

Rode a partir da raiz do projeto, porque o alarme é lido de `assets/som.wav`. No IntelliJ IDEA, abra a pasta e execute `Main.java`.

## Organização

| Arquivo | Cuida de |
| --- | --- |
| `src/Main.java` | Abre o programa |
| `src/Cronometro.java` | Janela do cronômetro e das voltas |
| `src/TimerRegressivo.java` | Janela do timer |
| `src/Alarme.java` | Som do fim do timer |

Feito por Érick Ferreira.
