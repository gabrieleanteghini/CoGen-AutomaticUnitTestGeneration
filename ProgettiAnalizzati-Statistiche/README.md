# ProgettiAnalizzati-Statistiche - Risultati Empirici

Questa sezione contiene tutti i progetti Java analizzati durante il progetto di tesi, con i test generati da entrambi gli strumenti e le statistiche comparative risultanti.

## 📁 Struttura

### `Evosuite/`
Risultati della generazione di test utilizzando **EvoSuite**:
- **ProgettiConTest/**: Progetti Java con i test generati da EvoSuite
- **StatisticheEvosuite/**: Statistiche e metriche di EvoSuite

### `CoGen/`
Risultati della generazione di test utilizzando il **tool sviluppato (CoGen)**:
- **ProgettiConTest/**: Progetti Java con i test generati dal tool
- **StatisticheCoGen/**: Statistiche e metriche del tool

### `CoGen-con tutti i test/`
Variante di CoGen che include l'intero set di test generati:
- **ProgettiConTest/**: Progetti con set completo di test
- Utile per analisi comparative complete

## 🔬 Progetti Analizzati

La struttura include numerosi progetti Java di varie dimensioni:

- **BookSystem_V0, V1, V2, V3**: Evoluzione di un sistema di gestione libri
- **demo**: Progetto dimostrativo
- **A.CTable-Frame-master**: Framework per tabelle in Java
- **Java-Naive-Bayes-Classifier-master**: Classificatore Naive Bayes
- **image-comparison-master**: Libreria di confronto immagini
- **MyUploader-Backend-master**: Backend per applicazione di upload
- **docker-maven-dockerfile-plugin-master**: Plugin Maven per Docker
- **git-build-hook-develop**: Hook per build automation

## 📊 Struttura di un Progetto

Ogni progetto analizzato contiene:

```
ProgettoNome/
├── src/                    # Codice sorgente originale
│   ├── main/java/         # Codice principale
│   └── test/java/         # Test generati
├── pom.xml                # Configurazione Maven
├── target/                # Build artifacts
├── evosuite-report/       # Report di EvoSuite
├── evosuite-tests/        # Test generati da EvoSuite
└── ...
```

## 📈 Metriche Raccolte

Per ogni progetto sono state raccolte:

- **Copertura del codice** (Line Coverage, Branch Coverage)
- **Numero di test generati**
- **Tempo di generazione test**
- **Issue e errori identificati**
- **Qualità del codice di test**
- **Dimensione del codice di test**

## 🔍 Analisi Comparativa

Per confrontare i risultati tra EvoSuite e CoGen:

1. Consultare le cartelle **StatisticheEvosuite/** e **StatisticheCoGen/**
2. Utilizzare gli script in [PlotAnalisi/](../PlotAnalisi/) per generare grafici comparativi
3. Fare riferimento a [IssueCompleti/](../IssueCompleti/) per dettagli sugli issue identificati

## 🎯 Utilizzo dei Dati

Questa sezione è fondamentale per:
- Valutare le performance relative dei due tool
- Identificare pattern e trend
- Supportare conclusioni della tesi
- Documentare empiricamente i risultati

## 📝 Note

- Ogni progetto mantiene l'integrita originale del codice sorgente
- I test generati sono in cartelle separate per facilitare la comparazione
- Le statistiche sono aggiunte per ogni versione del tool utilizzato
