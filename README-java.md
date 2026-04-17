# Observer em Java

Implementacao do cenario usando o padrao Observer com interface grafica em Swing.

## Como executar

```powershell
javac -d out src\observer\*.java
java -cp out observer.Main
```

## Estrutura principal

- `Subject`: `src/observer/Subject.java`
- `Subscriber`: `src/observer/Subscriber.java`
- `Estado`: `src/observer/PeopleState.java`
- `Notificacao`: `src/observer/Notification.java`
- `Subject concreto`: `src/observer/PeopleStore.java`
- `Subscriber da lista`: `src/observer/PeopleListPanel.java`
- `Subscriber do resumo`: `src/observer/AgeSummaryPanel.java`
- `Formulario`: `src/observer/PersonFormPanel.java`
- `Tela principal`: `src/observer/MainFrame.java`
