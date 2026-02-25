# PlotAnalisi - Analisi Visuale dei Dati

Questa sezione è dedicata all'analisi visuale e comparativa dei risultati ottenuti dal progetto. Contiene script Python, file Excel con metriche e visualizzazioni grafiche.

## 📁 Struttura

### `Script-Analisys.ipynb`
Notebook Jupyter contenente script Python per l'analisi e la generazione di grafici. Questo script:
- Legge i dati dai file Excel
- Genera visualizzazioni comparative
- Calcola statistiche riassuntive
- Produce grafici per la presentazione dei risultati

### File Excel di Analisi

#### `AnalisiCodiciEvosuite.xlsx`
Metriche e statistiche relative ai test generati da **EvoSuite**:
- Copertura del codice
- Numero di test generati
- Tempo di esecuzione
- Numero di issue identificate

#### `AnalisiCodiciCoGen.xlsx`
Metriche e statistiche relative ai test generati da **CoGen**:
- Copertura del codice
- Numero di test generati
- Tempo di esecuzione
- Numero di issue identificate

#### `AnalisiCodiciTuttiTest.xlsx`
Analisi completa con tutti i test:
- Confronto combinato di EvoSuite e CoGen
- Metriche aggregate
- Statistiche globali

#### `CovarageAllProject.xlsx`
Dati di copertura per tutti i progetti analizzati:
- Percentuale di copertura per progetto
- Dettagli per file/classe
- Metriche di completezza

### Cartelle di Visualizzazione

#### `IssuePlot-Ufficiale/`
Grafici ufficiali relativi agli issue identificati:
- Distribuzione degli errori
- Comparazione tra i due tool
- Trend di errori per progetto

#### `plotCovarage-Ufficiale/`
Grafici ufficiali relativi alla copertura del codice:
- Copertura per tool e progetto
- Comparazione visuale della copertura
- Andamento della copertura

#### `plotIssue/`
Ulteriori visualizzazioni relative agli issue

#### `plotcoverage/`
Ulteriori visualizzazioni relative alla copertura

## 🚀 Come Usare

1. **Per visualizzare i grafici**: Accedere alle cartelle di visualizzazione (`IssuePlot-Ufficiale/`, `plotCovarage-Ufficiale/`)

2. **Per generare nuovi grafici**: 
   - Aprire `Script-Analisys.ipynb` in Jupyter Notebook
   - Modificare i parametri secondo le necessità
   - Eseguire le celle per rigenerare i grafici

3. **Per analizzare i dati grezzi**: 
   - Consultare i file Excel elencati nella sezione precedente

## 📊 Metriche Principali

Gli script calcolano e visualizzano:
- **Copertura del codice**: Percentuale di linee/branch coperte
- **Qualità dei test**: Numero e tipo di asset generati
- **Affidabilità**: Numero di issue e errori riscontrati
- **Efficienza**: Tempo di generazione e esecuzione

## 📈 Utilizzo dei Dati

Questi dati supportano:
- Ricerca comparativa tra tool di generazione test
- Valutazione della qualità del codice generato
- Analisi delle performance relative
- Documentazione dei risultati della tesi
