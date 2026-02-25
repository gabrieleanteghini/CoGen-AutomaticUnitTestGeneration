# IssueCompleti - Problemi Identificati

Questa sezione contiene l'archivio completo dei problemi (issues) identificati durante l'analisi comparativa tra il tool di generazione automatica di test sviluppato (CoGen) e EvoSuite.

## 📁 Struttura

### `excelIssueEvosuite/`
Contiene i file Excel con gli issue identificati dal tool **EvoSuite**:
- Dettagli dei problemi riscontrati
- Metriche di gravità e impatto
- Classificazione per tipo di problema

### `excelIssueCoGen/`
Contiene i file Excel con gli issue identificati da **CoGen** (tool sviluppato):
- Dettagli dei problemi riscontrati
- Metriche di gravità e impatto
- Classificazione per tipo di problema

## 📊 Contenuto dei File

I file Excel in questa sezione includono:
- **Tipo di Issue**: Classificazione del problema (es. NullPointer, AssertionError, etc.)
- **Progetto**: Nome del progetto Java analizzato
- **Metodo**: Firma del metodo che ha generato l'issue
- **Descrizione**: Dettagli del problema
- **Severità**: Livello di gravità (alta, media, bassa)
- **Frequenza**: Numero di occorrenze

## 🔍 Utilizzo

Questi dati sono utili per:
- Confrontare la qualità dei test generati
- Identificare patterns di errori comuni
- Valutare l'affidabilità dei due tool
- Analizzare le limitazioni di ciascun strumento

## 📈 Analisi Comparativa

Per un'analisi visuale e comparativa dei dati contenuti in questa sezione, consulta [PlotAnalisi/](../PlotAnalisi/).
