HackHub

Progetto per il corso di Ingegneria del Software — A.A. 2025/2026
Università degli Studi di Camerino (UNICAM)
HackHub è una piattaforma backend RESTful sviluppata in Java e Spring Boot per la gestione completa di hackathon: eventi collaborativi a squadre articolati lungo un ciclo di vita strutturato in quattro stati (In iscrizione, In corso, In valutazione, Concluso). Il sistema gestisce l'organizzazione degli eventi, la formazione dei team, il caricamento e aggiornamento delle sottomissioni, il supporto tramite mentori, la valutazione da parte dei giudici e l'erogazione finale dei premi.

Indice

• Ciclo di Vita dell'Hackathon
• Attori e Funzionalità Principali
• Architettura e Design Pattern
• Stack Tecnologico
• Struttura del Progetto
• Installazione e Avvio
• Database e H2 Console
• Esecuzione dei Test
• Autori

Ciclo di Vita dell'Hackathon

Ogni hackathon attraversa quattro stati sequenziali gestiti dinamicamente dal sistema:
1. In iscrizione: l'evento è pubblico e i team possono registrarsi entro la data di scadenza delle iscrizioni.
2. In corso: i team iscritti sviluppano il proprio progetto, caricano e aggiornano la sottomissione entro il termine previsto e possono richiedere supporto ai mentori.
3. In valutazione: al termine dell'evento, il giudice assegnato esamina le sottomissioni ricevute assegnando giudizi e punteggi.
4. Concluso: una volta valutate tutte le sottomissioni, l'organizzatore proclama il team vincitore e viene avviata l'erogazione del premio.

Attori e Funzionalità Principali

• Visitatore: utente non autenticato che consulta liberamente le informazioni pubbliche sugli hackathon presenti nella piattaforma.
• Utente Registrato: gestisce la propria partecipazione creando nuovi team, invitando altri utenti o accettando inviti (con il vincolo di appartenere a un solo team alla volta).
• Membro del Team: consulta gli hackathon, iscrive il proprio team entro la scadenza, invia e aggiorna la sottomissione prima del termine stabilito e richiede supporto ai mentori.
• Membro dello Staff: personale assegnato a uno specifico hackathon (Organizzatore, Giudice o Mentore). Può consultare tutti gli hackathon nel sistema e accedere alle sottomissioni esclusivamente per gli eventi a cui è assegnato.
• Organizzatore: crea nuovi hackathon definendo nome, regolamento, scadenza iscrizioni, date di inizio/fine, luogo, premio in denaro, dimensione massima del team, un Giudice e uno o più Mentori (aggiungibili anche in seguito). Al termine delle valutazioni proclama l'unico team vincitore.
• Mentore: affianca i team durante l'hackathon, visualizza le richieste di supporto proponendo call di affiancamento e segnala eventuali violazioni del regolamento all'Organizzatore.
• Giudice: valuta tutte le sottomissioni dell'hackathon assegnato rilasciando per ciascuna un giudizio scritto e un punteggio numerico compreso tra 0 e 10.

Architettura e Design Pattern

L'applicazione segue un'architettura a livelli (Controller → Service → Repository → Model) con esposizione di API REST e separazione tra entità di dominio e contratti esterni tramite DTO (request / response).
In conformità ai requisiti progettuali, sono stati adottati i seguenti Design Pattern (diversi dal Singleton):
• State Pattern (it.unicam.hackhub.model.stato): incapsula i comportamenti e le transizioni consentite nei quattro stati del ciclo di vita dell'Hackathon (In iscrizione, In corso, In valutazione, Concluso), evitando logica condizionale complessa nei servizi.
• Adapter Pattern (it.unicam.hackhub.integration): isola e uniforma l'interazione con i servizi esterni delegati dal sistema:
	• integration.calendar: delega la prenotazione degli slot per le call di supporto tra mentori e team.
	• integration.pagamento: gestisce l'erogazione del premio in denaro al team vincitore.
• Data Transfer Object — DTO (it.unicam.hackhub.dto): disaccoppia il modello di persistenza JPA dai payload JSON scambiati sugli endpoint REST, garantendo validazione dell'input (spring-boot-starter-validation) e controllo sui dati esposti.

Stack Tecnologico

• Linguaggio: Java 21 (Toolchain configurata su JDK 21)
• Framework: Spring Boot 4.2.0 (Web MVC, Data JPA, Validation)
• Build Tool: Gradle (Kotlin DSL)
• Database: H2 Database (in-memory / file con H2 Console integrata)
• Testing: JUnit 5 (junit-platform-launcher) & Spring Boot Test (webmvc-test, data-jpa-test, validation-test)
• Modellazione UML: Visual Paradigm (VPP/)

Struttura del Progetto

HackHub-2526-EV/
├── VPP/                                      # Diagrammi UML Visual Paradigm (Use Case, Class, Sequence, State)
├── app/
│   ├── build.gradle.kts                      # Dipendenze e configurazione Spring Boot / Java 21
│   └── src/
│       ├── main/
│       │   ├── java/it/unicam/hackhub/
│       │   │   ├── app/                      # Entry point dell'applicazione Spring Boot
│       │   │   ├── controller/               # Endpoint REST (esposizione API HTTP)
│       │   │   ├── dto/
│       │   │   │   ├── request/              # Oggetti di input e validazione richieste
│       │   │   │   └── response/             # Oggetti di risposta API
│       │   │   ├── exceptions/               # Eccezioni di dominio e gestione errori HTTP
│       │   │   ├── integration/
│       │   │   │   ├── calendar/             # Integrazione con il servizio esterno Calendar
│       │   │   │   └── pagamento/            # Integrazione con il servizio esterno di Pagamento
│       │   │   ├── model/
│       │   │   │   ├── hackathon/            # Entità legate ad Hackathon, Team, Sottomissioni, Valutazioni
│       │   │   │   ├── pagamento/            # Modelli di dominio per i pagamenti premi
│       │   │   │   └── stato/                # Implementazione State Pattern per il ciclo di vita
│       │   │   ├── repository/
│       │   │   │   └── converter/            # Converter JPA personalizzati (es. persistenza stati)
│       │   │   └── service/                  # Logica di business e orchestrazione dei casi d'uso
│       │   └── resources/                    # File di configurazione (application.properties / .yml)
│       └── test/
│           └── java/it/unicam/hackhub/
│               ├── app/                      # Test di avvio e contesto applicativo
│               └── service/                  # Unit e integration test sulla business logic
├── gradle/                                   # Gradle Wrapper
├── settings.gradle.kts                       # Configurazione moduli Gradle
└── gradlew / gradlew.bat                     # Script di build multipiattaforma


Installazione e Avvio


Prerequisiti

• JDK 21 installato e configurato nella variabile d'ambiente JAVA_HOME.

1. Clona la repository

bash

git clone https://github.com/edoardo-verde/HackHub-2526-EV.git
cd HackHub-2526-EV

2. Compila e avvia l'applicazione

Su Linux / macOS:

bash

./gradlew bootRun

Su Windows:

bat

gradlew.bat bootRun

Una volta avviato, il server sarà raggiungibile all'indirizzo http://localhost:8080.

Database e H2 Console

Il progetto utilizza H2 Database per la persistenza dei dati. Quando l'applicazione è in esecuzione, è possibile ispezionare le tabelle e i dati direttamente dal browser tramite la H2 Console (se abilitata in application.properties):
• URL Console: http://localhost:8080/h2-console

Esecuzione dei Test

Per eseguire l'intera suite di test automatici (JUnit 5 + Spring Boot Test):
Su Linux / macOS:

bash

./gradlew test

Su Windows:

bat

gradlew.bat test

I report dettagliati dei test vengono generati automaticamente in app/build/reports/tests/test/index.html.

Autori

• Edoardo Verdecchia — @edoardo-verde
• Tommaso Lunerti
• Andrea Colonnini
